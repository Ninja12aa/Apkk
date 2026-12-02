package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.p0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f9756a = {t2.b.f14718j};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f9757b = {t2.b.f14719k};

    public static void a(Context context) {
        e(context, f9756a, "Theme.AppCompat");
    }

    private static void b(Context context, AttributeSet attributeSet, int i6, int i7) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t2.k.J7, i6, i7);
        boolean z6 = obtainStyledAttributes.getBoolean(t2.k.L7, false);
        obtainStyledAttributes.recycle();
        if (z6) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(t2.b.f14727s, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                c(context);
            }
        }
        a(context);
    }

    public static void c(Context context) {
        e(context, f9757b, "Theme.MaterialComponents");
    }

    private static void d(Context context, AttributeSet attributeSet, int[] iArr, int i6, int i7, int... iArr2) {
        boolean z6;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t2.k.J7, i6, i7);
        boolean z7 = false;
        if (!obtainStyledAttributes.getBoolean(t2.k.M7, false)) {
            obtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 != null && iArr2.length != 0) {
            z6 = f(context, attributeSet, iArr, i6, i7, iArr2);
        } else {
            if (obtainStyledAttributes.getResourceId(t2.k.K7, -1) != -1) {
                z7 = true;
            }
            z6 = z7;
        }
        obtainStyledAttributes.recycle();
        if (z6) {
        } else {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    private static void e(Context context, int[] iArr, String str) {
        if (h(context, iArr)) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    private static boolean f(Context context, AttributeSet attributeSet, int[] iArr, int i6, int i7, int... iArr2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i6, i7);
        for (int i8 : iArr2) {
            if (obtainStyledAttributes.getResourceId(i8, -1) == -1) {
                obtainStyledAttributes.recycle();
                return false;
            }
        }
        obtainStyledAttributes.recycle();
        return true;
    }

    public static boolean g(Context context) {
        return e3.a.b(context, t2.b.f14726r, false);
    }

    private static boolean h(Context context, int[] iArr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i6 = 0; i6 < iArr.length; i6++) {
            if (!obtainStyledAttributes.hasValue(i6)) {
                obtainStyledAttributes.recycle();
                return false;
            }
        }
        obtainStyledAttributes.recycle();
        return true;
    }

    public static TypedArray i(Context context, AttributeSet attributeSet, int[] iArr, int i6, int i7, int... iArr2) {
        b(context, attributeSet, i6, i7);
        d(context, attributeSet, iArr, i6, i7, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i6, i7);
    }

    public static p0 j(Context context, AttributeSet attributeSet, int[] iArr, int i6, int i7, int... iArr2) {
        b(context, attributeSet, i6, i7);
        d(context, attributeSet, iArr, i6, i7, iArr2);
        return p0.v(context, attributeSet, iArr, i6, i7);
    }
}
