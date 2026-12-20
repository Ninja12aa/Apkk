package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.messaging.Constants;

/* loaded from: classes2.dex */
final class zzhp implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ Uri zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzhq zze;

    zzhp(zzhq zzhqVar, boolean z10, Uri uri, String str, String str2) {
        this.zze = zzhqVar;
        this.zza = z10;
        this.zzb = uri;
        this.zzc = str;
        this.zzd = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b0 A[Catch: Exception -> 0x0051, TRY_ENTER, TryCatch #0 {Exception -> 0x0051, blocks: (B:3:0x0011, B:6:0x002e, B:8:0x003e, B:14:0x00b0, B:16:0x00be, B:18:0x00d2, B:21:0x00da, B:23:0x00e0, B:24:0x00f4, B:25:0x0102, B:28:0x0115, B:31:0x0128, B:34:0x0130, B:36:0x0136, B:37:0x0142, B:42:0x014a, B:46:0x0170, B:47:0x018e, B:49:0x017d, B:50:0x0196, B:52:0x019c, B:54:0x01a2, B:56:0x01a8, B:58:0x01ae, B:60:0x01b6, B:62:0x01be, B:64:0x01c4, B:67:0x01cb, B:70:0x0054, B:73:0x0063, B:75:0x0069, B:77:0x006f, B:79:0x0075, B:81:0x007b, B:82:0x0089, B:84:0x0091, B:85:0x009c, B:87:0x00a6, B:88:0x0096), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0115 A[Catch: Exception -> 0x0051, TRY_ENTER, TryCatch #0 {Exception -> 0x0051, blocks: (B:3:0x0011, B:6:0x002e, B:8:0x003e, B:14:0x00b0, B:16:0x00be, B:18:0x00d2, B:21:0x00da, B:23:0x00e0, B:24:0x00f4, B:25:0x0102, B:28:0x0115, B:31:0x0128, B:34:0x0130, B:36:0x0136, B:37:0x0142, B:42:0x014a, B:46:0x0170, B:47:0x018e, B:49:0x017d, B:50:0x0196, B:52:0x019c, B:54:0x01a2, B:56:0x01a8, B:58:0x01ae, B:60:0x01b6, B:62:0x01be, B:64:0x01c4, B:67:0x01cb, B:70:0x0054, B:73:0x0063, B:75:0x0069, B:77:0x006f, B:79:0x0075, B:81:0x007b, B:82:0x0089, B:84:0x0091, B:85:0x009c, B:87:0x00a6, B:88:0x0096), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014a A[Catch: Exception -> 0x0051, TRY_LEAVE, TryCatch #0 {Exception -> 0x0051, blocks: (B:3:0x0011, B:6:0x002e, B:8:0x003e, B:14:0x00b0, B:16:0x00be, B:18:0x00d2, B:21:0x00da, B:23:0x00e0, B:24:0x00f4, B:25:0x0102, B:28:0x0115, B:31:0x0128, B:34:0x0130, B:36:0x0136, B:37:0x0142, B:42:0x014a, B:46:0x0170, B:47:0x018e, B:49:0x017d, B:50:0x0196, B:52:0x019c, B:54:0x01a2, B:56:0x01a8, B:58:0x01ae, B:60:0x01b6, B:62:0x01be, B:64:0x01c4, B:67:0x01cb, B:70:0x0054, B:73:0x0063, B:75:0x0069, B:77:0x006f, B:79:0x0075, B:81:0x007b, B:82:0x0089, B:84:0x0091, B:85:0x009c, B:87:0x00a6, B:88:0x0096), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0101  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bundle zzi;
        Bundle bundle;
        zzhq zzhqVar = this.zze;
        boolean z10 = this.zza;
        Uri uri = this.zzb;
        String str = this.zzc;
        String str2 = this.zzd;
        zzhqVar.zza.zzg();
        try {
            zzae zzc = zzhqVar.zza.zzs.zzc();
            zzdz<Boolean> zzdzVar = zzea.zzab;
            if (!zzc.zzn(null, zzdzVar)) {
                if (!zzhqVar.zza.zzs.zzc().zzn(null, zzea.zzad)) {
                    if (zzhqVar.zza.zzs.zzc().zzn(null, zzea.zzac)) {
                    }
                    zzi = null;
                    if (z10) {
                        bundle = zzhqVar.zza.zzs.zzl().zzi(uri);
                        if (bundle != null) {
                            bundle.putString("_cis", "intent");
                            if (zzhqVar.zza.zzs.zzc().zzn(null, zzdzVar) && !bundle.containsKey("gclid") && zzi != null && zzi.containsKey("gclid")) {
                                bundle.putString("_cer", String.format("gclid=%s", zzi.getString("gclid")));
                            }
                            zzhqVar.zza.zzs(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundle);
                            zzhqVar.zza.zzb.zzb(str, bundle);
                        }
                    } else {
                        bundle = null;
                    }
                    if (zzhqVar.zza.zzs.zzc().zzn(null, zzea.zzad) && !zzhqVar.zza.zzs.zzc().zzn(null, zzea.zzac) && zzi != null && zzi.containsKey("gclid") && (bundle == null || !bundle.containsKey("gclid"))) {
                        zzhqVar.zza.zzy("auto", "_lgclid", zzi.getString("gclid"), true);
                    }
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    zzhqVar.zza.zzs.zzau().zzj().zzb("Activity created with referrer", str2);
                    if (zzhqVar.zza.zzs.zzc().zzn(null, zzea.zzac)) {
                        if (zzi != null) {
                            zzhqVar.zza.zzs(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, zzi);
                            zzhqVar.zza.zzb.zzb(str, zzi);
                        } else {
                            zzhqVar.zza.zzs.zzau().zzj().zzb("Referrer does not contain valid parameters", str2);
                        }
                        zzhqVar.zza.zzy("auto", "_ldl", null, true);
                        return;
                    }
                    if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                        zzhqVar.zza.zzs.zzau().zzj().zza("Activity created with data 'referrer' without required params");
                        return;
                    } else {
                        if (TextUtils.isEmpty(str2)) {
                            return;
                        }
                        zzhqVar.zza.zzy("auto", "_ldl", str2, true);
                        return;
                    }
                }
            }
            zzkp zzl = zzhqVar.zza.zzs.zzl();
            if (!TextUtils.isEmpty(str2)) {
                if (str2.contains("gclid") || str2.contains("utm_campaign") || str2.contains("utm_source") || str2.contains("utm_medium")) {
                    zzi = zzl.zzi(Uri.parse(str2.length() != 0 ? "https://google.com/search?".concat(str2) : new String("https://google.com/search?")));
                    if (zzi != null) {
                        zzi.putString("_cis", "referrer");
                    }
                    if (z10) {
                    }
                    if (zzhqVar.zza.zzs.zzc().zzn(null, zzea.zzad)) {
                        zzhqVar.zza.zzy("auto", "_lgclid", zzi.getString("gclid"), true);
                    }
                    if (TextUtils.isEmpty(str2)) {
                    }
                } else {
                    zzl.zzs.zzau().zzj().zza("Activity created with data 'referrer' without required params");
                }
            }
            zzi = null;
            if (z10) {
            }
            if (zzhqVar.zza.zzs.zzc().zzn(null, zzea.zzad)) {
            }
            if (TextUtils.isEmpty(str2)) {
            }
        } catch (Exception e10) {
            zzhqVar.zza.zzs.zzau().zzb().zzb("Throwable caught in handleReferrerForOnActivityCreated", e10);
        }
    }
}
