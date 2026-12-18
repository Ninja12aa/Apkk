package com.google.android.gms.internal.location;

import android.os.Parcel;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
