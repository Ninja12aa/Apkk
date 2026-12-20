package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.InstantApps;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzlf;
import com.google.android.gms.internal.measurement.zzmg;
import com.google.android.gms.internal.measurement.zznq;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* loaded from: classes2.dex */
public final class zzee extends zzf {
    private String zza;
    private String zzb;
    private int zzc;
    private String zzd;
    private String zze;
    private long zzf;
    private final long zzg;
    private List<String> zzh;
    private int zzi;
    private String zzj;
    private String zzk;
    private String zzl;

    zzee(zzfp zzfpVar, long j10) {
        super(zzfpVar);
        this.zzg = j10;
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zze() {
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:0|1|(1:3)(6:86|87|(1:89)(2:104|(1:106))|90|91|(18:93|(1:95)(1:102)|97|98|5|(1:85)(1:9)|10|11|13|14|(1:16)|17|18|19|(1:21)(1:73)|22|23|(13:25|(1:27)(1:65)|28|(1:30)|31|(7:33|(1:35)|(3:37|(1:39)(1:42)|40)|43|(3:45|(1:47)(3:54|(3:57|(1:59)(1:60)|55)|61)|(2:49|50)(2:52|53))|62|(0)(0))|63|64|(0)|43|(0)|62|(0)(0))(7:66|(4:68|(1:70)(1:72)|71|64)|(0)|43|(0)|62|(0)(0))))|4|5|(1:7)|85|10|11|13|14|(0)|17|18|19|(0)(0)|22|23|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0198, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01eb, code lost:
    
        r13.zzs.zzau().zzb().zzc("Fetching Google App Id failed with exception. appId", com.google.android.gms.measurement.internal.zzem.zzl(r0), r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x015e A[Catch: IllegalStateException -> 0x0198, TRY_ENTER, TryCatch #3 {IllegalStateException -> 0x0198, blocks: (B:19:0x012e, B:22:0x0149, B:25:0x015e, B:28:0x017c, B:31:0x0189, B:33:0x0191, B:37:0x01cc, B:39:0x01e2, B:40:0x01e7, B:42:0x01e5, B:63:0x019a, B:64:0x019e, B:65:0x0178, B:66:0x01a1, B:68:0x01a7, B:71:0x01c5, B:72:0x01c1), top: B:18:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01cc A[Catch: IllegalStateException -> 0x0198, TryCatch #3 {IllegalStateException -> 0x0198, blocks: (B:19:0x012e, B:22:0x0149, B:25:0x015e, B:28:0x017c, B:31:0x0189, B:33:0x0191, B:37:0x01cc, B:39:0x01e2, B:40:0x01e7, B:42:0x01e5, B:63:0x019a, B:64:0x019e, B:65:0x0178, B:66:0x01a1, B:68:0x01a7, B:71:0x01c5, B:72:0x01c1), top: B:18:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a1 A[Catch: IllegalStateException -> 0x0198, TryCatch #3 {IllegalStateException -> 0x0198, blocks: (B:19:0x012e, B:22:0x0149, B:25:0x015e, B:28:0x017c, B:31:0x0189, B:33:0x0191, B:37:0x01cc, B:39:0x01e2, B:40:0x01e7, B:42:0x01e5, B:63:0x019a, B:64:0x019e, B:65:0x0178, B:66:0x01a1, B:68:0x01a7, B:71:0x01c5, B:72:0x01c1), top: B:18:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0111  */
    @Override // com.google.android.gms.measurement.internal.zzf
    @EnsuresNonNull({"appId", "appStore", "appName", "gmpAppId", "gaAppId"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void zzf() {
        String str;
        String str2;
        PackageInfo packageInfo;
        boolean z10;
        int zzG;
        zzek zzk;
        String str3;
        List<String> zzq;
        String zzb;
        String packageName = this.zzs.zzax().getPackageName();
        PackageManager packageManager = this.zzs.zzax().getPackageManager();
        int i10 = Integer.MIN_VALUE;
        String str4 = "unknown";
        String str5 = "Unknown";
        if (packageManager == null) {
            this.zzs.zzau().zzb().zzb("PackageManager is null, app identity information might be inaccurate. appId", zzem.zzl(packageName));
        } else {
            try {
                str4 = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                this.zzs.zzau().zzb().zzb("Error retrieving app installer package name. appId", zzem.zzl(packageName));
            }
            if (str4 == null) {
                str4 = "manual_install";
            } else if ("com.android.vending".equals(str4)) {
                str4 = "";
            }
            try {
                packageInfo = packageManager.getPackageInfo(this.zzs.zzax().getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused2) {
                str = "Unknown";
            }
            if (packageInfo != null) {
                CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                str2 = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                try {
                    str5 = packageInfo.versionName;
                    i10 = packageInfo.versionCode;
                } catch (PackageManager.NameNotFoundException unused3) {
                    str = str5;
                    str5 = str2;
                    this.zzs.zzau().zzb().zzc("Error retrieving package info. appId, appName", zzem.zzl(packageName), str5);
                    str2 = str5;
                    str5 = str;
                    this.zza = packageName;
                    this.zzd = str4;
                    this.zzb = str5;
                    this.zzc = i10;
                    this.zze = str2;
                    this.zzf = 0L;
                    if (TextUtils.isEmpty(this.zzs.zzr())) {
                    }
                    zzG = this.zzs.zzG();
                    zzem zzau = this.zzs.zzau();
                    switch (zzG) {
                    }
                    zzk.zza(str3);
                    this.zzj = "";
                    this.zzk = "";
                    this.zzl = "";
                    this.zzs.zzat();
                    if (z10) {
                    }
                    String zza = zzhx.zza(this.zzs.zzax(), "google_app_id", this.zzs.zzv());
                    this.zzj = true != TextUtils.isEmpty(zza) ? zza : "";
                    zzmg.zzb();
                    if (this.zzs.zzc().zzn(null, zzea.zzag)) {
                    }
                }
                this.zza = packageName;
                this.zzd = str4;
                this.zzb = str5;
                this.zzc = i10;
                this.zze = str2;
                this.zzf = 0L;
                z10 = TextUtils.isEmpty(this.zzs.zzr()) && "am".equals(this.zzs.zzs());
                zzG = this.zzs.zzG();
                zzem zzau2 = this.zzs.zzau();
                switch (zzG) {
                    case 0:
                        zzk = zzau2.zzk();
                        str3 = "App measurement collection enabled";
                        break;
                    case 1:
                        zzk = zzau2.zzi();
                        str3 = "App measurement deactivated via the manifest";
                        break;
                    case 2:
                        zzk = zzau2.zzk();
                        str3 = "App measurement deactivated via the init parameters";
                        break;
                    case 3:
                        zzk = zzau2.zzi();
                        str3 = "App measurement disabled by setAnalyticsCollectionEnabled(false)";
                        break;
                    case 4:
                        zzk = zzau2.zzi();
                        str3 = "App measurement disabled via the manifest";
                        break;
                    case 5:
                        zzk = zzau2.zzk();
                        str3 = "App measurement disabled via the init parameters";
                        break;
                    case 6:
                        zzk = zzau2.zzh();
                        str3 = "App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics";
                        break;
                    case 7:
                        zzk = zzau2.zzi();
                        str3 = "App measurement disabled via the global data collection setting";
                        break;
                    default:
                        zzk = zzau2.zzi();
                        str3 = "App measurement disabled due to denied storage consent";
                        break;
                }
                zzk.zza(str3);
                this.zzj = "";
                this.zzk = "";
                this.zzl = "";
                this.zzs.zzat();
                if (z10) {
                    this.zzk = this.zzs.zzr();
                }
                String zza2 = zzhx.zza(this.zzs.zzax(), "google_app_id", this.zzs.zzv());
                this.zzj = true != TextUtils.isEmpty(zza2) ? zza2 : "";
                zzmg.zzb();
                if (this.zzs.zzc().zzn(null, zzea.zzag)) {
                    Context zzax = this.zzs.zzax();
                    String zzv = this.zzs.zzv();
                    Preconditions.checkNotNull(zzax);
                    Resources resources = zzax.getResources();
                    if (TextUtils.isEmpty(zzv)) {
                        zzv = zzfh.zza(zzax);
                    }
                    String zzb2 = zzfh.zzb("ga_app_id", resources, zzv);
                    this.zzl = true != TextUtils.isEmpty(zzb2) ? zzb2 : "";
                    if (TextUtils.isEmpty(zza2)) {
                        if (!TextUtils.isEmpty(zzb2)) {
                        }
                        if (zzG == 0) {
                            this.zzs.zzau().zzk().zzc("App measurement enabled for app package, google app id", this.zza, TextUtils.isEmpty(this.zzj) ? this.zzk : this.zzj);
                        }
                        this.zzh = null;
                        this.zzs.zzat();
                        zzq = this.zzs.zzc().zzq("analytics.safelisted_events");
                        if (zzq != null) {
                            if (zzq.size() == 0) {
                                this.zzs.zzau().zzh().zza("Safelisted event list is empty. Ignoring");
                            } else {
                                Iterator<String> it = zzq.iterator();
                                while (it.hasNext()) {
                                    if (!this.zzs.zzl().zzk("safelisted event", it.next())) {
                                    }
                                }
                            }
                            if (packageManager == null) {
                                this.zzi = InstantApps.isInstantApp(this.zzs.zzax()) ? 1 : 0;
                                return;
                            } else {
                                this.zzi = 0;
                                return;
                            }
                        }
                        this.zzh = zzq;
                        if (packageManager == null) {
                        }
                    }
                    zzb = zzfh.zzb("admob_app_id", resources, zzv);
                    this.zzk = zzb;
                    if (zzG == 0) {
                    }
                    this.zzh = null;
                    this.zzs.zzat();
                    zzq = this.zzs.zzc().zzq("analytics.safelisted_events");
                    if (zzq != null) {
                    }
                    this.zzh = zzq;
                    if (packageManager == null) {
                    }
                } else {
                    if (!TextUtils.isEmpty(zza2)) {
                        Context zzax2 = this.zzs.zzax();
                        String zzv2 = this.zzs.zzv();
                        Preconditions.checkNotNull(zzax2);
                        Resources resources2 = zzax2.getResources();
                        if (TextUtils.isEmpty(zzv2)) {
                            zzv2 = zzfh.zza(zzax2);
                        }
                        zzb = zzfh.zzb("admob_app_id", resources2, zzv2);
                        this.zzk = zzb;
                    }
                    if (zzG == 0) {
                    }
                    this.zzh = null;
                    this.zzs.zzat();
                    zzq = this.zzs.zzc().zzq("analytics.safelisted_events");
                    if (zzq != null) {
                    }
                    this.zzh = zzq;
                    if (packageManager == null) {
                    }
                }
            }
        }
        str2 = "Unknown";
        this.zza = packageName;
        this.zzd = str4;
        this.zzb = str5;
        this.zzc = i10;
        this.zze = str2;
        this.zzf = 0L;
        if (TextUtils.isEmpty(this.zzs.zzr())) {
        }
        zzG = this.zzs.zzG();
        zzem zzau22 = this.zzs.zzau();
        switch (zzG) {
        }
        zzk.zza(str3);
        this.zzj = "";
        this.zzk = "";
        this.zzl = "";
        this.zzs.zzat();
        if (z10) {
        }
        String zza22 = zzhx.zza(this.zzs.zzax(), "google_app_id", this.zzs.zzv());
        this.zzj = true != TextUtils.isEmpty(zza22) ? zza22 : "";
        zzmg.zzb();
        if (this.zzs.zzc().zzn(null, zzea.zzag)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final zzp zzh(String str) {
        String str2;
        Class<?> loadClass;
        zzek zzf;
        String str3;
        Object invoke;
        long zza;
        String str4;
        long min;
        zzg();
        String zzi = zzi();
        String zzj = zzj();
        zzb();
        String str5 = this.zzb;
        zzb();
        long j10 = this.zzc;
        zzb();
        Preconditions.checkNotNull(this.zzd);
        String str6 = this.zzd;
        this.zzs.zzc().zzf();
        zzb();
        zzg();
        long j11 = this.zzf;
        if (j11 == 0) {
            zzkp zzl = this.zzs.zzl();
            Context zzax = this.zzs.zzax();
            String packageName = this.zzs.zzax().getPackageName();
            zzl.zzg();
            Preconditions.checkNotNull(zzax);
            Preconditions.checkNotEmpty(packageName);
            PackageManager packageManager = zzax.getPackageManager();
            MessageDigest zzN = zzkp.zzN();
            long j12 = -1;
            if (zzN == null) {
                zzl.zzs.zzau().zzb().zza("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                        if (zzl.zzW(zzax, packageName)) {
                            j12 = 0;
                        } else {
                            Signature[] signatureArr = Wrappers.packageManager(zzax).getPackageInfo(zzl.zzs.zzax().getPackageName(), 64).signatures;
                            if (signatureArr == null || signatureArr.length <= 0) {
                                zzl.zzs.zzau().zze().zza("Could not get signatures");
                            } else {
                                j12 = zzkp.zzO(zzN.digest(signatureArr[0].toByteArray()));
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e10) {
                        zzl.zzs.zzau().zzb().zzb("Package name not found", e10);
                    }
                }
                j11 = 0;
                this.zzf = j11;
            }
            j11 = j12;
            this.zzf = j11;
        }
        long j13 = j11;
        boolean zzF = this.zzs.zzF();
        boolean z10 = !this.zzs.zzd().zzk;
        zzg();
        if (this.zzs.zzF()) {
            zznq.zzb();
            if (this.zzs.zzc().zzn(null, zzea.zzai)) {
                this.zzs.zzau().zzk().zza("Disabled IID for tests.");
            } else {
                try {
                    loadClass = this.zzs.zzax().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                } catch (ClassNotFoundException unused) {
                }
                if (loadClass != null) {
                    try {
                        invoke = loadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, this.zzs.zzax());
                    } catch (Exception unused2) {
                        zzf = this.zzs.zzau().zzf();
                        str3 = "Failed to obtain Firebase Analytics instance";
                    }
                    if (invoke != null) {
                        try {
                            str2 = (String) loadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(invoke, new Object[0]);
                        } catch (Exception unused3) {
                            zzf = this.zzs.zzau().zzh();
                            str3 = "Failed to retrieve Firebase Instance Id";
                            zzf.zza(str3);
                            str2 = null;
                            zzfp zzfpVar = this.zzs;
                            zza = zzfpVar.zzd().zzc.zza();
                            if (zza != 0) {
                            }
                            zzb();
                            int i10 = this.zzi;
                            boolean zzs = this.zzs.zzc().zzs();
                            zzfb zzd = this.zzs.zzd();
                            zzd.zzg();
                            boolean z11 = zzd.zzd().getBoolean("deferred_analytics_collection", false);
                            zzb();
                            String str7 = this.zzk;
                            if (this.zzs.zzc().zzp("google_analytics_default_allow_ad_personalization_signals") != null) {
                            }
                            long j14 = this.zzg;
                            List<String> list = this.zzh;
                            zzmg.zzb();
                            if (!this.zzs.zzc().zzn(null, zzea.zzag)) {
                            }
                            zzlf.zzb();
                            return new zzp(str4, zzj, str5, j10, str6, 39065L, j13, str, zzF, z10, str2, 0L, min, i10, zzs, z11, str7, r25, j14, list, r29, !this.zzs.zzc().zzn(null, zzea.zzau) ? this.zzs.zzd().zzi().zzd() : "");
                        }
                        zzfp zzfpVar2 = this.zzs;
                        zza = zzfpVar2.zzd().zzc.zza();
                        if (zza != 0) {
                            str4 = zzi;
                            min = zzfpVar2.zzc;
                        } else {
                            str4 = zzi;
                            min = Math.min(zzfpVar2.zzc, zza);
                        }
                        zzb();
                        int i102 = this.zzi;
                        boolean zzs2 = this.zzs.zzc().zzs();
                        zzfb zzd2 = this.zzs.zzd();
                        zzd2.zzg();
                        boolean z112 = zzd2.zzd().getBoolean("deferred_analytics_collection", false);
                        zzb();
                        String str72 = this.zzk;
                        Boolean valueOf = this.zzs.zzc().zzp("google_analytics_default_allow_ad_personalization_signals") != null ? null : Boolean.valueOf(!r2.booleanValue());
                        long j142 = this.zzg;
                        List<String> list2 = this.zzh;
                        zzmg.zzb();
                        String zzl2 = !this.zzs.zzc().zzn(null, zzea.zzag) ? zzl() : null;
                        zzlf.zzb();
                        return new zzp(str4, zzj, str5, j10, str6, 39065L, j13, str, zzF, z10, str2, 0L, min, i102, zzs2, z112, str72, valueOf, j142, list2, zzl2, !this.zzs.zzc().zzn(null, zzea.zzau) ? this.zzs.zzd().zzi().zzd() : "");
                    }
                    str2 = null;
                    zzfp zzfpVar22 = this.zzs;
                    zza = zzfpVar22.zzd().zzc.zza();
                    if (zza != 0) {
                    }
                    zzb();
                    int i1022 = this.zzi;
                    boolean zzs22 = this.zzs.zzc().zzs();
                    zzfb zzd22 = this.zzs.zzd();
                    zzd22.zzg();
                    boolean z1122 = zzd22.zzd().getBoolean("deferred_analytics_collection", false);
                    zzb();
                    String str722 = this.zzk;
                    if (this.zzs.zzc().zzp("google_analytics_default_allow_ad_personalization_signals") != null) {
                    }
                    long j1422 = this.zzg;
                    List<String> list22 = this.zzh;
                    zzmg.zzb();
                    if (!this.zzs.zzc().zzn(null, zzea.zzag)) {
                    }
                    zzlf.zzb();
                    return new zzp(str4, zzj, str5, j10, str6, 39065L, j13, str, zzF, z10, str2, 0L, min, i1022, zzs22, z1122, str722, valueOf, j1422, list22, zzl2, !this.zzs.zzc().zzn(null, zzea.zzau) ? this.zzs.zzd().zzi().zzd() : "");
                }
            }
        }
        str2 = null;
        zzfp zzfpVar222 = this.zzs;
        zza = zzfpVar222.zzd().zzc.zza();
        if (zza != 0) {
        }
        zzb();
        int i10222 = this.zzi;
        boolean zzs222 = this.zzs.zzc().zzs();
        zzfb zzd222 = this.zzs.zzd();
        zzd222.zzg();
        boolean z11222 = zzd222.zzd().getBoolean("deferred_analytics_collection", false);
        zzb();
        String str7222 = this.zzk;
        if (this.zzs.zzc().zzp("google_analytics_default_allow_ad_personalization_signals") != null) {
        }
        long j14222 = this.zzg;
        List<String> list222 = this.zzh;
        zzmg.zzb();
        if (!this.zzs.zzc().zzn(null, zzea.zzag)) {
        }
        zzlf.zzb();
        return new zzp(str4, zzj, str5, j10, str6, 39065L, j13, str, zzF, z10, str2, 0L, min, i10222, zzs222, z11222, str7222, valueOf, j14222, list222, zzl2, !this.zzs.zzc().zzn(null, zzea.zzau) ? this.zzs.zzd().zzi().zzd() : "");
    }

    final String zzi() {
        zzb();
        Preconditions.checkNotNull(this.zza);
        return this.zza;
    }

    final String zzj() {
        zzb();
        Preconditions.checkNotNull(this.zzj);
        return this.zzj;
    }

    final String zzk() {
        zzb();
        return this.zzk;
    }

    final String zzl() {
        zzb();
        Preconditions.checkNotNull(this.zzl);
        return this.zzl;
    }

    final int zzm() {
        zzb();
        return this.zzc;
    }

    final int zzn() {
        zzb();
        return this.zzi;
    }

    final List<String> zzo() {
        return this.zzh;
    }
}
