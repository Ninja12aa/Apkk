package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzud extends zzadk implements zzaes {
    private static final zzud zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private zzvb zzj;
    private zzul zzk;
    private zzuz zzl;
    private int zzm;
    private int zzn;

    static {
        zzud zzudVar = new zzud();
        zzb = zzudVar;
        zzadk.zzG(zzud.class, zzudVar);
    }

    private zzud() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003င\u0002\u0004ဌ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဌ\u0007\tဌ\b", new Object[]{"zze", "zzf", zzua.zza, "zzg", zzuc.zza, "zzh", "zzi", zztz.zza, "zzj", "zzk", "zzl", "zzm", zztx.zza, "zzn", zzub.zza});
        }
        if (i11 == 3) {
            return new zzud();
        }
        zzsz zzszVar = null;
        if (i11 == 4) {
            return new zzty(zzszVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
