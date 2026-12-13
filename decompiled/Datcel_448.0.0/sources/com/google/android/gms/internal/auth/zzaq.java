package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import p8.a;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class zzaq extends AbstractC1390a {
    public static final Parcelable.Creator<zzaq> CREATOR = new zzar();
    final int zza;
    public final String zzb;

    public zzaq(int i9, String str) {
        this.zza = 1;
        D.g(str);
        this.zzb = str;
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

    public zzaq(String str) {
        this(1, str);
    }
}
