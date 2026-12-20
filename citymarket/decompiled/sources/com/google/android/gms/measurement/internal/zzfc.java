package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.firebase.messaging.Constants;

/* loaded from: classes2.dex */
final class zzfc implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.zzf zza;
    final /* synthetic */ ServiceConnection zzb;
    final /* synthetic */ zzfd zzc;

    zzfc(zzfd zzfdVar, com.google.android.gms.internal.measurement.zzf zzfVar, ServiceConnection serviceConnection) {
        this.zzc = zzfdVar;
        this.zza = zzfVar;
        this.zzb = serviceConnection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        zzek zzb;
        String str2;
        zzfd zzfdVar = this.zzc;
        zzfe zzfeVar = zzfdVar.zza;
        str = zzfdVar.zzb;
        com.google.android.gms.internal.measurement.zzf zzfVar = this.zza;
        ServiceConnection serviceConnection = this.zzb;
        zzfeVar.zza.zzav().zzg();
        Bundle bundle = new Bundle();
        bundle.putString("package_name", str);
        Bundle bundle2 = null;
        try {
            Bundle zzd = zzfVar.zzd(bundle);
            if (zzd == null) {
                zzfeVar.zza.zzau().zzb().zza("Install Referrer Service returned a null response");
            } else {
                bundle2 = zzd;
            }
        } catch (Exception e10) {
            zzfeVar.zza.zzau().zzb().zzb("Exception occurred while retrieving the Install Referrer", e10.getMessage());
        }
        zzfeVar.zza.zzav().zzg();
        if (bundle2 != null) {
            long j10 = bundle2.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j10 == 0) {
                zzb = zzfeVar.zza.zzau().zze();
                str2 = "Service response is missing Install Referrer install timestamp";
            } else {
                String string = bundle2.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    zzb = zzfeVar.zza.zzau().zzb();
                    str2 = "No referrer defined in Install Referrer response";
                } else {
                    zzfeVar.zza.zzau().zzk().zzb("InstallReferrer API result", string);
                    Bundle zzi = zzfeVar.zza.zzl().zzi(Uri.parse(string.length() != 0 ? "?".concat(string) : new String("?")));
                    if (zzi == null) {
                        zzb = zzfeVar.zza.zzau().zzb();
                        str2 = "No campaign params defined in Install Referrer result";
                    } else {
                        String string2 = zzi.getString("medium");
                        if (string2 != null && !"(not set)".equalsIgnoreCase(string2) && !"organic".equalsIgnoreCase(string2)) {
                            long j11 = bundle2.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j11 == 0) {
                                zzb = zzfeVar.zza.zzau().zzb();
                                str2 = "Install Referrer is missing click timestamp for ad campaign";
                            } else {
                                zzi.putLong("click_timestamp", j11);
                            }
                        }
                        if (j10 == zzfeVar.zza.zzd().zzd.zza()) {
                            zzb = zzfeVar.zza.zzau().zzk();
                            str2 = "Install Referrer campaign has already been logged";
                        } else if (zzfeVar.zza.zzF()) {
                            zzfeVar.zza.zzd().zzd.zzb(j10);
                            zzfeVar.zza.zzau().zzk().zzb("Logging Install Referrer campaign from sdk with ", "referrer API");
                            zzi.putString("_cis", "referrer API");
                            zzfeVar.zza.zzk().zzs("auto", Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, zzi);
                        }
                    }
                }
            }
            zzb.zza(str2);
        }
        ConnectionTracker.getInstance().unbindService(zzfeVar.zza.zzax(), serviceConnection);
    }
}
