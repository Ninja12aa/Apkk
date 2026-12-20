package com.google.android.gms.internal.places;

import com.google.android.gms.internal.places.zzbc;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzcq<T> implements zzda<T> {
    private final zzck zzkw;
    private final boolean zzkx;
    private final zzds<?, ?> zzlg;
    private final zzar<?> zzlh;

    private zzcq(zzds<?, ?> zzdsVar, zzar<?> zzarVar, zzck zzckVar) {
        this.zzlg = zzdsVar;
        this.zzkx = zzarVar.zzf(zzckVar);
        this.zzlh = zzarVar;
        this.zzkw = zzckVar;
    }

    static <T> zzcq<T> zzb(zzds<?, ?> zzdsVar, zzar<?> zzarVar, zzck zzckVar) {
        return new zzcq<>(zzdsVar, zzarVar, zzckVar);
    }

    @Override // com.google.android.gms.internal.places.zzda
    public final boolean equals(T t10, T t11) {
        if (!this.zzlg.zzr(t10).equals(this.zzlg.zzr(t11))) {
            return false;
        }
        if (this.zzkx) {
            return this.zzlh.zzb(t10).equals(this.zzlh.zzb(t11));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.places.zzda
    public final int hashCode(T t10) {
        int hashCode = this.zzlg.zzr(t10).hashCode();
        return this.zzkx ? (hashCode * 53) + this.zzlh.zzb(t10).hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.places.zzda
    public final T newInstance() {
        return (T) this.zzkw.zzbl().zzbe();
    }

    @Override // com.google.android.gms.internal.places.zzda
    public final void zzd(T t10) {
        this.zzlg.zzd(t10);
        this.zzlh.zzd(t10);
    }

    @Override // com.google.android.gms.internal.places.zzda
    public final int zzn(T t10) {
        zzds<?, ?> zzdsVar = this.zzlg;
        int zzs = zzdsVar.zzs(zzdsVar.zzr(t10));
        return this.zzkx ? zzs + this.zzlh.zzb(t10).zzav() : zzs;
    }

    @Override // com.google.android.gms.internal.places.zzda
    public final boolean zzp(T t10) {
        return this.zzlh.zzb(t10).isInitialized();
    }

    @Override // com.google.android.gms.internal.places.zzda
    public final void zzb(T t10, zzel zzelVar) {
        Iterator<Map.Entry<?, Object>> it = this.zzlh.zzb(t10).iterator();
        while (it.hasNext()) {
            Map.Entry<?, Object> next = it.next();
            zzax zzaxVar = (zzax) next.getKey();
            if (zzaxVar.zzay() != zzem.MESSAGE || zzaxVar.zzaz() || zzaxVar.zzba()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zzelVar.zzb(zzaxVar.zzaw(), next instanceof zzbn ? ((zzbn) next).zzbx().zzv() : next.getValue());
        }
        zzds<?, ?> zzdsVar = this.zzlg;
        zzdsVar.zzd(zzdsVar.zzr(t10), zzelVar);
    }

    @Override // com.google.android.gms.internal.places.zzda
    public final void zzd(T t10, T t11) {
        zzdc.zzb(this.zzlg, t10, t11);
        if (this.zzkx) {
            zzdc.zzb(this.zzlh, t10, t11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0099 A[EDGE_INSN: B:24:0x0099->B:25:0x0099 BREAK  A[LOOP:1: B:10:0x0053->B:18:0x0053], SYNTHETIC] */
    @Override // com.google.android.gms.internal.places.zzda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzb(T t10, byte[] bArr, int i10, int i11, zzr zzrVar) {
        zzbc zzbcVar = (zzbc) t10;
        zzdr zzdrVar = zzbcVar.zzih;
        if (zzdrVar == zzdr.zzdh()) {
            zzdrVar = zzdr.zzdi();
            zzbcVar.zzih = zzdrVar;
        }
        ((zzbc.zzc) t10).zzbm();
        zzbc.zzf zzfVar = null;
        while (i10 < i11) {
            int zzb = zzs.zzb(bArr, i10, zzrVar);
            int i12 = zzrVar.zzdz;
            if (i12 == 11) {
                int i13 = 0;
                zzw zzwVar = null;
                while (zzb < i11) {
                    zzb = zzs.zzb(bArr, zzb, zzrVar);
                    int i14 = zzrVar.zzdz;
                    int i15 = i14 >>> 3;
                    int i16 = i14 & 7;
                    if (i15 != 2) {
                        if (i15 == 3) {
                            if (zzfVar != null) {
                                zzcv.zzcq();
                                throw new NoSuchMethodError();
                            }
                            if (i16 == 2) {
                                zzb = zzs.zzf(bArr, zzb, zzrVar);
                                zzwVar = (zzw) zzrVar.zzeb;
                            }
                        }
                        if (i14 != 12) {
                            break;
                        } else {
                            zzb = zzs.zzb(i14, bArr, zzb, i11, zzrVar);
                        }
                    } else if (i16 == 0) {
                        zzb = zzs.zzb(bArr, zzb, zzrVar);
                        i13 = zzrVar.zzdz;
                        zzfVar = (zzbc.zzf) this.zzlh.zzb(zzrVar.zzec, this.zzkw, i13);
                    } else if (i14 != 12) {
                    }
                }
                if (zzwVar != null) {
                    zzdrVar.zzc((i13 << 3) | 2, zzwVar);
                }
                i10 = zzb;
            } else if ((i12 & 7) == 2) {
                zzfVar = (zzbc.zzf) this.zzlh.zzb(zzrVar.zzec, this.zzkw, i12 >>> 3);
                if (zzfVar != null) {
                    zzcv.zzcq();
                    throw new NoSuchMethodError();
                }
                i10 = zzs.zzb(i12, bArr, zzb, i11, zzdrVar, zzrVar);
            } else {
                i10 = zzs.zzb(i12, bArr, zzb, i11, zzrVar);
            }
        }
        if (i10 != i11) {
            throw zzbk.zzbt();
        }
    }
}
