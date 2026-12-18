package com.dynatrace.agent.userinteraction.util;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.dynatrace.agent.userinteraction.model.TouchAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserInteractionUtil.kt */
/* loaded from: classes.dex */
public final class UserInteractionUtilKt {
    public static final TouchAction getActionName(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "<this>");
        int action = motionEvent.getAction();
        if (action == 0) {
            return TouchAction.DOWN;
        }
        if (action == 1) {
            return TouchAction.UP;
        }
        if (action == 2) {
            return TouchAction.MOVE;
        }
        if (action == 5) {
            return TouchAction.POINTER_DOWN;
        }
        if (action == 6) {
            return TouchAction.POINTER_UP;
        }
        return TouchAction.UNKNOWN;
    }

    public static final View findTopView(ViewGroup viewGroup, int i, int i2) {
        View view;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        if (!isPointInBounds(viewGroup, i, i2)) {
            return viewGroup;
        }
        int childCount = viewGroup.getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                view = null;
                break;
            }
            view = viewGroup.getChildAt(childCount);
            Intrinsics.checkNotNull(view);
            if (isPointInBounds(view, i, i2)) {
                if (view instanceof ViewGroup) {
                    view = findTopView((ViewGroup) view, i, i2);
                }
            }
        }
        return view == null ? viewGroup : view;
    }

    private static final boolean isPointInBounds(View view, int i, int i2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        return i >= i3 && i <= i3 + view.getWidth() && i2 >= i4 && i2 <= i4 + view.getHeight();
    }
}
