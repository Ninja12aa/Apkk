package com.medallia.digital.mobilesdk;

import android.os.Build;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.m3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2568m3 {
    public static boolean a() {
        return !C2638z3.b().a(C2638z3.a.LAST_OS_VERSION, "").equals(Build.VERSION.RELEASE);
    }

    public static boolean b() {
        return !C2638z3.b().a(C2638z3.a.LAST_SDK_VERSION, "").equals("4.11.3");
    }

    public static void c() {
        C2638z3.b().b(C2638z3.a.LAST_SDK_VERSION, "4.11.3");
        C2638z3.b().b(C2638z3.a.LAST_OS_VERSION, Build.VERSION.RELEASE);
    }
}
