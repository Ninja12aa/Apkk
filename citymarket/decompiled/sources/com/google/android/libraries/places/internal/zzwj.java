package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzwj extends zzadk implements zzaes {
    private static final zzwj zzb;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    static {
        zzwj zzwjVar = new zzwj();
        zzb = zzwjVar;
        zzadk.zzG(zzwj.class, zzwjVar);
    }

    private zzwj() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzwj();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzwi(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
