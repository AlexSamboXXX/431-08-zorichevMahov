package com.example.secundomer;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity implements BatteryReceiver.BatteryListener {

    private TextView tvTimer;
    private Button btnStart, btnPause, btnReset;
    private Handler handler = new Handler(Looper.getMainLooper());
    private BatteryReceiver batteryReceiver;
    private boolean batteryWarningShown = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTimer = findViewById(R.id.tvTimer);
        btnStart = findViewById(R.id.btnStart);
        btnPause = findViewById(R.id.btnPause);
        btnReset = findViewById(R.id.btnReset);

        // Запускаем сервис
        Intent serviceIntent = new Intent(this, StopwatchService.class);
        startService(serviceIntent);

        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(this, StopwatchService.class);
            intent.setAction("START");
            startService(intent);
        });

        btnPause.setOnClickListener(v -> {
            Intent intent = new Intent(this, StopwatchService.class);
            intent.setAction("PAUSE");
            startService(intent);
        });

        btnReset.setOnClickListener(v -> {
            Intent intent = new Intent(this, StopwatchService.class);
            intent.setAction("RESET");
            startService(intent);
        });

        batteryReceiver = new BatteryReceiver(this);
        registerReceiver(batteryReceiver, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));

        // Запускаем цикл обновления экрана
        handler.post(new Runnable() {
            @Override
            public void run() {
                updateTimerText();
                handler.postDelayed(this, 30);
            }
        });
    }

    private void updateTimerText() {
        long millis = StopwatchService.getElapsedTimeStatic();
        int minutes = (int) (millis / 60000);
        int seconds = (int) ((millis / 1000) % 60);
        int hundredths = (int) ((millis % 1000) / 10);

        String time = String.format(Locale.getDefault(), "%02d:%02d:%02d", minutes, seconds, hundredths);
        tvTimer.setText(time);
    }

    @Override
    public void onLowBattery() {
        if (!batteryWarningShown) {
            batteryWarningShown = true;
            new AlertDialog.Builder(this)
                    .setTitle("Внимание")
                    .setMessage("Заряд батареи ниже 15%!")
                    .setPositiveButton("Ок", (dialog, which) -> { })
                    .setCancelable(false)
                    .show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        IntentFilter ifilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        Intent batteryStatus = registerReceiver(null, ifilter);
        if (batteryStatus != null) {
            int level = batteryStatus.getIntExtra(android.os.BatteryManager.EXTRA_LEVEL, -1);
            int scale = batteryStatus.getIntExtra(android.os.BatteryManager.EXTRA_SCALE, -1);
            if (level != -1 && scale != -1) {
                float batteryPct = level * 100 / (float) scale;
                if (batteryPct >= 15) {
                    batteryWarningShown = false;
                }
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
        unregisterReceiver(batteryReceiver);
    }
}