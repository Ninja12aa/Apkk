package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzpu extends zzadk implements zzaes {
    private static final zzpu zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private long zzh;
    private int zzi;
    private boolean zzj;
    private long zzk;
    private zzln zzl;
    private zzadr zzm = zzadk.zzB();

    static {
        zzpu zzpuVar = new zzpu();
        zzb = zzpuVar;
        zzadk.zzG(zzpu.class, zzpuVar);
    }

    private zzpu() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003ဂ\u0002\u0004င\u0003\u0005ဇ\u0004\u0006ဂ\u0005\u0007ဉ\u0006\b\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", zzln.class});
        }
        if (i11 == 3) {
            return new zzpu();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzpt(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
