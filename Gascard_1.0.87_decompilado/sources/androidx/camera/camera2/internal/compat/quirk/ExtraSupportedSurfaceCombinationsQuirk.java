package androidx.camera.camera2.internal.compat.quirk;

import B.AbstractC0025m0;
import H.InterfaceC0103u0;
import H.K0;
import H.L0;
import H.N0;
import H.P0;
import android.os.Build;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements InterfaceC0103u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final K0 f5749a;

    /* renamed from: b, reason: collision with root package name */
    public static final K0 f5750b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashSet f5751c;

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f5752d;

    static {
        K0 k02 = new K0();
        N0 n02 = N0.YUV;
        L0 l02 = L0.VGA;
        k02.a(P0.a(n02, l02));
        N0 n03 = N0.PRIV;
        L0 l03 = L0.PREVIEW;
        k02.a(P0.a(n03, l03));
        L0 l04 = L0.MAXIMUM;
        k02.a(P0.a(n02, l04));
        f5749a = k02;
        K0 k03 = new K0();
        AbstractC0025m0.v(n03, l03, k03, n03, l02);
        k03.a(P0.a(n02, l04));
        f5750b = k03;
        f5751c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO", "PIXEL 9", "PIXEL 9 PRO", "PIXEL 9 PRO XL", "PIXEL 9 PRO FOLD"));
        f5752d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26", "SM-S931", "SM-S936", "SM-S937", "SM-S938", "SCG31", "SCG32", "SC-51F", "SC-52F"));
    }

    public static boolean b() {
        if ("samsung".equalsIgnoreCase(Build.BRAND)) {
            String upperCase = Build.MODEL.toUpperCase(Locale.US);
            Iterator it = f5752d.iterator();
            while (it.hasNext()) {
                if (upperCase.startsWith((String) it.next())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
