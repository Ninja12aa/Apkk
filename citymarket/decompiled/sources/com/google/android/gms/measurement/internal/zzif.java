package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.maps.android.BuildConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class zzif extends zzf {

    @VisibleForTesting
    protected zzhy zza;
    private volatile zzhy zzb;
    private zzhy zzc;
    private final Map<Activity, zzhy> zzd;
    private Activity zze;
    private volatile boolean zzf;
    private volatile zzhy zzg;
    private zzhy zzh;
    private boolean zzi;
    private final Object zzj;
    private zzhy zzk;
    private String zzl;

    public zzif(zzfp zzfpVar) {
        super(zzfpVar);
        this.zzj = new Object();
        this.zzd = new ConcurrentHashMap();
    }

    private final void zzA(Activity activity, zzhy zzhyVar, boolean z10) {
        zzhy zzhyVar2;
        zzhy zzhyVar3 = this.zzb == null ? this.zzc : this.zzb;
        if (zzhyVar.zzb == null) {
            zzhyVar2 = new zzhy(zzhyVar.zza, activity != null ? zzi(activity.getClass(), "Activity") : null, zzhyVar.zzc, zzhyVar.zze, zzhyVar.zzf);
        } else {
            zzhyVar2 = zzhyVar;
        }
        this.zzc = this.zzb;
        this.zzb = zzhyVar2;
        this.zzs.zzav().zzh(new zzia(this, zzhyVar2, zzhyVar3, this.zzs.zzay().elapsedRealtime(), z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzB(zzhy zzhyVar, zzhy zzhyVar2, long j10, boolean z10, Bundle bundle) {
        zzhr zzk;
        String str;
        long currentTimeMillis;
        zzg();
        boolean z11 = false;
        if (z10 && this.zza != null) {
            z11 = true;
        }
        if (z11) {
            zzC(this.zza, true, j10);
        }
        if (zzhyVar2 == null || zzhyVar2.zzc != zzhyVar.zzc || !zzkp.zzS(zzhyVar2.zzb, zzhyVar.zzb) || !zzkp.zzS(zzhyVar2.zza, zzhyVar.zza)) {
            Bundle bundle2 = new Bundle();
            zzae zzc = this.zzs.zzc();
            zzdz<Boolean> zzdzVar = zzea.zzar;
            if (zzc.zzn(null, zzdzVar)) {
                bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            }
            zzm(zzhyVar, bundle2, true);
            if (zzhyVar2 != null) {
                String str2 = zzhyVar2.zza;
                if (str2 != null) {
                    bundle2.putString("_pn", str2);
                }
                String str3 = zzhyVar2.zzb;
                if (str3 != null) {
                    bundle2.putString("_pc", str3);
                }
                bundle2.putLong("_pi", zzhyVar2.zzc);
            }
            if (z11) {
                zzjs zzjsVar = this.zzs.zzh().zzb;
                long j11 = j10 - zzjsVar.zzb;
                zzjsVar.zzb = j10;
                if (j11 > 0) {
                    this.zzs.zzl().zzac(bundle2, j11);
                }
            }
            String str4 = "auto";
            if (this.zzs.zzc().zzn(null, zzdzVar)) {
                if (!this.zzs.zzc().zzt()) {
                    bundle2.putLong("_mst", 1L);
                }
                if (true == zzhyVar.zze) {
                    str4 = "app";
                }
            }
            if (this.zzs.zzc().zzn(null, zzdzVar)) {
                long currentTimeMillis2 = this.zzs.zzay().currentTimeMillis();
                if (zzhyVar.zze) {
                    long j12 = zzhyVar.zzf;
                    if (j12 != 0) {
                        currentTimeMillis = j12;
                        zzk = this.zzs.zzk();
                        str = "_vs";
                    }
                }
                currentTimeMillis = currentTimeMillis2;
                zzk = this.zzs.zzk();
                str = "_vs";
            } else {
                zzk = this.zzs.zzk();
                zzfp zzfpVar = zzk.zzs;
                zzk.zzg();
                str = "_vs";
                currentTimeMillis = zzk.zzs.zzay().currentTimeMillis();
            }
            zzk.zzt(str4, str, currentTimeMillis, bundle2);
        }
        this.zza = zzhyVar;
        if (this.zzs.zzc().zzn(null, zzea.zzar) && zzhyVar.zze) {
            this.zzh = zzhyVar;
        }
        this.zzs.zzy().zzz(zzhyVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzC(zzhy zzhyVar, boolean z10, long j10) {
        this.zzs.zzB().zzc(this.zzs.zzay().elapsedRealtime());
        if (!this.zzs.zzh().zzb.zzd(zzhyVar != null && zzhyVar.zzd, z10, j10) || zzhyVar == null) {
            return;
        }
        zzhyVar.zzd = false;
    }

    private final zzhy zzD(Activity activity) {
        Preconditions.checkNotNull(activity);
        zzhy zzhyVar = this.zzd.get(activity);
        if (zzhyVar == null) {
            zzhy zzhyVar2 = new zzhy(null, zzi(activity.getClass(), "Activity"), this.zzs.zzl().zzd());
            this.zzd.put(activity, zzhyVar2);
            zzhyVar = zzhyVar2;
        }
        return (this.zzs.zzc().zzn(null, zzea.zzar) && this.zzg != null) ? this.zzg : zzhyVar;
    }

    public static void zzm(zzhy zzhyVar, Bundle bundle, boolean z10) {
        if (zzhyVar != null) {
            if (!bundle.containsKey("_sc") || z10) {
                String str = zzhyVar.zza;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = zzhyVar.zzb;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", zzhyVar.zzc);
                return;
            }
            z10 = false;
        }
        if (zzhyVar == null && z10) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    static /* synthetic */ void zzu(zzif zzifVar, Bundle bundle, zzhy zzhyVar, zzhy zzhyVar2, long j10) {
        bundle.remove(FirebaseAnalytics.Param.SCREEN_NAME);
        bundle.remove(FirebaseAnalytics.Param.SCREEN_CLASS);
        zzifVar.zzB(zzhyVar, zzhyVar2, j10, true, zzifVar.zzs.zzl().zzF(null, FirebaseAnalytics.Event.SCREEN_VIEW, bundle, null, true));
    }

    static /* synthetic */ zzhy zzz(zzif zzifVar, zzhy zzhyVar) {
        zzifVar.zzh = null;
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zze() {
        return false;
    }

    public final zzhy zzh(boolean z10) {
        zzb();
        zzg();
        if (!this.zzs.zzc().zzn(null, zzea.zzar) || !z10) {
            return this.zza;
        }
        zzhy zzhyVar = this.zza;
        return zzhyVar != null ? zzhyVar : this.zzh;
    }

    @VisibleForTesting
    final String zzi(Class<?> cls, String str) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] split = canonicalName.split("\\.");
        int length = split.length;
        String str2 = length > 0 ? split[length - 1] : "";
        int length2 = str2.length();
        this.zzs.zzc();
        if (length2 <= 100) {
            return str2;
        }
        this.zzs.zzc();
        return str2.substring(0, 100);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r2 > 100) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0085, code lost:
    
        if (r4 > 100) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzj(Bundle bundle, long j10) {
        String str;
        if (!this.zzs.zzc().zzn(null, zzea.zzar)) {
            this.zzs.zzau().zzh().zza("Manual screen reporting is disabled.");
            return;
        }
        synchronized (this.zzj) {
            try {
                if (!this.zzi) {
                    this.zzs.zzau().zzh().zza("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String string = bundle.getString(FirebaseAnalytics.Param.SCREEN_NAME);
                if (string != null) {
                    if (string.length() > 0) {
                        int length = string.length();
                        this.zzs.zzc();
                    }
                    this.zzs.zzau().zzh().zzb("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    return;
                }
                String string2 = bundle.getString(FirebaseAnalytics.Param.SCREEN_CLASS);
                if (string2 != null) {
                    if (string2.length() > 0) {
                        int length2 = string2.length();
                        this.zzs.zzc();
                    }
                    this.zzs.zzau().zzh().zzb("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                    return;
                }
                if (string2 == null) {
                    Activity activity = this.zze;
                    str = activity != null ? zzi(activity.getClass(), "Activity") : "Activity";
                } else {
                    str = string2;
                }
                zzhy zzhyVar = this.zzb;
                if (this.zzf && zzhyVar != null) {
                    this.zzf = false;
                    boolean zzS = zzkp.zzS(zzhyVar.zzb, str);
                    boolean zzS2 = zzkp.zzS(zzhyVar.zza, string);
                    if (zzS && zzS2) {
                        this.zzs.zzau().zzh().zza("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                this.zzs.zzau().zzk().zzc("Logging screen view with name, class", string == null ? BuildConfig.TRAVIS : string, str == null ? BuildConfig.TRAVIS : str);
                zzhy zzhyVar2 = this.zzb == null ? this.zzc : this.zzb;
                zzhy zzhyVar3 = new zzhy(string, str, this.zzs.zzl().zzd(), true, j10);
                this.zzb = zzhyVar3;
                this.zzc = zzhyVar2;
                this.zzg = zzhyVar3;
                this.zzs.zzav().zzh(new zzhz(this, bundle, zzhyVar3, zzhyVar2, this.zzs.zzay().elapsedRealtime()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0088, code lost:
    
        if (r1 <= 100) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b4, code lost:
    
        if (r1 <= 100) goto L39;
     */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzk(Activity activity, String str, String str2) {
        if (!this.zzs.zzc().zzt()) {
            this.zzs.zzau().zzh().zza("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        zzhy zzhyVar = this.zzb;
        if (zzhyVar == null) {
            this.zzs.zzau().zzh().zza("setCurrentScreen cannot be called while no activity active");
            return;
        }
        if (this.zzd.get(activity) == null) {
            this.zzs.zzau().zzh().zza("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = zzi(activity.getClass(), "Activity");
        }
        boolean zzS = zzkp.zzS(zzhyVar.zzb, str2);
        boolean zzS2 = zzkp.zzS(zzhyVar.zza, str);
        if (zzS && zzS2) {
            this.zzs.zzau().zzh().zza("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null) {
            if (str.length() > 0) {
                int length = str.length();
                this.zzs.zzc();
            }
            this.zzs.zzau().zzh().zzb("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null) {
            if (str2.length() > 0) {
                int length2 = str2.length();
                this.zzs.zzc();
            }
            this.zzs.zzau().zzh().zzb("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        this.zzs.zzau().zzk().zzc("Setting current screen to name, class", str == null ? BuildConfig.TRAVIS : str, str2);
        zzhy zzhyVar2 = new zzhy(str, str2, this.zzs.zzl().zzd());
        this.zzd.put(activity, zzhyVar2);
        zzA(activity, zzhyVar2, true);
    }

    public final zzhy zzl() {
        return this.zzb;
    }

    public final void zzn(String str, zzhy zzhyVar) {
        zzg();
        synchronized (this) {
            try {
                String str2 = this.zzl;
                if (str2 != null) {
                    if (!str2.equals(str)) {
                        if (zzhyVar != null) {
                        }
                    }
                }
                this.zzl = str;
                this.zzk = zzhyVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzo(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.zzs.zzc().zzt() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.zzd.put(activity, new zzhy(bundle2.getString(AppMeasurementSdk.ConditionalUserProperty.NAME), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void zzq(Activity activity) {
        if (this.zzs.zzc().zzn(null, zzea.zzar)) {
            synchronized (this.zzj) {
                this.zzi = true;
                if (activity != this.zze) {
                    synchronized (this.zzj) {
                        this.zze = activity;
                        this.zzf = false;
                    }
                    if (this.zzs.zzc().zzn(null, zzea.zzaq) && this.zzs.zzc().zzt()) {
                        this.zzg = null;
                        this.zzs.zzav().zzh(new zzie(this));
                    }
                }
            }
        }
        if (this.zzs.zzc().zzn(null, zzea.zzaq) && !this.zzs.zzc().zzt()) {
            this.zzb = this.zzg;
            this.zzs.zzav().zzh(new zzib(this));
        } else {
            zzA(activity, zzD(activity), false);
            zzd zzB = this.zzs.zzB();
            zzB.zzs.zzav().zzh(new zzc(zzB, zzB.zzs.zzay().elapsedRealtime()));
        }
    }

    public final void zzr(Activity activity) {
        if (this.zzs.zzc().zzn(null, zzea.zzar)) {
            synchronized (this.zzj) {
                this.zzi = false;
                this.zzf = true;
            }
        }
        long elapsedRealtime = this.zzs.zzay().elapsedRealtime();
        if (this.zzs.zzc().zzn(null, zzea.zzaq) && !this.zzs.zzc().zzt()) {
            this.zzb = null;
            this.zzs.zzav().zzh(new zzic(this, elapsedRealtime));
        } else {
            zzhy zzD = zzD(activity);
            this.zzc = this.zzb;
            this.zzb = null;
            this.zzs.zzav().zzh(new zzid(this, zzD, elapsedRealtime));
        }
    }

    public final void zzs(Activity activity, Bundle bundle) {
        zzhy zzhyVar;
        if (!this.zzs.zzc().zzt() || bundle == null || (zzhyVar = this.zzd.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", zzhyVar.zzc);
        bundle2.putString(AppMeasurementSdk.ConditionalUserProperty.NAME, zzhyVar.zza);
        bundle2.putString("referrer_name", zzhyVar.zzb);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    public final void zzt(Activity activity) {
        synchronized (this.zzj) {
            try {
                if (activity == this.zze) {
                    this.zze = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.zzs.zzc().zzt()) {
            this.zzd.remove(activity);
        }
    }
}
