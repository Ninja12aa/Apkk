package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzbj extends zzns<zzbj, zzbi> implements zzow {
    private static final zzbj zzb;
    private int zze;
    private zzbo zzf;
    private zzbo zzg;
    private zzbo zzh;
    private zzbo zzi;

    static {
        zzbj zzbjVar = new zzbj();
        zzb = zzbjVar;
        zzns.zzD(zzbj.class, zzbjVar);
    }

    private zzbj() {
    }

    public static zzbi zza() {
        return zzb.zzv();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzc(zzbj zzbjVar, zzbo zzboVar) {
        zzboVar.getClass();
        zzbjVar.zzf = zzboVar;
        zzbjVar.zze |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzd(zzbj zzbjVar, zzbo zzboVar) {
        zzboVar.getClass();
        zzbjVar.zzg = zzboVar;
        zzbjVar.zze |= 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zze(zzbj zzbjVar, zzbo zzboVar) {
        zzboVar.getClass();
        zzbjVar.zzh = zzboVar;
        zzbjVar.zze |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzf(zzbj zzbjVar, zzbo zzboVar) {
        zzboVar.getClass();
        zzbjVar.zzi = zzboVar;
        zzbjVar.zze |= 8;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzC(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzbj();
        }
        zzam zzamVar = null;
        if (i2 == 4) {
            return new zzbi(zzamVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
