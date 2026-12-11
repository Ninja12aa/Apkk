package androidx.camera.camera2.internal.compat.quirk;

import D.InterfaceC0119z0;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import io.flutter.plugin.platform.PlatformPlugin;
import java.util.HashMap;
import java.util.Locale;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public class ExtraCroppingQuirk implements InterfaceC0119z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f5514a;

    static {
        HashMap hashMap = new HashMap();
        f5514a = hashMap;
        hashMap.put("SM-T580", null);
        hashMap.put("SM-J710MN", new Range(21, 26));
        hashMap.put("SM-A320FL", null);
        hashMap.put("SM-G570M", null);
        hashMap.put("SM-G610F", null);
        hashMap.put("SM-G610M", new Range(21, 26));
    }

    public static Size e(int i5) {
        if (!f()) {
            return null;
        }
        int j = AbstractC1781v.j(i5);
        if (j == 0) {
            return new Size(1920, 1080);
        }
        if (j == 1) {
            return new Size(PlatformPlugin.DEFAULT_SYSTEM_UI, 720);
        }
        if (j != 2) {
            return null;
        }
        return new Size(3264, 1836);
    }

    public static boolean f() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        HashMap hashMap = f5514a;
        String str = Build.MODEL;
        Locale locale = Locale.US;
        if (!hashMap.containsKey(str.toUpperCase(locale))) {
            return false;
        }
        Range range = (Range) hashMap.get(str.toUpperCase(locale));
        if (range == null) {
            return true;
        }
        return range.contains((Range) Integer.valueOf(Build.VERSION.SDK_INT));
    }
}
