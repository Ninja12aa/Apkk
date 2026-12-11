package com.google.android.gms.internal.measurement;

import F2.AbstractC0133i;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.google.android.gms.internal.measurement.g5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0838g5 extends AbstractC0133i {
    @Override // F2.AbstractC0129e, D2.c
    public final int a() {
        return 9410000;
    }

    @Override // F2.AbstractC0129e
    public final IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.phenotype.internal.IPhenotypeService");
        return queryLocalInterface instanceof C0828f5 ? (C0828f5) queryLocalInterface : new C0828f5(iBinder, "com.google.android.gms.phenotype.internal.IPhenotypeService", 5);
    }

    @Override // F2.AbstractC0129e
    public final C2.d[] h() {
        return AbstractC0842h.f7346d;
    }

    @Override // F2.AbstractC0129e
    public final String o() {
        return "com.google.android.gms.phenotype.internal.IPhenotypeService";
    }

    @Override // F2.AbstractC0129e
    public final String p() {
        return "com.google.android.gms.phenotype.service.START";
    }
}
