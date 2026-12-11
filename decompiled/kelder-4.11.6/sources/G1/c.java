package G1;

import android.app.ApplicationExitInfo;
import android.view.WindowInsetsAnimation;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public abstract /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ ApplicationExitInfo e(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* bridge */ /* synthetic */ WindowInsetsAnimation i(Object obj) {
        return (WindowInsetsAnimation) obj;
    }

    public static /* synthetic */ AccessibilityNodeInfo.CollectionInfo k(int i5) {
        return new AccessibilityNodeInfo.CollectionInfo(i5, 1, false);
    }

    public static /* synthetic */ AccessibilityNodeInfo.CollectionItemInfo l(int i5, boolean z2) {
        return new AccessibilityNodeInfo.CollectionItemInfo(0, 1, i5, 1, z2);
    }

    public static /* synthetic */ AccessibilityNodeInfo.CollectionInfo x(int i5) {
        return new AccessibilityNodeInfo.CollectionInfo(1, i5, false);
    }

    public static /* synthetic */ AccessibilityNodeInfo.CollectionItemInfo y(int i5, boolean z2) {
        return new AccessibilityNodeInfo.CollectionItemInfo(i5, 1, 0, 1, z2);
    }
}
