package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzabd<T> implements zzabl<T> {
    private final zzaaz zza;
    private final zzabz<?, ?> zzb;
    private final boolean zzc;
    private final zzzk<?> zzd;

    private zzabd(zzabz<?, ?> zzabzVar, zzzk<?> zzzkVar, zzaaz zzaazVar) {
        this.zzb = zzabzVar;
        this.zzc = zzzkVar.zzh(zzaazVar);
        this.zzd = zzzkVar;
        this.zza = zzaazVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> zzabd<T> zzc(zzabz<?, ?> zzabzVar, zzzk<?> zzzkVar, zzaaz zzaazVar) {
        return new zzabd<>(zzabzVar, zzzkVar, zzaazVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final int zza(T t) {
        zzabz<?, ?> zzabzVar = this.zzb;
        int zzb = zzabzVar.zzb(zzabzVar.zzd(t));
        if (!this.zzc) {
            return zzb;
        }
        this.zzd.zza(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final int zzb(T t) {
        int hashCode = this.zzb.zzd(t).hashCode();
        if (!this.zzc) {
            return hashCode;
        }
        this.zzd.zza(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final T zze() {
        return (T) this.zza.zzB().zzm();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final void zzf(T t) {
        this.zzb.zzm(t);
        this.zzd.zze(t);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final void zzg(T t, T t2) {
        zzabn.zzF(this.zzb, t, t2);
        if (this.zzc) {
            zzabn.zzE(this.zzd, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final void zzh(T t, zzabk zzabkVar, zzzj zzzjVar) throws IOException {
        boolean zzO;
        zzabz<?, ?> zzabzVar = this.zzb;
        zzzk<?> zzzkVar = this.zzd;
        Object zzc = zzabzVar.zzc(t);
        zzzo<?> zzb = zzzkVar.zzb(t);
        while (zzabkVar.zzc() != Integer.MAX_VALUE) {
            try {
                int zzd = zzabkVar.zzd();
                if (zzd != 11) {
                    if ((zzd & 7) == 2) {
                        Object zzc2 = zzzkVar.zzc(zzzjVar, this.zza, zzd >>> 3);
                        if (zzc2 != null) {
                            zzzkVar.zzf(zzabkVar, zzc2, zzzjVar, zzb);
                        } else {
                            zzO = zzabzVar.zzp(zzc, zzabkVar);
                        }
                    } else {
                        zzO = zzabkVar.zzO();
                    }
                    if (!zzO) {
                        return;
                    }
                } else {
                    int i = 0;
                    Object obj = null;
                    zzyu zzyuVar = null;
                    while (zzabkVar.zzc() != Integer.MAX_VALUE) {
                        int zzd2 = zzabkVar.zzd();
                        if (zzd2 == 16) {
                            i = zzabkVar.zzj();
                            obj = zzzkVar.zzc(zzzjVar, this.zza, i);
                        } else if (zzd2 == 26) {
                            if (obj != null) {
                                zzzkVar.zzf(zzabkVar, obj, zzzjVar, zzb);
                            } else {
                                zzyuVar = zzabkVar.zzp();
                            }
                        } else if (!zzabkVar.zzO()) {
                            break;
                        }
                    }
                    if (zzabkVar.zzd() != 12) {
                        throw zzaae.zzb();
                    }
                    if (zzyuVar != null) {
                        if (obj != null) {
                            zzzkVar.zzg(zzyuVar, obj, zzzjVar, zzb);
                        } else {
                            zzabzVar.zzk(zzc, i, zzyuVar);
                        }
                    }
                }
            } finally {
                zzabzVar.zzn(t, zzc);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final void zzi(T t, byte[] bArr, int i, int i2, zzyh zzyhVar) throws IOException {
        zzzw zzzwVar = (zzzw) t;
        if (zzzwVar.zzc == zzaca.zzc()) {
            zzzwVar.zzc = zzaca.zze();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final boolean zzj(T t, T t2) {
        if (!this.zzb.zzd(t).equals(this.zzb.zzd(t2))) {
            return false;
        }
        if (!this.zzc) {
            return true;
        }
        this.zzd.zza(t);
        this.zzd.zza(t2);
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final boolean zzk(T t) {
        this.zzd.zza(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final void zzn(T t, zzzf zzzfVar) throws IOException {
        this.zzd.zza(t);
        throw null;
    }
}
