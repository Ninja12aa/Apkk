package G1;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class e {
    public static final View a(Activity activity) {
        if (R1.a.b(e.class) || activity == null) {
            return null;
        }
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return null;
            }
            return window.getDecorView().getRootView();
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            R1.a.a(th, e.class);
            return null;
        }
    }

    public static final boolean b() {
        String str = Build.FINGERPRINT;
        G5.i.e("FINGERPRINT", str);
        if (!O5.p.g(str, "generic") && !O5.p.g(str, "unknown")) {
            String str2 = Build.MODEL;
            G5.i.e("MODEL", str2);
            if (!O5.h.h(str2, "google_sdk", false) && !O5.h.h(str2, "Emulator", false) && !O5.h.h(str2, "Android SDK built for x86", false)) {
                String str3 = Build.MANUFACTURER;
                G5.i.e("MANUFACTURER", str3);
                if (!O5.h.h(str3, "Genymotion", false)) {
                    String str4 = Build.BRAND;
                    G5.i.e("BRAND", str4);
                    if (O5.p.g(str4, "generic")) {
                        String str5 = Build.DEVICE;
                        G5.i.e("DEVICE", str5);
                        if (O5.p.g(str5, "generic")) {
                            return true;
                        }
                    }
                    if (!"google_sdk".equals(Build.PRODUCT)) {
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

    public static int c(Context context, int i6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i6});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }
}
