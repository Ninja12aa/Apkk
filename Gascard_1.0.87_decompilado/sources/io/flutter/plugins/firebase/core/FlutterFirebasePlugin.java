package io.flutter.plugins.firebase.core;

import b3.i;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import t3.f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface FlutterFirebasePlugin {
    public static final ExecutorService cachedThreadPool = Executors.newCachedThreadPool();

    i didReinitializeFirebaseCore();

    i getPluginConstantsForFirebaseApp(f fVar);
}
