package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    private static Field f4586a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f4587b;

    public abstract void a(View view);

    public abstract float b(View view);

    public abstract void c(View view);

    public abstract void d(View view, int i6, int i7, int i8, int i9);

    public abstract void e(View view, float f6);

    public void f(View view, int i6) {
        if (!f4587b) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f4586a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f4587b = true;
        }
        Field field = f4586a;
        if (field != null) {
            try {
                f4586a.setInt(view, i6 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public abstract void g(View view, Matrix matrix);

    public abstract void h(View view, Matrix matrix);
}
