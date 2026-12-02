package androidx.camera.camera2.internal.compat.quirk;

import H.InterfaceC0103u0;
import android.os.Build;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ImageCaptureFailedForVideoSnapshotQuirk implements InterfaceC0103u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f5756a = new HashSet(Arrays.asList("itel l6006", "itel w6004", "moto g(20)", "moto e13", "moto e20", "rmx3231", "rmx3511", "sm-a032f", "sm-a035m", "sm-f946u1", "tecno mobile bf6"));

    public static boolean b() {
        String str;
        String str2 = Build.MODEL;
        Locale locale = Locale.US;
        if (!f5756a.contains(str2.toLowerCase(locale))) {
            if (Build.VERSION.SDK_INT >= 31) {
                str = Build.SOC_MANUFACTURER;
                if ("Spreadtrum".equalsIgnoreCase(str)) {
                    return true;
                }
            }
            String str3 = Build.HARDWARE;
            if (!str3.toLowerCase(locale).startsWith("ums")) {
                String str4 = Build.BRAND;
                if (!"itel".equalsIgnoreCase(str4) || !str3.toLowerCase(locale).startsWith("sp")) {
                    if (!"HUAWEI".equalsIgnoreCase(str4) || !"FIG-LX1".equalsIgnoreCase(str2)) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }
}
