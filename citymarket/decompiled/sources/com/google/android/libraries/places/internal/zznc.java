package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zznc extends zzadk implements zzaes {
    private static final zznc zzb;
    private int zze;
    private int zzf;
    private zznb zzg;

    static {
        zznc zzncVar = new zznc();
        zzb = zzncVar;
        zzadk.zzG(zznc.class, zzncVar);
    }

    private zznc() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", zzmy.zza, "zzg"});
        }
        if (i11 == 3) {
            return new zznc();
        }
        zzmw zzmwVar = null;
        if (i11 == 4) {
            return new zzmx(zzmwVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
