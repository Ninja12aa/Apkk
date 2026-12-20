package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzah extends zzadk implements zzaes {
    private static final zzah zzb;
    private int zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private float zzj;
    private boolean zzk;
    private zzadr zzl = zzadk.zzB();
    private zzadr zzm = zzadk.zzB();
    private zzadr zzn = zzadk.zzB();
    private int zzo;
    private long zzp;

    static {
        zzah zzahVar = new zzah();
        zzb = zzahVar;
        zzadk.zzG(zzah.class, zzahVar);
    }

    private zzah() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0003\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006ဇ\u0005\u0007\u001a\b\u001b\t\u001b\nင\u0006\u000bဂ\u0007", new Object[]{"zze", "zzf", zzao.zza, "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", zzan.class, "zzn", zzan.class, "zzo", "zzp"});
        }
        if (i11 == 3) {
            return new zzah();
        }
        zzaf zzafVar = null;
        if (i11 == 4) {
            return new zzag(zzafVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
