package com.example.lifecycle.lifecycleservice;

import android.content.Intent;
import android.os.IBinder;

import androidx.lifecycle.LifecycleService;

public class MyService extends LifecycleService {

    private MyServiceObserver myServiceObserver;

    public MyService() {
        myServiceObserver = new MyServiceObserver();
        // 将观察者与观察者绑定
        getLifecycle().addObserver(myServiceObserver);
    }

    @Override
    public IBinder onBind(Intent intent) {
        // TODO: Return the communication channel to the service.
        super.onBind(intent);
        throw new UnsupportedOperationException("Not yet implemented");
    }
}