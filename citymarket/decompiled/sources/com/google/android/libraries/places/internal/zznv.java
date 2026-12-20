package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zznv extends zzadk implements zzaes {
    private static final zznv zzb;
    private int zze;
    private zznr zzf;
    private zzadr zzg = zzadk.zzB();
    private int zzh;
    private int zzi;

    static {
        zznv zznvVar = new zznv();
        zzb = zznvVar;
        zzadk.zzG(zznv.class, zznvVar);
    }

    private zznv() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဌ\u0001\u0004ဌ\u0002", new Object[]{"zze", "zzf", "zzg", zznp.class, "zzh", zznu.zza, "zzi", zznt.zza});
        }
        if (i11 == 3) {
            return new zznv();
        }
        zznn zznnVar = null;
        if (i11 == 4) {
            return new zzns(zznnVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
