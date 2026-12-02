package n;

import O2.AbstractC0192d7;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import f0.AbstractC0928a;
import i.AbstractC1040a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class r0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f11999a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f12000b = {-16842910};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f12001c = {R.attr.state_focused};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f12002d = {R.attr.state_pressed};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f12003e = {R.attr.state_checked};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f12004f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f12005g = new int[1];

    public static void a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(AbstractC1040a.f7689h);
        try {
            if (!obtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int b(Context context, int i6) {
        ColorStateList d6 = d(context, i6);
        if (d6 != null && d6.isStateful()) {
            return d6.getColorForState(f12000b, d6.getDefaultColor());
        }
        ThreadLocal threadLocal = f11999a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f2 = typedValue.getFloat();
        int c6 = c(context, i6);
        int round = Math.round(Color.alpha(c6) * f2);
        int i7 = AbstractC0928a.f7365a;
        if (round >= 0 && round <= 255) {
            return (c6 & 16777215) | (round << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }

    public static int c(Context context, int i6) {
        int[] iArr = f12005g;
        iArr[0] = i6;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return obtainStyledAttributes.getColor(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static ColorStateList d(Context context, int i6) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = f12005g;
        iArr[0] = i6;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0 || (colorStateList = AbstractC0192d7.a(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes.getColorStateList(0);
            }
            return colorStateList;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
