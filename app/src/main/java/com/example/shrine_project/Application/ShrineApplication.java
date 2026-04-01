package com.example.shrine_project.Application;

import android.app.Application;
import android.content.Context;
import android.util.Log;

import androidx.appcompat.app.AppCompatDelegate;

import com.example.shrine_project.MainActivity;

public class ShrineApplication extends Application {

    private static Context appContext;

    @Override
    public void onCreate() {
        super.onCreate();
        appContext=getApplicationContext();
        Log.d("appContext", "onCreate: "+appContext);
    }


    public static Context getAppContext() {
        return appContext;
    }



}
