package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzbe extends zzns<zzbe, zzbd> implements zzow {
    private static final zzbe zzb;
    private int zze;
    private zzbo zzf;
    private zzbo zzg;
    private zzbo zzh;

    static {
        zzbe zzbeVar = new zzbe();
        zzb = zzbeVar;
        zzns.zzD(zzbe.class, zzbeVar);
    }

    private zzbe() {
    }

    public static zzbd zza() {
        return zzb.zzv();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzc(zzbe zzbeVar, zzbo zzboVar) {
        zzboVar.getClass();
        zzbeVar.zzf = zzboVar;
        zzbeVar.zze |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzd(zzbe zzbeVar, zzbo zzboVar) {
        zzboVar.getClass();
        zzbeVar.zzg = zzboVar;
        zzbeVar.zze |= 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zze(zzbe zzbeVar, zzbo zzboVar) {
        zzboVar.getClass();
        zzbeVar.zzh = zzboVar;
        zzbeVar.zze |= 4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzC(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzbe();
        }
        zzam zzamVar = null;
        if (i2 == 4) {
            return new zzbd(zzamVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
