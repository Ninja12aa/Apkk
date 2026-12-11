package io.sentry.android.core.internal.gestures;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.internal.gestures.GestureTargetLocator;
import io.sentry.internal.gestures.UiElement;
import java.util.ArrayDeque;
import java.util.List;

/* loaded from: classes4.dex */
public final class ViewUtils {
    private static boolean isViewIdGenerated(int i) {
        return ((-16777216) & i) == 0 && (i & ViewCompat.MEASURED_SIZE_MASK) != 0;
    }

    private static boolean touchWithinBounds(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        return f >= 0.0f && f <= ((float) view.getWidth()) && f2 >= 0.0f && f2 <= ((float) view.getHeight());
    }

    private static ViewWithLocation mapToChild(View view, float f, float f2, int i, int i2) {
        float left = (f + i) - view.getLeft();
        float top = (f2 + i2) - view.getTop();
        Matrix matrix = view.getMatrix();
        if (matrix != null && !matrix.isIdentity()) {
            Matrix matrix2 = new Matrix();
            if (matrix.invert(matrix2)) {
                float[] fArr = {left, top};
                matrix2.mapPoints(fArr);
                float f3 = fArr[0];
                top = fArr[1];
                left = f3;
            }
        }
        return new ViewWithLocation(view, left, top);
    }

    static UiElement findTarget(SentryAndroidOptions sentryAndroidOptions, View view, float f, float f2, UiElement.Type type) {
        List<GestureTargetLocator> gestureTargetLocators = sentryAndroidOptions.getGestureTargetLocators();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new ViewWithLocation(view, f, f2));
        UiElement uiElement = null;
        while (!arrayDeque.isEmpty()) {
            ViewWithLocation viewWithLocation = (ViewWithLocation) arrayDeque.poll();
            View view2 = viewWithLocation.view;
            if (touchWithinBounds(view2, viewWithLocation.x, viewWithLocation.y)) {
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int scrollX = viewGroup.getScrollX();
                    int scrollY = viewGroup.getScrollY();
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt != null) {
                            arrayDeque.add(mapToChild(childAt, viewWithLocation.x, viewWithLocation.y, scrollX, scrollY));
                        }
                    }
                }
                for (int i2 = 0; i2 < gestureTargetLocators.size(); i2++) {
                    UiElement locate = gestureTargetLocators.get(i2).locate(view2, f, f2, type);
                    if (locate != null) {
                        if (type == UiElement.Type.CLICKABLE) {
                            uiElement = locate;
                        } else if (type == UiElement.Type.SCROLLABLE) {
                            return locate;
                        }
                    }
                }
            }
        }
        return uiElement;
    }

    private static final class ViewWithLocation {
        final View view;
        final float x;
        final float y;

        ViewWithLocation(View view, float f, float f2) {
            this.view = view;
            this.x = f;
            this.y = f2;
        }
    }

    static String getResourceIdWithFallback(View view) {
        String resourceIdOrNull = getResourceIdOrNull(view);
        return resourceIdOrNull == null ? "0x" + Integer.toString(view.getId(), 16) : resourceIdOrNull;
    }

    public static String getResourceIdOrNull(View view) {
        int id = view.getId();
        if (id != -1 && !isViewIdGenerated(id)) {
            Resources resources = view.getContext().getResources();
            if (resources == null) {
                return "";
            }
            try {
                return resources.getResourceEntryName(id);
            } catch (Resources.NotFoundException unused) {
            }
        }
        return null;
    }
}
