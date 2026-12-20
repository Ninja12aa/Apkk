package com.google.android.gms.wallet.button;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes2.dex */
public final class zze extends com.google.android.gms.internal.wallet.zza {
    zze(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.wallet.button.IPayButtonCreator");
    }

    public final IObjectWrapper zzd(IObjectWrapper iObjectWrapper, ButtonOptions buttonOptions) {
        Parcel zza = zza();
        com.google.android.gms.internal.wallet.zzc.zzd(zza, iObjectWrapper);
        com.google.android.gms.internal.wallet.zzc.zzc(zza, buttonOptions);
        Parcel zzb = zzb(1, zza);
        IObjectWrapper asInterface = IObjectWrapper.Stub.asInterface(zzb.readStrongBinder());
        zzb.recycle();
        return asInterface;
    }
}
