package H1;

import E0.a0;
import android.annotation.SuppressLint;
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
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.ArrayAsCollection;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowMetricsCalculatorCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LH1/p;", "LH1/o;", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class p implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final p f2780b = new p();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final String f2781c;

    static {
        String simpleName = p.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "WindowMetricsCalculatorC…at::class.java.simpleName");
        f2781c = simpleName;
        Integer[] elements = {1, 2, 4, 8, 16, 32, 64, 128};
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(elements, "<this>");
        new ArrayList(new ArrayAsCollection(elements, true));
    }

    private p() {
    }

    @NotNull
    public static n a(@NotNull Activity activity) throws Exception {
        Rect rectB;
        a0 a0VarB;
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            L1.c.f4535a.getClass();
            Intrinsics.checkNotNullParameter(activity, "context");
            rectB = ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
            Intrinsics.checkNotNullExpressionValue(rectB, "wm.currentWindowMetrics.bounds");
        } else if (i10 >= 29) {
            String str = f2781c;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Configuration configuration = activity.getResources().getConfiguration();
            try {
                Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(configuration);
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                Intrinsics.d(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
                rectB = new Rect((Rect) objInvoke);
            } catch (IllegalAccessException e10) {
                Log.w(str, e10);
                rectB = b(activity);
            } catch (NoSuchFieldException e11) {
                Log.w(str, e11);
                rectB = b(activity);
            } catch (NoSuchMethodException e12) {
                Log.w(str, e12);
                rectB = b(activity);
            } catch (InvocationTargetException e13) {
                Log.w(str, e13);
                rectB = b(activity);
            }
        } else if (i10 >= 28) {
            rectB = b(activity);
        } else {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Rect rect = new Rect();
            Display display = activity.getWindowManager().getDefaultDisplay();
            display.getRectSize(rect);
            L1.a.f4533a.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!activity.isInMultiWindowMode()) {
                Intrinsics.checkNotNullExpressionValue(display, "defaultDisplay");
                Intrinsics.checkNotNullParameter(display, "display");
                Point point = new Point();
                L1.d.f4536a.getClass();
                Intrinsics.checkNotNullParameter(display, "display");
                Intrinsics.checkNotNullParameter(point, "point");
                display.getRealSize(point);
                Resources resources = activity.getResources();
                int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                int i11 = rect.bottom + dimensionPixelSize;
                if (i11 == point.y) {
                    rect.bottom = i11;
                } else {
                    int i12 = rect.right + dimensionPixelSize;
                    if (i12 == point.x) {
                        rect.right = i12;
                    }
                }
            }
            rectB = rect;
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 30) {
            Intrinsics.checkNotNullParameter(activity, "context");
            if (i13 < 30) {
                throw new Exception("Incompatible SDK version");
            }
            a0VarB = L1.c.f4535a.a(activity);
        } else {
            a0VarB = new a0.b().f1533a.b();
            Intrinsics.checkNotNullExpressionValue(a0VarB, "{\n            WindowInse…ilder().build()\n        }");
        }
        return new n(new E1.b(rectB), a0VarB);
    }

    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    @NotNull
    public static Rect b(@NotNull Activity activity) {
        String str = f2781c;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutout = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            L1.a.f4533a.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (activity.isInMultiWindowMode()) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                Intrinsics.d(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                Intrinsics.d(objInvoke2, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke2);
            }
        } catch (IllegalAccessException e10) {
            Log.w(str, e10);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchFieldException e11) {
            Log.w(str, e11);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchMethodException e12) {
            Log.w(str, e12);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (InvocationTargetException e13) {
            Log.w(str, e13);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display display = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        L1.d dVar = L1.d.f4536a;
        Intrinsics.checkNotNullExpressionValue(display, "currentDisplay");
        dVar.getClass();
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(point, "point");
        display.getRealSize(point);
        L1.a.f4533a.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!activity.isInMultiWindowMode()) {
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
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if (rect.width() < point.x || rect.height() < point.y) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!activity.isInMultiWindowMode()) {
                try {
                    Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                    constructor.setAccessible(true);
                    Object objNewInstance = constructor.newInstance(null);
                    Method declaredMethod = display.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(display, objNewInstance);
                    Field declaredField2 = objNewInstance.getClass().getDeclaredField("displayCutout");
                    declaredField2.setAccessible(true);
                    Object obj2 = declaredField2.get(objNewInstance);
                    if (C0.c.B(obj2)) {
                        displayCutout = C0.d.n(obj2);
                    }
                } catch (ClassNotFoundException e14) {
                    Log.w(str, e14);
                } catch (IllegalAccessException e15) {
                    Log.w(str, e15);
                } catch (InstantiationException e16) {
                    Log.w(str, e16);
                } catch (NoSuchFieldException e17) {
                    Log.w(str, e17);
                } catch (NoSuchMethodException e18) {
                    Log.w(str, e18);
                } catch (InvocationTargetException e19) {
                    Log.w(str, e19);
                }
                if (displayCutout != null) {
                    int i12 = rect.left;
                    L1.e.f4537a.getClass();
                    Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
                    if (i12 == displayCutout.getSafeInsetLeft()) {
                        rect.left = 0;
                    }
                    int i13 = point.x - rect.right;
                    Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
                    if (i13 == displayCutout.getSafeInsetRight()) {
                        int i14 = rect.right;
                        Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
                        rect.right = displayCutout.getSafeInsetRight() + i14;
                    }
                    int i15 = rect.top;
                    Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
                    if (i15 == displayCutout.getSafeInsetTop()) {
                        rect.top = 0;
                    }
                    int i16 = point.y - rect.bottom;
                    Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
                    if (i16 == displayCutout.getSafeInsetBottom()) {
                        int i17 = rect.bottom;
                        Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
                        rect.bottom = displayCutout.getSafeInsetBottom() + i17;
                    }
                }
            }
        }
        return rect;
    }
}
