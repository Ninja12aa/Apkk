package n;

import android.view.View;
import android.widget.PopupWindow;

/* loaded from: classes.dex */
public abstract class X {
    public static int a(PopupWindow popupWindow, View view, int i5, boolean z2) {
        return popupWindow.getMaxAvailableHeight(view, i5, z2);
    }
}
