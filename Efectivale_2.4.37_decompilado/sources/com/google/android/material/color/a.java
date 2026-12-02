package com.google.android.material.color;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {
    public static int a(int i6, int i7) {
        return androidx.core.graphics.a.j(i6, (Color.alpha(i6) * i7) / 255);
    }

    public static int b(Context context, int i6, int i7) {
        TypedValue a7 = e3.a.a(context, i6);
        if (a7 != null) {
            return k(context, a7);
        }
        return i7;
    }

    public static int c(Context context, int i6, String str) {
        return k(context, e3.a.e(context, i6, str));
    }

    public static int d(View view, int i6) {
        return k(view.getContext(), e3.a.f(view, i6));
    }

    public static int e(View view, int i6, int i7) {
        return b(view.getContext(), i6, i7);
    }

    public static ColorStateList f(Context context, int i6) {
        TypedValue a7 = e3.a.a(context, i6);
        if (a7 == null) {
            return null;
        }
        int i7 = a7.resourceId;
        if (i7 != 0) {
            return ContextCompat.d(context, i7);
        }
        int i8 = a7.data;
        if (i8 == 0) {
            return null;
        }
        return ColorStateList.valueOf(i8);
    }

    public static boolean g(int i6) {
        if (i6 != 0 && androidx.core.graphics.a.c(i6) > 0.5d) {
            return true;
        }
        return false;
    }

    public static int h(int i6, int i7) {
        return androidx.core.graphics.a.f(i7, i6);
    }

    public static int i(int i6, int i7, float f6) {
        return h(i6, androidx.core.graphics.a.j(i7, Math.round(Color.alpha(i7) * f6)));
    }

    public static int j(View view, int i6, int i7, float f6) {
        return i(d(view, i6), d(view, i7), f6);
    }

    private static int k(Context context, TypedValue typedValue) {
        int i6 = typedValue.resourceId;
        if (i6 != 0) {
            return ContextCompat.c(context, i6);
        }
        return typedValue.data;
    }
}
