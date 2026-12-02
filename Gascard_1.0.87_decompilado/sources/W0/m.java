package W0;

import a1.C0659a;
import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import n0.AbstractC1452H;
import n0.C1447C;
import n0.C1448D;
import n0.C1449E;
import n0.C1450F;
import n0.C1451G;
import n0.T;
import t5.AbstractC1730i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m implements l {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f4813b = 0;

    static {
        AbstractC1730i.b(1, 2, 4, 8, 16, 32, 64, Integer.valueOf(RecognitionOptions.ITF));
    }

    public static k a(Activity activity) {
        Rect rect;
        int i6;
        AbstractC1452H c1447c;
        T b6;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 30) {
            rect = C0659a.a(activity);
        } else if (i7 >= 29) {
            Configuration configuration = activity.getResources().getConfiguration();
            try {
                Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(configuration);
                Object invoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                G5.i.d("null cannot be cast to non-null type android.graphics.Rect", invoke);
                rect = new Rect((Rect) invoke);
            } catch (IllegalAccessException e5) {
                Log.w("m", e5);
                rect = b(activity);
            } catch (NoSuchFieldException e6) {
                Log.w("m", e6);
                rect = b(activity);
            } catch (NoSuchMethodException e7) {
                Log.w("m", e7);
                rect = b(activity);
            } catch (InvocationTargetException e8) {
                Log.w("m", e8);
                rect = b(activity);
            }
        } else if (i7 >= 28) {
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
                if (identifier > 0) {
                    i6 = resources.getDimensionPixelSize(identifier);
                } else {
                    i6 = 0;
                }
                int i8 = rect.bottom + i6;
                if (i8 == point.y) {
                    rect.bottom = i8;
                } else {
                    int i9 = rect.right + i6;
                    if (i9 == point.x) {
                        rect.right = i9;
                    }
                }
            }
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            if (i10 >= 30) {
                b6 = C0659a.f5391a.b(activity);
            } else {
                throw new Exception("Incompatible SDK version");
            }
        } else {
            if (i10 >= 34) {
                c1447c = new C1451G();
            } else if (i10 >= 31) {
                c1447c = new C1450F();
            } else if (i10 >= 30) {
                c1447c = new C1449E();
            } else if (i10 >= 29) {
                c1447c = new C1448D();
            } else {
                c1447c = new C1447C();
            }
            b6 = c1447c.b();
            G5.i.e("{\n            WindowInse…ilder().build()\n        }", b6);
        }
        return new k(new T0.b(rect), b6);
    }

    public static Rect b(Activity activity) {
        int i6;
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutout = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object invoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                G5.i.d("null cannot be cast to non-null type android.graphics.Rect", invoke);
                rect.set((Rect) invoke);
            } else {
                Object invoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                G5.i.d("null cannot be cast to non-null type android.graphics.Rect", invoke2);
                rect.set((Rect) invoke2);
            }
        } catch (IllegalAccessException e5) {
            Log.w("m", e5);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchFieldException e6) {
            Log.w("m", e6);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchMethodException e7) {
            Log.w("m", e7);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (InvocationTargetException e8) {
            Log.w("m", e8);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        G5.i.e("currentDisplay", defaultDisplay);
        defaultDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            if (identifier > 0) {
                i6 = resources.getDimensionPixelSize(identifier);
            } else {
                i6 = 0;
            }
            int i7 = rect.bottom + i6;
            if (i7 == point.y) {
                rect.bottom = i7;
            } else {
                int i8 = rect.right + i6;
                if (i8 == point.x) {
                    rect.right = i8;
                } else if (rect.left == i6) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                constructor.setAccessible(true);
                Object newInstance = constructor.newInstance(null);
                Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", newInstance.getClass());
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(defaultDisplay, newInstance);
                Field declaredField2 = newInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(newInstance);
                if (obj2 instanceof DisplayCutout) {
                    displayCutout = (DisplayCutout) obj2;
                }
            } catch (ClassNotFoundException e9) {
                Log.w("m", e9);
            } catch (IllegalAccessException e10) {
                Log.w("m", e10);
            } catch (InstantiationException e11) {
                Log.w("m", e11);
            } catch (NoSuchFieldException e12) {
                Log.w("m", e12);
            } catch (NoSuchMethodException e13) {
                Log.w("m", e13);
            } catch (InvocationTargetException e14) {
                Log.w("m", e14);
            }
            if (displayCutout != null) {
                if (rect.left == displayCutout.getSafeInsetLeft()) {
                    rect.left = 0;
                }
                if (point.x - rect.right == displayCutout.getSafeInsetRight()) {
                    rect.right = displayCutout.getSafeInsetRight() + rect.right;
                }
                if (rect.top == displayCutout.getSafeInsetTop()) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == displayCutout.getSafeInsetBottom()) {
                    rect.bottom = displayCutout.getSafeInsetBottom() + rect.bottom;
                }
            }
        }
        return rect;
    }
}
