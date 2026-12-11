package com.google.android.gms.internal.cloudmessaging;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.cloudmessaging.RegisterRequest;
import com.google.android.gms.cloudmessaging.UnregisterRequest;
import com.google.android.gms.common.api.ApiMetadata;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* loaded from: classes3.dex */
public final class zze extends zza implements IInterface {
    zze(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
    }

    public final void zzc(zzg zzgVar, RegisterRequest registerRequest, ApiMetadata apiMetadata) throws RemoteException {
        Parcel zza = zza();
        zzc.zzc(zza, zzgVar);
        zzc.zzb(zza, registerRequest);
        zzc.zzb(zza, apiMetadata);
        zzb(1, zza);
    }

    public final void zzd(IStatusCallback iStatusCallback, UnregisterRequest unregisterRequest, ApiMetadata apiMetadata) throws RemoteException {
        Parcel zza = zza();
        zzc.zzc(zza, iStatusCallback);
        zzc.zzb(zza, unregisterRequest);
        zzc.zzb(zza, apiMetadata);
        zzb(2, zza);
    }
}
