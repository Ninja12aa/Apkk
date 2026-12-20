package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzvb extends zzadk implements zzaes {
    private static final zzvb zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private boolean zzi;

    static {
        zzvb zzvbVar = new zzvb();
        zzb = zzvbVar;
        zzadk.zzG(zzvb.class, zzvbVar);
    }

    private zzvb() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzvb();
        }
        zzsz zzszVar = null;
        if (i11 == 4) {
            return new zzva(zzszVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
