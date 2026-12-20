package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzyl extends zzadk implements zzaes {
    private static final zzyl zzb;

    static {
        zzyl zzylVar = new zzyl();
        zzb = zzylVar;
        zzadk.zzG(zzyl.class, zzylVar);
    }

    private zzyl() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        zzvo zzvoVar = null;
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0000", null);
        }
        if (i11 == 3) {
            return new zzyl();
        }
        if (i11 == 4) {
            return new zzyk(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
