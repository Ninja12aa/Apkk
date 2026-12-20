package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzyo extends zzadk implements zzaes {
    private static final zzyo zzb;
    private int zze;
    private zzwy zzf;
    private int zzg;
    private int zzh;
    private zzzg zzi;

    static {
        zzyo zzyoVar = new zzyo();
        zzb = zzyoVar;
        zzadk.zzG(zzyo.class, zzyoVar);
    }

    private zzyo() {
    }

    public static zzym zza() {
        return (zzym) zzb.zzx();
    }

    static /* synthetic */ void zzd(zzyo zzyoVar, int i10) {
        zzyoVar.zze |= 4;
        zzyoVar.zzh = i10;
    }

    static /* synthetic */ void zze(zzyo zzyoVar, zzzg zzzgVar) {
        zzzgVar.getClass();
        zzyoVar.zzi = zzzgVar;
        zzyoVar.zze |= 8;
    }

    static /* synthetic */ void zzf(zzyo zzyoVar, int i10) {
        zzyoVar.zzg = i10 - 1;
        zzyoVar.zze |= 2;
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဌ\u0001\u0003င\u0002\u0004ဉ\u0003", new Object[]{"zze", "zzf", "zzg", zzyn.zza, "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzyo();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzym(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
