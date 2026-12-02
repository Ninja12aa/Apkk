package c3;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0829d0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0837h0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.E0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.F0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0849n0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0870y0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.K;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends AbstractC0837h0 implements InterfaceC0870y0 {
    private static final g zzb;
    private InterfaceC0849n0 zzd = E0.f6714Q;

    static {
        g gVar = new g();
        zzb = gVar;
        AbstractC0837h0.h(g.class, gVar);
    }

    public static f n() {
        return (f) zzb.d();
    }

    public static void o(g gVar, C0780e c0780e) {
        int i6;
        InterfaceC0849n0 interfaceC0849n0 = gVar.zzd;
        if (!((K) interfaceC0849n0).f6737H) {
            int size = interfaceC0849n0.size();
            if (size == 0) {
                i6 = 10;
            } else {
                i6 = size + size;
            }
            gVar.zzd = interfaceC0849n0.b(i6);
        }
        gVar.zzd.add(c0780e);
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
                return new g();
            }
            return new F0(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C0780e.class});
        }
        return (byte) 1;
    }
}
