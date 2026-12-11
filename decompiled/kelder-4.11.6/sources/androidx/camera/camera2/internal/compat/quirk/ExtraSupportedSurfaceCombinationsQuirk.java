package androidx.camera.camera2.internal.compat.quirk;

import D.C0093m;
import D.InterfaceC0119z0;
import D.T0;
import D.U0;
import android.os.Build;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements InterfaceC0119z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final T0 f5515a;

    /* renamed from: b, reason: collision with root package name */
    public static final T0 f5516b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashSet f5517c;

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f5518d;

    static {
        T0 t02 = new T0();
        U0 u02 = U0.VGA;
        AbstractC1781v.h(2, u02, 0L, t02);
        U0 u03 = U0.PREVIEW;
        AbstractC1781v.h(1, u03, 0L, t02);
        U0 u04 = U0.MAXIMUM;
        AbstractC1781v.h(2, u04, 0L, t02);
        f5515a = t02;
        T0 t03 = new T0();
        t03.a(new C0093m(1, u03, 0L));
        t03.a(new C0093m(1, u02, 0L));
        AbstractC1781v.h(2, u04, 0L, t03);
        f5516b = t03;
        f5517c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO"));
        f5518d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26"));
    }

    public static boolean e() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        Iterator it = f5518d.iterator();
        while (it.hasNext()) {
            if (upperCase.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }
}
