package p253q;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import p142j.a;

/* JADX INFO: compiled from: ThemeUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f34723a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f34724b = {-16842910};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f34725c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f34726d = {R.attr.state_pressed};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f34727e = {R.attr.state_checked};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f34728f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f34729g = new int[1];

    private Y() {
    }

    public static void a(@NonNull View view, @NonNull Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(a.f30496j);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int b(@NonNull Context context, int i10) {
        ColorStateList colorStateListD = d(context, i10);
        if (colorStateListD != null && colorStateListD.isStateful()) {
            return colorStateListD.getColorForState(f34724b, colorStateListD.getDefaultColor());
        }
        ThreadLocal<TypedValue> threadLocal = f34723a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f10 = typedValue.getFloat();
        int iC = c(context, i10);
        return p318u0.a.d(iC, Math.round(Color.alpha(iC) * f10));
    }

    public static int c(@NonNull Context context, int i10) {
        int[] iArr = f34729g;
        iArr[0] = i10;
        d0 d0VarF = d0.f(context, null, iArr);
        try {
            return d0VarF.f34760b.getColor(0, 0);
        } finally {
            d0VarF.h();
        }
    }

    public static ColorStateList d(@NonNull Context context, int i10) {
        int[] iArr = f34729g;
        iArr[0] = i10;
        d0 d0VarF = d0.f(context, null, iArr);
        try {
            return d0VarF.a(0);
        } finally {
            d0VarF.h();
        }
    }
}
