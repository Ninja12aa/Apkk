package o0;

import H.O;
import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1493c {

    /* renamed from: c, reason: collision with root package name */
    public static final C1493c f12172c;

    /* renamed from: d, reason: collision with root package name */
    public static final C1493c f12173d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1493c f12174e;

    /* renamed from: f, reason: collision with root package name */
    public static final C1493c f12175f;

    /* renamed from: a, reason: collision with root package name */
    public final Object f12176a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12177b;

    static {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction8;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction9;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction10;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction11;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction12;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction13;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction14;
        new C1493c(null, 1, null);
        new C1493c(null, 2, null);
        new C1493c(null, 4, null);
        new C1493c(null, 8, null);
        new C1493c(null, 16, null);
        new C1493c(null, 32, null);
        new C1493c(null, 64, null);
        new C1493c(null, RecognitionOptions.ITF, null);
        new C1493c(null, RecognitionOptions.QR_CODE, e.class);
        new C1493c(null, RecognitionOptions.UPC_A, e.class);
        new C1493c(null, RecognitionOptions.UPC_E, f.class);
        new C1493c(null, RecognitionOptions.PDF417, f.class);
        f12172c = new C1493c(null, RecognitionOptions.AZTEC, null);
        f12173d = new C1493c(null, 8192, null);
        new C1493c(null, 16384, null);
        new C1493c(null, RecognitionOptions.TEZ_CODE, null);
        new C1493c(null, 65536, null);
        new C1493c(null, 131072, j.class);
        new C1493c(null, 262144, null);
        new C1493c(null, 524288, null);
        new C1493c(null, 1048576, null);
        new C1493c(null, 2097152, k.class);
        int i6 = Build.VERSION.SDK_INT;
        new C1493c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null);
        new C1493c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, h.class);
        f12174e = new C1493c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null);
        new C1493c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null);
        f12175f = new C1493c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null);
        new C1493c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null);
        if (i6 >= 29) {
            accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP;
        } else {
            accessibilityAction = null;
        }
        new C1493c(accessibilityAction, R.id.accessibilityActionPageUp, null);
        if (i6 >= 29) {
            accessibilityAction2 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
        } else {
            accessibilityAction2 = null;
        }
        new C1493c(accessibilityAction2, R.id.accessibilityActionPageDown, null);
        if (i6 >= 29) {
            accessibilityAction3 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT;
        } else {
            accessibilityAction3 = null;
        }
        new C1493c(accessibilityAction3, R.id.accessibilityActionPageLeft, null);
        if (i6 >= 29) {
            accessibilityAction4 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
        } else {
            accessibilityAction4 = null;
        }
        new C1493c(accessibilityAction4, R.id.accessibilityActionPageRight, null);
        new C1493c(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null);
        new C1493c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, i.class);
        if (i6 >= 26) {
            accessibilityAction5 = AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW;
        } else {
            accessibilityAction5 = null;
        }
        new C1493c(accessibilityAction5, R.id.accessibilityActionMoveWindow, g.class);
        if (i6 >= 28) {
            accessibilityAction6 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
        } else {
            accessibilityAction6 = null;
        }
        new C1493c(accessibilityAction6, R.id.accessibilityActionShowTooltip, null);
        if (i6 >= 28) {
            accessibilityAction7 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
        } else {
            accessibilityAction7 = null;
        }
        new C1493c(accessibilityAction7, R.id.accessibilityActionHideTooltip, null);
        if (i6 >= 30) {
            accessibilityAction8 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD;
        } else {
            accessibilityAction8 = null;
        }
        new C1493c(accessibilityAction8, R.id.accessibilityActionPressAndHold, null);
        if (i6 >= 30) {
            accessibilityAction9 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
        } else {
            accessibilityAction9 = null;
        }
        new C1493c(accessibilityAction9, R.id.accessibilityActionImeEnter, null);
        if (i6 >= 32) {
            accessibilityAction10 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START;
        } else {
            accessibilityAction10 = null;
        }
        new C1493c(accessibilityAction10, R.id.ALT, null);
        if (i6 >= 32) {
            accessibilityAction11 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
        } else {
            accessibilityAction11 = null;
        }
        new C1493c(accessibilityAction11, R.id.CTRL, null);
        if (i6 >= 32) {
            accessibilityAction12 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
        } else {
            accessibilityAction12 = null;
        }
        new C1493c(accessibilityAction12, R.id.FUNCTION, null);
        if (i6 >= 33) {
            accessibilityAction13 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
        } else {
            accessibilityAction13 = null;
        }
        new C1493c(accessibilityAction13, R.id.KEYCODE_0, null);
        if (i6 >= 34) {
            accessibilityAction14 = O.b();
        } else {
            accessibilityAction14 = null;
        }
        new C1493c(accessibilityAction14, R.id.KEYCODE_3D_MODE, null);
    }

    public C1493c(Object obj, int i6, Class cls) {
        this.f12177b = i6;
        if (obj == null) {
            this.f12176a = new AccessibilityNodeInfo.AccessibilityAction(i6, null);
        } else {
            this.f12176a = obj;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1493c)) {
            return false;
        }
        Object obj2 = ((C1493c) obj).f12176a;
        Object obj3 = this.f12176a;
        if (obj3 == null) {
            if (obj2 != null) {
                return false;
            }
            return true;
        }
        if (!obj3.equals(obj2)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Object obj = this.f12176a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String b6 = d.b(this.f12177b);
        if (b6.equals("ACTION_UNKNOWN")) {
            Object obj = this.f12176a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                b6 = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(b6);
        return sb.toString();
    }
}
