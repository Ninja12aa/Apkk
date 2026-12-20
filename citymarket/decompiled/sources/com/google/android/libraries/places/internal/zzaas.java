package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzaas extends zzadk implements zzaes {
    private static final zzaas zzb;
    private int zze;
    private long zzf;
    private int zzg;

    static {
        zzaas zzaasVar = new zzaas();
        zzb = zzaasVar;
        zzadk.zzG(zzaas.class, zzaasVar);
    }

    private zzaas() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဏ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzaas();
        }
        zzaaq zzaaqVar = null;
        if (i11 == 4) {
            return new zzaar(zzaaqVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
