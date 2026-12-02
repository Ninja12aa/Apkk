package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzai extends zzns<zzai, zzah> implements zzow {
    private static final zzai zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;
    private long zzk;
    private String zzl = "";

    static {
        zzai zzaiVar = new zzai();
        zzb = zzaiVar;
        zzns.zzD(zzai.class, zzaiVar);
    }

    private zzai() {
    }

    public static zzah zza() {
        return zzb.zzv();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzc(zzai zzaiVar, int i) {
        zzaiVar.zze |= 1;
        zzaiVar.zzf = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzd(zzai zzaiVar, long j) {
        zzaiVar.zze |= 32;
        zzaiVar.zzk = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zze(zzai zzaiVar, int i) {
        zzaiVar.zze |= 2;
        zzaiVar.zzg = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzf(zzai zzaiVar, zzaf zzafVar) {
        zzaiVar.zzh = zzafVar.zza();
        zzaiVar.zze |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzg(zzai zzaiVar, zzal zzalVar) {
        zzaiVar.zzi = zzalVar.zza();
        zzaiVar.zze |= 8;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzC(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဌ\u0002\u0004ဌ\u0003\u0005ဇ\u0004\u0006ဂ\u0005\u0007ဈ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", zzaf.zzc(), "zzi", zzal.zzc(), "zzj", "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new zzai();
        }
        zzag zzagVar = null;
        if (i2 == 4) {
            return new zzah(zzagVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
