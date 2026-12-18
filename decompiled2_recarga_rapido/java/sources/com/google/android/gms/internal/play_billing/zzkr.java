package com.google.android.gms.internal.play_billing;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzkr extends zzgg implements zzhn {
    private static final zzkr zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private zzkb zzg;
    private zzke zzh;

    static {
        zzkr zzkrVar = new zzkr();
        zzb = zzkrVar;
        zzgg.zzB(zzkr.class, zzkrVar);
    }

    private zzkr() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzG(zzkr zzkrVar, zzlb zzlbVar) {
        zzlbVar.getClass();
        zzkrVar.zzf = zzlbVar;
        zzkrVar.zze = 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzH(zzkr zzkrVar, zzlf zzlfVar) {
        zzkrVar.zzf = zzlfVar;
        zzkrVar.zze = 4;
    }

    public static zzkp zza() {
        return (zzkp) zzb.zzp();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzc(zzkr zzkrVar, zzjg zzjgVar) {
        zzkrVar.zzf = zzjgVar;
        zzkrVar.zze = 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zze(zzkr zzkrVar, zzjk zzjkVar) {
        zzkrVar.zzf = zzjkVar;
        zzkrVar.zze = 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzf(zzkr zzkrVar, zzjs zzjsVar) {
        zzjsVar.getClass();
        zzkrVar.zzf = zzjsVar;
        zzkrVar.zze = 7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzg(zzkr zzkrVar, zzjy zzjyVar) {
        zzjyVar.getClass();
        zzkrVar.zzf = zzjyVar;
        zzkrVar.zze = 5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzh(zzkr zzkrVar, zzkb zzkbVar) {
        zzkbVar.getClass();
        zzkrVar.zzg = zzkbVar;
        zzkrVar.zzd |= 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.play_billing.zzgg
    public final Object zzd(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzy(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", zzjg.class, zzjk.class, zzlf.class, zzjy.class, "zzh", zzjs.class, zzlb.class});
        }
        if (i2 == 3) {
            return new zzkr();
        }
        zzkq zzkqVar = null;
        if (i2 == 4) {
            return new zzkp(zzkqVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
