package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzms extends zzadk implements zzaes {
    private static final zzms zzb;
    private int zze;
    private long zzf;

    static {
        zzms zzmsVar = new zzms();
        zzb = zzmsVar;
        zzadk.zzG(zzms.class, zzmsVar);
    }

    private zzms() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဂ\u0000", new Object[]{"zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzms();
        }
        zzmd zzmdVar = null;
        if (i11 == 4) {
            return new zzmr(zzmdVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
