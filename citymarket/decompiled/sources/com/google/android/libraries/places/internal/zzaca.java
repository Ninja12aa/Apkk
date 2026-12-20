package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzaca extends zzadk implements zzaes {
    private static final zzaca zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzaca zzacaVar = new zzaca();
        zzb = zzacaVar;
        zzadk.zzG(zzaca.class, zzacaVar);
    }

    private zzaca() {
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
            return new zzaca();
        }
        zzaby zzabyVar = null;
        if (i11 == 4) {
            return new zzabz(zzabyVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
