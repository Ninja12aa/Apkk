package io.invertase.firebase.app;

import android.content.Context;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;

/* loaded from: classes2.dex */
public class ReactNativeFirebaseApp {
    private static Context applicationContext;

    public static Context getApplicationContext() {
        return applicationContext;
    }

    public static void setApplicationContext(Context applicationContext2) {
        Log.d("ReactNativeFirebaseApp", "received application context.");
        applicationContext = applicationContext2;
    }

    public static void initializeSecondaryApp(String name) {
        FirebaseApp.initializeApp(applicationContext, FirebaseOptions.fromResource(applicationContext), name);
    }

    public static void initializeSecondaryApp(String name, Context applicationContext2) {
        FirebaseApp.initializeApp(applicationContext2, FirebaseOptions.fromResource(applicationContext2), name);
    }
}
