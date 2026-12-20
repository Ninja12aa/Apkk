package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zznp extends zzadk implements zzaes {
    private static final zznp zzb;
    private int zze;
    private boolean zzf;
    private long zzg;
    private zzln zzh;
    private int zzi;

    static {
        zznp zznpVar = new zznp();
        zzb = zznpVar;
        zzadk.zzG(zznp.class, zznpVar);
    }

    private zznp() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zznp();
        }
        zznn zznnVar = null;
        if (i11 == 4) {
            return new zzno(zznnVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
