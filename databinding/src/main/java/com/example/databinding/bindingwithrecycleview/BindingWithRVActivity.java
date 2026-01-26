package com.example.databinding.bindingwithrecycleview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.databinding.R;
import com.example.databinding.databinding.ActivityBindingWithRvactivityBinding;

public class BindingWithRVActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_binding_with_rvactivity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ActivityBindingWithRvactivityBinding binding = DataBindingUtil.setContentView(this, R.layout.activity_binding_with_rvactivity);

        RecycleViewAdapter adapter = new RecycleViewAdapter(new RecyclerViewModel().getBooks());
        binding.recycleView.setAdapter(adapter);
    }
}