package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzaal extends zzadk implements zzaes {
    private static final zzaal zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzaal zzaalVar = new zzaal();
        zzb = zzaalVar;
        zzadk.zzG(zzaal.class, zzaalVar);
    }

    private zzaal() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzaal();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzaak(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
