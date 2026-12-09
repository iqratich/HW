package ru.hw.notifications;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity implements EditMessageDialog.Listener {
    private static final int NOTIFICATION_PERMISSION = 1;
    private static final String MESSAGE = "message";
    private static final String PENDING = "pending_message";
    private EditText message;
    private MessageNotifier notifier;
    private String pendingMessage;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        message = findViewById(R.id.message);
        message.setKeyListener(null);
        message.setShowSoftInputOnFocus(false);
        message.setTextIsSelectable(true);
        notifier = new MessageNotifier(this);
        if (state != null) {
            message.setText(state.getString(MESSAGE, ""));
            pendingMessage = state.getString(PENDING);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        state.putString(MESSAGE, message.getText().toString());
        state.putString(PENDING, pendingMessage);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    @SuppressWarnings("deprecation")
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_edit) {
            if (getFragmentManager().findFragmentByTag(EditMessageDialog.TAG) == null) {
                EditMessageDialog.newInstance(message.getText().toString())
                        .show(getFragmentManager(), EditMessageDialog.TAG);
            }
            return true;
        }
        if (item.getItemId() == R.id.action_notify) {
            sendNotification();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onMessageEdited(String text) {
        message.setText(text);
    }

    private void sendNotification() {
        String text = message.getText().toString();
        if (text.trim().isEmpty()) {
            Toast.makeText(this, R.string.empty_message, Toast.LENGTH_SHORT).show();
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
                && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            pendingMessage = text;
            requestPermissions(new String[] { Manifest.permission.POST_NOTIFICATIONS },
                    NOTIFICATION_PERMISSION);
        } else {
            post(text);
        }
    }

    @Override
    public void onRequestPermissionsResult(int code, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(code, permissions, results);
        if (code != NOTIFICATION_PERMISSION) {
            return;
        }
        String text = pendingMessage;
        pendingMessage = null;
        if (results.length == 0) {
            return;
        }
        if (results[0] == PackageManager.PERMISSION_GRANTED) {
            if (text != null) {
                post(text);
            }
        } else {
            Toast.makeText(this, R.string.notifications_disabled, Toast.LENGTH_SHORT).show();
        }
    }

    private void post(String text) {
        if (!notifier.post(text)) {
            Toast.makeText(this, R.string.notifications_disabled, Toast.LENGTH_SHORT).show();
        }
    }
}
