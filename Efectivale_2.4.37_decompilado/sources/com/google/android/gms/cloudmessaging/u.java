package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: e */
    private static u f7004e;

    /* renamed from: a */
    private final Context f7005a;

    /* renamed from: b */
    private final ScheduledExecutorService f7006b;

    /* renamed from: c */
    private o f7007c = new o(this, null);

    /* renamed from: d */
    private int f7008d = 1;

    u(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f7006b = scheduledExecutorService;
        this.f7005a = context.getApplicationContext();
    }

    public static /* bridge */ /* synthetic */ Context a(u uVar) {
        return uVar.f7005a;
    }

    public static synchronized u b(Context context) {
        u uVar;
        synchronized (u.class) {
            try {
                if (f7004e == null) {
                    g2.d.a();
                    f7004e = new u(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new b2.b("MessengerIpcClient"))));
                }
                uVar = f7004e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return uVar;
    }

    public static /* bridge */ /* synthetic */ ScheduledExecutorService e(u uVar) {
        return uVar.f7006b;
    }

    private final synchronized int f() {
        int i6;
        i6 = this.f7008d;
        this.f7008d = i6 + 1;
        return i6;
    }

    private final synchronized com.google.android.gms.tasks.c g(r rVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                new StringBuilder(String.valueOf(rVar).length() + 9);
            }
            if (!this.f7007c.g(rVar)) {
                o oVar = new o(this, null);
                this.f7007c = oVar;
                oVar.g(rVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return rVar.f7001b.a();
    }

    public final com.google.android.gms.tasks.c c(int i6, Bundle bundle) {
        return g(new q(f(), 2, bundle));
    }

    public final com.google.android.gms.tasks.c d(int i6, Bundle bundle) {
        return g(new t(f(), 1, bundle));
    }
}
