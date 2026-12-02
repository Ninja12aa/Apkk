package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzej extends zzke implements zzlm {
    private static final zzej zza;
    private int zze;
    private int zzf;
    private String zzg = "";
    private zzkl zzh = zzke.zzbD();
    private boolean zzi;
    private zzeq zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    static {
        zzej zzejVar = new zzej();
        zza = zzejVar;
        zzke.zzbJ(zzej.class, zzejVar);
    }

    private zzej() {
    }

    public static zzei zzc() {
        return (zzei) zza.zzbx();
    }

    public static /* synthetic */ void zzi(zzej zzejVar, String str) {
        zzejVar.zze |= 2;
        zzejVar.zzg = str;
    }

    public static /* synthetic */ void zzj(zzej zzejVar, int i6, zzel zzelVar) {
        zzelVar.getClass();
        zzkl zzklVar = zzejVar.zzh;
        if (!zzklVar.zzc()) {
            zzejVar.zzh = zzke.zzbE(zzklVar);
        }
        zzejVar.zzh.set(i6, zzelVar);
    }

    public final int zza() {
        return this.zzh.size();
    }

    public final int zzb() {
        return this.zzf;
    }

    public final zzel zze(int i6) {
        return (zzel) this.zzh.get(i6);
    }

    public final zzeq zzf() {
        zzeq zzeqVar = this.zzj;
        if (zzeqVar == null) {
            return zzeq.zzb();
        }
        return zzeqVar;
    }

    public final String zzg() {
        return this.zzg;
    }

    public final List zzh() {
        return this.zzh;
    }

    public final boolean zzk() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.measurement.zzke
    public final Object zzl(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 != 0) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 4) {
                        if (i7 != 5) {
                            return null;
                        }
                        return zza;
                    }
                    return new zzei(null);
                }
                return new zzej();
            }
            return zzke.zzbI(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", zzel.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        return (byte) 1;
    }

    public final boolean zzm() {
        return this.zzl;
    }

    public final boolean zzn() {
        return this.zzm;
    }

    public final boolean zzo() {
        if ((this.zze & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean zzp() {
        if ((this.zze & 1) != 0) {
            return true;
        }
        return false;
    }

    public final boolean zzq() {
        if ((this.zze & 64) != 0) {
            return true;
        }
        return false;
    }
}
