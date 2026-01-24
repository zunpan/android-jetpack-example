package com.example.viewmodel.androidviewmodel;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

public class BaseViewModel extends AndroidViewModel {

    public BaseViewModel(@NonNull Application application) {
        super(application);
    }

    private Context getContext() {
        return getApplication().getApplicationContext();
    }

    public String getStringResource(int resId) {
        return getContext().getString(resId);
    }

    SharedPreferences getSharedPreferences(String name) {
        return getContext().getSharedPreferences(name, android.content.Context.MODE_PRIVATE);
    }

}
