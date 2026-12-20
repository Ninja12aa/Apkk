package com.onesignal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.onesignal.w3;

/* loaded from: classes3.dex */
abstract class j {

    /* renamed from: a, reason: collision with root package name */
    private static int f25224a = -1;

    private static boolean a(Context context) {
        int i10 = f25224a;
        if (i10 != -1) {
            return i10 == 1;
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                f25224a = !"DISABLE".equals(bundle.getString("com.onesignal.BadgeCount")) ? 1 : 0;
            } else {
                f25224a = 1;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            f25224a = 0;
            w3.b(w3.w.ERROR, "Error reading meta-data tag 'com.onesignal.BadgeCount'. Disabling badge setting.", e10);
        }
        return f25224a == 1;
    }

    private static boolean b(Context context) {
        return a(context) && OSUtils.a(context);
    }

    static void c(c4 c4Var, Context context) {
        if (b(context)) {
            if (Build.VERSION.SDK_INT >= 23) {
                f(context);
            } else {
                e(c4Var, context);
            }
        }
    }

    static void d(int i10, Context context) {
        if (a(context)) {
            try {
                j7.c.a(context, i10);
            } catch (j7.b unused) {
            }
        }
    }

    private static void e(c4 c4Var, Context context) {
        Cursor b10 = c4Var.b("notification", null, d4.n().toString(), null, null, null, null, z0.f25734a);
        int count = b10.getCount();
        b10.close();
        d(count, context);
    }

    private static void f(Context context) {
        int i10 = 0;
        for (StatusBarNotification statusBarNotification : g4.d(context)) {
            if (!z0.f(statusBarNotification)) {
                i10++;
            }
        }
        d(i10, context);
    }
}
