package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzyf extends zzadk implements zzaes {
    private static final zzadp zzb = new zzyd();
    private static final zzyf zze;
    private zzado zzf = zzadk.zzz();

    static {
        zzyf zzyfVar = new zzyf();
        zze = zzyfVar;
        zzadk.zzG(zzyf.class, zzyfVar);
    }

    private zzyf() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzf", zzvq.zza});
        }
        if (i11 == 3) {
            return new zzyf();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzye(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zze;
    }
}
