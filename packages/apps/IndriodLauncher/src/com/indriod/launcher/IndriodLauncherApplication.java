package com.indriod.launcher;

import android.app.Application;
import android.content.Context;

/**
 * Indriod Launcher Application class
 * Manages the lifecycle of the launcher application
 */
public class IndriodLauncherApplication extends Application {
    private static Context sContext;

    @Override
    public void onCreate() {
        super.onCreate();
        sContext = getApplicationContext();
    }

    public static Context getContext() {
        return sContext;
    }
}
