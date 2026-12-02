package com.google.android.gms.internal.location;

import android.os.Parcel;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class q0 extends i implements zzk {
    public q0() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // com.google.android.gms.internal.location.i
    protected final boolean O(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            zze();
        } else {
            zzg zzgVar = (zzg) m.a(parcel, zzg.CREATOR);
            m.b(parcel);
            t0(zzgVar);
        }
        return true;
    }
}
