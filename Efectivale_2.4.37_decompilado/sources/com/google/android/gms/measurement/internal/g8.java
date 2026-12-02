package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AtomicReference f8285b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8286e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f8287f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ zzq f8288g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ boolean f8289h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ n8 f8290i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g8(n8 n8Var, AtomicReference atomicReference, String str, String str2, String str3, zzq zzqVar, boolean z6) {
        this.f8290i = n8Var;
        this.f8285b = atomicReference;
        this.f8286e = str2;
        this.f8287f = str3;
        this.f8288g = zzqVar;
        this.f8289h = z6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        n8 n8Var;
        zzee zzeeVar;
        synchronized (this.f8285b) {
            try {
                try {
                    n8Var = this.f8290i;
                    zzeeVar = n8Var.f8489d;
                } catch (RemoteException e6) {
                    this.f8290i.f8546a.b().r().d("(legacy) Failed to get user properties; remote exception", null, this.f8286e, e6);
                    this.f8285b.set(Collections.EMPTY_LIST);
                    atomicReference = this.f8285b;
                }
                if (zzeeVar == null) {
                    n8Var.f8546a.b().r().d("(legacy) Failed to get user properties; not connected to service", null, this.f8286e, this.f8287f);
                    this.f8285b.set(Collections.EMPTY_LIST);
                    return;
                }
                if (TextUtils.isEmpty(null)) {
                    t1.e.m(this.f8288g);
                    this.f8285b.set(zzeeVar.i0(this.f8286e, this.f8287f, this.f8289h, this.f8288g));
                } else {
                    this.f8285b.set(zzeeVar.g(null, this.f8286e, this.f8287f, this.f8289h));
                }
                this.f8290i.E();
                atomicReference = this.f8285b;
                atomicReference.notify();
            } finally {
                this.f8285b.notify();
            }
        }
    }
}
