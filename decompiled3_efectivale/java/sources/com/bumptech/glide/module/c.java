package com.bumptech.glide.module;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import j$.util.Objects;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final Context f6689a;

    public c(Context context) {
        this.f6689a = context;
    }

    private ApplicationInfo a() {
        return this.f6689a.getPackageManager().getApplicationInfo(this.f6689a.getPackageName(), 128);
    }

    private static GlideModule c(String str) {
        try {
            Class<?> cls = Class.forName(str);
            Object obj = null;
            try {
                obj = cls.getDeclaredConstructor(null).newInstance(null);
            } catch (IllegalAccessException e6) {
                d(cls, e6);
            } catch (InstantiationException e7) {
                d(cls, e7);
            } catch (NoSuchMethodException e8) {
                d(cls, e8);
            } catch (InvocationTargetException e9) {
                d(cls, e9);
            }
            if (obj instanceof GlideModule) {
                return (GlideModule) obj;
            }
            throw new RuntimeException("Expected instanceof GlideModule, but found: " + obj);
        } catch (ClassNotFoundException e10) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e10);
        }
    }

    private static void d(Class cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }

    public List b() {
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo a7 = a();
            if (a7 != null && a7.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Objects.toString(a7.metaData);
                }
                for (String str : a7.metaData.keySet()) {
                    if ("GlideModule".equals(a7.metaData.get(str))) {
                        arrayList.add(c(str));
                    }
                }
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e6) {
            if (Log.isLoggable("ManifestParser", 6)) {
                Log.e("ManifestParser", "Failed to parse glide modules", e6);
            }
            return arrayList;
        }
    }
}
