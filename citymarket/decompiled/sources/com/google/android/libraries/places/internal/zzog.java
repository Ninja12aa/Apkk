package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzog extends zzadk implements zzaes {
    private static final zzog zzb;

    static {
        zzog zzogVar = new zzog();
        zzb = zzogVar;
        zzadk.zzG(zzog.class, zzogVar);
    }

    private zzog() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        zzoe zzoeVar = null;
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0000", null);
        }
        if (i11 == 3) {
            return new zzog();
        }
        if (i11 == 4) {
            return new zzof(zzoeVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
