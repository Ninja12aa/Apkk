package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzul extends zzadk implements zzaes {
    private static final zzul zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        zzul zzulVar = new zzul();
        zzb = zzulVar;
        zzadk.zzG(zzul.class, zzulVar);
    }

    private zzul() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzul();
        }
        zzsz zzszVar = null;
        if (i11 == 4) {
            return new zzuk(zzszVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
