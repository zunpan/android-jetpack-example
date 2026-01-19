package com.example.lifecycle.nonlifecycle;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lifecycle.R;

/**
 * 组件感知不到页面生命周期，需要在页面中主动调用
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        LocationManager.initLocationManager();
    }

    @Override
    protected void onResume() {
        super.onResume();
        LocationManager.startGetLocation();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        LocationManager.stopGetLocation();
    }
}