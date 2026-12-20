package com.medallia.digital.mobilesdk;

import android.content.Context;
import android.view.Window;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2592q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f25255a = 24;

    public static int a() {
        return (S1.c().b().getResources().getDisplayMetrics().densityDpi * 24) / 160;
    }

    public static int a(Context context, int i10) {
        return context == null ? i10 : (i10 * context.getResources().getDisplayMetrics().densityDpi) / 160;
    }

    public static boolean a(Window window) {
        return (window.getDecorView().getSystemUiVisibility() & 512) != 0;
    }

    public static int b() {
        return S1.c().b().getResources().getIdentifier("status_bar_height", "dimen", "android");
    }

    public static boolean b(Window window) {
        return ((window.getDecorView().getSystemUiVisibility() & 1024) == 0 && (window.getAttributes().flags & 67108864) == 0) ? false : true;
    }

    public static boolean c() {
        return (b() > 0 ? S1.c().b().getResources().getDimensionPixelSize(S1.c().b().getResources().getIdentifier("status_bar_height", "dimen", "android")) : 0) > a();
    }
}
