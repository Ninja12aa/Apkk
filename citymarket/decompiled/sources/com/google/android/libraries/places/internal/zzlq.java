package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzlq extends zzadk implements zzaes {
    private static final zzlq zzb;
    private int zze;
    private zzly zzf;
    private int zzg;

    static {
        zzlq zzlqVar = new zzlq();
        zzb = zzlqVar;
        zzadk.zzG(zzlq.class, zzlqVar);
    }

    private zzlq() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဋ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzlq();
        }
        zzlo zzloVar = null;
        if (i11 == 4) {
            return new zzlp(zzloVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
