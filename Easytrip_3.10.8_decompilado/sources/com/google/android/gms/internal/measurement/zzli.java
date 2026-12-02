package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjt;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.1.2 */
/* loaded from: classes2.dex */
final class zzli<T> implements zzlu<T> {
    private final zzlc zza;
    private final zzmk<?, ?> zzb;
    private final boolean zzc;
    private final zzji<?> zzd;

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zza(T t) {
        zzmk<?, ?> zzmkVar = this.zzb;
        int zzb = zzmkVar.zzb(zzmkVar.zzd(t));
        return this.zzc ? zzb + this.zzd.zza(t).zza() : zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zzb(T t) {
        int hashCode = this.zzb.zzd(t).hashCode();
        return this.zzc ? (hashCode * 53) + this.zzd.zza(t).hashCode() : hashCode;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> zzli<T> zza(zzmk<?, ?> zzmkVar, zzji<?> zzjiVar, zzlc zzlcVar) {
        return new zzli<>(zzmkVar, zzjiVar, zzlcVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final T zza() {
        zzlc zzlcVar = this.zza;
        if (zzlcVar instanceof zzjt) {
            return (T) ((zzjt) zzlcVar).zzce();
        }
        return (T) zzlcVar.zzci().zzaj();
    }

    private zzli(zzmk<?, ?> zzmkVar, zzji<?> zzjiVar, zzlc zzlcVar) {
        this.zzb = zzmkVar;
        this.zzc = zzjiVar.zza(zzlcVar);
        this.zzd = zzjiVar;
        this.zza = zzlcVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzd(T t) {
        this.zzb.zzf(t);
        this.zzd.zzc(t);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t, T t2) {
        zzlw.zza(this.zzb, t, t2);
        if (this.zzc) {
            zzlw.zza(this.zzd, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t, zzlr zzlrVar, zzjg zzjgVar) throws IOException {
        boolean z;
        zzmk<?, ?> zzmkVar = this.zzb;
        zzji<?> zzjiVar = this.zzd;
        Object zzc = zzmkVar.zzc(t);
        zzjm<?> zzb = zzjiVar.zzb(t);
        do {
            try {
                if (zzlrVar.zzc() == Integer.MAX_VALUE) {
                    return;
                }
                int zzd = zzlrVar.zzd();
                int i = 0;
                if (zzd == 11) {
                    Object obj = null;
                    zzik zzikVar = null;
                    while (zzlrVar.zzc() != Integer.MAX_VALUE) {
                        int zzd2 = zzlrVar.zzd();
                        if (zzd2 == 16) {
                            i = zzlrVar.zzj();
                            obj = zzjiVar.zza(zzjgVar, this.zza, i);
                        } else if (zzd2 == 26) {
                            if (obj != null) {
                                zzjiVar.zza(zzlrVar, obj, zzjgVar, zzb);
                            } else {
                                zzikVar = zzlrVar.zzp();
                            }
                        } else if (!zzlrVar.zzt()) {
                            break;
                        }
                    }
                    if (zzlrVar.zzd() != 12) {
                        throw zzkb.zzb();
                    }
                    if (zzikVar != null) {
                        if (obj != null) {
                            zzjiVar.zza(zzikVar, obj, zzjgVar, zzb);
                        } else {
                            zzmkVar.zza((zzmk<?, ?>) zzc, i, zzikVar);
                        }
                    }
                } else if ((zzd & 7) == 2) {
                    Object zza = zzjiVar.zza(zzjgVar, this.zza, zzd >>> 3);
                    if (zza != null) {
                        zzjiVar.zza(zzlrVar, zza, zzjgVar, zzb);
                    } else {
                        z = zzmkVar.zza((zzmk<?, ?>) zzc, zzlrVar, 0);
                    }
                } else {
                    z = zzlrVar.zzt();
                }
                z = true;
            } finally {
                zzmkVar.zzb((Object) t, (T) zzc);
            }
        } while (z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0099 A[EDGE_INSN: B:24:0x0099->B:25:0x0099 BREAK  A[LOOP:1: B:10:0x0053->B:18:0x0053], SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzlu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t, byte[] bArr, int i, int i2, zzij zzijVar) throws IOException {
        zzjt zzjtVar = (zzjt) t;
        zzmj zzmjVar = zzjtVar.zzb;
        if (zzmjVar == zzmj.zzc()) {
            zzmjVar = zzmj.zzd();
            zzjtVar.zzb = zzmjVar;
        }
        ((zzjt.zzd) t).zza();
        zzjt.zzf zzfVar = null;
        while (i < i2) {
            int zzc = zzig.zzc(bArr, i, zzijVar);
            int i3 = zzijVar.zza;
            if (i3 == 11) {
                int i4 = 0;
                zzik zzikVar = null;
                while (zzc < i2) {
                    zzc = zzig.zzc(bArr, zzc, zzijVar);
                    int i5 = zzijVar.zza;
                    int i6 = i5 >>> 3;
                    int i7 = i5 & 7;
                    if (i6 != 2) {
                        if (i6 == 3) {
                            if (zzfVar != null) {
                                zzlq.zza();
                                throw new NoSuchMethodError();
                            }
                            if (i7 == 2) {
                                zzc = zzig.zza(bArr, zzc, zzijVar);
                                zzikVar = (zzik) zzijVar.zzc;
                            }
                        }
                        if (i5 != 12) {
                            break;
                        } else {
                            zzc = zzig.zza(i5, bArr, zzc, i2, zzijVar);
                        }
                    } else if (i7 == 0) {
                        zzc = zzig.zzc(bArr, zzc, zzijVar);
                        i4 = zzijVar.zza;
                        zzfVar = (zzjt.zzf) this.zzd.zza(zzijVar.zzd, this.zza, i4);
                    } else if (i5 != 12) {
                    }
                }
                if (zzikVar != null) {
                    zzmjVar.zza((i4 << 3) | 2, zzikVar);
                }
                i = zzc;
            } else if ((i3 & 7) == 2) {
                zzfVar = (zzjt.zzf) this.zzd.zza(zzijVar.zzd, this.zza, i3 >>> 3);
                if (zzfVar != null) {
                    zzlq.zza();
                    throw new NoSuchMethodError();
                }
                i = zzig.zza(i3, bArr, zzc, i2, zzmjVar, zzijVar);
            } else {
                i = zzig.zza(i3, bArr, zzc, i2, zzijVar);
            }
        }
        if (i != i2) {
            throw zzkb.zzg();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t, zznb zznbVar) throws IOException {
        Iterator<Map.Entry<?, Object>> zzd = this.zzd.zza(t).zzd();
        while (zzd.hasNext()) {
            Map.Entry<?, Object> next = zzd.next();
            zzjo zzjoVar = (zzjo) next.getKey();
            if (zzjoVar.zzc() != zzmz.MESSAGE || zzjoVar.zze() || zzjoVar.zzd()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (next instanceof zzkf) {
                zznbVar.zza(zzjoVar.zza(), (Object) ((zzkf) next).zza().zzb());
            } else {
                zznbVar.zza(zzjoVar.zza(), next.getValue());
            }
        }
        zzmk<?, ?> zzmkVar = this.zzb;
        zzmkVar.zza((zzmk<?, ?>) zzmkVar.zzd(t), zznbVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zzb(T t, T t2) {
        if (!this.zzb.zzd(t).equals(this.zzb.zzd(t2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t).equals(this.zzd.zza(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zze(T t) {
        return this.zzd.zza(t).zzg();
    }
}
