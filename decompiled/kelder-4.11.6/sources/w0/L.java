package w0;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class L extends U {

    /* renamed from: g, reason: collision with root package name */
    public static Field f12296g = null;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f12297h = false;

    /* renamed from: i, reason: collision with root package name */
    public static Constructor f12298i = null;
    public static boolean j = false;

    /* renamed from: e, reason: collision with root package name */
    public WindowInsets f12299e;

    /* renamed from: f, reason: collision with root package name */
    public o0.b f12300f;

    public L() {
        this.f12299e = j();
    }

    private static WindowInsets j() {
        if (!f12297h) {
            try {
                f12296g = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e6) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e6);
            }
            f12297h = true;
        }
        Field field = f12296g;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e7) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e7);
            }
        }
        if (!j) {
            try {
                f12298i = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e8) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e8);
            }
            j = true;
        }
        Constructor constructor = f12298i;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e9) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e9);
            }
        }
        return null;
    }

    @Override // w0.U
    public g0 b() {
        a();
        g0 c6 = g0.c(this.f12299e, null);
        o0.b[] bVarArr = this.f12303b;
        d0 d0Var = c6.f12346a;
        d0Var.u(bVarArr);
        d0Var.w(this.f12300f);
        d0Var.t(null);
        d0Var.y(this.f12304c);
        d0Var.z(this.f12305d);
        return c6;
    }

    @Override // w0.U
    public void f(o0.b bVar) {
        this.f12300f = bVar;
    }

    @Override // w0.U
    public void h(o0.b bVar) {
        WindowInsets windowInsets = this.f12299e;
        if (windowInsets != null) {
            this.f12299e = windowInsets.replaceSystemWindowInsets(bVar.f11396a, bVar.f11397b, bVar.f11398c, bVar.f11399d);
        }
    }

    public L(g0 g0Var) {
        super(g0Var);
        this.f12299e = g0Var.b();
    }
}
