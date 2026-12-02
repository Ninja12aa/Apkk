package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.facebook.internal.AnalyticsEvents;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.wrappers.InstantApps;
import com.google.android.gms.internal.measurement.zzpn;
import com.google.android.gms.internal.measurement.zzpz;
import com.google.android.gms.measurement.internal.zzje;
import com.huawei.hms.mlsdk.common.MLApplicationSetting;
import com.huawei.location.lite.common.config.ConfigManager;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.dataflow.qual.Pure;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes2.dex */
public final class zzgg extends zzh {
    private String zza;
    private String zzb;
    private int zzc;
    private String zzd;
    private long zze;
    private long zzf;
    private List<String> zzg;
    private String zzh;
    private int zzi;
    private String zzj;
    private String zzk;
    private String zzl;
    private long zzm;
    private String zzn;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzaa() {
        zzu();
        return this.zzi;
    }

    @Override // com.google.android.gms.measurement.internal.zzh
    protected final boolean zzz() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzab() {
        zzu();
        return this.zzc;
    }

    @Override // com.google.android.gms.measurement.internal.zzja, com.google.android.gms.measurement.internal.zzjc
    @Pure
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzja, com.google.android.gms.measurement.internal.zzjc
    @Pure
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzb zzc() {
        return super.zzc();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzo zza(String str) {
        long min;
        List<String> list;
        String str2;
        long j;
        long j2;
        boolean z;
        boolean z2;
        String str3;
        int i;
        zzt();
        String zzad = zzad();
        String zzae = zzae();
        zzu();
        String str4 = this.zzb;
        long zzab = zzab();
        zzu();
        Preconditions.checkNotNull(this.zzd);
        String str5 = this.zzd;
        zzu();
        zzt();
        if (this.zze == 0) {
            this.zze = this.zzu.zzt().zza(zza(), zza().getPackageName());
        }
        long j3 = this.zze;
        boolean zzac = this.zzu.zzac();
        boolean z3 = !zzk().zzm;
        zzt();
        String zzah = !this.zzu.zzac() ? null : zzah();
        zzhy zzhyVar = this.zzu;
        long zza = zzhyVar.zzn().zzc.zza();
        if (zza == 0) {
            min = zzhyVar.zza;
        } else {
            min = Math.min(zzhyVar.zza, zza);
        }
        long j4 = min;
        int zzaa = zzaa();
        boolean zzv = zze().zzv();
        zzha zzk = zzk();
        zzk.zzt();
        boolean z4 = zzk.zzg().getBoolean("deferred_analytics_collection", false);
        String zzac2 = zzac();
        Boolean valueOf = zze().zze("google_analytics_default_allow_ad_personalization_signals") == null ? null : Boolean.valueOf(!r1.booleanValue());
        long j5 = this.zzf;
        List<String> list2 = this.zzg;
        String zzf = zzk().zzo().zzf();
        if (this.zzh == null) {
            this.zzh = zzq().zzp();
        }
        String str6 = this.zzh;
        if (com.google.android.gms.internal.measurement.zznm.zza()) {
            list = list2;
            str2 = str6;
            if (zze().zza(zzbh.zzcx) && !zzk().zzo().zza(zzje.zza.ANALYTICS_STORAGE)) {
                j = j5;
                z = zzac;
                z2 = z3;
                j2 = 0;
                str3 = null;
                Boolean zze = zze().zze("google_analytics_sgtm_upload_enabled");
                boolean booleanValue = zze != null ? false : zze.booleanValue();
                long zzc = zzq().zzc(zzad());
                int zza2 = zzk().zzo().zza();
                String zzf2 = zzk().zzn().zzf();
                if (zzpn.zza() || !zze().zza(zzbh.zzci)) {
                    i = 0;
                } else {
                    zzq();
                    i = zzos.zzc();
                }
                return new zzo(zzad, zzae, str4, zzab, str5, 106000L, j3, str, z, z2, zzah, 0L, j4, zzaa, zzv, z4, zzac2, valueOf, j, list, (String) null, zzf, str2, str3, booleanValue, zzc, zza2, zzf2, i, (zzpn.zza() || !zze().zza(zzbh.zzci)) ? j2 : zzq().zzm(), zze().zzu(), new zzf(zze().zzc("google_analytics_default_allow_ad_personalization_signals", true)).zzb());
            }
        } else {
            list = list2;
            str2 = str6;
        }
        zzt();
        j = j5;
        j2 = 0;
        if (this.zzm != 0) {
            z = zzac;
            z2 = z3;
            long currentTimeMillis = zzb().currentTimeMillis() - this.zzm;
            if (this.zzl != null && currentTimeMillis > ConfigManager.EXPIRED_TIME && this.zzn == null) {
                zzag();
            }
        } else {
            z = zzac;
            z2 = z3;
        }
        if (this.zzl == null) {
            zzag();
        }
        str3 = this.zzl;
        Boolean zze2 = zze().zze("google_analytics_sgtm_upload_enabled");
        if (zze2 != null) {
        }
        long zzc2 = zzq().zzc(zzad());
        int zza22 = zzk().zzo().zza();
        String zzf22 = zzk().zzn().zzf();
        if (zzpn.zza()) {
        }
        i = 0;
        return new zzo(zzad, zzae, str4, zzab, str5, 106000L, j3, str, z, z2, zzah, 0L, j4, zzaa, zzv, z4, zzac2, valueOf, j, list, (String) null, zzf, str2, str3, booleanValue, zzc2, zza22, zzf22, i, (zzpn.zza() || !zze().zza(zzbh.zzci)) ? j2 : zzq().zzm(), zze().zzu(), new zzf(zze().zzc("google_analytics_default_allow_ad_personalization_signals", true)).zzb());
    }

    @Override // com.google.android.gms.measurement.internal.zzja, com.google.android.gms.measurement.internal.zzjc
    @Pure
    public final /* bridge */ /* synthetic */ zzab zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @Pure
    public final /* bridge */ /* synthetic */ zzag zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @Pure
    public final /* bridge */ /* synthetic */ zzaz zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzgg zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzgf zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @Pure
    public final /* bridge */ /* synthetic */ zzgh zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzja, com.google.android.gms.measurement.internal.zzjc
    @Pure
    public final /* bridge */ /* synthetic */ zzgo zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @Pure
    public final /* bridge */ /* synthetic */ zzha zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzja, com.google.android.gms.measurement.internal.zzjc
    @Pure
    public final /* bridge */ /* synthetic */ zzhv zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzjq zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzlj zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzls zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zznb zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @Pure
    public final /* bridge */ /* synthetic */ zzos zzq() {
        return super.zzq();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzac() {
        zzu();
        return this.zzk;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzad() {
        zzu();
        Preconditions.checkNotNull(this.zza);
        return this.zza;
    }

    private final String zzah() {
        if (zzpz.zza() && zze().zza(zzbh.zzbr)) {
            zzj().zzp().zza("Disabled IID for tests.");
            return null;
        }
        try {
            Class<?> loadClass = zza().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
            if (loadClass == null) {
                return null;
            }
            try {
                Object invoke = loadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, zza());
                if (invoke == null) {
                    return null;
                }
                try {
                    return (String) loadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(invoke, null);
                } catch (Exception unused) {
                    zzj().zzv().zza("Failed to retrieve Firebase Instance Id");
                    return null;
                }
            } catch (Exception unused2) {
                zzj().zzw().zza("Failed to obtain Firebase Analytics instance");
                return null;
            }
        } catch (ClassNotFoundException unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzae() {
        zzt();
        zzu();
        Preconditions.checkNotNull(this.zzj);
        return this.zzj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List<String> zzaf() {
        return this.zzg;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgg(zzhy zzhyVar, long j) {
        super(zzhyVar);
        this.zzm = 0L;
        this.zzn = null;
        this.zzf = j;
    }

    @Override // com.google.android.gms.measurement.internal.zze, com.google.android.gms.measurement.internal.zzja
    public final /* bridge */ /* synthetic */ void zzr() {
        super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zze, com.google.android.gms.measurement.internal.zzja
    public final /* bridge */ /* synthetic */ void zzs() {
        super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zze, com.google.android.gms.measurement.internal.zzja
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0190 A[Catch: IllegalStateException -> 0x01c6, TryCatch #3 {IllegalStateException -> 0x01c6, blocks: (B:18:0x016b, B:21:0x0188, B:23:0x0190, B:25:0x01a9, B:27:0x01bd, B:28:0x01c2, B:30:0x01c0), top: B:17:0x016b }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01a9 A[Catch: IllegalStateException -> 0x01c6, TryCatch #3 {IllegalStateException -> 0x01c6, blocks: (B:18:0x016b, B:21:0x0188, B:23:0x0190, B:25:0x01a9, B:27:0x01bd, B:28:0x01c2, B:30:0x01c0), top: B:17:0x016b }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014c  */
    @Override // com.google.android.gms.measurement.internal.zzh
    @EnsuresNonNull({"appId", "appStore", MLApplicationSetting.BundleKeyConstants.AppInfo.APP_NAME, "gmpAppId", "gaAppId"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void zzx() {
        String str;
        Object[] objArr;
        int zzc;
        boolean z;
        List<String> zzg;
        String zza;
        String packageName = zza().getPackageName();
        PackageManager packageManager = zza().getPackageManager();
        String str2 = "";
        String str3 = "unknown";
        String str4 = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
        int i = Integer.MIN_VALUE;
        if (packageManager == null) {
            zzj().zzg().zza("PackageManager is null, app identity information might be inaccurate. appId", zzgo.zza(packageName));
        } else {
            try {
                str3 = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                zzj().zzg().zza("Error retrieving app installer package name. appId", zzgo.zza(packageName));
            }
            if (str3 == null) {
                str3 = "manual_install";
            } else if ("com.android.vending".equals(str3)) {
                str3 = "";
            }
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(zza().getPackageName(), 0);
                if (packageInfo != null) {
                    CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                    String obj = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
                    try {
                        str4 = packageInfo.versionName;
                        i = packageInfo.versionCode;
                    } catch (PackageManager.NameNotFoundException unused2) {
                        str = str4;
                        str4 = obj;
                        zzj().zzg().zza("Error retrieving package info. appId, appName", zzgo.zza(packageName), str4);
                        str4 = str;
                        this.zza = packageName;
                        this.zzd = str3;
                        this.zzb = str4;
                        this.zzc = i;
                        this.zze = 0L;
                        if (TextUtils.isEmpty(this.zzu.zzu())) {
                        }
                        zzc = this.zzu.zzc();
                        switch (zzc) {
                        }
                        if (zzc == 0) {
                        }
                        this.zzj = "";
                        this.zzk = "";
                        if (objArr != false) {
                        }
                        zza = new zzhs(zza(), this.zzu.zzx()).zza("google_app_id");
                        if (TextUtils.isEmpty(zza)) {
                        }
                        this.zzj = str2;
                        if (!TextUtils.isEmpty(zza)) {
                        }
                        if (z) {
                        }
                        this.zzg = null;
                        zzg = zze().zzg("analytics.safelisted_events");
                        if (zzg != null) {
                        }
                        this.zzg = zzg;
                        if (packageManager != null) {
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException unused3) {
                str = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
            }
        }
        this.zza = packageName;
        this.zzd = str3;
        this.zzb = str4;
        this.zzc = i;
        this.zze = 0L;
        objArr = TextUtils.isEmpty(this.zzu.zzu()) && "am".equals(this.zzu.zzv());
        zzc = this.zzu.zzc();
        switch (zzc) {
            case 0:
                zzj().zzp().zza("App measurement collection enabled");
                break;
            case 1:
                zzj().zzo().zza("App measurement deactivated via the manifest");
                break;
            case 2:
                zzj().zzp().zza("App measurement deactivated via the init parameters");
                break;
            case 3:
                zzj().zzo().zza("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                break;
            case 4:
                zzj().zzo().zza("App measurement disabled via the manifest");
                break;
            case 5:
                zzj().zzp().zza("App measurement disabled via the init parameters");
                break;
            case 6:
                zzj().zzv().zza("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                break;
            case 7:
                zzj().zzo().zza("App measurement disabled via the global data collection setting");
                break;
            case 8:
                zzj().zzo().zza("App measurement disabled due to denied storage consent");
                break;
            default:
                zzj().zzo().zza("App measurement disabled");
                zzj().zzn().zza("Invalid scion state in identity");
                break;
        }
        z = zzc == 0;
        this.zzj = "";
        this.zzk = "";
        if (objArr != false) {
            this.zzk = this.zzu.zzu();
        }
        try {
            zza = new zzhs(zza(), this.zzu.zzx()).zza("google_app_id");
            if (TextUtils.isEmpty(zza)) {
                str2 = zza;
            }
            this.zzj = str2;
            if (!TextUtils.isEmpty(zza)) {
                this.zzk = new zzhs(zza(), this.zzu.zzx()).zza("admob_app_id");
            }
            if (z) {
                zzj().zzp().zza("App measurement enabled for app package, google app id", this.zza, TextUtils.isEmpty(this.zzj) ? this.zzk : this.zzj);
            }
        } catch (IllegalStateException e) {
            zzj().zzg().zza("Fetching Google App Id failed with exception. appId", zzgo.zza(packageName), e);
        }
        this.zzg = null;
        zzg = zze().zzg("analytics.safelisted_events");
        if (zzg != null) {
            if (zzg.isEmpty()) {
                zzj().zzv().zza("Safelisted event list is empty. Ignoring");
            } else {
                Iterator<String> it = zzg.iterator();
                while (it.hasNext()) {
                    if (!zzq().zzb("safelisted event", it.next())) {
                    }
                }
            }
            if (packageManager != null) {
                this.zzi = InstantApps.isInstantApp(zza()) ? 1 : 0;
                return;
            } else {
                this.zzi = 0;
                return;
            }
        }
        this.zzg = zzg;
        if (packageManager != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzag() {
        String format;
        zzt();
        if (!zzk().zzo().zza(zzje.zza.ANALYTICS_STORAGE)) {
            zzj().zzc().zza("Analytics Storage consent is not granted");
            format = null;
        } else {
            byte[] bArr = new byte[16];
            zzq().zzv().nextBytes(bArr);
            format = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        }
        zzj().zzc().zza(String.format("Resetting session stitching token to %s", format == null ? "null" : "not null"));
        this.zzl = format;
        this.zzm = zzb().currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzb(String str) {
        String str2 = this.zzn;
        boolean z = (str2 == null || str2.equals(str)) ? false : true;
        this.zzn = str;
        return z;
    }
}
