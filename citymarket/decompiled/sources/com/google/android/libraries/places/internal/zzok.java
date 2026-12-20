package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzok extends zzadk implements zzaes {
    private static final zzok zzb;
    private int zze;
    private boolean zzf;
    private long zzg;

    static {
        zzok zzokVar = new zzok();
        zzb = zzokVar;
        zzadk.zzG(zzok.class, zzokVar);
    }

    private zzok() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဃ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzok();
        }
        zzoe zzoeVar = null;
        if (i11 == 4) {
            return new zzoj(zzoeVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
