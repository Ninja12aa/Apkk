package I;

import android.content.Context;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import com.google.android.libraries.barhopper.RecognitionOptions;
import h.AbstractC1027a;
import h.C1028b;
import h.InterfaceC1029c;
import s5.C1677e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class d {
    public static Context a(Context context, String str) {
        return context.createAttributionContext(str);
    }

    public static Icon b(Uri uri) {
        return Icon.createWithAdaptiveBitmapContentUri(uri);
    }

    public static String c(Context context) {
        return context.getAttributionTag();
    }

    public static CharSequence d(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    public static String e(InterfaceC1029c interfaceC1029c) {
        if (interfaceC1029c instanceof C1028b) {
            return "image/*";
        }
        if (interfaceC1029c instanceof AbstractC1027a) {
            return null;
        }
        throw new C1677e();
    }

    public static boolean f() {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 33) {
            if (i6 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void g(Window window, boolean z3) {
        int i6;
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if (z3) {
            i6 = systemUiVisibility & (-257);
        } else {
            i6 = systemUiVisibility | RecognitionOptions.QR_CODE;
        }
        decorView.setSystemUiVisibility(i6);
        window.setDecorFitsSystemWindows(z3);
    }

    public static void h(Window window, boolean z3) {
        window.setDecorFitsSystemWindows(z3);
    }

    public static void i(EditorInfo editorInfo, CharSequence charSequence) {
        editorInfo.setInitialSurroundingSubText(charSequence, 0);
    }

    public static void j(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }
}
