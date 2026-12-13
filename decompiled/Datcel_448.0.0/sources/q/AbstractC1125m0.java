package q;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;

/* renamed from: q.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1125m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f15332a = {R.attr.state_checked};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f15333b = new int[0];

    /* renamed from: c, reason: collision with root package name */
    public static final Rect f15334c = new Rect();

    public static void a(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 29 || i9 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f15332a);
        } else {
            drawable.setState(f15333b);
        }
        drawable.setState(state);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Rect b(Drawable drawable) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 29) {
            Insets a2 = AbstractC1123l0.a(drawable);
            i9 = a2.left;
            i10 = a2.top;
            i11 = a2.right;
            i12 = a2.bottom;
            return new Rect(i9, i10, i11, i12);
        }
        boolean z8 = drawable instanceof M.d;
        Object obj = drawable;
        if (z8) {
            ((M.e) ((M.d) drawable)).getClass();
            obj = null;
        }
        if (i13 >= 29) {
            boolean z9 = AbstractC1121k0.f15326a;
        } else if (AbstractC1121k0.f15326a) {
            try {
                Object invoke = AbstractC1121k0.f15327b.invoke(obj, new Object[0]);
                if (invoke != null) {
                    return new Rect(AbstractC1121k0.f15328c.getInt(invoke), AbstractC1121k0.f15329d.getInt(invoke), AbstractC1121k0.f15330e.getInt(invoke), AbstractC1121k0.f15331f.getInt(invoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return f15334c;
    }

    public static PorterDuff.Mode c(int i9, PorterDuff.Mode mode) {
        if (i9 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i9 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i9 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i9) {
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
