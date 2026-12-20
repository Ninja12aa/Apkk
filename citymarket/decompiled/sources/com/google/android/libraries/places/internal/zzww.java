package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzww extends zzadk implements zzaes {
    private static final zzww zzb;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private int zzh;

    static {
        zzww zzwwVar = new zzww();
        zzb = zzwwVar;
        zzadk.zzG(zzww.class, zzwwVar);
    }

    private zzww() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဌ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh", zzwv.zza});
        }
        if (i11 == 3) {
            return new zzww();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzwu(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
