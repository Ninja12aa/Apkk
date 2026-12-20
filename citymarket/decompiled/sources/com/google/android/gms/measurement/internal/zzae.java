package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.genexus.android.websockets.WebSocketClient;
import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzmp;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* loaded from: classes2.dex */
public final class zzae extends zzgi {
    private Boolean zza;
    private zzad zzb;
    private Boolean zzc;

    zzae(zzfp zzfpVar) {
        super(zzfpVar);
        this.zzb = zzac.zza;
    }

    public static final long zzA() {
        return zzea.zzC.zzb(null).longValue();
    }

    private final String zzB(String str, String str2) {
        zzek zzb;
        String str3;
        try {
            String str4 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            Preconditions.checkNotNull(str4);
            return str4;
        } catch (ClassNotFoundException e10) {
            e = e10;
            zzb = this.zzs.zzau().zzb();
            str3 = "Could not find SystemProperties class";
            zzb.zzb(str3, e);
            return "";
        } catch (IllegalAccessException e11) {
            e = e11;
            zzb = this.zzs.zzau().zzb();
            str3 = "Could not access SystemProperties.get()";
            zzb.zzb(str3, e);
            return "";
        } catch (NoSuchMethodException e12) {
            e = e12;
            zzb = this.zzs.zzau().zzb();
            str3 = "Could not find SystemProperties.get() method";
            zzb.zzb(str3, e);
            return "";
        } catch (InvocationTargetException e13) {
            e = e13;
            zzb = this.zzs.zzau().zzb();
            str3 = "SystemProperties.get() threw an exception";
            zzb.zzb(str3, e);
            return "";
        }
    }

    public static final long zzz() {
        return zzea.zzc.zzb(null).longValue();
    }

    final void zza(zzad zzadVar) {
        this.zzb = zzadVar;
    }

    final String zzb() {
        this.zzs.zzat();
        return "FA";
    }

    public final int zzc() {
        zzkp zzl = this.zzs.zzl();
        Boolean zzC = zzl.zzs.zzy().zzC();
        if (zzl.zzZ() < 201500) {
            return (zzC == null || zzC.booleanValue()) ? 25 : 100;
        }
        return 100;
    }

    public final int zzd(String str) {
        return zzl(str, zzea.zzH, 25, 100);
    }

    final int zze(String str) {
        return zzl(str, zzea.zzG, 500, CredentialsApi.CREDENTIAL_PICKER_REQUEST_CODE);
    }

    public final long zzf() {
        this.zzs.zzat();
        return 39065L;
    }

    @EnsuresNonNull({"this.isMainProcess"})
    public final boolean zzh() {
        if (this.zzc == null) {
            synchronized (this) {
                try {
                    if (this.zzc == null) {
                        ApplicationInfo applicationInfo = this.zzs.zzax().getApplicationInfo();
                        String myProcessName = ProcessUtils.getMyProcessName();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            boolean z10 = false;
                            if (str != null && str.equals(myProcessName)) {
                                z10 = true;
                            }
                            this.zzc = Boolean.valueOf(z10);
                        }
                        if (this.zzc == null) {
                            this.zzc = Boolean.TRUE;
                            this.zzs.zzau().zzb().zza("My process not in the list of running processes");
                        }
                    }
                } finally {
                }
            }
        }
        return this.zzc.booleanValue();
    }

    public final String zzi(String str, zzdz<String> zzdzVar) {
        return zzdzVar.zzb(str == null ? null : this.zzb.zza(str, zzdzVar.zza()));
    }

    public final long zzj(String str, zzdz<Long> zzdzVar) {
        if (str != null) {
            String zza = this.zzb.zza(str, zzdzVar.zza());
            if (!TextUtils.isEmpty(zza)) {
                try {
                    return zzdzVar.zzb(Long.valueOf(Long.parseLong(zza))).longValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return zzdzVar.zzb(null).longValue();
    }

    public final int zzk(String str, zzdz<Integer> zzdzVar) {
        if (str != null) {
            String zza = this.zzb.zza(str, zzdzVar.zza());
            if (!TextUtils.isEmpty(zza)) {
                try {
                    return zzdzVar.zzb(Integer.valueOf(Integer.parseInt(zza))).intValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return zzdzVar.zzb(null).intValue();
    }

    public final int zzl(String str, zzdz<Integer> zzdzVar, int i10, int i11) {
        return Math.max(Math.min(zzk(str, zzdzVar), i11), i10);
    }

    public final double zzm(String str, zzdz<Double> zzdzVar) {
        if (str != null) {
            String zza = this.zzb.zza(str, zzdzVar.zza());
            if (!TextUtils.isEmpty(zza)) {
                try {
                    return zzdzVar.zzb(Double.valueOf(Double.parseDouble(zza))).doubleValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return zzdzVar.zzb(null).doubleValue();
    }

    public final boolean zzn(String str, zzdz<Boolean> zzdzVar) {
        Boolean zzb;
        if (str != null) {
            String zza = this.zzb.zza(str, zzdzVar.zza());
            if (!TextUtils.isEmpty(zza)) {
                zzb = zzdzVar.zzb(Boolean.valueOf(Boolean.parseBoolean(zza)));
                return zzb.booleanValue();
            }
        }
        zzb = zzdzVar.zzb(null);
        return zzb.booleanValue();
    }

    @VisibleForTesting
    final Bundle zzo() {
        try {
            if (this.zzs.zzax().getPackageManager() == null) {
                this.zzs.zzau().zzb().zza("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfo = Wrappers.packageManager(this.zzs.zzax()).getApplicationInfo(this.zzs.zzax().getPackageName(), 128);
            if (applicationInfo != null) {
                return applicationInfo.metaData;
            }
            this.zzs.zzau().zzb().zza("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            this.zzs.zzau().zzb().zzb("Failed to load metadata: Package name not found", e10);
            return null;
        }
    }

    @VisibleForTesting
    final Boolean zzp(String str) {
        Preconditions.checkNotEmpty(str);
        Bundle zzo = zzo();
        if (zzo == null) {
            this.zzs.zzau().zzb().zza("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (zzo.containsKey(str)) {
            return Boolean.valueOf(zzo.getBoolean(str));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final List<String> zzq(String str) {
        Integer valueOf;
        Preconditions.checkNotEmpty("analytics.safelisted_events");
        Bundle zzo = zzo();
        if (zzo == null) {
            this.zzs.zzau().zzb().zza("Failed to load metadata: Metadata bundle is null");
        } else if (zzo.containsKey("analytics.safelisted_events")) {
            valueOf = Integer.valueOf(zzo.getInt("analytics.safelisted_events"));
            if (valueOf != null) {
                try {
                    String[] stringArray = this.zzs.zzax().getResources().getStringArray(valueOf.intValue());
                    if (stringArray == null) {
                        return null;
                    }
                    return Arrays.asList(stringArray);
                } catch (Resources.NotFoundException e10) {
                    this.zzs.zzau().zzb().zzb("Failed to load string array from metadata: resource not found", e10);
                }
            }
            return null;
        }
        valueOf = null;
        if (valueOf != null) {
        }
        return null;
    }

    public final boolean zzr() {
        this.zzs.zzat();
        Boolean zzp = zzp("firebase_analytics_collection_deactivated");
        return zzp != null && zzp.booleanValue();
    }

    public final boolean zzs() {
        Boolean zzp = zzp("google_analytics_adid_collection_enabled");
        return zzp == null || zzp.booleanValue();
    }

    public final boolean zzt() {
        Boolean zzp;
        zzmp.zzb();
        return !zzn(null, zzea.zzaq) || (zzp = zzp("google_analytics_automatic_screen_reporting_enabled")) == null || zzp.booleanValue();
    }

    public final String zzu() {
        return zzB("debug.firebase.analytics.app", "");
    }

    public final String zzv() {
        return zzB("debug.deferred.deeplink", "");
    }

    public final boolean zzw(String str) {
        return WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED.equals(this.zzb.zza(str, "gaia_collection_enabled"));
    }

    public final boolean zzx(String str) {
        return WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED.equals(this.zzb.zza(str, "measurement.event_sampling_enabled"));
    }

    final boolean zzy() {
        if (this.zza == null) {
            Boolean zzp = zzp("app_measurement_lite");
            this.zza = zzp;
            if (zzp == null) {
                this.zza = Boolean.FALSE;
            }
        }
        return this.zza.booleanValue() || !this.zzs.zzu();
    }
}
