package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class l0 {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f1564a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    static final int[] f1565b = {-16842910};

    /* renamed from: c, reason: collision with root package name */
    static final int[] f1566c = {R.attr.state_focused};

    /* renamed from: d, reason: collision with root package name */
    static final int[] f1567d = {R.attr.state_activated};

    /* renamed from: e, reason: collision with root package name */
    static final int[] f1568e = {R.attr.state_pressed};

    /* renamed from: f, reason: collision with root package name */
    static final int[] f1569f = {R.attr.state_checked};

    /* renamed from: g, reason: collision with root package name */
    static final int[] f1570g = {R.attr.state_selected};

    /* renamed from: h, reason: collision with root package name */
    static final int[] f1571h = {-16842919, -16842908};

    /* renamed from: i, reason: collision with root package name */
    static final int[] f1572i = new int[0];

    /* renamed from: j, reason: collision with root package name */
    private static final int[] f1573j = new int[1];

    public static void a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(c.j.f5681y0);
        try {
            if (!obtainStyledAttributes.hasValue(c.j.D0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int b(Context context, int i6) {
        ColorStateList e6 = e(context, i6);
        if (e6 != null && e6.isStateful()) {
            return e6.getColorForState(f1565b, e6.getDefaultColor());
        }
        TypedValue f6 = f();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, f6, true);
        return d(context, i6, f6.getFloat());
    }

    public static int c(Context context, int i6) {
        int[] iArr = f1573j;
        iArr[0] = i6;
        p0 u6 = p0.u(context, null, iArr);
        try {
            return u6.b(0, 0);
        } finally {
            u6.w();
        }
    }

    static int d(Context context, int i6, float f6) {
        return androidx.core.graphics.a.j(c(context, i6), Math.round(Color.alpha(r0) * f6));
    }

    public static ColorStateList e(Context context, int i6) {
        int[] iArr = f1573j;
        iArr[0] = i6;
        p0 u6 = p0.u(context, null, iArr);
        try {
            return u6.c(0);
        } finally {
            u6.w();
        }
    }

    private static TypedValue f() {
        ThreadLocal threadLocal = f1564a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            TypedValue typedValue2 = new TypedValue();
            threadLocal.set(typedValue2);
            return typedValue2;
        }
        return typedValue;
    }
}
