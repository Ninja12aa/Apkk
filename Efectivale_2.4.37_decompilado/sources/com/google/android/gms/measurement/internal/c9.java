package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zznv;
import com.google.android.gms.internal.measurement.zzoz;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c9 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ d9 f8173a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c9(d9 d9Var) {
        this.f8173a = d9Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.f8173a.h();
        if (this.f8173a.f8546a.F().v(this.f8173a.f8546a.c().a())) {
            this.f8173a.f8546a.F().f8124l.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.f8173a.f8546a.b().v().a("Detected application was in foreground");
                c(this.f8173a.f8546a.c().a(), false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(long j6, boolean z6) {
        this.f8173a.h();
        this.f8173a.s();
        if (this.f8173a.f8546a.F().v(j6)) {
            this.f8173a.f8546a.F().f8124l.a(true);
            zzoz.zzc();
            if (this.f8173a.f8546a.z().B(null, b3.f8103u0)) {
                this.f8173a.f8546a.B().v();
            }
        }
        this.f8173a.f8546a.F().f8127o.b(j6);
        if (this.f8173a.f8546a.F().f8124l.b()) {
            c(j6, z6);
        }
    }

    final void c(long j6, boolean z6) {
        this.f8173a.h();
        if (this.f8173a.f8546a.o()) {
            this.f8173a.f8546a.F().f8127o.b(j6);
            this.f8173a.f8546a.b().v().b("Session started, time", Long.valueOf(this.f8173a.f8546a.c().b()));
            long j7 = j6 / 1000;
            this.f8173a.f8546a.I().M("auto", "_sid", Long.valueOf(j7), j6);
            this.f8173a.f8546a.F().f8124l.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j7);
            if (this.f8173a.f8546a.z().B(null, b3.f8065b0) && z6) {
                bundle.putLong("_aib", 1L);
            }
            this.f8173a.f8546a.I().v("auto", "_s", j6, bundle);
            zznv.zzc();
            if (this.f8173a.f8546a.z().B(null, b3.f8071e0)) {
                String a7 = this.f8173a.f8546a.F().f8132t.a();
                if (!TextUtils.isEmpty(a7)) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("_ffr", a7);
                    this.f8173a.f8546a.I().v("auto", "_ssr", j6, bundle2);
                }
            }
        }
    }
}
