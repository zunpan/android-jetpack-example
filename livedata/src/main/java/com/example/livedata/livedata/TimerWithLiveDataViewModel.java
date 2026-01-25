package com.example.livedata.livedata;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.Timer;
import java.util.TimerTask;

public class TimerWithLiveDataViewModel extends ViewModel {
    private Timer timer;
    private MutableLiveData<Integer> currentSecond;

    public LiveData<Integer> getCurrentSecond() {
        if (currentSecond == null) {
            currentSecond = new MutableLiveData<>();
        }
        return currentSecond;
    }

    public void startTiming() {
        if (timer == null) {
            currentSecond.setValue(0);
            timer = new Timer();
            TimerTask timerTask = new TimerTask() {
                @Override
                public void run() {
                    currentSecond.postValue(currentSecond.getValue() + 1);
                    if (onTimeChangedListener != null) {
                        onTimeChangedListener.onTimeChanged(currentSecond.getValue());
                    }
                }
            };
            timer.schedule(timerTask, 1000, 1000);
        }
    }

    public void resetTime() {
        currentSecond.postValue(0);
    }

    public interface OnTimeChangedListener {
        void onTimeChanged(int second);
    }

    private OnTimeChangedListener onTimeChangedListener;

    public void setOnTimeChangedListener(OnTimeChangedListener onTimeChangedListener) {
        this.onTimeChangedListener = onTimeChangedListener;
    }


    @Override
    protected void onCleared() {
        super.onCleared();
        timer.cancel();
    }
}
