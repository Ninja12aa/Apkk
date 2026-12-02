package com.google.android.datatransport.runtime.backends;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class h implements BackendRegistry {

    /* renamed from: a, reason: collision with root package name */
    private final a f6780a;

    /* renamed from: b, reason: collision with root package name */
    private final g f6781b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f6782c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Context f6783a;

        /* renamed from: b, reason: collision with root package name */
        private Map f6784b = null;

        a(Context context) {
            this.f6783a = context;
        }

        private Map a(Context context) {
            Bundle d6 = d(context);
            if (d6 == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                return Collections.EMPTY_MAP;
            }
            HashMap hashMap = new HashMap();
            for (String str : d6.keySet()) {
                Object obj = d6.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String trim = str2.trim();
                        if (!trim.isEmpty()) {
                            hashMap.put(trim, str.substring(8));
                        }
                    }
                }
            }
            return hashMap;
        }

        private Map c() {
            if (this.f6784b == null) {
                this.f6784b = a(this.f6783a);
            }
            return this.f6784b;
        }

        private static Bundle d(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo == null) {
                    Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    return null;
                }
                return serviceInfo.metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
                return null;
            }
        }

        BackendFactory b(String str) {
            String str2 = (String) c().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (BackendFactory) Class.forName(str2).asSubclass(BackendFactory.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e6) {
                Log.w("BackendRegistry", String.format("Class %s is not found.", str2), e6);
                return null;
            } catch (IllegalAccessException e7) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e7);
                return null;
            } catch (InstantiationException e8) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e8);
                return null;
            } catch (NoSuchMethodException e9) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e9);
                return null;
            } catch (InvocationTargetException e10) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e10);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public h(Context context, g gVar) {
        this(new a(context), gVar);
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendRegistry
    public synchronized TransportBackend a(String str) {
        if (this.f6782c.containsKey(str)) {
            return (TransportBackend) this.f6782c.get(str);
        }
        BackendFactory b7 = this.f6780a.b(str);
        if (b7 == null) {
            return null;
        }
        TransportBackend create = b7.create(this.f6781b.a(str));
        this.f6782c.put(str, create);
        return create;
    }

    h(a aVar, g gVar) {
        this.f6782c = new HashMap();
        this.f6780a = aVar;
        this.f6781b = gVar;
    }
}
