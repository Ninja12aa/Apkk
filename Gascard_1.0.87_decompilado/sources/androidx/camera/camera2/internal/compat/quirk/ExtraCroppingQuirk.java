package androidx.camera.camera2.internal.compat.quirk;

import H.InterfaceC0103u0;
import H.N0;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import java.util.HashMap;
import java.util.Locale;
import x.AbstractC1881b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ExtraCroppingQuirk implements InterfaceC0103u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f5748a;

    static {
        HashMap hashMap = new HashMap();
        f5748a = hashMap;
        hashMap.put("SM-T580", null);
        hashMap.put("SM-J710MN", new Range(21, 26));
        hashMap.put("SM-A320FL", null);
        hashMap.put("SM-G570M", null);
        hashMap.put("SM-G610F", null);
        hashMap.put("SM-G610M", new Range(21, 26));
    }

    public static Size b(N0 n02) {
        if (c()) {
            int i6 = AbstractC1881b.f13998a[n02.ordinal()];
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 == 3) {
                        return new Size(3264, 1836);
                    }
                    return null;
                }
                return new Size(1280, 720);
            }
            return new Size(1920, 1080);
        }
        return null;
    }

    public static boolean c() {
        if ("samsung".equalsIgnoreCase(Build.BRAND)) {
            String str = Build.MODEL;
            Locale locale = Locale.US;
            String upperCase = str.toUpperCase(locale);
            HashMap hashMap = f5748a;
            if (hashMap.containsKey(upperCase)) {
                Range range = (Range) hashMap.get(str.toUpperCase(locale));
                if (range == null) {
                    return true;
                }
                return range.contains((Range) Integer.valueOf(Build.VERSION.SDK_INT));
            }
            return false;
        }
        return false;
    }
}
