package com.example.secundomer;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.SystemClock;

public class StopwatchService extends Service {

    private static long startTime = 0;
    private static long timeWhenPaused = 0;
    private static boolean isRunning = false;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && intent.getAction() != null) {
            String action = intent.getAction();
            if (action.equals("START")) {
                if (!isRunning) {
                    startTime = SystemClock.elapsedRealtime() - timeWhenPaused;
                    isRunning = true;
                }
            } else if (action.equals("PAUSE")) {
                if (isRunning) {
                    timeWhenPaused = SystemClock.elapsedRealtime() - startTime;
                    isRunning = false;
                }
            } else if (action.equals("RESET")) {
                startTime = 0;
                timeWhenPaused = 0;
                isRunning = false;
            }
        }
        return START_STICKY;
    }

    // Статический метод для получения времени
    public static long getElapsedTimeStatic() {
        if (isRunning) {
            return SystemClock.elapsedRealtime() - startTime;
        } else {
            return timeWhenPaused;
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}