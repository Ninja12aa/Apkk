package U;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class Z extends e0 {

    /* renamed from: e, reason: collision with root package name */
    public static Field f6656e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f6657f = false;

    /* renamed from: g, reason: collision with root package name */
    public static Constructor f6658g = null;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f6659h = false;

    /* renamed from: c, reason: collision with root package name */
    public WindowInsets f6660c;

    /* renamed from: d, reason: collision with root package name */
    public L.c f6661d;

    public Z() {
        this.f6660c = i();
    }

    private static WindowInsets i() {
        if (!f6657f) {
            try {
                f6656e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e9) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e9);
            }
            f6657f = true;
        }
        Field field = f6656e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e10) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e10);
            }
        }
        if (!f6659h) {
            try {
                f6658g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e11) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e11);
            }
            f6659h = true;
        }
        Constructor constructor = f6658g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e12) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e12);
            }
        }
        return null;
    }

    @Override // U.e0
    public q0 b() {
        a();
        q0 g2 = q0.g(null, this.f6660c);
        L.c[] cVarArr = this.f6674b;
        m0 m0Var = g2.f6712a;
        m0Var.p(cVarArr);
        m0Var.r(this.f6661d);
        return g2;
    }

    @Override // U.e0
    public void e(L.c cVar) {
        this.f6661d = cVar;
    }

    @Override // U.e0
    public void g(L.c cVar) {
        WindowInsets windowInsets = this.f6660c;
        if (windowInsets != null) {
            this.f6660c = windowInsets.replaceSystemWindowInsets(cVar.f4120a, cVar.f4121b, cVar.f4122c, cVar.f4123d);
        }
    }

    public Z(q0 q0Var) {
        super(q0Var);
        this.f6660c = q0Var.f();
    }
}
