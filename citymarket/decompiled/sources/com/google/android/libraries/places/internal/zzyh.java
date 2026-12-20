package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzyh extends zzadk implements zzaes {
    private static final zzyh zzb;
    private int zze;
    private zzadr zzf = zzadk.zzB();
    private int zzg;
    private int zzh;
    private zzzg zzi;

    static {
        zzyh zzyhVar = new zzyh();
        zzb = zzyhVar;
        zzadk.zzG(zzyh.class, zzyhVar);
    }

    private zzyh() {
    }

    public static zzyg zza() {
        return (zzyg) zzb.zzx();
    }

    static /* synthetic */ void zzd(zzyh zzyhVar, int i10) {
        zzyhVar.zze |= 2;
        zzyhVar.zzh = 1;
    }

    static /* synthetic */ void zze(zzyh zzyhVar, zzzg zzzgVar) {
        zzzgVar.getClass();
        zzyhVar.zzi = zzzgVar;
        zzyhVar.zze |= 4;
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001a\u0002ဌ\u0000\u0003ဋ\u0001\u0004ဉ\u0002", new Object[]{"zze", "zzf", "zzg", zzwd.zza, "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzyh();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzyg(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
