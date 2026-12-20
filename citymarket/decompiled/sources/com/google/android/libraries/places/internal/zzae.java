package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzae extends zzadk implements zzaes {
    private static final zzae zzb;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    static {
        zzae zzaeVar = new zzae();
        zzb = zzaeVar;
        zzadk.zzG(zzae.class, zzaeVar);
    }

    private zzae() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007", new Object[]{"zze", "zzf", zzad.zza, "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i11 == 3) {
            return new zzae();
        }
        zzab zzabVar = null;
        if (i11 == 4) {
            return new zzac(zzabVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
