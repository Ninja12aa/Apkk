package O2;

import H.C0087m;
import android.util.Size;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class G0 {
    public static H.P0 a(H.N0 n02, H.L0 l02, H.J0 j02) {
        G5.i.f("type", n02);
        G5.i.f("size", l02);
        G5.i.f("streamUseCase", j02);
        return new H.P0(n02, l02, j02);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d6, code lost:
    
        if (r4 <= (r6.getHeight() * r6.getWidth())) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H.P0 b(int i6, Size size, C0087m c0087m, int i7, H.M0 m02, H.J0 j02) {
        G5.i.f("size", size);
        G5.i.f("surfaceSizeDefinition", c0087m);
        HashMap hashMap = c0087m.f1352f;
        G5.i.f("configSource", m02);
        G5.i.f("streamUseCase", j02);
        H.N0 n02 = (H.N0) H.P0.f1206h.get(Integer.valueOf(i6));
        if (n02 == null) {
            n02 = H.N0.PRIV;
        }
        H.L0 l02 = H.L0.NOT_SUPPORT;
        Size size2 = O.a.f2273a;
        int height = size.getHeight() * size.getWidth();
        if (i7 == 1) {
            if (height <= O.a.a((Size) c0087m.f1348b.get(Integer.valueOf(i6)))) {
                l02 = H.L0.S720P_16_9;
            } else if (height <= O.a.a((Size) c0087m.f1350d.get(Integer.valueOf(i6)))) {
                l02 = H.L0.S1440P_4_3;
            }
        } else if (m02 == H.M0.FEATURE_COMBINATION_TABLE) {
            Size size3 = (Size) hashMap.get(Integer.valueOf(i6));
            H.L0[] l0Arr = H.P0.f1204f;
            int length = l0Arr.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    break;
                }
                H.L0 l03 = l0Arr[i8];
                if (size.equals(l03.b())) {
                    l02 = l03;
                    break;
                }
                i8++;
            }
            if (l02 == H.L0.NOT_SUPPORT && size.equals(size3)) {
                l02 = H.L0.MAXIMUM;
            }
        } else if (height <= O.a.a(c0087m.f1347a)) {
            l02 = H.L0.VGA;
        } else if (height <= O.a.a(c0087m.f1349c)) {
            l02 = H.L0.PREVIEW;
        } else if (height <= O.a.a(c0087m.f1351e)) {
            l02 = H.L0.RECORD;
        } else {
            Size size4 = (Size) hashMap.get(Integer.valueOf(i6));
            Size size5 = (Size) c0087m.f1355i.get(Integer.valueOf(i6));
            if (size4 != null) {
            }
            if (i7 != 2) {
                l02 = H.L0.MAXIMUM;
            }
            if (size5 != null) {
                if (height <= size5.getHeight() * size5.getWidth()) {
                    l02 = H.L0.ULTRA_MAXIMUM;
                }
            }
        }
        return a(n02, l02, j02);
    }
}
