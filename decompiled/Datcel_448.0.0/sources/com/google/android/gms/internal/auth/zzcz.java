package com.google.android.gms.internal.auth;

import android.net.Uri;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class zzcz {
    final Uri zza;
    final String zzb;
    final String zzc;
    final boolean zzd;
    final boolean zze;

    private zzcz(String str, Uri uri, String str2, String str3, boolean z8, boolean z9, boolean z10, boolean z11, zzdg zzdgVar) {
        this.zza = uri;
        this.zzb = StringUtils.EMPTY;
        this.zzc = StringUtils.EMPTY;
        this.zzd = z8;
        this.zze = z10;
    }

    public final zzcz zza() {
        return new zzcz(null, this.zza, this.zzb, this.zzc, this.zzd, false, true, false, null);
    }

    public final zzcz zzb() {
        if (this.zzb.isEmpty()) {
            return new zzcz(null, this.zza, this.zzb, this.zzc, true, false, this.zze, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final zzdc zzc(String str, double d4) {
        return new zzcx(this, str, Double.valueOf(0.0d), true);
    }

    public final zzdc zzd(String str, long j9) {
        return new zzcv(this, str, Long.valueOf(j9), true);
    }

    public final zzdc zze(String str, boolean z8) {
        return new zzcw(this, str, Boolean.valueOf(z8), true);
    }

    public final zzdc zzf(String str, Object obj, zzhy zzhyVar) {
        return new zzcy(this, "getTokenRefactor__blocked_packages", obj, true, zzhyVar);
    }

    public zzcz(Uri uri) {
        this(null, uri, StringUtils.EMPTY, StringUtils.EMPTY, false, false, false, false, null);
    }
}
