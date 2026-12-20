package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzqs extends zzadk implements zzaes {
    private static final zzqs zzb;
    private int zze;
    private long zzf;
    private int zzg;
    private int zzh;
    private float zzi;
    private float zzj;

    static {
        zzqs zzqsVar = new zzqs();
        zzb = zzqsVar;
        zzadk.zzG(zzqs.class, zzqsVar);
    }

    private zzqs() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001စ\u0000\u0002င\u0001\u0003င\u0002\u0004ခ\u0003\u0005ခ\u0004", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzqs();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzqr(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
