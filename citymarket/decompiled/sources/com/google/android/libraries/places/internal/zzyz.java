package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzyz extends zzadk implements zzaes {
    private static final zzyz zzb;
    private int zze;
    private int zzg;
    private boolean zzi;
    private zzadr zzf = zzadk.zzB();
    private String zzh = "";

    static {
        zzyz zzyzVar = new zzyz();
        zzb = zzyzVar;
        zzadk.zzG(zzyz.class, zzyzVar);
    }

    private zzyz() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001a\u0002ဌ\u0000\u0003ဈ\u0001\u0004ဇ\u0002", new Object[]{"zze", "zzf", "zzg", zzyw.zza, "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzyz();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzyy(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
