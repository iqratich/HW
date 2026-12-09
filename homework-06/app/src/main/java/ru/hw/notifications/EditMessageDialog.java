package ru.hw.notifications;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;

@SuppressWarnings("deprecation") // Framework DialogFragment restores the dialog on rotation.
public class EditMessageDialog extends DialogFragment {
    static final String TAG = "edit_message";
    private static final String VALUE = "value";
    private EditText input;

    interface Listener {
        void onMessageEdited(String message);
    }

    static EditMessageDialog newInstance(String text) {
        Bundle arguments = new Bundle();
        arguments.putString(VALUE, text);
        EditMessageDialog dialog = new EditMessageDialog();
        dialog.setArguments(arguments);
        return dialog;
    }

    @Override
    public Dialog onCreateDialog(Bundle state) {
        View content = getActivity().getLayoutInflater().inflate(R.layout.dialog_message, null);
        input = content.findViewById(R.id.input);
        input.setText((state == null ? getArguments() : state).getString(VALUE, ""));
        input.setSelection(input.length());
        input.requestFocus();
        AlertDialog dialog = new AlertDialog.Builder(getActivity())
                .setTitle(R.string.edit_text)
                .setView(content)
                .setNegativeButton(android.R.string.cancel, null)
                .setPositiveButton(android.R.string.ok, (ignored, which) ->
                        ((Listener) getActivity()).onMessageEdited(input.getText().toString()))
                .create();
        dialog.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);
        return dialog;
    }

    @Override
    public void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        if (input != null) {
            state.putString(VALUE, input.getText().toString());
        }
    }
}
