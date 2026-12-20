package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzsc extends zzadk implements zzaes {
    private static final zzsc zzb;
    private int zze;
    private zzadr zzf = zzadk.zzB();
    private long zzg;

    static {
        zzsc zzscVar = new zzsc();
        zzb = zzscVar;
        zzadk.zzG(zzsc.class, zzscVar);
    }

    private zzsc() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဂ\u0000", new Object[]{"zze", "zzf", zzsb.class, "zzg"});
        }
        if (i11 == 3) {
            return new zzsc();
        }
        zzri zzriVar = null;
        if (i11 == 4) {
            return new zzrz(zzriVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
