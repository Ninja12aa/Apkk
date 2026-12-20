package p198m8;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2307p1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.W1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;

/* JADX INFO: renamed from: m8.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3106f extends AbstractC2272i1 implements O1 {
    private static final C3106f zzb;
    private InterfaceC2307p1 zzd = W1.f19202d;

    static {
        C3106f c3106f = new C3106f();
        zzb = c3106f;
        AbstractC2272i1.j(C3106f.class, c3106f);
    }

    private C3106f() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C3105e.class});
        }
        if (i11 == 3) {
            return new C3106f();
        }
        C3102b c3102b = null;
        if (i11 == 4) {
            return new C3103c(c3102b);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
