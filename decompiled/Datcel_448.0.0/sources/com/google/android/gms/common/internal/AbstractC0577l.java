package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;
import u3.C1283b;

/* renamed from: com.google.android.gms.common.internal.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0577l {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f10177a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static P f10178b;

    /* renamed from: c, reason: collision with root package name */
    public static HandlerThread f10179c;

    public static P a(Context context) {
        synchronized (f10177a) {
            try {
                if (f10178b == null) {
                    f10178b = new P(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f10178b;
    }

    public abstract C1283b b(M m, ServiceConnection serviceConnection, String str, Executor executor);

    public abstract void c(M m, ServiceConnection serviceConnection);
}
