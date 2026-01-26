package com.example.databinding.databinding;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import com.example.databinding.BR;
import com.example.databinding.R;
import com.example.databinding.nodatabinding.Book;

public class DataBindingSimpleTextViewActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.databinding_activity_simple_text_view);
        DatabindingActivitySimpleTextViewBinding binding = DataBindingUtil.setContentView(this, R.layout.databinding_activity_simple_text_view);
        Book book = new Book("Java", "James Gosling", 1);
        binding.setVariable(BR.book, book);
        binding.setVariable(BR.eventHandler, new EventHandlerListener(this));
        binding.setImageUrl("https://www.runoob.com/wp-content/uploads/2013/06/image-icon.png");
        binding.setLocalImage(R.mipmap.ic_launcher);
        binding.setImagePadding(20);

        binding.setClickHandler(new ClickHandler() {
            @Override
            public void onClick(View view) {
                binding.setImagePadding(binding.getImagePadding() + 10);
            }
        });
    }

    public interface ClickHandler {
        void onClick(View view);
    }
}