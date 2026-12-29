package ru.hw.task13;

import android.app.Activity;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

@SuppressWarnings("deprecation")
public final class MainActivity extends Activity {
    private Worker worker;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        worker = (Worker) getLastNonConfigurationInstance();
        if (worker == null) worker = new Worker();
        worker.screen = new java.lang.ref.WeakReference<>(this);
        render();
        findViewById(R.id.start).setOnClickListener(v -> {
            if (worker.running) return;
            worker.screen.clear();
            worker = new Worker();
            worker.screen = new java.lang.ref.WeakReference<>(this);
            worker.execute();
        });
        findViewById(R.id.cancel).setOnClickListener(v -> {
            worker.cancel(true);
            v.setEnabled(false);
        });
    }

    private void render() {
        TextView status = findViewById(R.id.status);
        TextView percent = findViewById(R.id.percent);
        ProgressBar bar = findViewById(R.id.progress);
        status.setText(worker.running ? "Running" : worker.done ? "Finished" : "Pending");
        bar.setProgress(worker.value);
        percent.setText(getString(R.string.percent, worker.value));
        findViewById(R.id.start).setEnabled(!worker.running);
        findViewById(R.id.cancel).setEnabled(worker.running && !worker.isCancelled());
    }

    @Override public Object onRetainNonConfigurationInstance() {
        return worker;
    }

    @Override protected void onDestroy() {
        worker.screen.clear();
        if (!isChangingConfigurations()) worker.cancel(true);
        super.onDestroy();
    }

    private static final class Worker extends AsyncTask<Void, Integer, Void> {
        java.lang.ref.WeakReference<MainActivity> screen;

        private void notifyScreen() {
            MainActivity activity = screen.get();
            if (activity != null) activity.render();
        }
        boolean running, done;
        int value;

        @Override protected void onPreExecute() {
            running = true;
            notifyScreen();
        }

        @Override protected Void doInBackground(Void... args) {
            for (int i = 1; i <= 100 && !isCancelled(); i++) {
                try {
                    Thread.sleep(300);
                } catch (InterruptedException stopped) {
                    return null;
                }
                if (!isCancelled()) publishProgress(i);
            }
            return null;
        }

        @Override protected void onProgressUpdate(Integer... progress) {
            if (isCancelled()) return;
            value = progress[0];
            notifyScreen();
        }

        @Override protected void onCancelled(Void result) {
            finishTask();
        }

        @Override protected void onPostExecute(Void result) {
            value = 100;
            finishTask();
        }

        private void finishTask() {
            running = false;
            done = true;
            notifyScreen();
        }
    }
}
