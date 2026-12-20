package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzwh extends zzadk implements zzaes {
    private static final zzwh zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzwh zzwhVar = new zzwh();
        zzb = zzwhVar;
        zzadk.zzG(zzwh.class, zzwhVar);
    }

    private zzwh() {
    }

    public static zzwg zza() {
        return (zzwg) zzb.zzx();
    }

    static /* synthetic */ void zzd(zzwh zzwhVar, int i10) {
        zzwhVar.zze |= 1;
        zzwhVar.zzf = 1;
    }

    static /* synthetic */ void zze(zzwh zzwhVar, int i10) {
        zzwhVar.zze |= 2;
        zzwhVar.zzg = i10;
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzwh();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzwg(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
