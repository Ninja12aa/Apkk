package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zztr extends zzadk implements zzaes {
    private static final zztr zzb;
    private int zze;
    private int zzf;
    private boolean zzg;
    private long zzh;

    static {
        zztr zztrVar = new zztr();
        zzb = zztrVar;
        zzadk.zzG(zztr.class, zztrVar);
    }

    private zztr() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဂ\u0002", new Object[]{"zze", "zzf", zztq.zza, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zztr();
        }
        zzsz zzszVar = null;
        if (i11 == 4) {
            return new zztp(zzszVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
