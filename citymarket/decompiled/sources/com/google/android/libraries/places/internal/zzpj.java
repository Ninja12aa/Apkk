package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzpj extends zzadk implements zzaes {
    private static final zzpj zzb;
    private int zze;
    private long zzf;
    private long zzg;

    static {
        zzpj zzpjVar = new zzpj();
        zzb = zzpjVar;
        zzadk.zzG(zzpj.class, zzpjVar);
    }

    private zzpj() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzpj();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzpi(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
