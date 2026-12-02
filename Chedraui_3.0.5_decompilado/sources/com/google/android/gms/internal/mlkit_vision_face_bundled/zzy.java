package com.google.android.gms.internal.mlkit_vision_face_bundled;

import android.content.Context;
import android.net.Uri;
import javax.annotation.Nullable;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzy {
    final String zza;
    final Uri zzb;
    final String zzc;
    final String zzd;
    final boolean zze;
    final boolean zzf;
    final boolean zzg;
    final boolean zzh;

    @Nullable
    final zzbs<Context, Boolean> zzi;

    public zzy(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }

    private zzy(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, @Nullable zzbs<Context, Boolean> zzbsVar) {
        this.zza = null;
        this.zzb = uri;
        this.zzc = str2;
        this.zzd = "";
        this.zze = false;
        this.zzf = false;
        this.zzg = false;
        this.zzh = false;
        this.zzi = null;
    }

    public final zzy zza(String str) {
        return new zzy(null, this.zzb, "vision.sdk:", this.zzd, false, false, false, false, null);
    }

    public final zzaa<Boolean> zzb(String str, boolean z) {
        return new zzx(this, str, Boolean.valueOf(z), true);
    }
}
