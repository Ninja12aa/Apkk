package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzpl extends zzadk implements zzaes {
    private static final zzpl zzb;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private int zzh;
    private int zzi;

    static {
        zzpl zzplVar = new zzpl();
        zzb = zzplVar;
        zzadk.zzG(zzpl.class, zzplVar);
    }

    private zzpl() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzpl();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzpk(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
