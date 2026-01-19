package com.example.lifecycle.lifecycleservice;

import android.util.Log;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;

public class MyServiceObserver implements LifecycleObserver {
    private final String TAG = this.getClass().getSimpleName();

    /**
     * 当Service执行onCreate()方法时，该方法会自动调用
     */
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    private void startGetLocation() {
        Log.d(TAG, "startGetLocation");
    }

    /**
     * 当Service执行onDestroy()方法时，该方法会自动调用
     */
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private void stopGetLocation() {
        Log.d(TAG, "stopGetLocation");
    }


    public interface OnLocationChangedListener {
        void onChanged(double latitude, double longitude);
    }
}
