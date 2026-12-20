package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzaaf extends zzadk implements zzaes {
    private static final zzaaf zzb;
    private int zze;
    private String zzf = "";
    private int zzg;

    static {
        zzaaf zzaafVar = new zzaaf();
        zzb = zzaafVar;
        zzadk.zzG(zzaaf.class, zzaafVar);
    }

    private zzaaf() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzaaf();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzaae(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
