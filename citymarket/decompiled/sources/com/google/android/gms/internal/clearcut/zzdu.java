package com.google.android.gms.internal.clearcut;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzdu<T> implements zzef<T> {
    private final zzdo zzmn;
    private final boolean zzmo;
    private final zzex<?, ?> zzmx;
    private final zzbu<?> zzmy;

    private zzdu(zzex<?, ?> zzexVar, zzbu<?> zzbuVar, zzdo zzdoVar) {
        this.zzmx = zzexVar;
        this.zzmo = zzbuVar.zze(zzdoVar);
        this.zzmy = zzbuVar;
        this.zzmn = zzdoVar;
    }

    static <T> zzdu<T> zza(zzex<?, ?> zzexVar, zzbu<?> zzbuVar, zzdo zzdoVar) {
        return new zzdu<>(zzexVar, zzbuVar, zzdoVar);
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final boolean equals(T t10, T t11) {
        if (!this.zzmx.zzq(t10).equals(this.zzmx.zzq(t11))) {
            return false;
        }
        if (this.zzmo) {
            return this.zzmy.zza(t10).equals(this.zzmy.zza(t11));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final int hashCode(T t10) {
        int hashCode = this.zzmx.zzq(t10).hashCode();
        return this.zzmo ? (hashCode * 53) + this.zzmy.zza(t10).hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final T newInstance() {
        return (T) this.zzmn.zzbd().zzbi();
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final void zzc(T t10) {
        this.zzmx.zzc(t10);
        this.zzmy.zzc(t10);
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final int zzm(T t10) {
        zzex<?, ?> zzexVar = this.zzmx;
        int zzr = zzexVar.zzr(zzexVar.zzq(t10));
        return this.zzmo ? zzr + this.zzmy.zza(t10).zzat() : zzr;
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final boolean zzo(T t10) {
        return this.zzmy.zza(t10).isInitialized();
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final void zza(T t10, zzfr zzfrVar) {
        Iterator<Map.Entry<?, Object>> it = this.zzmy.zza(t10).iterator();
        while (it.hasNext()) {
            Map.Entry<?, Object> next = it.next();
            zzca zzcaVar = (zzca) next.getKey();
            if (zzcaVar.zzav() != zzfq.MESSAGE || zzcaVar.zzaw() || zzcaVar.zzax()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zzfrVar.zza(zzcaVar.zzc(), next instanceof zzct ? ((zzct) next).zzbs().zzr() : next.getValue());
        }
        zzex<?, ?> zzexVar = this.zzmx;
        zzexVar.zzc(zzexVar.zzq(t10), zzfrVar);
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final void zzc(T t10, T t11) {
        zzeh.zza(this.zzmx, t10, t11);
        if (this.zzmo) {
            zzeh.zza(this.zzmy, t10, t11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t10, byte[] bArr, int i10, int i11, zzay zzayVar) {
        zzcg zzcgVar = (zzcg) t10;
        zzey zzeyVar = zzcgVar.zzjp;
        if (zzeyVar == zzey.zzea()) {
            zzeyVar = zzey.zzeb();
            zzcgVar.zzjp = zzeyVar;
        }
        zzey zzeyVar2 = zzeyVar;
        while (i10 < i11) {
            int zza = zzax.zza(bArr, i10, zzayVar);
            int i12 = zzayVar.zzfd;
            if (i12 != 11) {
                i10 = (i12 & 7) == 2 ? zzax.zza(i12, bArr, zza, i11, zzeyVar2, zzayVar) : zzax.zza(i12, bArr, zza, i11, zzayVar);
            } else {
                int i13 = 0;
                zzbb zzbbVar = null;
                while (zza < i11) {
                    zza = zzax.zza(bArr, zza, zzayVar);
                    int i14 = zzayVar.zzfd;
                    int i15 = i14 >>> 3;
                    int i16 = i14 & 7;
                    if (i15 != 2) {
                        if (i15 == 3 && i16 == 2) {
                            zza = zzax.zze(bArr, zza, zzayVar);
                            zzbbVar = (zzbb) zzayVar.zzff;
                        }
                        if (i14 != 12) {
                            break;
                        } else {
                            zza = zzax.zza(i14, bArr, zza, i11, zzayVar);
                        }
                    } else if (i16 == 0) {
                        zza = zzax.zza(bArr, zza, zzayVar);
                        i13 = zzayVar.zzfd;
                    } else if (i14 != 12) {
                    }
                }
                if (zzbbVar != null) {
                    zzeyVar2.zzb((i13 << 3) | 2, zzbbVar);
                }
                i10 = zza;
            }
        }
        if (i10 != i11) {
            throw zzco.zzbo();
        }
    }
}
