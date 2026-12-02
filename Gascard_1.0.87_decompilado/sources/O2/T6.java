package O2;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.view.ScrollingView;
import io.sentry.android.core.SentryAndroidOptions;
import java.util.ArrayDeque;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class T6 {
    public static io.sentry.internal.gestures.b a(SentryAndroidOptions sentryAndroidOptions, View view, float f2, float f6, io.sentry.internal.gestures.a aVar) {
        boolean isAssignableFrom;
        boolean z3;
        String b6;
        io.sentry.internal.gestures.b bVar;
        List<io.sentry.android.core.internal.gestures.a> gestureTargetLocators = sentryAndroidOptions.getGestureTargetLocators();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new io.sentry.android.core.internal.gestures.i(view, f2, f6));
        io.sentry.internal.gestures.b bVar2 = null;
        while (!arrayDeque.isEmpty()) {
            io.sentry.android.core.internal.gestures.i iVar = (io.sentry.android.core.internal.gestures.i) arrayDeque.poll();
            View view2 = iVar.f9185a;
            float f7 = iVar.f9187c;
            float f8 = iVar.f9186b;
            int width = view2.getWidth();
            int height = view2.getHeight();
            if (f8 >= 0.0f && f8 <= width && f7 >= 0.0f && f7 <= height) {
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int scrollX = viewGroup.getScrollX();
                    int scrollY = viewGroup.getScrollY();
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        View childAt = viewGroup.getChildAt(i6);
                        if (childAt != null) {
                            float left = (scrollX + f8) - childAt.getLeft();
                            float top = (scrollY + f7) - childAt.getTop();
                            Matrix matrix = childAt.getMatrix();
                            if (matrix != null && !matrix.isIdentity()) {
                                Matrix matrix2 = new Matrix();
                                if (matrix.invert(matrix2)) {
                                    float[] fArr = {left, top};
                                    matrix2.mapPoints(fArr);
                                    left = fArr[0];
                                    top = fArr[1];
                                }
                            }
                            arrayDeque.add(new io.sentry.android.core.internal.gestures.i(childAt, left, top));
                        }
                    }
                }
                for (int i7 = 0; i7 < gestureTargetLocators.size(); i7++) {
                    io.sentry.android.core.internal.gestures.a aVar2 = gestureTargetLocators.get(i7);
                    aVar2.getClass();
                    io.sentry.internal.gestures.a aVar3 = io.sentry.internal.gestures.a.CLICKABLE;
                    if (aVar == aVar3 && view2.isClickable() && view2.getVisibility() == 0) {
                        String b7 = b(view2);
                        if (b7 != null) {
                            bVar = new io.sentry.internal.gestures.b(view2, U6.a(view2), b7);
                        }
                        bVar = null;
                    } else {
                        if (aVar == io.sentry.internal.gestures.a.SCROLLABLE) {
                            if (!((Boolean) aVar2.f9154a.a()).booleanValue()) {
                                isAssignableFrom = false;
                            } else {
                                isAssignableFrom = ScrollingView.class.isAssignableFrom(view2.getClass());
                            }
                            if ((isAssignableFrom || AbsListView.class.isAssignableFrom(view2.getClass()) || ScrollView.class.isAssignableFrom(view2.getClass())) && view2.getVisibility() == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3 && (b6 = b(view2)) != null) {
                                bVar = new io.sentry.internal.gestures.b(view2, U6.a(view2), b6);
                            }
                        }
                        bVar = null;
                    }
                    if (bVar != null) {
                        if (aVar == aVar3) {
                            bVar2 = bVar;
                        } else if (aVar == io.sentry.internal.gestures.a.SCROLLABLE) {
                            return bVar;
                        }
                    }
                }
            }
        }
        return bVar2;
    }

    public static String b(View view) {
        int id = view.getId();
        if (id != -1 && (((-16777216) & id) != 0 || (16777215 & id) == 0)) {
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
