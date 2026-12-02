package x4;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0829d0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0837h0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.E0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.F0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0849n0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0870y0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: x4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1893c extends AbstractC0837h0 implements InterfaceC0870y0 {
    private static final C1893c zzb;
    private InterfaceC0849n0 zzd = E0.f6714Q;

    static {
        C1893c c1893c = new C1893c();
        zzb = c1893c;
        AbstractC0837h0.h(C1893c.class, c1893c);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0837h0
    public final Object m(int i6, AbstractC0837h0 abstractC0837h0) {
        int i7 = i6 - 1;
        if (i7 != 0) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 4) {
                        if (i7 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new AbstractC0829d0(zzb);
                }
                return new C1893c();
            }
            return new F0(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C1892b.class});
        }
        return (byte) 1;
    }
}
