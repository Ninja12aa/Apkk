package com.google.android.gms.internal.play_billing;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzlf extends zzgg implements zzhn {
    private static final zzlf zzb;
    private int zzd;
    private int zze;

    static {
        zzlf zzlfVar = new zzlf();
        zzb = zzlfVar;
        zzgg.zzB(zzlf.class, zzlfVar);
    }

    private zzlf() {
    }

    public static zzlf zzb() {
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.play_billing.zzgg
    public final Object zzd(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzy(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zzld.zza});
        }
        if (i2 == 3) {
            return new zzlf();
        }
        zzle zzleVar = null;
        if (i2 == 4) {
            return new zzlc(zzleVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
