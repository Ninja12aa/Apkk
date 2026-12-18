package com.google.android.gms.internal.play_billing;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzeh extends zzgg implements zzhn {
    private static final zzeh zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        zzeh zzehVar = new zzeh();
        zzb = zzehVar;
        zzgg.zzB(zzeh.class, zzehVar);
    }

    private zzeh() {
    }

    public static zzeh zzc(byte[] bArr) throws zzgs {
        return (zzeh) zzgg.zzt(zzb, bArr);
    }

    public final int zza() {
        return this.zze;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.play_billing.zzgg
    public final Object zzd(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzy(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzeh();
        }
        zzek zzekVar = null;
        if (i2 == 4) {
            return new zzeg(zzekVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final String zze() {
        return this.zzf;
    }
}
