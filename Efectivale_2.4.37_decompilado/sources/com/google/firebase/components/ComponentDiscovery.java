package com.google.firebase.components;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.inject.Provider;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class ComponentDiscovery {

    /* renamed from: a, reason: collision with root package name */
    private final Object f10290a;

    /* renamed from: b, reason: collision with root package name */
    private final RegistrarNameRetriever f10291b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @VisibleForTesting
    /* loaded from: classes.dex */
    interface RegistrarNameRetriever<T> {
        List a(Object obj);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class b implements RegistrarNameRetriever {

        /* renamed from: a, reason: collision with root package name */
        private final Class f10292a;

        private Bundle b(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("ComponentDiscovery", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) this.f10292a), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", this.f10292a + " has no service info.");
                    return null;
                }
                return serviceInfo.metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("ComponentDiscovery", "Application info not found.");
                return null;
            }
        }

        @Override // com.google.firebase.components.ComponentDiscovery.RegistrarNameRetriever
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List a(Context context) {
            Bundle b7 = b(context);
            if (b7 == null) {
                Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : b7.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(b7.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }

        private b(Class cls) {
            this.f10292a = cls;
        }
    }

    ComponentDiscovery(Object obj, RegistrarNameRetriever registrarNameRetriever) {
        this.f10290a = obj;
        this.f10291b = registrarNameRetriever;
    }

    public static ComponentDiscovery c(Context context, Class cls) {
        return new ComponentDiscovery(context, new b(cls));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ComponentRegistrar d(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new s(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
        } catch (ClassNotFoundException unused) {
            Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str));
            return null;
        } catch (IllegalAccessException e6) {
            throw new s(String.format("Could not instantiate %s.", str), e6);
        } catch (InstantiationException e7) {
            throw new s(String.format("Could not instantiate %s.", str), e7);
        } catch (NoSuchMethodException e8) {
            throw new s(String.format("Could not instantiate %s", str), e8);
        } catch (InvocationTargetException e9) {
            throw new s(String.format("Could not instantiate %s", str), e9);
        }
    }

    public List b() {
        ArrayList arrayList = new ArrayList();
        for (final String str : this.f10291b.a(this.f10290a)) {
            arrayList.add(new Provider() { // from class: com.google.firebase.components.e
                @Override // com.google.firebase.inject.Provider
                public final Object get() {
                    ComponentRegistrar d6;
                    d6 = ComponentDiscovery.d(str);
                    return d6;
                }
            });
        }
        return arrayList;
    }
}
