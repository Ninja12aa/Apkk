package com.google.android.gms.internal.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ea, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1628ea extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f17981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f17982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.common.util.concurrent.D f17983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.common.util.concurrent.i f17984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Executor f17985e;

    public C1628ea(AtomicBoolean atomicBoolean, Context context, com.google.common.util.concurrent.D d10, com.google.common.util.concurrent.i iVar, Executor executor) {
        this.f17981a = atomicBoolean;
        this.f17982b = context;
        this.f17983c = d10;
        this.f17984d = iVar;
        this.f17985e = executor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.f17981a.compareAndSet(false, true)) {
            try {
                this.f17982b.unregisterReceiver(this);
            } catch (IllegalArgumentException e10) {
                Log.w("DirectBootUtils", "Failed to unregister receiver", e10);
            }
            com.google.common.util.concurrent.E e11 = new com.google.common.util.concurrent.E(this.f17984d);
            this.f17985e.execute(e11);
            this.f17983c.p(e11);
        }
    }
}
