package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import p227o5.C3127d;
import p259q5.InterfaceC3189e;
import p259q5.InterfaceC3207n;
import p275r5.AbstractC3239h;
import p275r5.C3236e;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.da, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1611da extends AbstractC3239h {
    public C1611da(Context context, Looper looper, C3236e c3236e, p5.h.b bVar, p5.h.c cVar) {
        super(context, looper, 51, c3236e, (InterfaceC3189e) bVar, (InterfaceC3207n) cVar);
    }

    @Override // p275r5.AbstractC3234c
    public final String A() {
        return "com.google.android.gms.phenotype.service.START";
    }

    @Override // p275r5.AbstractC3234c, p5.a.f
    public final int l() {
        return 9410000;
    }

    @Override // p275r5.AbstractC3234c
    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.phenotype.internal.IPhenotypeService");
        return iInterfaceQueryLocalInterface instanceof C1594ca ? (C1594ca) iInterfaceQueryLocalInterface : new C1594ca(iBinder);
    }

    @Override // p275r5.AbstractC3234c
    public final C3127d[] u() {
        return C1965y9.f18494d;
    }

    @Override // p275r5.AbstractC3234c
    public final String z() {
        return "com.google.android.gms.phenotype.internal.IPhenotypeService";
    }
}
