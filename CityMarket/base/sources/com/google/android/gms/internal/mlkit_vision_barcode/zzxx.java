package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzxx extends p291s5.a {
    public static final Parcelable.Creator<zzxx> CREATOR = new zzyq();
    private final int zza;
    private final String zzb;

    public zzxx(int i10, String str) {
        this.zza = i10;
        this.zzb = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        int i11 = this.zza;
        c.o(parcel, 1, 4);
        parcel.writeInt(i11);
        c.j(parcel, 2, this.zzb);
        c.q(iP, parcel);
    }

    public final int zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
