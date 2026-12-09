package ru.hw.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

public class MainActivity extends Activity {
    private static final String TAG = "LifecycleHomework";

    private long createdAt;
    private long startedAt;
    private long pausedAt;
    private long stoppedAt;
    private boolean restarting;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        createdAt = System.currentTimeMillis();
        Log.d(TAG, "onCreate: " + createdAt + " ms");
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        findViewById(R.id.log_button).setOnClickListener(this::onLogButtonClick);
    }

    private void onLogButtonClick(View view) {
        Log.d(TAG, "Кнопка нажата");
    }

    @Override
    protected void onStart() {
        startedAt = System.currentTimeMillis();
        if (restarting) {
            Log.d(TAG, "onStart: " + startedAt + " ms (после onRestart)");
            restarting = false;
        } else {
            logInterval("onStart", startedAt, "onCreate", createdAt);
        }
        super.onStart();
    }

    @Override
    protected void onResume() {
        long resumedAt = System.currentTimeMillis();
        if (startedAt != 0) {
            logInterval("onResume", resumedAt, "onStart", startedAt);
            startedAt = 0;
        } else {
            Log.d(TAG, "onResume: " + resumedAt + " ms");
        }
        super.onResume();
    }

    @Override
    protected void onPause() {
        pausedAt = System.currentTimeMillis();
        Log.d(TAG, "onPause: " + pausedAt + " ms");
        super.onPause();
    }

    @Override
    protected void onStop() {
        stoppedAt = System.currentTimeMillis();
        logInterval("onStop", stoppedAt, "onPause", pausedAt);
        super.onStop();
    }

    @Override
    protected void onRestart() {
        restarting = true;
        Log.d(TAG, "onRestart: " + System.currentTimeMillis() + " ms");
        super.onRestart();
    }

    @Override
    protected void onDestroy() {
        logInterval("onDestroy", System.currentTimeMillis(), "onStop", stoppedAt);
        super.onDestroy();
    }

    private void logInterval(String method, long now, String previousMethod, long previousTime) {
        Log.d(TAG, method + ": " + now + " ms, "
                + previousMethod + " → " + method + ": " + (now - previousTime) + " ms");
    }
}
