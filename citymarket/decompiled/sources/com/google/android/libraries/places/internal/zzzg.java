package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzzg extends zzadk implements zzaes {
    private static final zzzg zzb;
    private zzadr zze = zzadk.zzB();

    static {
        zzzg zzzgVar = new zzzg();
        zzb = zzzgVar;
        zzadk.zzG(zzzg.class, zzzgVar);
    }

    private zzzg() {
    }

    public static zzzf zza() {
        return (zzzf) zzb.zzx();
    }

    static /* synthetic */ void zzd(zzzg zzzgVar, Iterable iterable) {
        zzadr zzadrVar = zzzgVar.zze;
        if (!zzadrVar.zzc()) {
            zzzgVar.zze = zzadk.zzC(zzadrVar);
        }
        zzacc.zzt(iterable, zzzgVar.zze);
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zze"});
        }
        if (i11 == 3) {
            return new zzzg();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzzf(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
