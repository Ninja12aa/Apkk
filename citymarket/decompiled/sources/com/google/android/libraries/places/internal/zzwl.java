package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzwl extends zzadk implements zzaes {
    private static final zzwl zzb;
    private int zze;
    private zzado zzf = zzadk.zzz();
    private zzadr zzg = zzadk.zzB();
    private String zzh = "";
    private boolean zzi;
    private int zzj;

    static {
        zzwl zzwlVar = new zzwl();
        zzb = zzwlVar;
        zzadk.zzG(zzwl.class, zzwlVar);
    }

    private zzwl() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001\u0016\u0002\u001a\u0003ဈ\u0000\u0004ဇ\u0001\u0005ဋ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzwl();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzwk(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
