package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzze extends zzadk implements zzaes {
    private static final zzze zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        zzze zzzeVar = new zzze();
        zzb = zzzeVar;
        zzadk.zzG(zzze.class, zzzeVar);
    }

    private zzze() {
    }

    public static zzzc zza() {
        return (zzzc) zzb.zzx();
    }

    static /* synthetic */ void zzd(zzze zzzeVar, int i10) {
        zzzeVar.zzf = 1;
        zzzeVar.zze = 1 | zzzeVar.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002င\u0001\u0003ဇ\u0002", new Object[]{"zze", "zzf", zzzd.zza, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzze();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzzc(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
