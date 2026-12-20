package io.flutter.plugins.firebase.core;

import Cc.j;
import W5.C1246k;
import W5.m;
import androidx.annotation.Keep;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import p183l7.f;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class FlutterFirebasePluginRegistry {
    private static final Map<String, FlutterFirebasePlugin> registeredPlugins = new WeakHashMap();

    public static Task<Void> didReinitializeFirebaseCore() {
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new j(2, c1246k));
        return c1246k.f8920a;
    }

    public static Task<Map<String, Object>> getPluginConstantsForFirebaseApp(f fVar) {
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC2457z(4, fVar, c1246k));
        return c1246k.f8920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$didReinitializeFirebaseCore$1(C1246k c1246k) {
        HashMap map;
        try {
            Map<String, FlutterFirebasePlugin> map2 = registeredPlugins;
            synchronized (map2) {
                map = new HashMap(map2);
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                m.a(((FlutterFirebasePlugin) ((Map.Entry) it.next()).getValue()).didReinitializeFirebaseCore());
            }
            c1246k.b(null);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getPluginConstantsForFirebaseApp$0(f fVar, C1246k c1246k) {
        HashMap map;
        try {
            Map<String, FlutterFirebasePlugin> map2 = registeredPlugins;
            synchronized (map2) {
                map = new HashMap(map2);
            }
            HashMap map3 = new HashMap(map.size());
            for (Map.Entry entry : map.entrySet()) {
                map3.put((String) entry.getKey(), m.a(((FlutterFirebasePlugin) entry.getValue()).getPluginConstantsForFirebaseApp(fVar)));
            }
            c1246k.b(map3);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    public static void registerPlugin(String str, FlutterFirebasePlugin flutterFirebasePlugin) {
        Map<String, FlutterFirebasePlugin> map = registeredPlugins;
        synchronized (map) {
            map.put(str, flutterFirebasePlugin);
        }
    }
}
