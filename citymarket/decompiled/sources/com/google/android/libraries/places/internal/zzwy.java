package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzwy extends zzadk implements zzaes {
    private static final zzwy zzb;
    private int zze;
    private int zzf;
    private boolean zzj;
    private zzadr zzg = zzadk.zzB();
    private String zzh = "";
    private String zzi = "";
    private zzadr zzk = zzadk.zzB();

    static {
        zzwy zzwyVar = new zzwy();
        zzb = zzwyVar;
        zzadk.zzG(zzwy.class, zzwyVar);
    }

    private zzwy() {
    }

    public static zzwx zza() {
        return (zzwx) zzb.zzx();
    }

    static /* synthetic */ void zzd(zzwy zzwyVar, String str) {
        zzadr zzadrVar = zzwyVar.zzg;
        if (!zzadrVar.zzc()) {
            zzwyVar.zzg = zzadk.zzC(zzadrVar);
        }
        zzwyVar.zzg.add(str);
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001င\u0000\u0002\u001a\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006\u001a", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new zzwy();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzwx(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
