package com.usdk.android;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public class t0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0.c f26322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u0 f26323b;

    public t0(u0 u0Var, u0.c cVar) {
        this.f26323b = u0Var;
        this.f26322a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable bVar;
        u0.c cVar = this.f26322a;
        u0 u0Var = this.f26323b;
        try {
            bVar = new u0.a(new C(u0Var.f26327a, u0Var.f26328b).a(u0Var.f26327a), cVar);
        } catch (Exception e10) {
            bVar = new u0.b(e10, cVar);
        }
        Looper mainLooper = Looper.getMainLooper();
        u0Var.getClass();
        new Handler(mainLooper).post(bVar);
    }
}
