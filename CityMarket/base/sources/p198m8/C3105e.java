package p198m8;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;

/* JADX INFO: renamed from: m8.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3105e extends AbstractC2272i1 implements O1 {
    private static final C3105e zzb;
    private int zzd;
    private int zze;
    private H0 zzf = H0.f19146b;

    static {
        C3105e c3105e = new C3105e();
        zzb = c3105e;
        AbstractC2272i1.j(C3105e.class, c3105e);
    }

    private C3105e() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C3105e();
        }
        C3102b c3102b = null;
        if (i11 == 4) {
            return new C3104d(c3102b);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
