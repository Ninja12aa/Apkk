package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzao extends zzns<zzao, zzan> implements zzow {
    private static final zzao zzb;
    private int zze;
    private zzbo zzf;
    private zzbo zzg;

    static {
        zzao zzaoVar = new zzao();
        zzb = zzaoVar;
        zzns.zzD(zzao.class, zzaoVar);
    }

    private zzao() {
    }

    public static zzan zza() {
        return zzb.zzv();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzc(zzao zzaoVar, zzbo zzboVar) {
        zzboVar.getClass();
        zzaoVar.zzf = zzboVar;
        zzaoVar.zze |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzd(zzao zzaoVar, zzbo zzboVar) {
        zzboVar.getClass();
        zzaoVar.zzg = zzboVar;
        zzaoVar.zze |= 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzC(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzao();
        }
        zzam zzamVar = null;
        if (i2 == 4) {
            return new zzan(zzamVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
