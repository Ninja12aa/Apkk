package O2;

import B.AbstractC0025m0;
import a1.C0659a;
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
import n0.AbstractC1452H;
import n0.C1447C;
import n0.C1448D;
import n0.C1449E;
import n0.C1450F;
import n0.C1451G;
import q5.InterfaceC1626b;
import q5.InterfaceC1627c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.w7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0381w7 {
    public static void a(Context context, InterfaceC1626b interfaceC1626b) {
        Rect rect;
        AbstractC1452H c1447c;
        n0.T b6;
        Activity b7 = b(context);
        if (b7 != null) {
            W0.l.f4812a.getClass();
            int i6 = W0.m.f4813b;
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 30) {
                rect = C0659a.d(b7);
            } else {
                Object systemService = b7.getSystemService("window");
                G5.i.d("null cannot be cast to non-null type android.view.WindowManager", systemService);
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                G5.i.e("display", defaultDisplay);
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            if (i7 >= 30) {
                if (i7 >= 30) {
                    b6 = C0659a.f5391a.b(b7);
                } else {
                    throw new Exception("Incompatible SDK version");
                }
            } else {
                if (i7 >= 34) {
                    c1447c = new C1451G();
                } else if (i7 >= 31) {
                    c1447c = new C1450F();
                } else if (i7 >= 30) {
                    c1447c = new C1449E();
                } else if (i7 >= 29) {
                    c1447c = new C1448D();
                } else {
                    c1447c = new C1447C();
                }
                b6 = c1447c.b();
                G5.i.e("{\n            WindowInse…ilder().build()\n        }", b6);
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            int i11 = rect.bottom;
            if (i8 <= i10) {
                if (i9 <= i11) {
                    G5.i.f("_windowInsetsCompat", b6);
                    ((W4.c) interfaceC1626b).f4927a.updateDisplayMetrics(0, new Rect(i8, i9, i10, i11).width(), new Rect(i8, i9, i10, i11).height(), context.getResources().getDisplayMetrics().density);
                    return;
                }
                throw new IllegalArgumentException(AbstractC0025m0.h(i9, i11, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
            }
            throw new IllegalArgumentException(AbstractC0025m0.h(i8, i10, "Left must be less than or equal to right, left: ", ", right: ").toString());
        }
    }

    public static Activity b(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return b(((ContextWrapper) context).getBaseContext());
    }

    public static boolean c(View view, InterfaceC1627c interfaceC1627c) {
        if (view != null) {
            if (!interfaceC1627c.e(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        if (c(viewGroup.getChildAt(i6), interfaceC1627c)) {
                            return true;
                        }
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }
}
