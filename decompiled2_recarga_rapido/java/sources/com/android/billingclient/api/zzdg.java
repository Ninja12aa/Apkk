package com.android.billingclient.api;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.android.billingclient.BuildConfig;
import com.google.android.gms.internal.play_billing.zzih;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes.dex */
public final class zzdg {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bundle zza(com.google.android.gms.internal.play_billing.zzej zzejVar, zzih zzihVar) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("REQUEST_METADATA", zzejVar.zzQ());
        bundle.putByteArray("REQUEST_PARAMS", zzihVar.zzQ());
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.google.android.gms.internal.play_billing.zzej zzb(String str, int i, Context context, String str2) {
        String str3;
        com.google.android.gms.internal.play_billing.zzei zza = com.google.android.gms.internal.play_billing.zzej.zza();
        zza.zzd(BuildConfig.VERSION_NAME);
        zza.zze(24);
        zza.zzb(context.getPackageName());
        zza.zzc(str2);
        try {
            str3 = String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            com.google.android.gms.internal.play_billing.zzc.zzo("DelegationApiParamsBuilder", "No version code is found!");
            str3 = null;
        }
        if (str3 != null) {
            zza.zza(str3);
        }
        return (com.google.android.gms.internal.play_billing.zzej) zza.zzi();
    }
}
