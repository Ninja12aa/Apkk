package com.google.android.gms.internal.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.measurement.h5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0848h5 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f7355a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f7356b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r3.Y f7357c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P2 f7358d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Executor f7359e;

    public C0848h5(AtomicBoolean atomicBoolean, Context context, r3.Y y6, P2 p22, Executor executor) {
        this.f7355a = atomicBoolean;
        this.f7356b = context;
        this.f7357c = y6;
        this.f7358d = p22;
        this.f7359e = executor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.f7355a.compareAndSet(false, true)) {
            try {
                this.f7356b.unregisterReceiver(this);
            } catch (IllegalArgumentException e6) {
                Log.w("DirectBootUtils", "Failed to unregister receiver", e6);
            }
            P2 p22 = this.f7358d;
            Executor executor = this.f7359e;
            r3.a0 a0Var = new r3.a0();
            a0Var.f11652a0 = new r3.Z(a0Var, p22);
            executor.execute(a0Var);
            this.f7357c.o(a0Var);
        }
    }
}
