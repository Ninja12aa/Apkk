package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzabe extends zzadk implements zzaes {
    private static final zzabe zzb;
    private zzadr zze = zzadk.zzB();

    static {
        zzabe zzabeVar = new zzabe();
        zzb = zzabeVar;
        zzadk.zzG(zzabe.class, zzabeVar);
    }

    private zzabe() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", zzabp.class});
        }
        if (i11 == 3) {
            return new zzabe();
        }
        zzabc zzabcVar = null;
        if (i11 == 4) {
            return new zzabd(zzabcVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
