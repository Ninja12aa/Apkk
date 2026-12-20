package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class zzu extends zza implements zzw {
    zzu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.zzw
    public final void zzd(String str, String str2, Bundle bundle, long j10) {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeString(str2);
        zzc.zzd(zza, bundle);
        zza.writeLong(j10);
        zzc(1, zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzw
    public final int zze() {
        Parcel zzz = zzz(2, zza());
        int readInt = zzz.readInt();
        zzz.recycle();
        return readInt;
    }
}
