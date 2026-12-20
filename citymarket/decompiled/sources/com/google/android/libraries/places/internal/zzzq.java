package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzzq extends zzadk implements zzaes {
    private static final zzzq zzb;
    private zzadr zze = zzadk.zzB();

    static {
        zzzq zzzqVar = new zzzq();
        zzb = zzzqVar;
        zzadk.zzG(zzzq.class, zzzqVar);
    }

    private zzzq() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zze"});
        }
        if (i11 == 3) {
            return new zzzq();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzzp(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
