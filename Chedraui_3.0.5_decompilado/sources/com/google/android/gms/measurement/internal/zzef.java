package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.core.os.EnvironmentCompat;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.InstantApps;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzoz;
import com.google.android.gms.internal.measurement.zzpf;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.1 */
/* loaded from: classes2.dex */
public final class zzef extends zzf {
    private String zza;
    private String zzb;
    private int zzc;
    private String zzd;
    private String zze;
    private long zzf;
    private final long zzg;
    private List zzh;
    private String zzi;
    private int zzj;
    private String zzk;
    private String zzl;
    private String zzm;
    private long zzn;
    private String zzo;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzef(zzfy zzfyVar, long j) {
        super(zzfyVar);
        this.zzn = 0L;
        this.zzo = null;
        this.zzg = j;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:1|(1:3)(6:65|66|(1:68)(2:83|(1:85))|69|70|(20:72|(1:74)(1:81)|76|77|5|(1:64)(1:9)|10|11|13|(1:15)|16|17|(1:19)|20|(3:22|(1:24)(1:26)|25)|(3:28|(1:30)(1:33)|31)|34|(3:36|(1:38)(3:45|(3:48|(1:50)(1:51)|46)|52)|(2:40|41)(2:43|44))|53|(0)(0)))|4|5|(1:7)|64|10|11|13|(0)|16|17|(0)|20|(0)|(0)|34|(0)|53|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01db, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01dc, code lost:
    
        r11.zzs.zzay().zzd().zzc("Fetching Google App Id failed with exception. appId", com.google.android.gms.measurement.internal.zzeo.zzn(r0), r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0194 A[Catch: IllegalStateException -> 0x01db, TryCatch #3 {IllegalStateException -> 0x01db, blocks: (B:17:0x0173, B:20:0x018c, B:22:0x0194, B:25:0x01b2, B:26:0x01ae, B:28:0x01bc, B:30:0x01d2, B:31:0x01d7, B:33:0x01d5), top: B:16:0x0173 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01bc A[Catch: IllegalStateException -> 0x01db, TryCatch #3 {IllegalStateException -> 0x01db, blocks: (B:17:0x0173, B:20:0x018c, B:22:0x0194, B:25:0x01b2, B:26:0x01ae, B:28:0x01bc, B:30:0x01d2, B:31:0x01d7, B:33:0x01d5), top: B:16:0x0173 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00b6  */
    @Override // com.google.android.gms.measurement.internal.zzf
    @EnsuresNonNull({"appId", "appStore", "appName", "gmpAppId", "gaAppId"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void zzd() {
        String str;
        String str2;
        PackageInfo packageInfo;
        boolean z;
        int zza;
        List zzp;
        String zzc;
        String packageName = this.zzs.zzau().getPackageName();
        PackageManager packageManager = this.zzs.zzau().getPackageManager();
        String str3 = "Unknown";
        int i = Integer.MIN_VALUE;
        String str4 = EnvironmentCompat.MEDIA_UNKNOWN;
        if (packageManager == null) {
            this.zzs.zzay().zzd().zzb("PackageManager is null, app identity information might be inaccurate. appId", zzeo.zzn(packageName));
        } else {
            try {
                str4 = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                this.zzs.zzay().zzd().zzb("Error retrieving app installer package name. appId", zzeo.zzn(packageName));
            }
            if (str4 == null) {
                str4 = "manual_install";
            } else if ("com.android.vending".equals(str4)) {
                str4 = "";
            }
            try {
                packageInfo = packageManager.getPackageInfo(this.zzs.zzau().getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused2) {
                str = "Unknown";
            }
            if (packageInfo != null) {
                CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                str2 = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                try {
                    str3 = packageInfo.versionName;
                    i = packageInfo.versionCode;
                } catch (PackageManager.NameNotFoundException unused3) {
                    str = str3;
                    str3 = str2;
                    this.zzs.zzay().zzd().zzc("Error retrieving package info. appId, appName", zzeo.zzn(packageName), str3);
                    str2 = str3;
                    str3 = str;
                    this.zza = packageName;
                    this.zzd = str4;
                    this.zzb = str3;
                    this.zzc = i;
                    this.zze = str2;
                    this.zzf = 0L;
                    if (TextUtils.isEmpty(this.zzs.zzw())) {
                    }
                    zza = this.zzs.zza();
                    switch (zza) {
                    }
                    this.zzk = "";
                    this.zzl = "";
                    this.zzs.zzaw();
                    if (z) {
                    }
                    zzc = zzij.zzc(this.zzs.zzau(), "google_app_id", this.zzs.zzz());
                    this.zzk = true != TextUtils.isEmpty(zzc) ? zzc : "";
                    if (!TextUtils.isEmpty(zzc)) {
                    }
                    if (zza == 0) {
                    }
                    this.zzh = null;
                    this.zzs.zzaw();
                    zzp = this.zzs.zzf().zzp("analytics.safelisted_events");
                    if (zzp != null) {
                    }
                    this.zzh = zzp;
                    if (packageManager == null) {
                    }
                }
                this.zza = packageName;
                this.zzd = str4;
                this.zzb = str3;
                this.zzc = i;
                this.zze = str2;
                this.zzf = 0L;
                z = TextUtils.isEmpty(this.zzs.zzw()) && "am".equals(this.zzs.zzx());
                zza = this.zzs.zza();
                switch (zza) {
                    case 0:
                        this.zzs.zzay().zzj().zza("App measurement collection enabled");
                        break;
                    case 1:
                        this.zzs.zzay().zzi().zza("App measurement deactivated via the manifest");
                        break;
                    case 2:
                        this.zzs.zzay().zzj().zza("App measurement deactivated via the init parameters");
                        break;
                    case 3:
                        this.zzs.zzay().zzi().zza("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                        break;
                    case 4:
                        this.zzs.zzay().zzi().zza("App measurement disabled via the manifest");
                        break;
                    case 5:
                        this.zzs.zzay().zzj().zza("App measurement disabled via the init parameters");
                        break;
                    case 6:
                        this.zzs.zzay().zzl().zza("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                        break;
                    case 7:
                        this.zzs.zzay().zzi().zza("App measurement disabled via the global data collection setting");
                        break;
                    default:
                        this.zzs.zzay().zzi().zza("App measurement disabled due to denied storage consent");
                        break;
                }
                this.zzk = "";
                this.zzl = "";
                this.zzs.zzaw();
                if (z) {
                    this.zzl = this.zzs.zzw();
                }
                zzc = zzij.zzc(this.zzs.zzau(), "google_app_id", this.zzs.zzz());
                this.zzk = true != TextUtils.isEmpty(zzc) ? zzc : "";
                if (!TextUtils.isEmpty(zzc)) {
                    Context zzau = this.zzs.zzau();
                    String zzz = this.zzs.zzz();
                    Preconditions.checkNotNull(zzau);
                    Resources resources = zzau.getResources();
                    if (TextUtils.isEmpty(zzz)) {
                        zzz = zzfq.zza(zzau);
                    }
                    this.zzl = zzfq.zzb("admob_app_id", resources, zzz);
                }
                if (zza == 0) {
                    this.zzs.zzay().zzj().zzc("App measurement enabled for app package, google app id", this.zza, TextUtils.isEmpty(this.zzk) ? this.zzl : this.zzk);
                }
                this.zzh = null;
                this.zzs.zzaw();
                zzp = this.zzs.zzf().zzp("analytics.safelisted_events");
                if (zzp != null) {
                    if (zzp.isEmpty()) {
                        this.zzs.zzay().zzl().zza("Safelisted event list is empty. Ignoring");
                    } else {
                        Iterator it = zzp.iterator();
                        while (it.hasNext()) {
                            if (!this.zzs.zzv().zzab("safelisted event", (String) it.next())) {
                            }
                        }
                    }
                    if (packageManager == null) {
                        this.zzj = InstantApps.isInstantApp(this.zzs.zzau()) ? 1 : 0;
                        return;
                    } else {
                        this.zzj = 0;
                        return;
                    }
                }
                this.zzh = zzp;
                if (packageManager == null) {
                }
            }
        }
        str2 = "Unknown";
        this.zza = packageName;
        this.zzd = str4;
        this.zzb = str3;
        this.zzc = i;
        this.zze = str2;
        this.zzf = 0L;
        if (TextUtils.isEmpty(this.zzs.zzw())) {
        }
        zza = this.zzs.zza();
        switch (zza) {
        }
        this.zzk = "";
        this.zzl = "";
        this.zzs.zzaw();
        if (z) {
        }
        zzc = zzij.zzc(this.zzs.zzau(), "google_app_id", this.zzs.zzz());
        this.zzk = true != TextUtils.isEmpty(zzc) ? zzc : "";
        if (!TextUtils.isEmpty(zzc)) {
        }
        if (zza == 0) {
        }
        this.zzh = null;
        this.zzs.zzaw();
        zzp = this.zzs.zzf().zzp("analytics.safelisted_events");
        if (zzp != null) {
        }
        this.zzh = zzp;
        if (packageManager == null) {
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zzf() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzh() {
        zza();
        return this.zzj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzi() {
        zza();
        return this.zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0194  */
    /* JADX WARN: Type inference failed for: r9v38, types: [com.google.android.gms.measurement.internal.zzgr, com.google.android.gms.measurement.internal.zzlh] */
    /* JADX WARN: Type inference failed for: r9v39, types: [com.google.android.gms.measurement.internal.zzgr] */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v48 */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzq zzj(String str) {
        String str2;
        Class<?> loadClass;
        Object invoke;
        long zza;
        String str3;
        long min;
        String str4;
        long j;
        String str5;
        String str6;
        zzg();
        String zzl = zzl();
        String zzm = zzm();
        zza();
        String str7 = this.zzb;
        zza();
        long j2 = this.zzc;
        zza();
        Preconditions.checkNotNull(this.zzd);
        String str8 = this.zzd;
        this.zzs.zzf().zzh();
        zza();
        zzg();
        long j3 = this.zzf;
        if (j3 == 0) {
            ?? zzv = this.zzs.zzv();
            Context zzau = this.zzs.zzau();
            String packageName = this.zzs.zzau().getPackageName();
            zzv.zzg();
            Preconditions.checkNotNull(zzau);
            Preconditions.checkNotEmpty(packageName);
            PackageManager packageManager = zzau.getPackageManager();
            MessageDigest zzF = zzlh.zzF();
            long j4 = -1;
            if (zzF == null) {
                zzv.zzs.zzay().zzd().zza("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                        if (zzv.zzag(zzau, packageName)) {
                            j4 = 0;
                            zzv = zzv;
                        } else {
                            PackageInfo packageInfo = Wrappers.packageManager(zzau).getPackageInfo(zzv.zzs.zzau().getPackageName(), 64);
                            if (packageInfo.signatures == null || packageInfo.signatures.length <= 0) {
                                zzv.zzs.zzay().zzk().zza("Could not get signatures");
                                zzv = zzv;
                            } else {
                                long zzp = zzlh.zzp(zzF.digest(packageInfo.signatures[0].toByteArray()));
                                j4 = zzp;
                                zzv = zzp;
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        zzv.zzs.zzay().zzd().zzb("Package name not found", e);
                    }
                }
                j3 = 0;
                this.zzf = j3;
            }
            j3 = j4;
            this.zzf = j3;
        }
        long j5 = j3;
        boolean zzJ = this.zzs.zzJ();
        boolean z = !this.zzs.zzm().zzk;
        zzg();
        if (this.zzs.zzJ()) {
            zzpf.zzc();
            if (!this.zzs.zzf().zzs(null, zzeb.zzaa)) {
                try {
                    loadClass = this.zzs.zzau().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                } catch (ClassNotFoundException unused) {
                }
                if (loadClass != null) {
                    try {
                        invoke = loadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, this.zzs.zzau());
                    } catch (Exception unused2) {
                        this.zzs.zzay().zzm().zza("Failed to obtain Firebase Analytics instance");
                    }
                    if (invoke != null) {
                        try {
                            str2 = (String) loadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(invoke, new Object[0]);
                        } catch (Exception unused3) {
                            this.zzs.zzay().zzl().zza("Failed to retrieve Firebase Instance Id");
                        }
                        zzfy zzfyVar = this.zzs;
                        zza = zzfyVar.zzm().zzc.zza();
                        if (zza == 0) {
                            str3 = zzl;
                            min = zzfyVar.zzc;
                        } else {
                            str3 = zzl;
                            min = Math.min(zzfyVar.zzc, zza);
                        }
                        zza();
                        int i = this.zzj;
                        boolean zzr = this.zzs.zzf().zzr();
                        zzfd zzm2 = this.zzs.zzm();
                        zzm2.zzg();
                        boolean z2 = zzm2.zza().getBoolean("deferred_analytics_collection", false);
                        zza();
                        String str9 = this.zzl;
                        Boolean valueOf = this.zzs.zzf().zzk("google_analytics_default_allow_ad_personalization_signals") == null ? null : Boolean.valueOf(!r2.booleanValue());
                        long j6 = this.zzg;
                        List list = this.zzh;
                        String zzh = this.zzs.zzm().zzc().zzh();
                        if (this.zzi == null) {
                            str4 = str9;
                            j = j6;
                            if (this.zzs.zzf().zzs(null, zzeb.zzax)) {
                                this.zzi = this.zzs.zzv().zzC();
                            } else {
                                this.zzi = "";
                            }
                        } else {
                            str4 = str9;
                            j = j6;
                        }
                        String str10 = this.zzi;
                        zzoz.zzc();
                        if (this.zzs.zzf().zzs(null, zzeb.zzas)) {
                            zzg();
                            if (this.zzn == 0) {
                                str5 = str10;
                            } else {
                                str5 = str10;
                                long currentTimeMillis = this.zzs.zzav().currentTimeMillis() - this.zzn;
                                if (this.zzm != null && currentTimeMillis > 86400000 && this.zzo == null) {
                                    zzo();
                                }
                            }
                            if (this.zzm == null) {
                                zzo();
                            }
                            str6 = this.zzm;
                        } else {
                            str5 = str10;
                            str6 = null;
                        }
                        return new zzq(str3, zzm, str7, j2, str8, 73000L, j5, str, zzJ, z, str2, 0L, min, i, zzr, z2, str4, valueOf, j, list, (String) null, zzh, str5, str6);
                    }
                    str2 = null;
                    zzfy zzfyVar2 = this.zzs;
                    zza = zzfyVar2.zzm().zzc.zza();
                    if (zza == 0) {
                    }
                    zza();
                    int i2 = this.zzj;
                    boolean zzr2 = this.zzs.zzf().zzr();
                    zzfd zzm22 = this.zzs.zzm();
                    zzm22.zzg();
                    boolean z22 = zzm22.zza().getBoolean("deferred_analytics_collection", false);
                    zza();
                    String str92 = this.zzl;
                    if (this.zzs.zzf().zzk("google_analytics_default_allow_ad_personalization_signals") == null) {
                    }
                    long j62 = this.zzg;
                    List list2 = this.zzh;
                    String zzh2 = this.zzs.zzm().zzc().zzh();
                    if (this.zzi == null) {
                    }
                    String str102 = this.zzi;
                    zzoz.zzc();
                    if (this.zzs.zzf().zzs(null, zzeb.zzas)) {
                    }
                    return new zzq(str3, zzm, str7, j2, str8, 73000L, j5, str, zzJ, z, str2, 0L, min, i2, zzr2, z22, str4, valueOf, j, list2, (String) null, zzh2, str5, str6);
                }
            } else {
                this.zzs.zzay().zzj().zza("Disabled IID for tests.");
            }
        }
        str2 = null;
        zzfy zzfyVar22 = this.zzs;
        zza = zzfyVar22.zzm().zzc.zza();
        if (zza == 0) {
        }
        zza();
        int i22 = this.zzj;
        boolean zzr22 = this.zzs.zzf().zzr();
        zzfd zzm222 = this.zzs.zzm();
        zzm222.zzg();
        boolean z222 = zzm222.zza().getBoolean("deferred_analytics_collection", false);
        zza();
        String str922 = this.zzl;
        if (this.zzs.zzf().zzk("google_analytics_default_allow_ad_personalization_signals") == null) {
        }
        long j622 = this.zzg;
        List list22 = this.zzh;
        String zzh22 = this.zzs.zzm().zzc().zzh();
        if (this.zzi == null) {
        }
        String str1022 = this.zzi;
        zzoz.zzc();
        if (this.zzs.zzf().zzs(null, zzeb.zzas)) {
        }
        return new zzq(str3, zzm, str7, j2, str8, 73000L, j5, str, zzJ, z, str2, 0L, min, i22, zzr22, z222, str4, valueOf, j, list22, (String) null, zzh22, str5, str6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzk() {
        zza();
        return this.zzl;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzl() {
        zza();
        Preconditions.checkNotNull(this.zza);
        return this.zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzm() {
        zzg();
        zza();
        Preconditions.checkNotNull(this.zzk);
        return this.zzk;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List zzn() {
        return this.zzh;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzo() {
        String format;
        zzg();
        if (!this.zzs.zzm().zzc().zzi(zzah.ANALYTICS_STORAGE)) {
            this.zzs.zzay().zzc().zza("Analytics Storage consent is not granted");
            format = null;
        } else {
            byte[] bArr = new byte[16];
            this.zzs.zzv().zzG().nextBytes(bArr);
            format = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        }
        zzem zzc = this.zzs.zzay().zzc();
        Object[] objArr = new Object[1];
        objArr[0] = format == null ? "null" : "not null";
        zzc.zza(String.format("Resetting session stitching token to %s", objArr));
        this.zzm = format;
        this.zzn = this.zzs.zzav().currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzp(String str) {
        String str2 = this.zzo;
        boolean z = false;
        if (str2 != null && !str2.equals(str)) {
            z = true;
        }
        this.zzo = str;
        return z;
    }
}
