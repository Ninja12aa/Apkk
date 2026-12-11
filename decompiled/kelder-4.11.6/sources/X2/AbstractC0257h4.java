package X2;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* renamed from: X2.h4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0257h4 {

    /* renamed from: a, reason: collision with root package name */
    public static Field f3933a = null;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f3934b = false;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f3935c = true;

    public float a(View view) {
        float transitionAlpha;
        if (f3935c) {
            try {
                transitionAlpha = view.getTransitionAlpha();
                return transitionAlpha;
            } catch (NoSuchMethodError unused) {
                f3935c = false;
            }
        }
        return view.getAlpha();
    }

    public void b(View view, float f6) {
        if (f3935c) {
            try {
                view.setTransitionAlpha(f6);
                return;
            } catch (NoSuchMethodError unused) {
                f3935c = false;
            }
        }
        view.setAlpha(f6);
    }

    public void c(View view, int i5) {
        if (!f3934b) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f3933a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f3934b = true;
        }
        Field field = f3933a;
        if (field != null) {
            try {
                f3933a.setInt(view, i5 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }
}
