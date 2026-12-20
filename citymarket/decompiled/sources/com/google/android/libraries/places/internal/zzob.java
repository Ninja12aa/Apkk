package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzob extends zzadk implements zzaes {
    private static final zzob zzb;
    private int zze;
    private int zzf = 1;
    private zzod zzg;
    private zzny zzh;

    static {
        zzob zzobVar = new zzob();
        zzb = zzobVar;
        zzadk.zzG(zzob.class, zzobVar);
    }

    private zzob() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", zzoa.zza, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzob();
        }
        zznw zznwVar = null;
        if (i11 == 4) {
            return new zznz(zznwVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
