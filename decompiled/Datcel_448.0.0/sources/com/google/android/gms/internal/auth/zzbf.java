package com.google.android.gms.internal.auth;

import android.os.Parcel;
import q3.C1166b;

/* loaded from: classes.dex */
public abstract class zzbf extends zzb implements zzbg {
    public zzbf() {
        super("com.google.android.gms.auth.api.internal.IAuthCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    public final boolean zza(int i9, Parcel parcel, Parcel parcel2, int i10) {
        if (i9 == 1) {
            C1166b c1166b = (C1166b) zzc.zza(parcel, C1166b.CREATOR);
            zzc.zzb(parcel);
            zzb(c1166b);
        } else {
            if (i9 != 2) {
                return false;
            }
            String readString = parcel.readString();
            zzc.zzb(parcel);
            zzc(readString);
        }
        parcel2.writeNoException();
        return true;
    }
}
