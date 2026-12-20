package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzaa extends zzadk implements zzaes {
    private static final zzaa zzb;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        zzaa zzaaVar = new zzaa();
        zzb = zzaaVar;
        zzadk.zzG(zzaa.class, zzaaVar);
    }

    private zzaa() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzaa();
        }
        zzy zzyVar = null;
        if (i11 == 4) {
            return new zzz(zzyVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
