package com.google.android.gms.internal.measurement;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@23.2.0 */
/* loaded from: classes3.dex */
public abstract class zzaad {
    private static String zza = "com.google.android.gms.internal.measurement.zzaaj";
    private static String zzb = "com.google.common.flogger.backend.google.GooglePlatform";
    private static String zzc = "com.google.common.flogger.backend.system.DefaultPlatform";
    private static final String[] zzd = {"com.google.android.gms.internal.measurement.zzaaj", "com.google.common.flogger.backend.google.GooglePlatform", "com.google.common.flogger.backend.system.DefaultPlatform"};

    public static int zza() {
        return zzabt.zza();
    }

    public static zzaac zzb() {
        zzaad zzaadVar;
        zzaadVar = zzaab.zza;
        return zzaadVar.zzc();
    }

    public static zzzf zzd(String str) {
        zzaad zzaadVar;
        zzaadVar = zzaab.zza;
        return zzaadVar.zze(str);
    }

    public static zzaat zzf() {
        zzaad zzaadVar;
        zzaadVar = zzaab.zza;
        return zzaadVar.zzg();
    }

    public static boolean zzh(String str, Level level, boolean z) {
        zzf().zzb(str, level, z);
        return false;
    }

    public static zzabe zzi() {
        return zzf().zzc();
    }

    public static zzzj zzj() {
        return zzf().zzd();
    }

    public static long zzk() {
        zzaad zzaadVar;
        zzaadVar = zzaab.zza;
        return zzaadVar.zzl();
    }

    public static String zzm() {
        zzaad zzaadVar;
        zzaadVar = zzaab.zza;
        return zzaadVar.zzn();
    }

    protected abstract zzaac zzc();

    protected abstract zzzf zze(String str);

    protected zzaat zzg() {
        return zzaat.zze();
    }

    protected long zzl() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    protected abstract String zzn();
}
