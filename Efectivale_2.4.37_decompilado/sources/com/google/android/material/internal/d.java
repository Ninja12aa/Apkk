package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import androidx.core.view.w;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d {
    public static void a(Window window, boolean z6, Integer num, Integer num2) {
        boolean z7;
        boolean z8 = false;
        if (num != null && num.intValue() != 0) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (num2 == null || num2.intValue() == 0) {
            z8 = true;
        }
        if (z7 || z8) {
            int b7 = com.google.android.material.color.a.b(window.getContext(), R.attr.colorBackground, -16777216);
            if (z7) {
                num = Integer.valueOf(b7);
            }
            if (z8) {
                num2 = Integer.valueOf(b7);
            }
        }
        w.b(window, !z6);
        int c7 = c(window.getContext(), z6);
        int b8 = b(window.getContext(), z6);
        window.setStatusBarColor(c7);
        window.setNavigationBarColor(b8);
        f(window, d(c7, com.google.android.material.color.a.g(num.intValue())));
        e(window, d(b8, com.google.android.material.color.a.g(num2.intValue())));
    }

    private static int b(Context context, boolean z6) {
        if (z6 && Build.VERSION.SDK_INT < 27) {
            return androidx.core.graphics.a.j(com.google.android.material.color.a.b(context, R.attr.navigationBarColor, -16777216), 128);
        }
        if (z6) {
            return 0;
        }
        return com.google.android.material.color.a.b(context, R.attr.navigationBarColor, -16777216);
    }

    private static int c(Context context, boolean z6) {
        if (z6) {
            return 0;
        }
        return com.google.android.material.color.a.b(context, R.attr.statusBarColor, -16777216);
    }

    private static boolean d(int i6, boolean z6) {
        if (!com.google.android.material.color.a.g(i6)) {
            if (i6 != 0 || !z6) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void e(Window window, boolean z6) {
        w.a(window, window.getDecorView()).b(z6);
    }

    public static void f(Window window, boolean z6) {
        w.a(window, window.getDecorView()).c(z6);
    }
}
