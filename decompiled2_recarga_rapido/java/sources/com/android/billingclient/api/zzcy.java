package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzje;
import com.google.android.gms.internal.play_billing.zzjg;
import com.google.android.gms.internal.play_billing.zzji;
import com.google.android.gms.internal.play_billing.zzjk;
import com.google.android.gms.internal.play_billing.zzjl;
import com.google.android.gms.internal.play_billing.zzjn;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzju;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class zzcy {
    public static final /* synthetic */ int zza = 0;

    static {
        int i = zzcz.zza;
    }

    public static String zza(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String str = exc.getClass().getSimpleName() + ":" + com.google.android.gms.internal.play_billing.zzbo.zzc(exc.getMessage());
            int i = com.google.android.gms.internal.play_billing.zzc.zza;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static zzjg zzb(zzjn zzjnVar, int i, BillingResult billingResult, String str, zzju zzjuVar) {
        try {
            zzjl zza2 = zzjp.zza();
            zza2.zzp(billingResult.getResponseCode());
            zza2.zzb(billingResult.getDebugMessage());
            if (billingResult.getOnPurchasesUpdatedSubResponseCode() != 0) {
                zza2.zzd(billingResult.getOnPurchasesUpdatedSubResponseCode());
            }
            if (zzjnVar != null) {
                zza2.zze(zzjnVar);
            }
            if (str != null) {
                zza2.zza(str);
            }
            zzje zza3 = zzjg.zza();
            zza3.zzb(zza2);
            zza3.zzp(i);
            if (!zzjuVar.equals(zzju.BROADCAST_ACTION_UNSPECIFIED)) {
                zza3.zza(zzjuVar);
            }
            return (zzjg) zza3.zzi();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static zzjk zzc(int i, zzju zzjuVar) {
        try {
            zzji zza2 = zzjk.zza();
            zza2.zze(i);
            if (!zzjuVar.equals(zzju.BROADCAST_ACTION_UNSPECIFIED)) {
                zza2.zza(zzjuVar);
            }
            return (zzjk) zza2.zzi();
        } catch (Exception e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
