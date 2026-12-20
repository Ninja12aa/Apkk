package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzlf;
import com.google.android.gms.internal.measurement.zzll;
import com.google.android.gms.internal.measurement.zzlo;
import com.google.api.client.http.HttpStatusCodes;
import com.google.firebase.messaging.Constants;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class zzfp implements zzgk {
    private static volatile zzfp zzd;
    private zzee zzA;
    private zzfe zzB;
    private Boolean zzD;
    private long zzE;
    private volatile Boolean zzF;
    private volatile boolean zzG;
    private int zzH;

    @VisibleForTesting
    protected Boolean zza;

    @VisibleForTesting
    protected Boolean zzb;

    @VisibleForTesting
    final long zzc;
    private final Context zze;
    private final String zzf;
    private final String zzg;
    private final String zzh;
    private final boolean zzi;
    private final zzz zzj;
    private final zzae zzk;
    private final zzfb zzl;
    private final zzem zzm;
    private final zzfm zzn;
    private final zzju zzo;
    private final zzkp zzp;
    private final zzeh zzq;
    private final Clock zzr;
    private final zzif zzs;
    private final zzhr zzt;
    private final zzd zzu;
    private final zzhv zzv;
    private final String zzw;
    private zzeg zzx;
    private zzjf zzy;
    private zzam zzz;
    private boolean zzC = false;
    private final AtomicInteger zzI = new AtomicInteger(0);

    zzfp(zzgr zzgrVar) {
        zzek zze;
        String str;
        Bundle bundle;
        Preconditions.checkNotNull(zzgrVar);
        zzz zzzVar = new zzz(zzgrVar.zza);
        this.zzj = zzzVar;
        zzdy.zza = zzzVar;
        Context context = zzgrVar.zza;
        this.zze = context;
        this.zzf = zzgrVar.zzb;
        this.zzg = zzgrVar.zzc;
        this.zzh = zzgrVar.zzd;
        this.zzi = zzgrVar.zzh;
        this.zzF = zzgrVar.zze;
        this.zzw = zzgrVar.zzj;
        this.zzG = true;
        com.google.android.gms.internal.measurement.zzz zzzVar2 = zzgrVar.zzg;
        if (zzzVar2 != null && (bundle = zzzVar2.zzg) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.zza = (Boolean) obj;
            }
            Object obj2 = zzzVar2.zzg.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.zzb = (Boolean) obj2;
            }
        }
        com.google.android.gms.internal.measurement.zzfh.zzb(context);
        Clock defaultClock = DefaultClock.getInstance();
        this.zzr = defaultClock;
        Long l10 = zzgrVar.zzi;
        this.zzc = l10 != null ? l10.longValue() : defaultClock.currentTimeMillis();
        this.zzk = new zzae(this);
        zzfb zzfbVar = new zzfb(this);
        zzfbVar.zzx();
        this.zzl = zzfbVar;
        zzem zzemVar = new zzem(this);
        zzemVar.zzx();
        this.zzm = zzemVar;
        zzkp zzkpVar = new zzkp(this);
        zzkpVar.zzx();
        this.zzp = zzkpVar;
        zzeh zzehVar = new zzeh(this);
        zzehVar.zzx();
        this.zzq = zzehVar;
        this.zzu = new zzd(this);
        zzif zzifVar = new zzif(this);
        zzifVar.zzc();
        this.zzs = zzifVar;
        zzhr zzhrVar = new zzhr(this);
        zzhrVar.zzc();
        this.zzt = zzhrVar;
        zzju zzjuVar = new zzju(this);
        zzjuVar.zzc();
        this.zzo = zzjuVar;
        zzhv zzhvVar = new zzhv(this);
        zzhvVar.zzx();
        this.zzv = zzhvVar;
        zzfm zzfmVar = new zzfm(this);
        zzfmVar.zzx();
        this.zzn = zzfmVar;
        com.google.android.gms.internal.measurement.zzz zzzVar3 = zzgrVar.zzg;
        boolean z10 = zzzVar3 == null || zzzVar3.zzb == 0;
        if (context.getApplicationContext() instanceof Application) {
            zzhr zzk = zzk();
            if (zzk.zzs.zze.getApplicationContext() instanceof Application) {
                Application application = (Application) zzk.zzs.zze.getApplicationContext();
                if (zzk.zza == null) {
                    zzk.zza = new zzhq(zzk, null);
                }
                if (z10) {
                    application.unregisterActivityLifecycleCallbacks(zzk.zza);
                    application.registerActivityLifecycleCallbacks(zzk.zza);
                    zze = zzk.zzs.zzau().zzk();
                    str = "Registered activity lifecycle callback";
                }
            }
            zzfmVar.zzh(new zzfo(this, zzgrVar));
        }
        zze = zzau().zze();
        str = "Application context is not an Application";
        zze.zza(str);
        zzfmVar.zzh(new zzfo(this, zzgrVar));
    }

    public static zzfp zzC(Context context, com.google.android.gms.internal.measurement.zzz zzzVar, Long l10) {
        Bundle bundle;
        if (zzzVar != null && (zzzVar.zze == null || zzzVar.zzf == null)) {
            zzzVar = new com.google.android.gms.internal.measurement.zzz(zzzVar.zza, zzzVar.zzb, zzzVar.zzc, zzzVar.zzd, null, null, zzzVar.zzg, null);
        }
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (zzd == null) {
            synchronized (zzfp.class) {
                try {
                    if (zzd == null) {
                        zzd = new zzfp(new zzgr(context, zzzVar, l10));
                    }
                } finally {
                }
            }
        } else if (zzzVar != null && (bundle = zzzVar.zzg) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            Preconditions.checkNotNull(zzd);
            zzd.zzF = Boolean.valueOf(zzzVar.zzg.getBoolean("dataCollectionDefaultEnabled"));
        }
        Preconditions.checkNotNull(zzd);
        return zzd;
    }

    static /* synthetic */ void zzO(zzfp zzfpVar, zzgr zzgrVar) {
        zzfpVar.zzav().zzg();
        zzfpVar.zzk.zzb();
        zzam zzamVar = new zzam(zzfpVar);
        zzamVar.zzx();
        zzfpVar.zzz = zzamVar;
        zzee zzeeVar = new zzee(zzfpVar, zzgrVar.zzf);
        zzeeVar.zzc();
        zzfpVar.zzA = zzeeVar;
        zzeg zzegVar = new zzeg(zzfpVar);
        zzegVar.zzc();
        zzfpVar.zzx = zzegVar;
        zzjf zzjfVar = new zzjf(zzfpVar);
        zzjfVar.zzc();
        zzfpVar.zzy = zzjfVar;
        zzfpVar.zzp.zzy();
        zzfpVar.zzl.zzy();
        zzfpVar.zzB = new zzfe(zzfpVar);
        zzfpVar.zzA.zzd();
        zzek zzi = zzfpVar.zzau().zzi();
        zzfpVar.zzk.zzf();
        zzi.zzb("App measurement initialized, version", 39065L);
        zzfpVar.zzau().zzi().zza("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String zzi2 = zzeeVar.zzi();
        if (TextUtils.isEmpty(zzfpVar.zzf)) {
            if (zzfpVar.zzl().zzT(zzi2)) {
                zzfpVar.zzau().zzi().zza("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                zzek zzi3 = zzfpVar.zzau().zzi();
                String valueOf = String.valueOf(zzi2);
                zzi3.zza(valueOf.length() != 0 ? "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(valueOf) : new String("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app "));
            }
        }
        zzfpVar.zzau().zzj().zza("Debug-level message logging enabled");
        if (zzfpVar.zzH != zzfpVar.zzI.get()) {
            zzfpVar.zzau().zzb().zzc("Not all components initialized", Integer.valueOf(zzfpVar.zzH), Integer.valueOf(zzfpVar.zzI.get()));
        }
        zzfpVar.zzC = true;
    }

    static final void zzP() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void zzQ(zzgi zzgiVar) {
        if (zzgiVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void zzR(zzf zzfVar) {
        if (zzfVar == null) {
            throw new IllegalStateException("Component not created");
        }
        if (zzfVar.zza()) {
            return;
        }
        String valueOf = String.valueOf(zzfVar.getClass());
        StringBuilder sb2 = new StringBuilder(valueOf.length() + 27);
        sb2.append("Component not initialized: ");
        sb2.append(valueOf);
        throw new IllegalStateException(sb2.toString());
    }

    private static final void zzS(zzgj zzgjVar) {
        if (zzgjVar == null) {
            throw new IllegalStateException("Component not created");
        }
        if (zzgjVar.zzu()) {
            return;
        }
        String valueOf = String.valueOf(zzgjVar.getClass());
        StringBuilder sb2 = new StringBuilder(valueOf.length() + 27);
        sb2.append("Component not initialized: ");
        sb2.append(valueOf);
        throw new IllegalStateException(sb2.toString());
    }

    @Pure
    public final zzee zzA() {
        zzR(this.zzA);
        return this.zzA;
    }

    @Pure
    public final zzd zzB() {
        zzd zzdVar = this.zzu;
        if (zzdVar != null) {
            return zzdVar;
        }
        throw new IllegalStateException("Component not created");
    }

    final void zzD(boolean z10) {
        this.zzF = Boolean.valueOf(z10);
    }

    public final boolean zzE() {
        return this.zzF != null && this.zzF.booleanValue();
    }

    public final boolean zzF() {
        return zzG() == 0;
    }

    public final int zzG() {
        zzav().zzg();
        if (this.zzk.zzr()) {
            return 1;
        }
        Boolean bool = this.zzb;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        zzlf.zzb();
        if (this.zzk.zzn(null, zzea.zzau)) {
            zzav().zzg();
            if (!this.zzG) {
                return 8;
            }
        }
        Boolean zzf = zzd().zzf();
        if (zzf != null) {
            return zzf.booleanValue() ? 0 : 3;
        }
        zzae zzaeVar = this.zzk;
        zzz zzzVar = zzaeVar.zzs.zzj;
        Boolean zzp = zzaeVar.zzp("firebase_analytics_collection_enabled");
        if (zzp != null) {
            return zzp.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.zza;
        return bool2 != null ? bool2.booleanValue() ? 0 : 5 : (!this.zzk.zzn(null, zzea.zzS) || this.zzF == null || this.zzF.booleanValue()) ? 0 : 7;
    }

    public final void zzH(boolean z10) {
        zzav().zzg();
        this.zzG = z10;
    }

    public final boolean zzI() {
        zzav().zzg();
        return this.zzG;
    }

    final void zzJ() {
        this.zzH++;
    }

    final void zzK() {
        this.zzI.incrementAndGet();
    }

    protected final boolean zzL() {
        if (!this.zzC) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        zzav().zzg();
        Boolean bool = this.zzD;
        if (bool == null || this.zzE == 0 || (!bool.booleanValue() && Math.abs(this.zzr.elapsedRealtime() - this.zzE) > 1000)) {
            this.zzE = this.zzr.elapsedRealtime();
            boolean z10 = true;
            Boolean valueOf = Boolean.valueOf(zzl().zzQ("android.permission.INTERNET") && zzl().zzQ("android.permission.ACCESS_NETWORK_STATE") && (Wrappers.packageManager(this.zze).isCallerInstantApp() || this.zzk.zzy() || (zzkp.zzam(this.zze) && zzkp.zzP(this.zze, false))));
            this.zzD = valueOf;
            if (valueOf.booleanValue()) {
                if (!zzl().zzA(zzA().zzj(), zzA().zzk(), zzA().zzl()) && TextUtils.isEmpty(zzA().zzk())) {
                    z10 = false;
                }
                this.zzD = Boolean.valueOf(z10);
            }
        }
        return this.zzD.booleanValue();
    }

    public final void zzM() {
        zzav().zzg();
        zzS(zzo());
        String zzi = zzA().zzi();
        Pair<String, Boolean> zzb = zzd().zzb(zzi);
        if (!this.zzk.zzs() || ((Boolean) zzb.second).booleanValue() || TextUtils.isEmpty((CharSequence) zzb.first)) {
            zzau().zzj().zza("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return;
        }
        zzhv zzo = zzo();
        zzo.zzv();
        ConnectivityManager connectivityManager = (ConnectivityManager) zzo.zzs.zze.getSystemService("connectivity");
        NetworkInfo networkInfo = null;
        if (connectivityManager != null) {
            try {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        if (networkInfo == null || !networkInfo.isConnected()) {
            zzau().zze().zza("Network is not available for Deferred Deep Link request. Skipping");
            return;
        }
        zzkp zzl = zzl();
        zzA().zzs.zzk.zzf();
        URL zzal = zzl.zzal(39065L, zzi, (String) zzb.first, zzd().zzn.zza() - 1);
        if (zzal != null) {
            zzhv zzo2 = zzo();
            zzfn zzfnVar = new zzfn(this);
            zzo2.zzg();
            zzo2.zzv();
            Preconditions.checkNotNull(zzal);
            Preconditions.checkNotNull(zzfnVar);
            zzo2.zzs.zzav().zzk(new zzhu(zzo2, zzi, zzal, null, null, zzfnVar, null));
        }
    }

    final /* synthetic */ void zzN(String str, int i10, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> queryIntentActivities;
        if (i10 != 200 && i10 != 204) {
            if (i10 == 304) {
                i10 = HttpStatusCodes.STATUS_CODE_NOT_MODIFIED;
            }
            zzau().zze().zzc("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i10), th);
        }
        if (th == null) {
            zzd().zzm.zzb(true);
            if (bArr == null || bArr.length == 0) {
                zzau().zzj().zza("Deferred Deep Link response empty.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String optString = jSONObject.optString("deeplink", "");
                String optString2 = jSONObject.optString("gclid", "");
                double optDouble = jSONObject.optDouble("timestamp", 0.0d);
                if (TextUtils.isEmpty(optString)) {
                    zzau().zzj().zza("Deferred Deep Link is empty.");
                    return;
                }
                zzkp zzl = zzl();
                zzfp zzfpVar = zzl.zzs;
                if (!TextUtils.isEmpty(optString) && (queryIntentActivities = zzl.zzs.zze.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(optString)), 0)) != null && !queryIntentActivities.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putString("gclid", optString2);
                    bundle.putString("_cis", "ddp");
                    this.zzt.zzs("auto", Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundle);
                    zzkp zzl2 = zzl();
                    if (TextUtils.isEmpty(optString)) {
                        return;
                    }
                    try {
                        SharedPreferences.Editor edit = zzl2.zzs.zze.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                        edit.putString("deeplink", optString);
                        edit.putLong("timestamp", Double.doubleToRawLongBits(optDouble));
                        if (edit.commit()) {
                            zzl2.zzs.zze.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                            return;
                        }
                        return;
                    } catch (Exception e10) {
                        zzl2.zzs.zzau().zzb().zzb("Failed to persist Deferred Deep Link. exception", e10);
                        return;
                    }
                }
                zzau().zze().zzc("Deferred Deep Link validation failed. gclid, deep link", optString2, optString);
                return;
            } catch (JSONException e11) {
                zzau().zzb().zzb("Failed to parse the Deferred Deep Link response. exception", e11);
                return;
            }
        }
        zzau().zze().zzc("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i10), th);
    }

    protected final void zza(com.google.android.gms.internal.measurement.zzz zzzVar) {
        zzaf zzb;
        zzav().zzg();
        zzlf.zzb();
        zzae zzaeVar = this.zzk;
        zzdz<Boolean> zzdzVar = zzea.zzau;
        if (zzaeVar.zzn(null, zzdzVar)) {
            zzaf zzi = zzd().zzi();
            zzfb zzd2 = zzd();
            zzfp zzfpVar = zzd2.zzs;
            zzd2.zzg();
            int i10 = 100;
            int i11 = zzd2.zzd().getInt("consent_source", 100);
            zzae zzaeVar2 = this.zzk;
            zzdz<Boolean> zzdzVar2 = zzea.zzav;
            if (zzaeVar2.zzn(null, zzdzVar2)) {
                zzae zzaeVar3 = this.zzk;
                zzfp zzfpVar2 = zzaeVar3.zzs;
                zzlf.zzb();
                Boolean zzp = !zzaeVar3.zzn(null, zzdzVar2) ? null : zzaeVar3.zzp("google_analytics_default_allow_ad_storage");
                zzae zzaeVar4 = this.zzk;
                zzfp zzfpVar3 = zzaeVar4.zzs;
                zzlf.zzb();
                Boolean zzp2 = !zzaeVar4.zzn(null, zzdzVar2) ? null : zzaeVar4.zzp("google_analytics_default_allow_analytics_storage");
                if (!(zzp == null && zzp2 == null) && zzd().zzh(-10)) {
                    zzb = new zzaf(zzp, zzp2);
                    i10 = -10;
                } else {
                    if (TextUtils.isEmpty(zzA().zzj()) || !(i11 == 0 || i11 == 30 || i11 == 10 || i11 == 30 || i11 == 30 || i11 == 40)) {
                        zzlo.zzb();
                        if ((!this.zzk.zzn(null, zzea.zzaF) || TextUtils.isEmpty(zzA().zzj())) && zzzVar != null && zzzVar.zzg != null && zzd().zzh(30)) {
                            zzb = zzaf.zzb(zzzVar.zzg);
                            if (!zzb.equals(zzaf.zza)) {
                                i10 = 30;
                            }
                        }
                    } else {
                        zzk().zzq(zzaf.zza, -10, this.zzc);
                    }
                    zzb = null;
                }
                if (zzb != null) {
                    zzk().zzq(zzb, i10, this.zzc);
                    zzi = zzb;
                }
                zzk().zzr(zzi);
            } else {
                if (zzzVar != null && zzzVar.zzg != null && zzd().zzh(30)) {
                    zzb = zzaf.zzb(zzzVar.zzg);
                    if (!zzb.equals(zzaf.zza)) {
                        zzk().zzq(zzb, 30, this.zzc);
                        zzi = zzb;
                    }
                }
                zzk().zzr(zzi);
            }
        }
        if (zzd().zzc.zza() == 0) {
            zzau().zzk().zzb("Persisting first open", Long.valueOf(this.zzc));
            zzd().zzc.zzb(this.zzc);
        }
        zzk().zzb.zzc();
        if (zzL()) {
            if (!TextUtils.isEmpty(zzA().zzj()) || !TextUtils.isEmpty(zzA().zzk())) {
                zzkp zzl = zzl();
                String zzj = zzA().zzj();
                zzfb zzd3 = zzd();
                zzd3.zzg();
                String string = zzd3.zzd().getString("gmp_app_id", null);
                String zzk = zzA().zzk();
                zzfb zzd4 = zzd();
                zzd4.zzg();
                if (zzl.zzB(zzj, string, zzk, zzd4.zzd().getString("admob_app_id", null))) {
                    zzau().zzi().zza("Rechecking which service to use due to a GMP App Id change");
                    zzfb zzd5 = zzd();
                    zzd5.zzg();
                    Boolean zzf = zzd5.zzf();
                    SharedPreferences.Editor edit = zzd5.zzd().edit();
                    edit.clear();
                    edit.apply();
                    if (zzf != null) {
                        zzd5.zze(zzf);
                    }
                    zzn().zzh();
                    this.zzy.zzF();
                    this.zzy.zzB();
                    zzd().zzc.zzb(this.zzc);
                    zzd().zze.zzb(null);
                }
                zzfb zzd6 = zzd();
                String zzj2 = zzA().zzj();
                zzd6.zzg();
                SharedPreferences.Editor edit2 = zzd6.zzd().edit();
                edit2.putString("gmp_app_id", zzj2);
                edit2.apply();
                zzfb zzd7 = zzd();
                String zzk2 = zzA().zzk();
                zzd7.zzg();
                SharedPreferences.Editor edit3 = zzd7.zzd().edit();
                edit3.putString("admob_app_id", zzk2);
                edit3.apply();
            }
            zzlf.zzb();
            if (this.zzk.zzn(null, zzdzVar) && !zzd().zzi().zzh()) {
                zzd().zze.zzb(null);
            }
            zzk().zzE(zzd().zze.zza());
            zzll.zzb();
            if (this.zzk.zzn(null, zzea.zzam)) {
                try {
                    zzl().zzs.zze.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                } catch (ClassNotFoundException unused) {
                    if (!TextUtils.isEmpty(zzd().zzo.zza())) {
                        zzau().zze().zza("Remote config removed with active feature rollouts");
                        zzd().zzo.zzb(null);
                    }
                }
            }
            if (!TextUtils.isEmpty(zzA().zzj()) || !TextUtils.isEmpty(zzA().zzk())) {
                boolean zzF = zzF();
                if (!zzd().zzk() && !this.zzk.zzr()) {
                    zzd().zzj(!zzF);
                }
                if (zzF) {
                    zzk().zzH();
                }
                zzh().zza.zza();
                zzy().zzv(new AtomicReference<>());
                zzy().zzA(zzd().zzr.zza());
            }
        } else if (zzF()) {
            if (!zzl().zzQ("android.permission.INTERNET")) {
                zzau().zzb().zza("App is missing INTERNET permission");
            }
            if (!zzl().zzQ("android.permission.ACCESS_NETWORK_STATE")) {
                zzau().zzb().zza("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!Wrappers.packageManager(this.zze).isCallerInstantApp() && !this.zzk.zzy()) {
                if (!zzkp.zzam(this.zze)) {
                    zzau().zzb().zza("AppMeasurementReceiver not registered/enabled");
                }
                if (!zzkp.zzP(this.zze, false)) {
                    zzau().zzb().zza("AppMeasurementService not registered/enabled");
                }
            }
            zzau().zzb().zza("Uploading is not possible. App measurement disabled");
        }
        zzd().zzi.zzb(true);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    @Pure
    public final zzz zzat() {
        return this.zzj;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    @Pure
    public final zzem zzau() {
        zzS(this.zzm);
        return this.zzm;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    @Pure
    public final zzfm zzav() {
        zzS(this.zzn);
        return this.zzn;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    @Pure
    public final Context zzax() {
        return this.zze;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    @Pure
    public final Clock zzay() {
        return this.zzr;
    }

    @Pure
    public final zzae zzc() {
        return this.zzk;
    }

    @Pure
    public final zzfb zzd() {
        zzQ(this.zzl);
        return this.zzl;
    }

    public final zzem zzf() {
        zzem zzemVar = this.zzm;
        if (zzemVar == null || !zzemVar.zzu()) {
            return null;
        }
        return this.zzm;
    }

    @Pure
    public final zzju zzh() {
        zzR(this.zzo);
        return this.zzo;
    }

    @SideEffectFree
    public final zzfe zzi() {
        return this.zzB;
    }

    @SideEffectFree
    final zzfm zzj() {
        return this.zzn;
    }

    @Pure
    public final zzhr zzk() {
        zzR(this.zzt);
        return this.zzt;
    }

    @Pure
    public final zzkp zzl() {
        zzQ(this.zzp);
        return this.zzp;
    }

    @Pure
    public final zzeh zzm() {
        zzQ(this.zzq);
        return this.zzq;
    }

    @Pure
    public final zzeg zzn() {
        zzR(this.zzx);
        return this.zzx;
    }

    @Pure
    public final zzhv zzo() {
        zzS(this.zzv);
        return this.zzv;
    }

    @Pure
    public final boolean zzq() {
        return TextUtils.isEmpty(this.zzf);
    }

    @Pure
    public final String zzr() {
        return this.zzf;
    }

    @Pure
    public final String zzs() {
        return this.zzg;
    }

    @Pure
    public final String zzt() {
        return this.zzh;
    }

    @Pure
    public final boolean zzu() {
        return this.zzi;
    }

    @Pure
    public final String zzv() {
        return this.zzw;
    }

    @Pure
    public final zzif zzx() {
        zzR(this.zzs);
        return this.zzs;
    }

    @Pure
    public final zzjf zzy() {
        zzR(this.zzy);
        return this.zzy;
    }

    @Pure
    public final zzam zzz() {
        zzS(this.zzz);
        return this.zzz;
    }
}
