package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzabk extends zzadk implements zzaes {
    private static final zzabk zzb;
    private int zze;
    private zzaca zzf;
    private zzaca zzg;
    private zzaca zzh;

    static {
        zzabk zzabkVar = new zzabk();
        zzb = zzabkVar;
        zzadk.zzG(zzabk.class, zzabkVar);
    }

    private zzabk() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzabk();
        }
        zzabi zzabiVar = null;
        if (i11 == 4) {
            return new zzabj(zzabiVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
