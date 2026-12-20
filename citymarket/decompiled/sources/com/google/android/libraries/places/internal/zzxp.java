package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzxp extends zzadk implements zzaes {
    private static final zzxp zzb;
    private int zze;
    private int zzf;
    private int zzg = 1;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private boolean zzr;
    private int zzs;
    private int zzt;
    private int zzu;

    static {
        zzxp zzxpVar = new zzxp();
        zzb = zzxpVar;
        zzadk.zzG(zzxp.class, zzxpVar);
    }

    private zzxp() {
    }

    public static zzxm zza() {
        return (zzxm) zzb.zzx();
    }

    static /* synthetic */ void zzd(zzxp zzxpVar, boolean z10) {
        zzxpVar.zze |= 4;
        zzxpVar.zzh = z10;
    }

    static /* synthetic */ void zze(zzxp zzxpVar, boolean z10) {
        zzxpVar.zze |= 8;
        zzxpVar.zzi = z10;
    }

    static /* synthetic */ void zzf(zzxp zzxpVar, boolean z10) {
        zzxpVar.zze |= 16;
        zzxpVar.zzj = z10;
    }

    static /* synthetic */ void zzg(zzxp zzxpVar, int i10) {
        zzxpVar.zze |= 32;
        zzxpVar.zzk = i10;
    }

    static /* synthetic */ void zzh(zzxp zzxpVar, int i10) {
        zzxpVar.zze |= 64;
        zzxpVar.zzl = i10;
    }

    static /* synthetic */ void zzi(zzxp zzxpVar, int i10) {
        zzxpVar.zze |= 128;
        zzxpVar.zzm = i10;
    }

    static /* synthetic */ void zzj(zzxp zzxpVar, int i10) {
        zzxpVar.zze |= 256;
        zzxpVar.zzn = i10;
    }

    static /* synthetic */ void zzk(zzxp zzxpVar, int i10) {
        zzxpVar.zze |= 512;
        zzxpVar.zzo = i10;
    }

    static /* synthetic */ void zzl(zzxp zzxpVar, int i10) {
        zzxpVar.zze |= 1024;
        zzxpVar.zzp = i10;
    }

    static /* synthetic */ void zzm(zzxp zzxpVar, int i10) {
        zzxpVar.zze |= 2048;
        zzxpVar.zzq = i10;
    }

    static /* synthetic */ void zzn(zzxp zzxpVar, boolean z10) {
        zzxpVar.zze |= 4096;
        zzxpVar.zzr = z10;
    }

    static /* synthetic */ void zzo(zzxp zzxpVar, int i10) {
        zzxpVar.zze |= 8192;
        zzxpVar.zzs = i10;
    }

    static /* synthetic */ void zzp(zzxp zzxpVar, int i10) {
        zzxpVar.zzf = i10 - 1;
        zzxpVar.zze |= 1;
    }

    static /* synthetic */ void zzq(zzxp zzxpVar, int i10) {
        zzxpVar.zzg = i10;
        zzxpVar.zze |= 2;
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0010\u0000\u0001\u0001\u0011\u0010\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဋ\u0005\u0007ဋ\u0006\bဋ\u0007\nဋ\t\u000bဋ\n\fဋ\u000b\rဇ\f\u000eဋ\r\u000fဋ\b\u0010ဋ\u000e\u0011ဌ\u000f", new Object[]{"zze", "zzf", zzxo.zza, "zzg", zzxl.zza, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzo", "zzp", "zzq", "zzr", "zzs", "zzn", "zzt", "zzu", zzxn.zza});
        }
        if (i11 == 3) {
            return new zzxp();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzxm(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
