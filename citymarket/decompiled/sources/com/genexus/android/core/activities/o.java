package com.genexus.android.core.activities;

import android.app.Activity;

/* loaded from: classes.dex */
public abstract class o {
    public static void a(Activity activity) {
        int i10;
        String str;
        p3.l e10 = u3.g0.f34475t.e();
        if (e10 != null) {
            str = e10.l();
            i10 = activity.getResources().getIdentifier("ApplicationTheme" + str, "style", activity.getPackageName());
        } else {
            i10 = 0;
            str = "";
        }
        if (i10 == 0) {
            if (e10 != null && !str.equals(u3.g0.f34475t.f())) {
                u3.g0.f34465j.i("ApplyAppTheme", "Failure to get " + str + " theme id. Try getting the default theme id");
            }
            i10 = activity.getResources().getIdentifier("ApplicationTheme", "style", activity.getPackageName());
        }
        if (i10 != 0) {
            activity.setTheme(i10);
        } else {
            u3.g0.f34465j.i("ApplyAppTheme", "Failure to get default theme id.");
        }
    }
}
