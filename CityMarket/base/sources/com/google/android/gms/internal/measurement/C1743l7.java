package com.google.android.gms.internal.measurement;

import S5.C1178s3;
import android.os.Looper;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1743l7 extends S5.G1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HandlerC1691i5 f18135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1760m7 f18137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1557a7 f18138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Y6 f18139g;

    public C1743l7(C1178s3 c1178s3) {
        super(c1178s3);
        this.f18136d = true;
        this.f18137e = new C1760m7(c1178s3);
        this.f18138f = new C1557a7(c1178s3);
        this.f18139g = new Y6(c1178s3);
    }

    @Override // S5.G1
    public final boolean j() {
        return false;
    }

    public final void k() {
        g();
        if (this.f18135c == null) {
            this.f18135c = new HandlerC1691i5(Looper.getMainLooper());
        }
    }
}
