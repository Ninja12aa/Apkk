package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.messaging.Constants;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.1 */
/* loaded from: classes2.dex */
final class zzia implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ Uri zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzic zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzia(zzic zzicVar, boolean z, Uri uri, String str, String str2) {
        this.zze = zzicVar;
        this.zza = z;
        this.zzb = uri;
        this.zzc = str;
        this.zzd = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d3 A[Catch: RuntimeException -> 0x0164, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0164, blocks: (B:3:0x0011, B:9:0x008a, B:11:0x0098, B:14:0x00a5, B:16:0x00ab, B:17:0x00bf, B:18:0x00cb, B:23:0x00d3, B:27:0x00fa, B:28:0x0118, B:30:0x0107, B:31:0x011f, B:33:0x0125, B:35:0x012b, B:37:0x0131, B:39:0x0137, B:41:0x013f, B:43:0x0147, B:45:0x014d, B:48:0x0154, B:50:0x002e, B:52:0x0034, B:54:0x003a, B:56:0x0040, B:58:0x0046, B:60:0x004e, B:62:0x0056, B:64:0x005e, B:65:0x006c, B:67:0x0080), top: B:2:0x0011 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bundle zzs;
        Bundle zzs2;
        zzic zzicVar = this.zze;
        boolean z = this.zza;
        Uri uri = this.zzb;
        String str = this.zzc;
        String str2 = this.zzd;
        zzicVar.zza.zzg();
        try {
            zzlh zzv = zzicVar.zza.zzs.zzv();
            if (!TextUtils.isEmpty(str2)) {
                if (str2.contains("gclid") || str2.contains("utm_campaign") || str2.contains("utm_source") || str2.contains("utm_medium") || str2.contains("utm_id") || str2.contains("dclid") || str2.contains("srsltid")) {
                    zzs = zzv.zzs(Uri.parse("https://google.com/search?".concat(String.valueOf(str2))));
                    if (zzs != null) {
                        zzs.putString("_cis", "referrer");
                    }
                    if (z && (zzs2 = zzicVar.zza.zzs.zzv().zzs(uri)) != null) {
                        zzs2.putString("_cis", "intent");
                        if (!zzs2.containsKey("gclid") && zzs != null && zzs.containsKey("gclid")) {
                            zzs2.putString("_cer", String.format("gclid=%s", zzs.getString("gclid")));
                        }
                        zzicVar.zza.zzG(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, zzs2);
                        zzicVar.zza.zzb.zza(str, zzs2);
                    }
                    if (TextUtils.isEmpty(str2)) {
                        zzicVar.zza.zzs.zzay().zzc().zzb("Activity created with referrer", str2);
                        if (zzicVar.zza.zzs.zzf().zzs(null, zzeb.zzY)) {
                            if (zzs != null) {
                                zzicVar.zza.zzG(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, zzs);
                                zzicVar.zza.zzb.zza(str, zzs);
                            } else {
                                zzicVar.zza.zzs.zzay().zzc().zzb("Referrer does not contain valid parameters", str2);
                            }
                            zzicVar.zza.zzW("auto", "_ldl", null, true);
                            return;
                        }
                        if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                            zzicVar.zza.zzs.zzay().zzc().zza("Activity created with data 'referrer' without required params");
                            return;
                        } else {
                            if (TextUtils.isEmpty(str2)) {
                                return;
                            }
                            zzicVar.zza.zzW("auto", "_ldl", str2, true);
                            return;
                        }
                    }
                    return;
                }
                zzv.zzs.zzay().zzc().zza("Activity created with data 'referrer' without required params");
            }
            zzs = null;
            if (z) {
                zzs2.putString("_cis", "intent");
                if (!zzs2.containsKey("gclid")) {
                    zzs2.putString("_cer", String.format("gclid=%s", zzs.getString("gclid")));
                }
                zzicVar.zza.zzG(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, zzs2);
                zzicVar.zza.zzb.zza(str, zzs2);
            }
            if (TextUtils.isEmpty(str2)) {
            }
        } catch (RuntimeException e) {
            zzicVar.zza.zzs.zzay().zzd().zzb("Throwable caught in handleReferrerForOnActivityCreated", e);
        }
    }
}
