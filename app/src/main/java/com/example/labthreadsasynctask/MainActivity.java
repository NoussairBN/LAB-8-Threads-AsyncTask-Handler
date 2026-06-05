package com.example.labthreadsasynctask;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * SYSTEM DASHBOARD - Thread & AsyncTask Laboratory
 * A professional demonstration of background processing in Android.
 */
public class MainActivity extends AppCompatActivity {

    // System UI Components
    private TextView txtSystemStatus;
    private ProgressBar progressLoader;
    private ImageView imgMonitor;

    // UI Thread Bridge (Handler linked to Main Looper)
    private Handler systemHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI Elements via System IDs
        txtSystemStatus = findViewById(R.id.txt_system_status);
        progressLoader = findViewById(R.id.progress_loader);
        imgMonitor = findViewById(R.id.img_monitor);

        Button btnStartWorker = findViewById(R.id.btn_start_worker);
        Button btnAsyncCompute = findViewById(R.id.btn_async_compute);
        Button btnUiPing = findViewById(R.id.btn_ui_ping);

        // Initialize Main Looper Handler for UI synchronization
        systemHandler = new Handler(Looper.getMainLooper());

        // UI Ping: Demonstrates responsiveness during background tasks
        btnUiPing.setOnClickListener(v ->
                Toast.makeText(getApplicationContext(), "SYSTEM TRACE: UI Thread Responsive", Toast.LENGTH_SHORT).show()
        );

        // Worker Thread: Resource Intensive Image Loading
        btnStartWorker.setOnClickListener(v -> executeBackgroundWorker());

        // AsyncCompute: Managed Task for Heavy Calculations
        btnAsyncCompute.setOnClickListener(v -> new SystemComputeTask().execute());
    }

    /**
     * WORKER THREAD IMPLEMENTATION
     * Manually managing a background thread and posting back to UI.
     */
    private void executeBackgroundWorker() {
        progressLoader.setVisibility(View.VISIBLE);
        progressLoader.setProgress(0);
        txtSystemStatus.setText("SIGNAL: Initializing Background Worker...");

        new Thread(() -> {
            try {
                // Simulate I/O latency or heavy processing
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Decode system resource in background
            Bitmap coreBitmap = BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher);

            // Synchronize with UI Thread via Handler to avoid CalledFromWrongThreadException
            systemHandler.post(() -> {
                imgMonitor.setImageBitmap(coreBitmap);
                progressLoader.setVisibility(View.INVISIBLE);
                txtSystemStatus.setText("STATUS: Worker Task Completed");
            });
        }).start();
    }

    /**
     * ASYNC TASK IMPLEMENTATION (Pedagogical approach)
     * Encapsulated lifecycle for background operations.
     */
    private class SystemComputeTask extends AsyncTask<Void, Integer, Long> {

        // Runs on UI Thread before execution
        @Override
        protected void onPreExecute() {
            progressLoader.setVisibility(View.VISIBLE);
            progressLoader.setProgress(0);
            txtSystemStatus.setText("SIGNAL: Executing Async Compute...");
        }

        // Runs on Worker Thread
        @Override
        protected Long doInBackground(Void... voids) {
            long dataAccumulator = 0;

            for (int i = 1; i <= 100; i++) {
                // Intensive algorithmic simulation
                for (int k = 0; k < 250000; k++) {
                    dataAccumulator += (i * k) % 13;
                }

                // Publish progress to trigger onProgressUpdate
                publishProgress(i);
            }

            return dataAccumulator;
        }

        // Runs on UI Thread during execution
        @Override
        protected void onProgressUpdate(Integer... values) {
            progressLoader.setProgress(values[0]);
        }

        // Runs on UI Thread after execution
        @Override
        protected void onPostExecute(Long result) {
            progressLoader.setVisibility(View.INVISIBLE);
            // Format result as a hexadecimal string for a technical look
            txtSystemStatus.setText("COMPUTE SUCCESS: HEX_" + Long.toHexString(result).toUpperCase());
        }
    }
}
