package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.Executor;
import t1.c0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f7437a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static w f7438b = null;

    /* renamed from: c, reason: collision with root package name */
    static HandlerThread f7439c = null;

    /* renamed from: d, reason: collision with root package name */
    private static Executor f7440d = null;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f7441e = false;

    public static c a(Context context) {
        Looper mainLooper;
        synchronized (f7437a) {
            try {
                if (f7438b == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f7441e) {
                        mainLooper = b().getLooper();
                    } else {
                        mainLooper = context.getMainLooper();
                    }
                    f7438b = new w(applicationContext, mainLooper, f7440d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f7438b;
    }

    public static HandlerThread b() {
        synchronized (f7437a) {
            try {
                HandlerThread handlerThread = f7439c;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                f7439c = handlerThread2;
                handlerThread2.start();
                return f7439c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract void c(c0 c0Var, ServiceConnection serviceConnection, String str);

    public final void d(String str, String str2, int i6, ServiceConnection serviceConnection, String str3, boolean z6) {
        c(new c0(str, str2, 4225, z6), serviceConnection, str3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean e(c0 c0Var, ServiceConnection serviceConnection, String str, Executor executor);
}
