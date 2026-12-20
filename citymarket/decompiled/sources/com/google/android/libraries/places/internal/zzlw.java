package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzlw extends zzadk implements zzaes {
    private static final zzlw zzb;
    private int zze;
    private zzlq zzf;
    private zzma zzg;
    private zzmc zzh;
    private zzox zzi;
    private int zzj;

    static {
        zzlw zzlwVar = new zzlw();
        zzb = zzlwVar;
        zzadk.zzG(zzlw.class, zzlwVar);
    }

    private zzlw() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဋ\u0004", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzlw();
        }
        zzlo zzloVar = null;
        if (i11 == 4) {
            return new zzlv(zzloVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
