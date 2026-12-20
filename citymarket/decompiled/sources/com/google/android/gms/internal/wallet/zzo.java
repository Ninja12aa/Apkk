package com.google.android.gms.internal.wallet;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.wallet.CreateWalletObjectsRequest;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.PaymentCardRecognitionIntentRequest;
import com.google.android.gms.wallet.PaymentDataRequest;

/* loaded from: classes.dex */
public final class zzo extends zza {
    zzo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.wallet.internal.IOwService");
    }

    public final void zzd(CreateWalletObjectsRequest createWalletObjectsRequest, Bundle bundle, zzq zzqVar) {
        Parcel zza = zza();
        zzc.zzc(zza, createWalletObjectsRequest);
        zzc.zzc(zza, bundle);
        zzc.zzd(zza, zzqVar);
        zzc(6, zza);
    }

    public final void zze(PaymentCardRecognitionIntentRequest paymentCardRecognitionIntentRequest, Bundle bundle, zzq zzqVar) {
        Parcel zza = zza();
        zzc.zzc(zza, paymentCardRecognitionIntentRequest);
        zzc.zzc(zza, bundle);
        zzc.zzd(zza, zzqVar);
        zzc(24, zza);
    }

    public final void zzf(IsReadyToPayRequest isReadyToPayRequest, Bundle bundle, zzq zzqVar) {
        Parcel zza = zza();
        zzc.zzc(zza, isReadyToPayRequest);
        zzc.zzc(zza, bundle);
        zzc.zzd(zza, zzqVar);
        zzc(14, zza);
    }

    public final void zzg(PaymentDataRequest paymentDataRequest, Bundle bundle, zzq zzqVar) {
        Parcel zza = zza();
        zzc.zzc(zza, paymentDataRequest);
        zzc.zzc(zza, bundle);
        zzc.zzd(zza, zzqVar);
        zzc(19, zza);
    }
}
