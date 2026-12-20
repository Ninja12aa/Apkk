package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzaj extends zzadk implements zzaes {
    private static final zzaj zzb;
    private int zze;
    private zzae zzf;
    private zzah zzg;

    static {
        zzaj zzajVar = new zzaj();
        zzb = zzajVar;
        zzadk.zzG(zzaj.class, zzajVar);
    }

    private zzaj() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzaj();
        }
        zzaf zzafVar = null;
        if (i11 == 4) {
            return new zzai(zzafVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
