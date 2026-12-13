package com.google.android.gms.internal.auth;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import p8.a;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class zzbb extends AbstractC1390a {
    public static final Parcelable.Creator<zzbb> CREATOR = new zzbc();
    final int zza;
    public final String zzb;
    public final PendingIntent zzc;

    public zzbb(int i9, String str, PendingIntent pendingIntent) {
        this.zza = 1;
        D.g(str);
        this.zzb = str;
        D.g(pendingIntent);
        this.zzc = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = a.R(20293, parcel);
        int i10 = this.zza;
        a.Q(parcel, 1, 4);
        parcel.writeInt(i10);
        a.L(parcel, 2, this.zzb, false);
        a.K(parcel, 3, this.zzc, i9, false);
        a.S(R8, parcel);
    }

    public zzbb(String str, PendingIntent pendingIntent) {
        this(1, str, pendingIntent);
    }
}
