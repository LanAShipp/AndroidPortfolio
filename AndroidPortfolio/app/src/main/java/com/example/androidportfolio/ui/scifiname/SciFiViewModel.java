package com.example.androidportfolio.ui.scifiname;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class SciFiViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public SciFiViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is SciFi fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}