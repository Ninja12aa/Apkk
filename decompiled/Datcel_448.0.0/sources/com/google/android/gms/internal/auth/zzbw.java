package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import p8.a;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class zzbw extends AbstractC1390a {
    public static final Parcelable.Creator<zzbw> CREATOR = new zzbx();
    final int zza;
    String zzb;

    public zzbw() {
        this.zza = 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = a.R(20293, parcel);
        int i10 = this.zza;
        a.Q(parcel, 1, 4);
        parcel.writeInt(i10);
        a.L(parcel, 2, this.zzb, false);
        a.S(R8, parcel);
    }

    public final zzbw zza(String str) {
        this.zzb = str;
        return this;
    }

    public zzbw(int i9, String str) {
        this.zza = i9;
        this.zzb = str;
    }
}
