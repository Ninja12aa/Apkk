package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzfe extends zzke implements zzlm {
    private static final zzfe zza;
    private int zze;
    private long zzf;
    private int zzh;
    private boolean zzm;
    private String zzg = "";
    private zzkl zzi = zzke.zzbD();
    private zzkl zzj = zzke.zzbD();
    private zzkl zzk = zzke.zzbD();
    private String zzl = "";
    private zzkl zzn = zzke.zzbD();
    private zzkl zzo = zzke.zzbD();
    private String zzp = "";

    static {
        zzfe zzfeVar = new zzfe();
        zza = zzfeVar;
        zzke.zzbJ(zzfe.class, zzfeVar);
    }

    private zzfe() {
    }

    public static zzfd zze() {
        return (zzfd) zza.zzbx();
    }

    public static zzfe zzg() {
        return zza;
    }

    public static /* synthetic */ void zzo(zzfe zzfeVar, int i6, zzfc zzfcVar) {
        zzfcVar.getClass();
        zzkl zzklVar = zzfeVar.zzj;
        if (!zzklVar.zzc()) {
            zzfeVar.zzj = zzke.zzbE(zzklVar);
        }
        zzfeVar.zzj.set(i6, zzfcVar);
    }

    public final int zza() {
        return this.zzn.size();
    }

    public final int zzb() {
        return this.zzj.size();
    }

    public final long zzc() {
        return this.zzf;
    }

    public final zzfc zzd(int i6) {
        return (zzfc) this.zzj.get(i6);
    }

    public final String zzh() {
        return this.zzg;
    }

    public final String zzi() {
        return this.zzp;
    }

    public final List zzj() {
        return this.zzk;
    }

    public final List zzk() {
        return this.zzo;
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
                    return new zzfd(null);
                }
                return new zzfe();
            }
            return zzke.zzbI(zza, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", zzfi.class, "zzj", zzfc.class, "zzk", zzeh.class, "zzl", "zzm", "zzn", zzgs.class, "zzo", zzfa.class, "zzp"});
        }
        return (byte) 1;
    }

    public final List zzm() {
        return this.zzn;
    }

    public final List zzn() {
        return this.zzi;
    }

    public final boolean zzq() {
        return this.zzm;
    }

    public final boolean zzr() {
        if ((this.zze & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean zzs() {
        if ((this.zze & 1) != 0) {
            return true;
        }
        return false;
    }
}
