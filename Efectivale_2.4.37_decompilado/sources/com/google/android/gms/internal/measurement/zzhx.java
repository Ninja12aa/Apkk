package com.google.android.gms.internal.measurement;

import android.net.Uri;
import javax.annotation.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzhx {
    final String zza;
    final Uri zzb;
    final String zzc;
    final String zzd;
    final boolean zze;
    final boolean zzf;
    final boolean zzg;
    final boolean zzh;

    @Nullable
    final zzie zzi;

    private zzhx(String str, Uri uri, String str2, String str3, boolean z6, boolean z7, boolean z8, boolean z9, @Nullable zzie zzieVar) {
        this.zza = null;
        this.zzb = uri;
        this.zzc = "";
        this.zzd = "";
        this.zze = z6;
        this.zzf = false;
        this.zzg = z8;
        this.zzh = false;
        this.zzi = null;
    }

    public final zzhx zza() {
        return new zzhx(null, this.zzb, this.zzc, this.zzd, this.zze, false, true, false, null);
    }

    public final zzhx zzb() {
        if (this.zzc.isEmpty()) {
            return new zzhx(null, this.zzb, this.zzc, this.zzd, true, false, this.zzg, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final zzia zzc(String str, double d6) {
        return new zzhv(this, "measurement.test.double_flag", Double.valueOf(-3.0d), true);
    }

    public final zzia zzd(String str, long j6) {
        return new zzht(this, str, Long.valueOf(j6), true);
    }

    public final zzia zze(String str, String str2) {
        return new zzhw(this, str, str2, true);
    }

    public final zzia zzf(String str, boolean z6) {
        return new zzhu(this, str, Boolean.valueOf(z6), true);
    }

    public zzhx(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }
}
