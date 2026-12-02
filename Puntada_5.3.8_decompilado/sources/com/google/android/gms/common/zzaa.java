package com.google.android.gms.common;

import android.util.Log;

/* loaded from: classes.dex */
public class zzaa {
    private static final zzaa zzf = new zzaa(true, 3, 1, null, null, -1, null);
    final boolean zza;
    final String zzb;
    final Throwable zzc;
    final zzaa zzd;
    final int zze;

    private zzaa(boolean z, int i, int i2, String str, Throwable th, long j, zzaa zzaaVar) {
        this.zza = z;
        this.zze = i;
        this.zzb = str;
        this.zzc = th;
        this.zzd = zzaaVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzaa(boolean z, int i, int i2, String str, Throwable th, long j, zzaa zzaaVar, byte[] bArr) {
        this(false, 1, 5, null, null, -1L, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzaa zzb() {
        return zzf;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzaa zzc(String str) {
        return new zzaa(false, 1, 5, str, null, -1L, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzaa zzd(String str, Throwable th) {
        return new zzaa(false, 1, 5, str, th, -1L, null);
    }

    public static zzaa zzf(int i, long j, zzaa zzaaVar) {
        return new zzaa(true, i, 1, null, null, j, zzaaVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzaa zzg(int i, int i2, String str, Throwable th) {
        return new zzaa(false, i, i2, str, th, -1L, null);
    }

    String zza() {
        return this.zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zze() {
        if (this.zza || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        Throwable th = this.zzc;
        if (th != null) {
            Log.d("GoogleCertificatesRslt", zza(), th);
        } else {
            Log.d("GoogleCertificatesRslt", zza());
        }
    }
}
