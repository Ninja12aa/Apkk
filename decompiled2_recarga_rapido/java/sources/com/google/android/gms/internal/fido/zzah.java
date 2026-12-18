package com.google.android.gms.internal.fido;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes3.dex */
final class zzah {
    private static final Object zza = new Object();
    private static volatile boolean zzb = false;
    private static volatile zzag zzc = null;
    private static volatile boolean zzd = false;
    private static volatile zzag zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza() {
        zzd = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzb() {
        if (zze == null) {
            zze = new zzag(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzc() {
        if (zzc == null) {
            zzc = new zzag(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzd() {
        synchronized (zza) {
        }
        return false;
    }
}
