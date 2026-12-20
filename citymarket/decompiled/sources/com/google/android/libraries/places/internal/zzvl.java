package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzvl extends zzadk implements zzaes {
    private static final zzvl zzb;
    private int zze;
    private int zzf;
    private zzvi zzg;
    private zzvi zzh;
    private int zzi;
    private zzvn zzj;
    private zzuf zzk;

    static {
        zzvl zzvlVar = new zzvl();
        zzb = zzvlVar;
        zzadk.zzG(zzvl.class, zzvlVar);
    }

    private zzvl() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဌ\u0003\u0005ဉ\u0004\u0006ဉ\u0005", new Object[]{"zze", "zzf", zzvj.zza, "zzg", "zzh", "zzi", zzvk.zza, "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new zzvl();
        }
        zzsz zzszVar = null;
        if (i11 == 4) {
            return new zzvf(zzszVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
