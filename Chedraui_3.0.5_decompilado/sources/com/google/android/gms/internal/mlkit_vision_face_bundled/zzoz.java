package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zzoz<T> implements zzph<T> {
    private final zzov zza;
    private final zzpv<?, ?> zzb;
    private final boolean zzc;
    private final zzne<?> zzd;

    private zzoz(zzpv<?, ?> zzpvVar, zzne<?> zzneVar, zzov zzovVar) {
        this.zzb = zzpvVar;
        this.zzc = zzneVar.zzf(zzovVar);
        this.zzd = zzneVar;
        this.zza = zzovVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> zzoz<T> zzc(zzpv<?, ?> zzpvVar, zzne<?> zzneVar, zzov zzovVar) {
        return new zzoz<>(zzpvVar, zzneVar, zzovVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final int zza(T t) {
        zzpv<?, ?> zzpvVar = this.zzb;
        int zzb = zzpvVar.zzb(zzpvVar.zzc(t));
        return this.zzc ? zzb + this.zzd.zzb(t).zzb() : zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final int zzb(T t) {
        int hashCode = this.zzb.zzc(t).hashCode();
        return this.zzc ? (hashCode * 53) + this.zzd.zzb(t).zza.hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final T zze() {
        return (T) this.zza.zzG().zzr();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final void zzf(T t) {
        this.zzb.zzg(t);
        this.zzd.zze(t);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final void zzg(T t, T t2) {
        zzpj.zzF(this.zzb, t, t2);
        if (this.zzc) {
            zzpj.zzE(this.zzd, t, t2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bf A[EDGE_INSN: B:24:0x00bf->B:25:0x00bf BREAK  A[LOOP:1: B:10:0x0067->B:18:0x0067], SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzh(T t, byte[] bArr, int i, int i2, zzme zzmeVar) throws IOException {
        zzns zznsVar = (zzns) t;
        zzpw zzpwVar = zznsVar.zzc;
        if (zzpwVar == zzpw.zzc()) {
            zzpwVar = zzpw.zze();
            zznsVar.zzc = zzpwVar;
        }
        zzni<zznp> zzc = ((zzno) t).zzc();
        Object obj = null;
        while (i < i2) {
            int zzj = zzmf.zzj(bArr, i, zzmeVar);
            int i3 = zzmeVar.zza;
            if (i3 == 11) {
                int i4 = 0;
                zzmr zzmrVar = null;
                while (zzj < i2) {
                    zzj = zzmf.zzj(bArr, zzj, zzmeVar);
                    int i5 = zzmeVar.zza;
                    int i6 = i5 & 7;
                    int i7 = i5 >>> 3;
                    if (i7 != 2) {
                        if (i7 == 3) {
                            if (obj != null) {
                                zznq zznqVar = (zznq) obj;
                                zzj = zzmf.zzd(zzpe.zza().zzb(zznqVar.zzc.getClass()), bArr, zzj, i2, zzmeVar);
                                zzc.zzj(zznqVar.zzd, zzmeVar.zzc);
                            } else if (i6 == 2) {
                                zzj = zzmf.zza(bArr, zzj, zzmeVar);
                                zzmrVar = (zzmr) zzmeVar.zzc;
                            }
                        }
                        if (i5 != 12) {
                            break;
                        } else {
                            zzj = zzmf.zzn(i5, bArr, zzj, i2, zzmeVar);
                        }
                    } else if (i6 == 0) {
                        zzj = zzmf.zzj(bArr, zzj, zzmeVar);
                        i4 = zzmeVar.zza;
                        obj = this.zzd.zzd(zzmeVar.zzd, this.zza, i4);
                    } else if (i5 != 12) {
                    }
                }
                if (zzmrVar != null) {
                    zzpwVar.zzh((i4 << 3) | 2, zzmrVar);
                }
                i = zzj;
            } else if ((i3 & 7) == 2) {
                Object zzd = this.zzd.zzd(zzmeVar.zzd, this.zza, i3 >>> 3);
                if (zzd != null) {
                    zznq zznqVar2 = (zznq) zzd;
                    i = zzmf.zzd(zzpe.zza().zzb(zznqVar2.zzc.getClass()), bArr, zzj, i2, zzmeVar);
                    zzc.zzj(zznqVar2.zzd, zzmeVar.zzc);
                } else {
                    i = zzmf.zzi(i3, bArr, zzj, i2, zzpwVar, zzmeVar);
                }
                obj = zzd;
            } else {
                i = zzmf.zzn(i3, bArr, zzj, i2, zzmeVar);
            }
        }
        if (i != i2) {
            throw zzoa.zze();
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final boolean zzi(T t, T t2) {
        if (!this.zzb.zzc(t).equals(this.zzb.zzc(t2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zzb(t).equals(this.zzd.zzb(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final boolean zzj(T t) {
        return this.zzd.zzb(t).zzl();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final void zzm(T t, zzmz zzmzVar) throws IOException {
        Iterator<Map.Entry<?, Object>> zzf = this.zzd.zzb(t).zzf();
        if (zzf.hasNext()) {
            zznh zznhVar = (zznh) zzf.next().getKey();
            if (zznhVar.zzc() == zzqm.MESSAGE) {
                zznhVar.zze();
            }
            throw new IllegalStateException("Found invalid MessageSet item.");
        }
        zzpv<?, ?> zzpvVar = this.zzb;
        zzpvVar.zzi(zzpvVar.zzc(t), zzmzVar);
    }
}
