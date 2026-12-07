package com.example.detectivex;

import android.app.Activity;
import android.app.Application;
import android.media.MediaPlayer;
import android.os.Bundle;

public class DetectiveApp extends Application
        implements Application.ActivityLifecycleCallbacks {

    private MediaPlayer musique;
    private int ecransVisibles = 0;

    @Override
    public void onCreate() {
        super.onCreate();
        registerActivityLifecycleCallbacks(this);
    }

    @Override
    public void onActivityStarted(Activity activity) {
        ecransVisibles++;
        if (musique == null) {
            musique = MediaPlayer.create(this, R.raw.suspense);
            if (musique == null) return;
            musique.setLooping(true);
            musique.setVolume(0.5f, 0.5f);
        }
        if (!musique.isPlaying()) musique.start();
    }

    @Override
    public void onActivityStopped(Activity activity) {
        ecransVisibles--;
        if (ecransVisibles == 0 && musique != null) musique.pause();
    }

    @Override public void onActivityCreated(Activity a, Bundle b) { }
    @Override public void onActivityResumed(Activity a) { }
    @Override public void onActivityPaused(Activity a) { }
    @Override public void onActivitySaveInstanceState(Activity a, Bundle b) { }
    @Override public void onActivityDestroyed(Activity a) { }
}