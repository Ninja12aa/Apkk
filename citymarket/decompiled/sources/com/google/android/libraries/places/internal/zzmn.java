package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzmn extends zzadk implements zzaes {
    private static final zzmn zzb;
    private int zze;
    private int zzf;
    private String zzg = "";

    static {
        zzmn zzmnVar = new zzmn();
        zzb = zzmnVar;
        zzadk.zzG(zzmn.class, zzmnVar);
    }

    private zzmn() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", zzmm.zza, "zzg"});
        }
        if (i11 == 3) {
            return new zzmn();
        }
        zzmd zzmdVar = null;
        if (i11 == 4) {
            return new zzml(zzmdVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
