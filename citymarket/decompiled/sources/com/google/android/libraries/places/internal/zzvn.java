package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzvn extends zzadk implements zzaes {
    private static final zzvn zzb;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        zzvn zzvnVar = new zzvn();
        zzb = zzvnVar;
        zzadk.zzG(zzvn.class, zzvnVar);
    }

    private zzvn() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzvn();
        }
        zzsz zzszVar = null;
        if (i11 == 4) {
            return new zzvm(zzszVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
