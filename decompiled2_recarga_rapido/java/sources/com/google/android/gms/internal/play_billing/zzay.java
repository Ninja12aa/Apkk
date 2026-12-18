package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzay extends zzau implements zzba {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzay(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
    }

    @Override // com.google.android.gms.internal.play_billing.zzba
    public final void zza(String str, String str2, zzbc zzbcVar) throws RemoteException {
        Parcel zzu = zzu();
        zzu.writeString(str);
        zzu.writeString(str2);
        zzaw.zzc(zzu, zzbcVar);
        zzx(1, zzu);
    }
}
