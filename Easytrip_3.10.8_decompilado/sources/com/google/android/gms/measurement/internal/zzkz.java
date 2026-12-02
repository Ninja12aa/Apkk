package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzov;
import com.google.firebase.messaging.Constants;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes2.dex */
public final class zzkz implements Application.ActivityLifecycleCallbacks {
    private final /* synthetic */ zzjq zza;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ad A[Catch: RuntimeException -> 0x019f, TRY_ENTER, TryCatch #0 {RuntimeException -> 0x019f, blocks: (B:3:0x000b, B:5:0x0019, B:8:0x002a, B:14:0x00ad, B:16:0x00b9, B:19:0x00ce, B:21:0x00d4, B:24:0x00e1, B:26:0x00e7, B:27:0x00ff, B:28:0x010e, B:32:0x0115, B:36:0x0138, B:37:0x0154, B:39:0x0145, B:40:0x015b, B:42:0x0161, B:44:0x0167, B:46:0x016d, B:48:0x0173, B:50:0x017b, B:52:0x0183, B:54:0x0189, B:57:0x018f, B:62:0x003e, B:65:0x0046, B:67:0x004e, B:69:0x0054, B:71:0x005a, B:73:0x0060, B:75:0x0068, B:77:0x0070, B:79:0x0078, B:81:0x0080, B:82:0x008c, B:84:0x00a4), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0114 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0115 A[Catch: RuntimeException -> 0x019f, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x019f, blocks: (B:3:0x000b, B:5:0x0019, B:8:0x002a, B:14:0x00ad, B:16:0x00b9, B:19:0x00ce, B:21:0x00d4, B:24:0x00e1, B:26:0x00e7, B:27:0x00ff, B:28:0x010e, B:32:0x0115, B:36:0x0138, B:37:0x0154, B:39:0x0145, B:40:0x015b, B:42:0x0161, B:44:0x0167, B:46:0x016d, B:48:0x0173, B:50:0x017b, B:52:0x0183, B:54:0x0189, B:57:0x018f, B:62:0x003e, B:65:0x0046, B:67:0x004e, B:69:0x0054, B:71:0x005a, B:73:0x0060, B:75:0x0068, B:77:0x0070, B:79:0x0078, B:81:0x0080, B:82:0x008c, B:84:0x00a4), top: B:2:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void zza(zzkz zzkzVar, boolean z, Uri uri, String str, String str2) {
        Bundle zza;
        String str3;
        Uri uri2;
        boolean z2;
        zzkzVar.zza.zzt();
        try {
            zzos zzq = zzkzVar.zza.zzq();
            boolean z3 = zzov.zza() && zzkzVar.zza.zze().zza(zzbh.zzct);
            if (!TextUtils.isEmpty(str2)) {
                if (!str2.contains("gclid") && ((!z3 || !str2.contains("gbraid")) && !str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_id") && !str2.contains("dclid") && !str2.contains("srsltid") && !str2.contains("sfmc_id"))) {
                    zzq.zzj().zzc().zza("Activity created with data 'referrer' without required params");
                } else {
                    zza = zzq.zza(Uri.parse("https://google.com/search?" + str2), z3);
                    if (zza != null) {
                        zza.putString("_cis", "referrer");
                    }
                    if (z) {
                        zzos zzq2 = zzkzVar.zza.zzq();
                        if (zzov.zza() && zzkzVar.zza.zze().zza(zzbh.zzct)) {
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
                            zzkzVar.zza.zzc(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, zza2);
                            zzkzVar.zza.zza.zza(str, zza2);
                            if (TextUtils.isEmpty(str2)) {
                                return;
                            }
                            zzkzVar.zza.zzj().zzc().zza("Activity created with referrer", str2);
                            if (zzkzVar.zza.zze().zza(zzbh.zzbq)) {
                                if (zza != null) {
                                    zzkzVar.zza.zzc(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, zza);
                                    zzkzVar.zza.zza.zza(str, zza);
                                } else {
                                    zzkzVar.zza.zzj().zzc().zza("Referrer does not contain valid parameters", str2);
                                }
                                zzkzVar.zza.zza(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "_ldl", (Object) null, true);
                                return;
                            }
                            if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                                zzkzVar.zza.zzj().zzc().zza(str3);
                                return;
                            } else {
                                if (TextUtils.isEmpty(str2)) {
                                    return;
                                }
                                zzkzVar.zza.zza(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "_ldl", (Object) str2, true);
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
            zzkzVar.zza.zzj().zzg().zza("Throwable caught in handleReferrerForOnActivityCreated", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzkz(zzjq zzjqVar) {
        this.zza = zzjqVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        String str;
        try {
            this.zza.zzj().zzp().zza("onActivityCreated");
            Intent intent = activity.getIntent();
            if (intent == null) {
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
                if (zzos.zza(intent)) {
                    str = "gs";
                } else {
                    str = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
                }
                this.zza.zzl().zzb(new zzlc(this, bundle == null, uri, str, uri.getQueryParameter("referrer")));
            }
        } catch (RuntimeException e) {
            this.zza.zzj().zzg().zza("Throwable caught in onActivityCreated", e);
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
        zznb zzp = this.zza.zzp();
        zzp.zzl().zzb(new zznd(zzp, zzp.zzb().elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        zznb zzp = this.zza.zzp();
        zzp.zzl().zzb(new zzne(zzp, zzp.zzb().elapsedRealtime()));
        this.zza.zzn().zzc(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.zza.zzn().zzb(activity, bundle);
    }
}
