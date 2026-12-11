package n;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public abstract class K {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f11063a = {R.attr.state_checked};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f11064b = new int[0];

    /* renamed from: c, reason: collision with root package name */
    public static final Rect f11065c = new Rect();

    public static void a(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 29 || i5 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f11063a);
        } else {
            drawable.setState(f11064b);
        }
        drawable.setState(state);
    }

    public static Rect b(Drawable drawable) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 29) {
            Insets a3 = J.a(drawable);
            i5 = a3.left;
            i6 = a3.top;
            i7 = a3.right;
            i8 = a3.bottom;
            return new Rect(i5, i6, i7, i8);
        }
        if (i9 >= 29) {
            boolean z2 = I.f11057a;
        } else if (I.f11057a) {
            try {
                Object invoke = I.f11058b.invoke(drawable, new Object[0]);
                if (invoke != null) {
                    return new Rect(I.f11059c.getInt(invoke), I.f11060d.getInt(invoke), I.f11061e.getInt(invoke), I.f11062f.getInt(invoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return f11065c;
    }

    public static PorterDuff.Mode c(int i5, PorterDuff.Mode mode) {
        if (i5 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i5 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i5 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i5) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
