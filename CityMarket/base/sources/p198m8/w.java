package p198m8;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2307p1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.W1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class w extends AbstractC2272i1 implements O1 {
    private static final w zzb;
    private int zzd;
    private String zze = "";
    private InterfaceC2307p1 zzf = W1.f19202d;

    static {
        w wVar = new w();
        zzb = wVar;
        AbstractC2272i1.j(w.class, wVar);
    }

    private w() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzd", "zze", "zzf", J.class});
        }
        if (i11 == 3) {
            return new w();
        }
        C3102b c3102b = null;
        if (i11 == 4) {
            return new v(c3102b);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
