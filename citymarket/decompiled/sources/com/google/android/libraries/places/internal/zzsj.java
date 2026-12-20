package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzsj extends zzadk implements zzaes {
    private static final zzsj zzb;
    private int zze;
    private int zzf;
    private float zzg;
    private float zzh;

    static {
        zzsj zzsjVar = new zzsj();
        zzb = zzsjVar;
        zzadk.zzG(zzsj.class, zzsjVar);
    }

    private zzsj() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ခ\u0001\u0003ခ\u0002", new Object[]{"zze", "zzf", zzsf.zza, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzsj();
        }
        zzri zzriVar = null;
        if (i11 == 4) {
            return new zzsi(zzriVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
