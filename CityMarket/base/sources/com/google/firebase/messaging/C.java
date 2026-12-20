package com.google.firebase.messaging;

import android.content.Context;
import android.util.Log;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: ServiceStarter.java */
/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C f22210e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22211a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f22212b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f22213c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f22214d = new ArrayDeque();

    private C() {
    }

    public static synchronized C a() {
        try {
            if (f22210e == null) {
                f22210e = new C();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f22210e;
    }

    public final boolean b(Context context) {
        if (this.f22213c == null) {
            this.f22213c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!this.f22212b.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f22213c.booleanValue();
    }

    public final boolean c(Context context) {
        if (this.f22212b == null) {
            this.f22212b = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!this.f22212b.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f22212b.booleanValue();
    }
}
