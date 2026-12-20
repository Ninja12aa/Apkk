package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzro extends zzadk implements zzaes {
    private static final zzro zzb;
    private int zze;
    private int zzg;
    private String zzf = "";
    private zzadr zzh = zzadk.zzB();

    static {
        zzro zzroVar = new zzro();
        zzb = zzroVar;
        zzadk.zzG(zzro.class, zzroVar);
    }

    private zzro() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002င\u0001\u0003\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", zzrn.class});
        }
        if (i11 == 3) {
            return new zzro();
        }
        zzri zzriVar = null;
        if (i11 == 4) {
            return new zzrl(zzriVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
