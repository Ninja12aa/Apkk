package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zznb extends zzadk implements zzaes {
    private static final zznb zzb;
    private int zze;
    private int zzf;
    private long zzg;
    private long zzh;

    static {
        zznb zznbVar = new zznb();
        zzb = zznbVar;
        zzadk.zzG(zznb.class, zznbVar);
    }

    private zznb() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဃ\u0001\u0003ဃ\u0002", new Object[]{"zze", "zzf", zzna.zza, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zznb();
        }
        zzmw zzmwVar = null;
        if (i11 == 4) {
            return new zzmz(zzmwVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
