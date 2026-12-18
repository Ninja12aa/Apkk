package com.google.android.gms.internal.play_billing;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzkb extends zzgg implements zzhn {
    private static final zzkb zzb;
    private int zzd;
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzs;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";

    static {
        zzkb zzkbVar = new zzkb();
        zzb = zzkbVar;
        zzgg.zzB(zzkb.class, zzkbVar);
    }

    private zzkb() {
    }

    public static /* synthetic */ void zzG(zzkb zzkbVar, long j) {
        zzkbVar.zzd |= 512;
        zzkbVar.zzn = 912213584L;
    }

    public static /* synthetic */ void zzH(zzkb zzkbVar, String str) {
        str.getClass();
        zzkbVar.zzd |= 4;
        zzkbVar.zzg = str;
    }

    public static /* synthetic */ void zzI(zzkb zzkbVar, String str) {
        str.getClass();
        zzkbVar.zzd |= 1024;
        zzkbVar.zzo = str;
    }

    public static /* synthetic */ void zzJ(zzkb zzkbVar, String str) {
        str.getClass();
        zzkbVar.zzd |= 8192;
        zzkbVar.zzr = str;
    }

    public static /* synthetic */ void zzK(zzkb zzkbVar, String str) {
        str.getClass();
        zzkbVar.zzd |= 4096;
        zzkbVar.zzq = str;
    }

    public static /* synthetic */ void zzL(zzkb zzkbVar, String str) {
        str.getClass();
        zzkbVar.zzd |= 2048;
        zzkbVar.zzp = str;
    }

    public static /* synthetic */ void zzM(zzkb zzkbVar, int i) {
        zzkbVar.zzd |= 16384;
        zzkbVar.zzs = i;
    }

    public static /* synthetic */ void zzN(zzkb zzkbVar, boolean z) {
        zzkbVar.zzd |= 64;
        zzkbVar.zzk = z;
    }

    public static /* synthetic */ void zzO(zzkb zzkbVar, String str) {
        str.getClass();
        zzkbVar.zzd |= 1;
        zzkbVar.zze = str;
    }

    public static /* synthetic */ void zzP(zzkb zzkbVar, String str) {
        zzkbVar.zzd |= 2;
        zzkbVar.zzf = str;
    }

    public static zzjz zza() {
        return (zzjz) zzb.zzp();
    }

    public static /* synthetic */ void zzc(zzkb zzkbVar, int i) {
        zzkbVar.zzd |= 128;
        zzkbVar.zzl = i;
    }

    public static /* synthetic */ void zze(zzkb zzkbVar, int i) {
        zzkbVar.zzd |= 256;
        zzkbVar.zzm = i;
    }

    public static /* synthetic */ void zzf(zzkb zzkbVar, int i) {
        zzkbVar.zzd |= 8;
        zzkbVar.zzh = i;
    }

    public static /* synthetic */ void zzg(zzkb zzkbVar, long j) {
        zzkbVar.zzd |= 16;
        zzkbVar.zzi = j;
    }

    public static /* synthetic */ void zzh(zzkb zzkbVar, long j) {
        zzkbVar.zzd |= 32;
        zzkbVar.zzj = j;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgg
    public final Object zzd(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzy(zzb, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fင\u000e", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new zzkb();
        }
        if (i2 == 4) {
            return new zzjz(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
