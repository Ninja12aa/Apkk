package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzabp extends zzadk implements zzaes {
    private static final zzabp zzb;
    private int zze;
    private int zzf = 1;
    private int zzg = 1;
    private int zzh;

    static {
        zzabp zzabpVar = new zzabp();
        zzb = zzabpVar;
        zzadk.zzG(zzabp.class, zzabpVar);
    }

    private zzabp() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003င\u0002", new Object[]{"zze", "zzf", zzabo.zza, "zzg", zzabn.zza, "zzh"});
        }
        if (i11 == 3) {
            return new zzabp();
        }
        zzabl zzablVar = null;
        if (i11 == 4) {
            return new zzabm(zzablVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
