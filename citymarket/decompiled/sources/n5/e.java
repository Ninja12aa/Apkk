package n5;

import android.R;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.widget.TextView;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final PorterDuff.Mode f31562a = PorterDuff.Mode.SRC_IN;

    public static Drawable a(Drawable drawable, int i10) {
        return b(drawable, i10, f31562a);
    }

    public static Drawable b(Drawable drawable, int i10, PorterDuff.Mode mode) {
        Drawable r10 = androidx.core.graphics.drawable.a.r(drawable);
        androidx.core.graphics.drawable.a.p(r10, mode);
        androidx.core.graphics.drawable.a.n(r10, i10);
        return r10;
    }

    public static Drawable c(Drawable drawable, Drawable drawable2) {
        if (drawable == null && drawable2 == null) {
            return null;
        }
        if (drawable != null && drawable2 == null) {
            return drawable;
        }
        if (drawable == null && drawable2 != null) {
            return drawable2;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, drawable2);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawable2);
        stateListDrawable.addState(new int[0], drawable);
        return stateListDrawable;
    }

    public static void d(TextView textView, Drawable drawable, int i10) {
        Drawable drawable2 = i10 == 8388611 ? drawable : null;
        Drawable drawable3 = i10 == 48 ? drawable : null;
        Drawable drawable4 = i10 == 8388613 ? drawable : null;
        if (i10 != 80) {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable3, drawable4, drawable);
    }
}
