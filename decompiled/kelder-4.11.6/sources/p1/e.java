package p1;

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
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import n1.C1630b;
import n1.C1631c;
import n1.C1638j;
import n1.C1639k;
import n1.C1641m;
import w0.L;
import w0.N;
import w0.O;
import w0.P;
import w0.Q;
import w0.S;
import w0.T;
import w0.g0;

/* loaded from: classes.dex */
public abstract class e {
    public static C1631c a(C1639k c1639k, FoldingFeature foldingFeature) {
        C1630b c1630b;
        C1630b c1630b2;
        int type = foldingFeature.getType();
        if (type == 1) {
            c1630b = C1630b.f11283h;
        } else {
            if (type != 2) {
                return null;
            }
            c1630b = C1630b.f11284i;
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            c1630b2 = C1630b.f11281f;
        } else {
            if (state != 2) {
                return null;
            }
            c1630b2 = C1630b.f11282g;
        }
        Rect bounds = foldingFeature.getBounds();
        l.e(bounds, "oemFeature.bounds");
        int i5 = bounds.left;
        int i6 = bounds.top;
        int i7 = bounds.right;
        int i8 = bounds.bottom;
        if (i5 > i7) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.k(i5, i7, "Left must be less than or equal to right, left: ", ", right: ").toString());
        }
        if (i6 > i8) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.k(i6, i8, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
        Rect a3 = c1639k.f11305a.a();
        int i9 = i8 - i6;
        if (i9 == 0 && i7 - i5 == 0) {
            return null;
        }
        int i10 = i7 - i5;
        if (i10 != a3.width() && i9 != a3.height()) {
            return null;
        }
        if (i10 < a3.width() && i9 < a3.height()) {
            return null;
        }
        if (i10 == a3.width() && i9 == a3.height()) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        l.e(bounds2, "oemFeature.bounds");
        return new C1631c(new k1.b(bounds2), c1630b, c1630b2);
    }

    public static C1638j b(Context context, WindowLayoutInfo info) {
        C1639k c1639k;
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        WindowMetrics currentWindowMetrics2;
        Rect bounds;
        l.f(info, "info");
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 30) {
            if (i5 < 29 || !(context instanceof Activity)) {
                throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
            }
            int i6 = C1641m.f11308b;
            return c(C1641m.a((Activity) context), info);
        }
        int i7 = C1641m.f11308b;
        if (i5 < 30) {
            Context context2 = context;
            while (context2 instanceof ContextWrapper) {
                boolean z2 = context2 instanceof Activity;
                if (!z2 && !(context2 instanceof InputMethodService)) {
                    ContextWrapper contextWrapper = (ContextWrapper) context2;
                    if (contextWrapper.getBaseContext() != null) {
                        context2 = contextWrapper.getBaseContext();
                        l.e(context2, "iterator.baseContext");
                    }
                }
                if (z2) {
                    c1639k = C1641m.a((Activity) context);
                } else {
                    if (!(context2 instanceof InputMethodService)) {
                        throw new IllegalArgumentException(context + " is not a UiContext");
                    }
                    Object systemService = context.getSystemService("window");
                    l.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                    Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                    l.e(defaultDisplay, "wm.defaultDisplay");
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    Rect rect = new Rect(0, 0, point.x, point.y);
                    int i8 = Build.VERSION.SDK_INT;
                    g0 b2 = (i8 >= 36 ? new T() : i8 >= 35 ? new S() : i8 >= 34 ? new Q() : i8 >= 31 ? new P() : i8 >= 30 ? new O() : i8 >= 29 ? new N() : new L()).b();
                    l.e(b2, "Builder().build()");
                    c1639k = new C1639k(new k1.b(rect), b2);
                }
            }
            throw new IllegalArgumentException("Context " + context + " is not a UiContext");
        }
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        windowInsets = currentWindowMetrics.getWindowInsets();
        g0 c6 = g0.c(windowInsets, null);
        currentWindowMetrics2 = windowManager.getCurrentWindowMetrics();
        bounds = currentWindowMetrics2.getBounds();
        l.e(bounds, "wm.currentWindowMetrics.bounds");
        c1639k = new C1639k(new k1.b(bounds), c6);
        return c(c1639k, info);
    }

    public static C1638j c(C1639k c1639k, WindowLayoutInfo info) {
        C1631c c1631c;
        l.f(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        l.e(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature feature : displayFeatures) {
            if (feature instanceof FoldingFeature) {
                l.e(feature, "feature");
                c1631c = a(c1639k, feature);
            } else {
                c1631c = null;
            }
            if (c1631c != null) {
                arrayList.add(c1631c);
            }
        }
        return new C1638j(arrayList);
    }
}
