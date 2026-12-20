package p198m8;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L extends AbstractC2272i1 implements O1 {
    private static final L zzb;
    private int zzd;
    private double zze;
    private double zzf;
    private byte zzg = 2;

    static {
        L l9 = new L();
        zzb = l9;
        AbstractC2272i1.j(L.class, l9);
    }

    private L() {
    }

    public static L w() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔀ\u0000\u0002ᔀ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new L();
        }
        C3102b c3102b = null;
        if (i11 == 4) {
            return new K(c3102b);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzg = abstractC2272i1 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final double t() {
        return this.zze;
    }

    public final double u() {
        return this.zzf;
    }
}
