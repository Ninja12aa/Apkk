package com.facebook.react.views.modal;

import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.views.modal.ReactModalHostView;

/* loaded from: classes.dex */
public class RNGHModalUtils {
    public static void dialogRootViewGroupOnChildStartedNativeGesture(ViewGroup modal, MotionEvent androidEvent) {
        ((ReactModalHostView.DialogRootViewGroup) modal).onChildStartedNativeGesture(androidEvent);
    }

    public static boolean isDialogRootViewGroup(ViewParent modal) {
        return modal instanceof ReactModalHostView.DialogRootViewGroup;
    }
}
