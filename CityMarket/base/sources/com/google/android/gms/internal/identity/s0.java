package com.google.android.gms.internal.identity;

import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s0 extends BinderC1530f implements t0 {
    public s0() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // com.google.android.gms.internal.identity.BinderC1530f
    public final boolean l(int i10, Parcel parcel) {
        if (i10 == 1) {
            p0 p0Var = (p0) u.a(parcel, p0.CREATOR);
            u.c(parcel);
            H1(p0Var);
        } else {
            if (i10 != 2) {
                return false;
            }
            zze();
        }
        return true;
    }
}
