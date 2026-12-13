package q;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import j.AbstractC0847a;

/* loaded from: classes.dex */
public abstract class R0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f15202a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f15203b = {-16842910};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f15204c = {R.attr.state_focused};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f15205d = {R.attr.state_pressed};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f15206e = {R.attr.state_checked};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f15207f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f15208g = new int[1];

    public static void a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(AbstractC0847a.f13285j);
        try {
            if (!obtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int b(Context context, int i9) {
        ColorStateList d4 = d(context, i9);
        if (d4 != null && d4.isStateful()) {
            return d4.getColorForState(f15203b, d4.getDefaultColor());
        }
        ThreadLocal threadLocal = f15202a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f9 = typedValue.getFloat();
        return L.a.d(c(context, i9), Math.round(Color.alpha(r4) * f9));
    }

    public static int c(Context context, int i9) {
        int[] iArr = f15208g;
        iArr[0] = i9;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return obtainStyledAttributes.getColor(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static ColorStateList d(Context context, int i9) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = f15208g;
        iArr[0] = i9;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0 || (colorStateList = J.d.c(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes.getColorStateList(0);
            }
            return colorStateList;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
