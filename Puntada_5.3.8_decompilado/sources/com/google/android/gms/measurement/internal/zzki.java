package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzoj;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzki implements Application.ActivityLifecycleCallbacks {
    private final /* synthetic */ zziv zza;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b0 A[Catch: RuntimeException -> 0x0029, TRY_ENTER, TryCatch #0 {RuntimeException -> 0x0029, blocks: (B:3:0x000d, B:5:0x0019, B:8:0x002d, B:14:0x00b0, B:16:0x00bc, B:19:0x00d1, B:21:0x00d7, B:24:0x00e4, B:26:0x00ea, B:27:0x0102, B:28:0x0111, B:32:0x0118, B:36:0x013b, B:37:0x0157, B:39:0x0148, B:40:0x015e, B:42:0x0164, B:44:0x016a, B:46:0x0170, B:48:0x0176, B:50:0x017e, B:52:0x0186, B:54:0x018c, B:57:0x0192, B:62:0x0041, B:65:0x0049, B:67:0x0051, B:69:0x0057, B:71:0x005d, B:73:0x0063, B:75:0x006b, B:77:0x0073, B:79:0x007b, B:81:0x0083, B:82:0x008f, B:84:0x00a7), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0117 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0118 A[Catch: RuntimeException -> 0x0029, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0029, blocks: (B:3:0x000d, B:5:0x0019, B:8:0x002d, B:14:0x00b0, B:16:0x00bc, B:19:0x00d1, B:21:0x00d7, B:24:0x00e4, B:26:0x00ea, B:27:0x0102, B:28:0x0111, B:32:0x0118, B:36:0x013b, B:37:0x0157, B:39:0x0148, B:40:0x015e, B:42:0x0164, B:44:0x016a, B:46:0x0170, B:48:0x0176, B:50:0x017e, B:52:0x0186, B:54:0x018c, B:57:0x0192, B:62:0x0041, B:65:0x0049, B:67:0x0051, B:69:0x0057, B:71:0x005d, B:73:0x0063, B:75:0x006b, B:77:0x0073, B:79:0x007b, B:81:0x0083, B:82:0x008f, B:84:0x00a7), top: B:2:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void zza(zzki zzkiVar, boolean z, Uri uri, String str, String str2) {
        Bundle zza;
        String str3;
        Uri uri2;
        boolean z2;
        zzkiVar.zza.zzt();
        try {
            zznp zzq = zzkiVar.zza.zzq();
            boolean z3 = zzoj.zza() && zzkiVar.zza.zze().zza(zzbf.zzcl);
            if (!TextUtils.isEmpty(str2)) {
                if (!str2.contains("gclid") && ((!z3 || !str2.contains("gbraid")) && !str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_id") && !str2.contains("dclid") && !str2.contains("srsltid") && !str2.contains("sfmc_id"))) {
                    zzq.zzj().zzc().zza("Activity created with data 'referrer' without required params");
                } else {
                    zza = zzq.zza(Uri.parse("https://google.com/search?" + str2), z3);
                    if (zza != null) {
                        zza.putString("_cis", "referrer");
                    }
                    if (z) {
                        zznp zzq2 = zzkiVar.zza.zzq();
                        if (zzoj.zza() && zzkiVar.zza.zze().zza(zzbf.zzcl)) {
                            uri2 = uri;
                            z2 = true;
                        } else {
                            uri2 = uri;
                            z2 = false;
                        }
                        Bundle zza2 = zzq2.zza(uri2, z2);
                        if (zza2 != null) {
                            zza2.putString("_cis", "intent");
                            if (zza2.containsKey("gclid") || zza == null || !zza.containsKey("gclid")) {
                                str3 = "Activity created with data 'referrer' without required params";
                            } else {
                                str3 = "Activity created with data 'referrer' without required params";
                                zza2.putString("_cer", String.format("gclid=%s", zza.getString("gclid")));
                            }
                            zzkiVar.zza.zzc(str, "_cmp", zza2);
                            zzkiVar.zza.zza.zza(str, zza2);
                            if (TextUtils.isEmpty(str2)) {
                                return;
                            }
                            zzkiVar.zza.zzj().zzc().zza("Activity created with referrer", str2);
                            if (zzkiVar.zza.zze().zza(zzbf.zzbl)) {
                                if (zza != null) {
                                    zzkiVar.zza.zzc(str, "_cmp", zza);
                                    zzkiVar.zza.zza.zza(str, zza);
                                } else {
                                    zzkiVar.zza.zzj().zzc().zza("Referrer does not contain valid parameters", str2);
                                }
                                zzkiVar.zza.zza("auto", "_ldl", (Object) null, true);
                                return;
                            }
                            if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                                zzkiVar.zza.zzj().zzc().zza(str3);
                                return;
                            } else {
                                if (TextUtils.isEmpty(str2)) {
                                    return;
                                }
                                zzkiVar.zza.zza("auto", "_ldl", (Object) str2, true);
                                return;
                            }
                        }
                    }
                    str3 = "Activity created with data 'referrer' without required params";
                    if (TextUtils.isEmpty(str2)) {
                    }
                }
            }
            zza = null;
            if (z) {
            }
            str3 = "Activity created with data 'referrer' without required params";
            if (TextUtils.isEmpty(str2)) {
            }
        } catch (RuntimeException e) {
            zzkiVar.zza.zzj().zzg().zza("Throwable caught in handleReferrerForOnActivityCreated", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzki(zziv zzivVar) {
        this.zza = zzivVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        String str;
        try {
            try {
                this.zza.zzj().zzp().zza("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent == null) {
                    this.zza.zzn().zza(activity, bundle);
                    return;
                }
                Uri data = intent.getData();
                if (data == null || !data.isHierarchical()) {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        String string = extras.getString("com.android.vending.referral_url");
                        if (!TextUtils.isEmpty(string)) {
                            data = Uri.parse(string);
                        }
                    }
                    data = null;
                }
                Uri uri = data;
                if (uri != null && uri.isHierarchical()) {
                    this.zza.zzq();
                    if (zznp.zza(intent)) {
                        str = "gs";
                    } else {
                        str = "auto";
                    }
                    this.zza.zzl().zzb(new zzkh(this, bundle == null, uri, str, uri.getQueryParameter("referrer")));
                    this.zza.zzn().zza(activity, bundle);
                }
            } catch (RuntimeException e) {
                this.zza.zzj().zzg().zza("Throwable caught in onActivityCreated", e);
                this.zza.zzn().zza(activity, bundle);
            }
        } finally {
            this.zza.zzn().zza(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.zza.zzn().zza(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.zza.zzn().zzb(activity);
        zzmh zzp = this.zza.zzp();
        zzp.zzl().zzb(new zzmj(zzp, zzp.zzb().elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        zzmh zzp = this.zza.zzp();
        zzp.zzl().zzb(new zzmk(zzp, zzp.zzb().elapsedRealtime()));
        this.zza.zzn().zzc(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.zza.zzn().zzb(activity, bundle);
    }
}
