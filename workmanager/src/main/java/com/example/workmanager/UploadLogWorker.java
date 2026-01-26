package com.example.workmanager;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.work.Data;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

public class UploadLogWorker extends Worker {

    private static final String TAG = "UploadLogWorker";

    public UploadLogWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {
        Log.d(TAG, "work work");
        String inputData = getInputData().getString("input_data");

        Log.d(TAG, "receive inputData:" + inputData);
        Data outputData = new Data.Builder().putString("output_data", "Task Success!").build();

        return Result.success(outputData);
    }
}
