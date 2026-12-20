package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzom extends zzadk implements zzaes {
    private static final zzom zzb;
    private int zze;
    private boolean zzf;
    private boolean zzg;

    static {
        zzom zzomVar = new zzom();
        zzb = zzomVar;
        zzadk.zzG(zzom.class, zzomVar);
    }

    private zzom() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzom();
        }
        zzoe zzoeVar = null;
        if (i11 == 4) {
            return new zzol(zzoeVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
