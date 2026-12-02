package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AtomicReference f8231b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8232e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f8233f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ zzq f8234g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ n8 f8235h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e8(n8 n8Var, AtomicReference atomicReference, String str, String str2, String str3, zzq zzqVar) {
        this.f8235h = n8Var;
        this.f8231b = atomicReference;
        this.f8232e = str2;
        this.f8233f = str3;
        this.f8234g = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        n8 n8Var;
        zzee zzeeVar;
        synchronized (this.f8231b) {
            try {
                try {
                    n8Var = this.f8235h;
                    zzeeVar = n8Var.f8489d;
                } catch (RemoteException e6) {
                    this.f8235h.f8546a.b().r().d("(legacy) Failed to get conditional properties; remote exception", null, this.f8232e, e6);
                    this.f8231b.set(Collections.EMPTY_LIST);
                    atomicReference = this.f8231b;
                }
                if (zzeeVar == null) {
                    n8Var.f8546a.b().r().d("(legacy) Failed to get conditional properties; not connected to service", null, this.f8232e, this.f8233f);
                    this.f8231b.set(Collections.EMPTY_LIST);
                    return;
                }
                if (TextUtils.isEmpty(null)) {
                    t1.e.m(this.f8234g);
                    this.f8231b.set(zzeeVar.Q(this.f8232e, this.f8233f, this.f8234g));
                } else {
                    this.f8231b.set(zzeeVar.z(null, this.f8232e, this.f8233f));
                }
                this.f8235h.E();
                atomicReference = this.f8231b;
                atomicReference.notify();
            } finally {
                this.f8231b.notify();
            }
        }
    }
}
