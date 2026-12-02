package Y0;

import B.AbstractC0025m0;
import G5.i;
import W0.j;
import W0.k;
import W0.m;
import a1.C0659a;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import n0.AbstractC1452H;
import n0.C1447C;
import n0.C1448D;
import n0.C1449E;
import n0.C1450F;
import n0.C1451G;
import n0.T;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class e {
    public static W0.c a(k kVar, FoldingFeature foldingFeature) {
        W0.b bVar;
        W0.b bVar2;
        int type = foldingFeature.getType();
        if (type != 1) {
            if (type == 2) {
                bVar = W0.b.f4791a0;
            } else {
                return null;
            }
        } else {
            bVar = W0.b.f4790Z;
        }
        int state = foldingFeature.getState();
        if (state != 1) {
            if (state == 2) {
                bVar2 = W0.b.f4789Y;
            } else {
                return null;
            }
        } else {
            bVar2 = W0.b.f4788X;
        }
        Rect bounds = foldingFeature.getBounds();
        i.e("oemFeature.bounds", bounds);
        int i6 = bounds.left;
        int i7 = bounds.top;
        int i8 = bounds.right;
        int i9 = bounds.bottom;
        if (i6 <= i8) {
            if (i7 <= i9) {
                Rect a6 = kVar.f4810a.a();
                int i10 = i9 - i7;
                if (i10 != 0 || i8 - i6 != 0) {
                    int i11 = i8 - i6;
                    if (i11 == a6.width() || i10 == a6.height()) {
                        if (i11 >= a6.width() || i10 >= a6.height()) {
                            if (i11 == a6.width() && i10 == a6.height()) {
                                return null;
                            }
                            Rect bounds2 = foldingFeature.getBounds();
                            i.e("oemFeature.bounds", bounds2);
                            return new W0.c(new T0.b(bounds2), bVar, bVar2);
                        }
                        return null;
                    }
                    return null;
                }
                return null;
            }
            throw new IllegalArgumentException(AbstractC0025m0.h(i7, i9, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
        throw new IllegalArgumentException(AbstractC0025m0.h(i6, i8, "Left must be less than or equal to right, left: ", ", right: ").toString());
    }

    public static j b(k kVar, WindowLayoutInfo windowLayoutInfo) {
        W0.c cVar;
        i.f("info", windowLayoutInfo);
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        i.e("info.displayFeatures", displayFeatures);
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                i.e("feature", foldingFeature);
                cVar = a(kVar, foldingFeature);
            } else {
                cVar = null;
            }
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        return new j(arrayList);
    }

    public static j c(Context context, WindowLayoutInfo windowLayoutInfo) {
        AbstractC1452H c1447c;
        k kVar;
        i.f("info", windowLayoutInfo);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            int i7 = m.f4813b;
            if (i6 >= 30) {
                kVar = C0659a.c(context);
            } else {
                Context context2 = context;
                while (context2 instanceof ContextWrapper) {
                    boolean z3 = context2 instanceof Activity;
                    if (!z3 && !(context2 instanceof InputMethodService)) {
                        ContextWrapper contextWrapper = (ContextWrapper) context2;
                        if (contextWrapper.getBaseContext() != null) {
                            context2 = contextWrapper.getBaseContext();
                            i.e("iterator.baseContext", context2);
                        }
                    }
                    if (z3) {
                        kVar = m.a((Activity) context);
                    } else if (context2 instanceof InputMethodService) {
                        Object systemService = context.getSystemService("window");
                        i.d("null cannot be cast to non-null type android.view.WindowManager", systemService);
                        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                        i.e("wm.defaultDisplay", defaultDisplay);
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        Rect rect = new Rect(0, 0, point.x, point.y);
                        int i8 = Build.VERSION.SDK_INT;
                        if (i8 >= 34) {
                            c1447c = new C1451G();
                        } else if (i8 >= 31) {
                            c1447c = new C1450F();
                        } else if (i8 >= 30) {
                            c1447c = new C1449E();
                        } else if (i8 >= 29) {
                            c1447c = new C1448D();
                        } else {
                            c1447c = new C1447C();
                        }
                        T b6 = c1447c.b();
                        i.e("Builder().build()", b6);
                        kVar = new k(new T0.b(rect), b6);
                    } else {
                        throw new IllegalArgumentException(context + " is not a UiContext");
                    }
                }
                throw new IllegalArgumentException("Context " + context + " is not a UiContext");
            }
            return b(kVar, windowLayoutInfo);
        }
        if (i6 >= 29 && (context instanceof Activity)) {
            int i9 = m.f4813b;
            return b(m.a((Activity) context), windowLayoutInfo);
        }
        throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
    }
}
