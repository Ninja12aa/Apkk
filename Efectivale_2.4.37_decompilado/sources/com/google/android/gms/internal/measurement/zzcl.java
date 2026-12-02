package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import u1.b;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzcl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcl> CREATOR = new zzcm();

    @SafeParcelable.Field
    public final long zza;

    @SafeParcelable.Field
    public final long zzb;

    @SafeParcelable.Field
    public final boolean zzc;

    @Nullable
    @SafeParcelable.Field
    public final String zzd;

    @Nullable
    @SafeParcelable.Field
    public final String zze;

    @Nullable
    @SafeParcelable.Field
    public final String zzf;

    @Nullable
    @SafeParcelable.Field
    public final Bundle zzg;

    @Nullable
    @SafeParcelable.Field
    public final String zzh;

    @SafeParcelable.Constructor
    public zzcl(@SafeParcelable.Param long j6, @SafeParcelable.Param long j7, @SafeParcelable.Param boolean z6, @Nullable @SafeParcelable.Param String str, @Nullable @SafeParcelable.Param String str2, @Nullable @SafeParcelable.Param String str3, @Nullable @SafeParcelable.Param Bundle bundle, @Nullable @SafeParcelable.Param String str4) {
        this.zza = j6;
        this.zzb = j7;
        this.zzc = z6;
        this.zzd = str;
        this.zze = str2;
        this.zzf = str3;
        this.zzg = bundle;
        this.zzh = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = b.a(parcel);
        b.q(parcel, 1, this.zza);
        b.q(parcel, 2, this.zzb);
        b.c(parcel, 3, this.zzc);
        b.v(parcel, 4, this.zzd, false);
        b.v(parcel, 5, this.zze, false);
        b.v(parcel, 6, this.zzf, false);
        b.e(parcel, 7, this.zzg, false);
        b.v(parcel, 8, this.zzh, false);
        b.b(parcel, a7);
    }
}
