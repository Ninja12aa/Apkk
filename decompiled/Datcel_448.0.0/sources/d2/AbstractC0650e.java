package d2;

import U.Z;
import U.a0;
import U.b0;
import U.c0;
import U.d0;
import U.q0;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import b2.C0423b;
import b2.C0424c;
import b2.C0432k;
import b2.C0433l;
import b2.C0435n;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

/* renamed from: d2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0650e {
    public static C0424c a(C0433l c0433l, FoldingFeature foldingFeature) {
        C0423b c0423b;
        C0423b c0423b2;
        int type = foldingFeature.getType();
        if (type == 1) {
            c0423b = C0423b.f9365t;
        } else {
            if (type != 2) {
                return null;
            }
            c0423b = C0423b.f9366u;
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            c0423b2 = C0423b.f9363e;
        } else {
            if (state != 2) {
                return null;
            }
            c0423b2 = C0423b.f9364f;
        }
        Rect bounds = foldingFeature.getBounds();
        k.e(bounds, "oemFeature.bounds");
        int i9 = bounds.left;
        int i10 = bounds.top;
        int i11 = bounds.right;
        int i12 = bounds.bottom;
        if (i9 > i11) {
            throw new IllegalArgumentException(U4.e.f("Left must be less than or equal to right, left: ", i9, i11, ", right: ").toString());
        }
        if (i10 > i12) {
            throw new IllegalArgumentException(U4.e.f("top must be less than or equal to bottom, top: ", i10, i12, ", bottom: ").toString());
        }
        Rect a2 = c0433l.f9389a.a();
        int i13 = i12 - i10;
        if (i13 == 0 && i11 - i9 == 0) {
            return null;
        }
        int i14 = i11 - i9;
        if (i14 != a2.width() && i13 != a2.height()) {
            return null;
        }
        if (i14 < a2.width() && i13 < a2.height()) {
            return null;
        }
        if (i14 == a2.width() && i13 == a2.height()) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        k.e(bounds2, "oemFeature.bounds");
        return new C0424c(new Y1.b(bounds2), c0423b, c0423b2);
    }

    public static C0432k b(Context context, WindowLayoutInfo info) {
        C0433l c0433l;
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        WindowMetrics currentWindowMetrics2;
        Rect bounds;
        k.f(info, "info");
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 30) {
            if (i9 < 29 || !(context instanceof Activity)) {
                throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
            }
            int i10 = C0435n.f9392b;
            return c(C0435n.a((Activity) context), info);
        }
        int i11 = C0435n.f9392b;
        if (i9 < 30) {
            Context context2 = context;
            while (context2 instanceof ContextWrapper) {
                boolean z8 = context2 instanceof Activity;
                if (!z8 && !(context2 instanceof InputMethodService)) {
                    ContextWrapper contextWrapper = (ContextWrapper) context2;
                    if (contextWrapper.getBaseContext() != null) {
                        context2 = contextWrapper.getBaseContext();
                        k.e(context2, "iterator.baseContext");
                    }
                }
                if (z8) {
                    c0433l = C0435n.a((Activity) context);
                } else {
                    if (!(context2 instanceof InputMethodService)) {
                        throw new IllegalArgumentException(context + " is not a UiContext");
                    }
                    Object systemService = context.getSystemService("window");
                    k.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                    Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                    k.e(defaultDisplay, "wm.defaultDisplay");
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    Rect rect = new Rect(0, 0, point.x, point.y);
                    int i12 = Build.VERSION.SDK_INT;
                    q0 b9 = (i12 >= 34 ? new d0() : i12 >= 31 ? new c0() : i12 >= 30 ? new b0() : i12 >= 29 ? new a0() : new Z()).b();
                    k.e(b9, "Builder().build()");
                    c0433l = new C0433l(new Y1.b(rect), b9);
                }
            }
            throw new IllegalArgumentException("Context " + context + " is not a UiContext");
        }
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        windowInsets = currentWindowMetrics.getWindowInsets();
        q0 g2 = q0.g(null, windowInsets);
        currentWindowMetrics2 = windowManager.getCurrentWindowMetrics();
        bounds = currentWindowMetrics2.getBounds();
        k.e(bounds, "wm.currentWindowMetrics.bounds");
        c0433l = new C0433l(new Y1.b(bounds), g2);
        return c(c0433l, info);
    }

    public static C0432k c(C0433l c0433l, WindowLayoutInfo info) {
        C0424c c0424c;
        k.f(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        k.e(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature feature : displayFeatures) {
            if (feature instanceof FoldingFeature) {
                k.e(feature, "feature");
                c0424c = a(c0433l, feature);
            } else {
                c0424c = null;
            }
            if (c0424c != null) {
                arrayList.add(c0424c);
            }
        }
        return new C0432k(arrayList);
    }
}
