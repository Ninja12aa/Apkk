package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzxk extends zzadk implements zzaes {
    private static final zzxk zzb;
    private int zze;
    private zzor zzg;
    private zzwy zzh;
    private byte zzi = 2;
    private String zzf = "";

    static {
        zzxk zzxkVar = new zzxk();
        zzb = zzxkVar;
        zzadk.zzG(zzxk.class, zzxkVar);
    }

    private zzxk() {
    }

    public static zzxj zza() {
        return (zzxj) zzb.zzx();
    }

    static /* synthetic */ void zzd(zzxk zzxkVar, zzwy zzwyVar) {
        zzxkVar.zzh = zzwyVar;
        zzxkVar.zze |= 4;
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᐉ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzxk();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzxj(zzvoVar);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzi = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
