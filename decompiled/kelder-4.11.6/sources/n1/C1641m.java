package n1;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.facebook.appevents.codeless.internal.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import r1.C1693a;
import w0.L;
import w0.N;
import w0.O;
import w0.P;
import w0.Q;
import w0.S;
import w0.T;
import w0.g0;

/* renamed from: n1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1641m implements InterfaceC1640l {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f11308b = 0;

    static {
        G4.l.a(1, 2, 4, 8, 16, 32, 64, 128);
    }

    public static C1639k a(Activity activity) {
        Rect rect;
        g0 b2;
        WindowMetrics currentWindowMetrics;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30) {
            currentWindowMetrics = ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics();
            rect = currentWindowMetrics.getBounds();
            kotlin.jvm.internal.l.e(rect, "wm.currentWindowMetrics.bounds");
        } else {
            if (i5 >= 29) {
                Configuration configuration = activity.getResources().getConfiguration();
                try {
                    Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(configuration);
                    Object invoke = obj.getClass().getDeclaredMethod("getBounds", new Class[0]).invoke(obj, new Object[0]);
                    kotlin.jvm.internal.l.d(invoke, "null cannot be cast to non-null type android.graphics.Rect");
                    rect = new Rect((Rect) invoke);
                } catch (IllegalAccessException e6) {
                    Log.w("m", e6);
                    rect = b(activity);
                } catch (NoSuchFieldException e7) {
                    Log.w("m", e7);
                    rect = b(activity);
                } catch (NoSuchMethodException e8) {
                    Log.w("m", e8);
                    rect = b(activity);
                } catch (InvocationTargetException e9) {
                    Log.w("m", e9);
                    rect = b(activity);
                }
            } else if (i5 >= 28) {
                rect = b(activity);
            } else {
                rect = new Rect();
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                defaultDisplay.getRectSize(rect);
                if (!activity.isInMultiWindowMode()) {
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    Resources resources = activity.getResources();
                    int identifier = resources.getIdentifier("navigation_bar_height", "dimen", Constants.PLATFORM);
                    int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    int i6 = rect.bottom + dimensionPixelSize;
                    if (i6 == point.y) {
                        rect.bottom = i6;
                    } else {
                        int i7 = rect.right + dimensionPixelSize;
                        if (i7 == point.x) {
                            rect.right = i7;
                        }
                    }
                }
            }
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 30) {
            b2 = (i8 >= 36 ? new T() : i8 >= 35 ? new S() : i8 >= 34 ? new Q() : i8 >= 31 ? new P() : i8 >= 30 ? new O() : i8 >= 29 ? new N() : new L()).b();
            kotlin.jvm.internal.l.e(b2, "{\n            WindowInse…ilder().build()\n        }");
        } else {
            if (i8 < 30) {
                throw new Exception("Incompatible SDK version");
            }
            b2 = C1693a.f11593a.a(activity);
        }
        return new C1639k(new k1.b(rect), b2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Rect b(android.app.Activity r10) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.C1641m.b(android.app.Activity):android.graphics.Rect");
    }
}
