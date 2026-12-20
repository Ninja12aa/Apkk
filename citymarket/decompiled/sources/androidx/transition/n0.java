package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
abstract class n0 {

    /* renamed from: a, reason: collision with root package name */
    private static Method f4744a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f4745b;

    /* renamed from: c, reason: collision with root package name */
    private static Field f4746c;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f4747d;

    n0() {
    }

    private void b() {
        if (f4745b) {
            return;
        }
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
            f4744a = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e10) {
            Log.i("ViewUtilsBase", "Failed to retrieve setFrame method", e10);
        }
        f4745b = true;
    }

    public abstract void a(View view);

    public abstract float c(View view);

    public abstract void d(View view);

    public void e(View view, int i10, int i11, int i12, int i13) {
        b();
        Method method = f4744a;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e10) {
                throw new RuntimeException(e10.getCause());
            }
        }
    }

    public abstract void f(View view, float f10);

    public void g(View view, int i10) {
        if (!f4747d) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f4746c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f4747d = true;
        }
        Field field = f4746c;
        if (field != null) {
            try {
                f4746c.setInt(view, i10 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public abstract void h(View view, Matrix matrix);

    public abstract void i(View view, Matrix matrix);
}
