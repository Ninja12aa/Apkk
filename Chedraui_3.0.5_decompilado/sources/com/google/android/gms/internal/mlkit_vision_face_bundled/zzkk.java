package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzkk {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private zzcn<String> zze;
    private String zzf;
    private Boolean zzg;
    private Boolean zzh;
    private Boolean zzi;
    private Integer zzj;

    public final zzkk zzb(String str) {
        this.zza = str;
        return this;
    }

    public final zzkk zzc(String str) {
        this.zzb = str;
        return this;
    }

    public final zzkk zzd(Integer num) {
        this.zzj = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final zzkk zze(Boolean bool) {
        this.zzg = bool;
        return this;
    }

    public final zzkk zzf(Boolean bool) {
        this.zzi = bool;
        return this;
    }

    public final zzkk zzg(Boolean bool) {
        this.zzh = bool;
        return this;
    }

    public final zzkk zzh(zzcn<String> zzcnVar) {
        this.zze = zzcnVar;
        return this;
    }

    public final zzkk zzi(String str) {
        this.zzf = str;
        return this;
    }

    public final zzkk zzj(String str) {
        this.zzc = str;
        return this;
    }

    public final zzkk zzk(String str) {
        this.zzd = str;
        return this;
    }

    public final zzkl zzl() {
        return new zzkl(this, null);
    }
}
