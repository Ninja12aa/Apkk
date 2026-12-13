package b2;

import U.Z;
import U.a0;
import U.b0;
import U.c0;
import U.d0;
import U.q0;
import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.WindowManager;
import android.view.WindowMetrics;
import f2.C0720a;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: b2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0435n implements InterfaceC0434m {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f9392b = 0;

    static {
        y7.h.H(1, 2, 4, 8, 16, 32, 64, 128);
    }

    public static C0433l a(Activity activity) {
        Rect rect;
        q0 b9;
        WindowMetrics currentWindowMetrics;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 30) {
            currentWindowMetrics = ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics();
            rect = currentWindowMetrics.getBounds();
            kotlin.jvm.internal.k.e(rect, "wm.currentWindowMetrics.bounds");
        } else {
            if (i9 >= 29) {
                Configuration configuration = activity.getResources().getConfiguration();
                try {
                    Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(configuration);
                    Object invoke = obj.getClass().getDeclaredMethod("getBounds", new Class[0]).invoke(obj, new Object[0]);
                    kotlin.jvm.internal.k.d(invoke, "null cannot be cast to non-null type android.graphics.Rect");
                    rect = new Rect((Rect) invoke);
                } catch (IllegalAccessException e9) {
                    Log.w("n", e9);
                    rect = b(activity);
                } catch (NoSuchFieldException e10) {
                    Log.w("n", e10);
                    rect = b(activity);
                } catch (NoSuchMethodException e11) {
                    Log.w("n", e11);
                    rect = b(activity);
                } catch (InvocationTargetException e12) {
                    Log.w("n", e12);
                    rect = b(activity);
                }
            } else if (i9 >= 28) {
                rect = b(activity);
            } else {
                rect = new Rect();
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                defaultDisplay.getRectSize(rect);
                if (!activity.isInMultiWindowMode()) {
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    Resources resources = activity.getResources();
                    int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    int i10 = rect.bottom + dimensionPixelSize;
                    if (i10 == point.y) {
                        rect.bottom = i10;
                    } else {
                        int i11 = rect.right + dimensionPixelSize;
                        if (i11 == point.x) {
                            rect.right = i11;
                        }
                    }
                }
            }
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 30) {
            b9 = (i12 >= 34 ? new d0() : i12 >= 31 ? new c0() : i12 >= 30 ? new b0() : i12 >= 29 ? new a0() : new Z()).b();
            kotlin.jvm.internal.k.e(b9, "{\n            WindowInse…ilder().build()\n        }");
        } else {
            if (i12 < 30) {
                throw new Exception("Incompatible SDK version");
            }
            b9 = C0720a.f11942a.a(activity);
        }
        return new C0433l(new Y1.b(rect), b9);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Rect b(Activity activity) {
        DisplayCutout displayCutout;
        int safeInsetLeft;
        int safeInsetRight;
        int safeInsetTop;
        int safeInsetBottom;
        int safeInsetBottom2;
        int safeInsetRight2;
        Object obj;
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object invoke = obj2.getClass().getDeclaredMethod("getBounds", new Class[0]).invoke(obj2, new Object[0]);
                kotlin.jvm.internal.k.d(invoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) invoke);
            } else {
                Object invoke2 = obj2.getClass().getDeclaredMethod("getAppBounds", new Class[0]).invoke(obj2, new Object[0]);
                kotlin.jvm.internal.k.d(invoke2, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) invoke2);
            }
        } catch (IllegalAccessException e9) {
            Log.w("n", e9);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchFieldException e10) {
            Log.w("n", e10);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchMethodException e11) {
            Log.w("n", e11);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (InvocationTargetException e12) {
            Log.w("n", e12);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display currentDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        kotlin.jvm.internal.k.e(currentDisplay, "currentDisplay");
        currentDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i9 = rect.bottom + dimensionPixelSize;
            if (i9 == point.y) {
                rect.bottom = i9;
            } else {
                int i10 = rect.right + dimensionPixelSize;
                if (i10 == point.x) {
                    rect.right = i10;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(new Class[0]);
                constructor.setAccessible(true);
                Object newInstance = constructor.newInstance(new Object[0]);
                Method declaredMethod = currentDisplay.getClass().getDeclaredMethod("getDisplayInfo", newInstance.getClass());
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(currentDisplay, newInstance);
                Field declaredField2 = newInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                obj = declaredField2.get(newInstance);
            } catch (ClassNotFoundException e13) {
                Log.w("n", e13);
            } catch (IllegalAccessException e14) {
                Log.w("n", e14);
            } catch (InstantiationException e15) {
                Log.w("n", e15);
            } catch (NoSuchFieldException e16) {
                Log.w("n", e16);
            } catch (NoSuchMethodException e17) {
                Log.w("n", e17);
            } catch (InvocationTargetException e18) {
                Log.w("n", e18);
            }
            if (S.c.w(obj)) {
                displayCutout = S.c.l(obj);
                if (displayCutout != null) {
                    int i11 = rect.left;
                    safeInsetLeft = displayCutout.getSafeInsetLeft();
                    if (i11 == safeInsetLeft) {
                        rect.left = 0;
                    }
                    int i12 = point.x - rect.right;
                    safeInsetRight = displayCutout.getSafeInsetRight();
                    if (i12 == safeInsetRight) {
                        int i13 = rect.right;
                        safeInsetRight2 = displayCutout.getSafeInsetRight();
                        rect.right = safeInsetRight2 + i13;
                    }
                    int i14 = rect.top;
                    safeInsetTop = displayCutout.getSafeInsetTop();
                    if (i14 == safeInsetTop) {
                        rect.top = 0;
                    }
                    int i15 = point.y - rect.bottom;
                    safeInsetBottom = displayCutout.getSafeInsetBottom();
                    if (i15 == safeInsetBottom) {
                        int i16 = rect.bottom;
                        safeInsetBottom2 = displayCutout.getSafeInsetBottom();
                        rect.bottom = safeInsetBottom2 + i16;
                    }
                }
            }
            displayCutout = null;
            if (displayCutout != null) {
            }
        }
        return rect;
    }
}
