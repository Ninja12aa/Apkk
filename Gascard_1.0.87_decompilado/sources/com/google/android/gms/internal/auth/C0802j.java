package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Binder;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0802j {

    /* renamed from: g, reason: collision with root package name */
    public static final Y.f f6627g = new Y.k(0);

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f6628h = {"key", "value"};

    /* renamed from: a, reason: collision with root package name */
    public final ContentResolver f6629a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f6630b;

    /* renamed from: c, reason: collision with root package name */
    public final V4.q f6631c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f6632d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Map f6633e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f6634f;

    public C0802j(ContentResolver contentResolver, Uri uri) {
        V4.q qVar = new V4.q(this);
        this.f6631c = qVar;
        this.f6632d = new Object();
        this.f6634f = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.f6629a = contentResolver;
        this.f6630b = uri;
        contentResolver.registerContentObserver(uri, false, qVar);
    }

    public static synchronized void b() {
        synchronized (C0802j.class) {
            try {
                Iterator it = ((Y.e) f6627g.values()).iterator();
                while (it.hasNext()) {
                    C0802j c0802j = (C0802j) it.next();
                    c0802j.f6629a.unregisterContentObserver(c0802j.f6631c);
                }
                f6627g.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.StrictMode$ThreadPolicy, java.util.Map] */
    public final Object a(String str) {
        Map map;
        Map map2;
        Object a6;
        Map map3 = this.f6633e;
        Map map4 = map3;
        if (map3 == null) {
            synchronized (this.f6632d) {
                ?? r02 = this.f6633e;
                if (r02 != 0) {
                    map2 = r02;
                } else {
                    try {
                        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            X x6 = new X(1, this);
                            try {
                                a6 = x6.a();
                            } catch (SecurityException unused) {
                                long clearCallingIdentity = Binder.clearCallingIdentity();
                                try {
                                    a6 = x6.a();
                                } finally {
                                    Binder.restoreCallingIdentity(clearCallingIdentity);
                                }
                            }
                            map = (Map) a6;
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                        } catch (SQLiteException | IllegalStateException | SecurityException unused2) {
                            Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                            map = null;
                        }
                        this.f6633e = map;
                        map2 = map;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(r02);
                        throw th;
                    }
                }
            }
            map4 = map2;
        }
        if (map4 == null) {
            map4 = Collections.EMPTY_MAP;
        }
        return (String) map4.get(str);
    }
}
