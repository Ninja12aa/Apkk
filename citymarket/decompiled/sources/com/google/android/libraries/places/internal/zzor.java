package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzor extends zzadk implements zzaes {
    private static final zzor zzb;
    private int zze;
    private zzop zzf;
    private zzop zzg;
    private byte zzh = 2;

    static {
        zzor zzorVar = new zzor();
        zzb = zzorVar;
        zzadk.zzG(zzor.class, zzorVar);
    }

    private zzor() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzor();
        }
        zzon zzonVar = null;
        if (i11 == 4) {
            return new zzoq(zzonVar);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzh = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
