package com.example.workmanager;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkContinuation;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Constraints constraints = new Constraints.Builder()
                // .setRequiresCharging(true)
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .setRequiresBatteryNotLow(true)
                .build();

        OneTimeWorkRequest uploadWorkRequest = new OneTimeWorkRequest.Builder(UploadLogWorker.class)
                .setConstraints(constraints)
                // 符合触发条件后，延迟10s执行
                // .setInitialDelay(10, TimeUnit.SECONDS)
                // 设置指数退避算法
                // .setBackoffCriteria(BackoffPolicy.LINEAR,OneTimeWorkRequest.MIN_BACKOFF_MILLIS,TimeUnit.MILLISECONDS)
                .addTag("UploadTag")
                .build();

        WorkManager.getInstance(this).enqueue(uploadWorkRequest);

        WorkManager.getInstance(this).getWorkInfoByIdLiveData(uploadWorkRequest.getId()).observe(MainActivity.this, new Observer<WorkInfo>() {
            @Override
            public void onChanged(WorkInfo workInfo) {
                Log.d(TAG, "workInfo:" + workInfo);
            }
        });

        // WorkManager.getInstance(this).cancelAllWork();

        Data inputData = new Data.Builder()
                .putString("input_data", "Hello World!").build();

        OneTimeWorkRequest oneTimeWorkRequest = new OneTimeWorkRequest.Builder(UploadLogWorker.class)
                .setInputData(inputData)
                .build();

        WorkManager.getInstance(this).enqueue(oneTimeWorkRequest);

        WorkManager.getInstance(this).getWorkInfoByIdLiveData(oneTimeWorkRequest.getId()).observe(this, new Observer<WorkInfo>() {
            @Override
            public void onChanged(WorkInfo workInfo) {
                if (workInfo != null && workInfo.getState() == WorkInfo.State.SUCCEEDED) {
                    Data outputData = workInfo.getOutputData();
                    String output = outputData.getString("output_data");
                    Log.d(TAG, "output:" + output);
                }
            }
        });

        PeriodicWorkRequest periodicWorkRequest = new PeriodicWorkRequest.Builder(UploadLogWorker.class, 15, TimeUnit.MINUTES)
                .setConstraints(constraints)
                .addTag(TAG)
                .build();

        OneTimeWorkRequest compressWorkRequest = new OneTimeWorkRequest.Builder(CompressLogWorker.class).build();
        OneTimeWorkRequest updateLocalWorkRequest = new OneTimeWorkRequest.Builder(UploadLogWorker.class).build();

        WorkManager.getInstance(this)
                .beginWith(Arrays.asList(compressWorkRequest, updateLocalWorkRequest))
                .then(uploadWorkRequest)
                .enqueue();


        OneTimeWorkRequest workRequestA = new OneTimeWorkRequest.Builder(UploadLogWorker.class).build();
        OneTimeWorkRequest workRequestB = new OneTimeWorkRequest.Builder(UploadLogWorker.class).build();
        OneTimeWorkRequest workRequestC = new OneTimeWorkRequest.Builder(UploadLogWorker.class).build();
        OneTimeWorkRequest workRequestD = new OneTimeWorkRequest.Builder(UploadLogWorker.class).build();
        OneTimeWorkRequest workRequestE = new OneTimeWorkRequest.Builder(UploadLogWorker.class).build();

        WorkContinuation workContinuation1 = WorkManager.getInstance(this).beginWith(workRequestA).then(workRequestB);
        WorkContinuation workContinuation2 = WorkManager.getInstance(this).beginWith(workRequestC).then(workRequestD);

        List<WorkContinuation> taskList = new ArrayList<>();
        taskList.add(workContinuation1);
        taskList.add(workContinuation2);
        WorkContinuation.combine(taskList)
                .then(workRequestE)
                .enqueue();
    }
}