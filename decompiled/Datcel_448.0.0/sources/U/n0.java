package U;

import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public abstract /* synthetic */ class n0 {
    public static /* synthetic */ AccessibilityNodeInfo.CollectionInfo h(int i9) {
        return new AccessibilityNodeInfo.CollectionInfo(i9, 1, false);
    }

    public static /* synthetic */ AccessibilityNodeInfo.CollectionItemInfo i(int i9, boolean z8) {
        return new AccessibilityNodeInfo.CollectionItemInfo(i9, 1, 0, 1, z8);
    }

    public static /* synthetic */ AccessibilityNodeInfo.CollectionInfo s(int i9) {
        return new AccessibilityNodeInfo.CollectionInfo(1, i9, false);
    }

    public static /* synthetic */ AccessibilityNodeInfo.CollectionItemInfo t(int i9, boolean z8) {
        return new AccessibilityNodeInfo.CollectionItemInfo(0, 1, i9, 1, z8);
    }
}
