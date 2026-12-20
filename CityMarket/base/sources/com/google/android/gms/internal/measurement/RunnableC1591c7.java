package com.google.android.gms.internal.measurement;

import S5.C1133m;
import S5.C1178s3;
import S5.C1191u2;
import S5.C1198v2;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1591c7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f17936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1574b7 f17937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1574b7 f17938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f17939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1693i7 f17940e;

    public RunnableC1591c7(C1693i7 c1693i7, Bundle bundle, C1574b7 c1574b7, C1574b7 c1574b8, long j10) {
        this.f17936a = bundle;
        this.f17937b = c1574b7;
        this.f17938c = c1574b8;
        this.f17939d = j10;
        Objects.requireNonNull(c1693i7);
        this.f17940e = c1693i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Q6 q6H;
        C1693i7 c1693i7 = this.f17940e;
        c1693i7.getClass();
        Bundle bundle = this.f17936a;
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        C1178s3 c1178s3 = c1693i7.f7124a;
        C1133m c1133m = c1178s3.f7578d;
        C1191u2 c1191u2 = C1198v2.f7699S0;
        boolean zQ = c1133m.q(null, c1191u2);
        S5.R4 r10 = c1178s3.f7587m;
        if (zQ) {
            C1178s3.l(r10);
            q6H = r10.H();
        } else {
            q6H = Q6.f17649a;
        }
        Q6 q10 = q6H;
        S5.z6 z6Var = c1178s3.f7583i;
        C1178s3.k(z6Var);
        Bundle bundleT = z6Var.t(null, "screen_view", bundle, null, false, q10);
        if (c1178s3.f7578d.q(null, c1191u2)) {
            C1178s3.l(r10);
            r10.H().c();
        }
        c1693i7.o(this.f17937b, this.f17938c, this.f17939d, true, bundleT);
    }
}
