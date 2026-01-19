package com.example.lifecycle.lifecycle;

import android.app.Activity;
import android.util.Log;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;

import com.example.lifecycle.nonlifecycle.LocationManager;

public class MyLocationListener implements LifecycleObserver {

    private final String TAG = this.getClass().getSimpleName();

    public MyLocationListener(Activity context, OnLocationChangedListener onLocationChangedListener) {
        LocationManager.initLocationManager();
    }

    /**
     * 当Activity执行onResume()方法时，该方法会自动调用
     */
    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private void startGetLocation() {
        Log.d(TAG, "startGetLocation");
    }

    /**
     * 当Activity执行onPause()方法时，该方法会自动调用
     */
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private void stopGetLocation() {
        Log.d(TAG, "stopGetLocation");
    }


    public interface OnLocationChangedListener {
        void onChanged(double latitude, double longitude);
    }
}
