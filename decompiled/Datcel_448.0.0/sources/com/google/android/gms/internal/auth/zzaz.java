package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import p8.a;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class zzaz extends AbstractC1390a {
    public static final Parcelable.Creator<zzaz> CREATOR = new zzba();
    final int zza;
    public final String zzb;
    public final byte[] zzc;

    public zzaz(int i9, String str, byte[] bArr) {
        this.zza = 1;
        D.g(str);
        this.zzb = str;
        D.g(bArr);
        this.zzc = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = a.R(20293, parcel);
        int i10 = this.zza;
        a.Q(parcel, 1, 4);
        parcel.writeInt(i10);
        a.L(parcel, 2, this.zzb, false);
        a.F(parcel, 3, this.zzc, false);
        a.S(R8, parcel);
    }

    public zzaz(String str, byte[] bArr) {
        this(1, str, bArr);
    }
}
