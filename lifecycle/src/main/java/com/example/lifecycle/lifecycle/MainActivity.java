package com.example.lifecycle.lifecycle;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lifecycle.R;

/**
 * Activity实现了LifecycleOwner接口，是被观察者，要做的就是绑定观察者
 */
public class MainActivity extends AppCompatActivity {

    private MyLocationListener myLocationListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        myLocationListener = new MyLocationListener(this, (latitude, longitude) -> {
            // 展示收到的地理位置
        });

        // 将观察者和被观察者绑定
        getLifecycle().addObserver(myLocationListener);
    }
}