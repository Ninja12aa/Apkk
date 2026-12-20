package com.medallia.digital.mobilesdk;

import android.content.Context;
import android.view.Window;

/* loaded from: classes3.dex */
class v6 {

    /* renamed from: a, reason: collision with root package name */
    private static final int f24520a = 24;

    v6() {
    }

    protected static int a() {
        return (g4.c().b().getResources().getDisplayMetrics().densityDpi * 24) / 160;
    }

    protected static int b() {
        return g4.c().b().getResources().getIdentifier("status_bar_height", "dimen", "android");
    }

    protected static boolean c() {
        return (b() > 0 ? g4.c().b().getResources().getDimensionPixelSize(g4.c().b().getResources().getIdentifier("status_bar_height", "dimen", "android")) : 0) > a();
    }

    protected static int a(Context context, int i10) {
        return context == null ? i10 : (i10 * context.getResources().getDisplayMetrics().densityDpi) / 160;
    }

    protected static boolean b(Window window) {
        return ((window.getDecorView().getSystemUiVisibility() & 1024) == 0 && (window.getAttributes().flags & 67108864) == 0) ? false : true;
    }

    protected static boolean a(Window window) {
        return (window.getDecorView().getSystemUiVisibility() & 512) != 0;
    }
}
