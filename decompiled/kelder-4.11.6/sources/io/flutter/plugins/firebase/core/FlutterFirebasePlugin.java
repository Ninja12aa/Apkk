package io.flutter.plugins.firebase.core;

import androidx.annotation.Keep;
import com.google.firebase.FirebaseApp;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import k3.AbstractC1497j;

@Keep
/* loaded from: classes.dex */
public interface FlutterFirebasePlugin {
    public static final ExecutorService cachedThreadPool = Executors.newCachedThreadPool();

    AbstractC1497j didReinitializeFirebaseCore();

    AbstractC1497j getPluginConstantsForFirebaseApp(FirebaseApp firebaseApp);
}
