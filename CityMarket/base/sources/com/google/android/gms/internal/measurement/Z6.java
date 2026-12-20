package com.google.android.gms.internal.measurement;

import S5.AbstractC1174s;
import S5.C1178s3;
import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Z6 extends AbstractC1174s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1557a7 f17863e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z6(C1557a7 c1557a7, S5.X3 x10) {
        super(x10);
        Objects.requireNonNull(c1557a7);
        this.f17863e = c1557a7;
    }

    @Override // S5.AbstractC1174s
    public final void a() {
        C1557a7 c1557a7 = this.f17863e;
        c1557a7.g();
        C1178s3 c1178s3 = c1557a7.f7124a;
        c1178s3.f7585k.getClass();
        c1557a7.h(SystemClock.elapsedRealtime(), false, false);
        S5.E0 e10 = c1178s3.f7588n;
        C1178s3.j(e10);
        c1178s3.f7585k.getClass();
        e10.j(SystemClock.elapsedRealtime());
    }
}
