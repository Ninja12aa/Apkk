package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzni extends zzadk implements zzaes {
    private static final zzni zzb;
    private int zze;
    private zznk zzg;
    private zznm zzh;
    private zzabx zzi;
    private byte zzj = 2;
    private int zzf = 1;

    static {
        zzni zzniVar = new zzni();
        zzb = zzniVar;
        zzadk.zzG(zzni.class, zzniVar);
    }

    private zzni() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzj);
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ᐉ\u0003", new Object[]{"zze", "zzf", zznh.zza, "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzni();
        }
        zznf zznfVar = null;
        if (i11 == 4) {
            return new zzng(zznfVar);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzj = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
