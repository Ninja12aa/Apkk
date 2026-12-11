package n;

import X2.AbstractC0322s4;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import i.AbstractC1449a;
import o0.AbstractC1659a;

/* loaded from: classes.dex */
public abstract class p0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f11200a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f11201b = {-16842910};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f11202c = {R.attr.state_focused};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f11203d = {R.attr.state_pressed};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f11204e = {R.attr.state_checked};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f11205f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f11206g = new int[1];

    public static void a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(AbstractC1449a.f9965h);
        try {
            if (!obtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int b(Context context, int i5) {
        ColorStateList d4 = d(context, i5);
        if (d4 != null && d4.isStateful()) {
            return d4.getColorForState(f11201b, d4.getDefaultColor());
        }
        ThreadLocal threadLocal = f11200a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f6 = typedValue.getFloat();
        int c6 = c(context, i5);
        int round = Math.round(Color.alpha(c6) * f6);
        int i6 = AbstractC1659a.f11394a;
        if (round < 0 || round > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (c6 & 16777215) | (round << 24);
    }

    public static int c(Context context, int i5) {
        int[] iArr = f11206g;
        iArr[0] = i5;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return obtainStyledAttributes.getColor(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static ColorStateList d(Context context, int i5) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = f11206g;
        iArr[0] = i5;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0 || (colorStateList = AbstractC0322s4.a(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes.getColorStateList(0);
            }
            return colorStateList;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
