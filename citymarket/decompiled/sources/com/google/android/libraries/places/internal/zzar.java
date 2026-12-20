package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzar extends zzadk implements zzaes {
    private static final zzar zzb;
    private int zze;
    private zzae zzf;

    static {
        zzar zzarVar = new zzar();
        zzb = zzarVar;
        zzadk.zzG(zzar.class, zzarVar);
    }

    private zzar() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzar();
        }
        zzap zzapVar = null;
        if (i11 == 4) {
            return new zzaq(zzapVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
