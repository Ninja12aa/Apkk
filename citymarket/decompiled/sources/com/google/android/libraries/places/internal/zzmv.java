package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzmv extends zzadk implements zzaes {
    private static final zzmv zzb;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private boolean zzh;

    static {
        zzmv zzmvVar = new zzmv();
        zzb = zzmvVar;
        zzadk.zzG(zzmv.class, zzmvVar);
    }

    private zzmv() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဇ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzmv();
        }
        zzmt zzmtVar = null;
        if (i11 == 4) {
            return new zzmu(zzmtVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
