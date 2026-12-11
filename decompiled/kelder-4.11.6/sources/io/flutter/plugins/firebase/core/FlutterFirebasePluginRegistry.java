package io.flutter.plugins.firebase.core;

import X2.AbstractC0352x4;
import androidx.annotation.Keep;
import com.google.firebase.FirebaseApp;
import io.flutter.plugins.firebase.analytics.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import k3.AbstractC1497j;
import k3.C1498k;

@Keep
/* loaded from: classes.dex */
public class FlutterFirebasePluginRegistry {
    private static final Map<String, FlutterFirebasePlugin> registeredPlugins = new WeakHashMap();

    public static AbstractC1497j didReinitializeFirebaseCore() {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e(2, c1498k));
        return c1498k.f10495a;
    }

    public static AbstractC1497j getPluginConstantsForFirebaseApp(FirebaseApp firebaseApp) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e.c(2, firebaseApp, c1498k));
        return c1498k.f10495a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$didReinitializeFirebaseCore$1(C1498k c1498k) {
        try {
            Iterator<Map.Entry<String, FlutterFirebasePlugin>> it = registeredPlugins.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC0352x4.a(it.next().getValue().didReinitializeFirebaseCore());
            }
            c1498k.b(null);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getPluginConstantsForFirebaseApp$0(FirebaseApp firebaseApp, C1498k c1498k) {
        try {
            Map<String, FlutterFirebasePlugin> map = registeredPlugins;
            HashMap hashMap = new HashMap(map.size());
            for (Map.Entry<String, FlutterFirebasePlugin> entry : map.entrySet()) {
                hashMap.put(entry.getKey(), AbstractC0352x4.a(entry.getValue().getPluginConstantsForFirebaseApp(firebaseApp)));
            }
            c1498k.b(hashMap);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    public static void registerPlugin(String str, FlutterFirebasePlugin flutterFirebasePlugin) {
        registeredPlugins.put(str, flutterFirebasePlugin);
    }
}
