package io.flutter.util;

import B.q;
import Dc.a;
import E0.a0;
import E1.b;
import H1.n;
import H1.o;
import H1.p;
import L1.c;
import L1.d;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewUtils {

    public interface DisplayUpdater {
        void updateDisplayMetrics(float f10, float f11, float f12);
    }

    public interface ViewVisitor {
        boolean run(@NonNull View view);
    }

    public static void calculateMaximumDisplayMetrics(Context context, @NonNull DisplayUpdater displayUpdater) throws Exception {
        Rect rect;
        a0 a0VarB;
        Activity context2 = getActivity(context);
        if (context2 != null) {
            o.f2776a.getClass();
            o.a.C0039a c0039a = o.a.f2778b;
            p it = p.f2780b;
            c0039a.getClass();
            Intrinsics.checkNotNullParameter(it, "it");
            it.getClass();
            Intrinsics.checkNotNullParameter(context2, "activity");
            Intrinsics.checkNotNullParameter(context2, "context");
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                c.f4535a.getClass();
                Intrinsics.checkNotNullParameter(context2, "context");
                rect = ((WindowManager) context2.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getBounds();
                Intrinsics.checkNotNullExpressionValue(rect, "wm.maximumWindowMetrics.bounds");
            } else {
                Object systemService = context2.getSystemService("window");
                Intrinsics.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display display = ((WindowManager) systemService).getDefaultDisplay();
                Intrinsics.checkNotNullExpressionValue(display, "display");
                Intrinsics.checkNotNullParameter(display, "display");
                Point point = new Point();
                d.f4536a.getClass();
                Intrinsics.checkNotNullParameter(display, "display");
                Intrinsics.checkNotNullParameter(point, "point");
                display.getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            if (i10 >= 30) {
                Intrinsics.checkNotNullParameter(context2, "context");
                if (i10 < 30) {
                    throw new Exception("Incompatible SDK version");
                }
                a0VarB = c.f4535a.a(context2);
            } else {
                a0VarB = new a0.b().f1533a.b();
                Intrinsics.checkNotNullExpressionValue(a0VarB, "{\n            WindowInse…ilder().build()\n        }");
            }
            b bVar = new n(new b(rect), a0VarB).f2774a;
            displayUpdater.updateDisplayMetrics(bVar.c().width(), bVar.c().height(), context.getResources().getDisplayMetrics().density);
        }
    }

    public static boolean childHasFocus(View view) {
        return traverseHierarchy(view, new a(0));
    }

    public static Activity getActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return getActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean hasChildViewOfType(View view, Class<? extends View>[] clsArr) {
        return traverseHierarchy(view, new q(clsArr, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$hasChildViewOfType$1(Class[] clsArr, View view) {
        for (Class cls : clsArr) {
            if (cls.isInstance(view)) {
                return true;
            }
        }
        return false;
    }

    public static boolean traverseHierarchy(View view, @NonNull ViewVisitor viewVisitor) {
        if (view == null) {
            return false;
        }
        if (viewVisitor.run(view)) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                if (traverseHierarchy(viewGroup.getChildAt(i10), viewVisitor)) {
                    return true;
                }
            }
        }
        return false;
    }
}
