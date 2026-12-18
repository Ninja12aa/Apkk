package com.google.android.gms.internal.play_billing;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzja extends zzgg implements zzhn {
    private static final zzja zzb;
    private int zzd = 0;
    private Object zze;

    static {
        zzja zzjaVar = new zzja();
        zzb = zzjaVar;
        zzgg.zzB(zzja.class, zzjaVar);
    }

    private zzja() {
    }

    public static zziy zza() {
        return (zziy) zzb.zzp();
    }

    public static zzja zzc() {
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zze(zzja zzjaVar, String str) {
        str.getClass();
        zzjaVar.zzd = 3;
        zzjaVar.zze = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.play_billing.zzgg
    public final Object zzd(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zzhv(zzb, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"zze", "zzd", zzih.class, zzgz.class});
        }
        if (i2 == 3) {
            return new zzja();
        }
        zziz zzizVar = null;
        if (i2 == 4) {
            return new zziy(zzizVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
