package com.google.android.gms.internal.play_billing;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzjs extends zzgg implements zzhn {
    private static final zzjs zzb;

    static {
        zzjs zzjsVar = new zzjs();
        zzb = zzjsVar;
        zzgg.zzB(zzjs.class, zzjsVar);
    }

    private zzjs() {
    }

    public static zzjs zzb() {
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.play_billing.zzgg
    public final Object zzd(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        zzjr zzjrVar = null;
        if (i2 == 2) {
            return zzy(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new zzjs();
        }
        if (i2 == 4) {
            return new zzjq(zzjrVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
