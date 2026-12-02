package n;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.google.android.libraries.barhopper.RecognitionOptions;
import g0.AbstractC1003b;
import g0.InterfaceC1002a;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class K {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f11861a = {R.attr.state_checked};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f11862b = new int[0];

    /* renamed from: c, reason: collision with root package name */
    public static final Rect f11863c = new Rect();

    public static void a(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29 && i6 < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            int[] state = drawable.getState();
            if (state != null && state.length != 0) {
                drawable.setState(f11862b);
            } else {
                drawable.setState(f11861a);
            }
            drawable.setState(state);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Rect b(Drawable drawable) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            Insets a6 = J.a(drawable);
            i6 = a6.left;
            i7 = a6.top;
            i8 = a6.right;
            i9 = a6.bottom;
            return new Rect(i6, i7, i8, i9);
        }
        boolean z3 = drawable instanceof InterfaceC1002a;
        Object obj = drawable;
        if (z3) {
            ((AbstractC1003b) ((InterfaceC1002a) drawable)).getClass();
            obj = null;
        }
        if (i10 < 29) {
            if (I.f11854a) {
                try {
                    Object invoke = I.f11855b.invoke(obj, null);
                    if (invoke != null) {
                        return new Rect(I.f11856c.getInt(invoke), I.f11857d.getInt(invoke), I.f11858e.getInt(invoke), I.f11859f.getInt(invoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
        } else {
            boolean z4 = I.f11854a;
        }
        return f11863c;
    }

    public static PorterDuff.Mode c(int i6, PorterDuff.Mode mode) {
        if (i6 != 3) {
            if (i6 != 5) {
                if (i6 != 9) {
                    switch (i6) {
                        case 14:
                            return PorterDuff.Mode.MULTIPLY;
                        case 15:
                            return PorterDuff.Mode.SCREEN;
                        case RecognitionOptions.DATA_MATRIX /* 16 */:
                            return PorterDuff.Mode.ADD;
                        default:
                            return mode;
                    }
                }
                return PorterDuff.Mode.SRC_ATOP;
            }
            return PorterDuff.Mode.SRC_IN;
        }
        return PorterDuff.Mode.SRC_OVER;
    }
}
