package com.genexus.android.core.activities;

import android.app.Activity;

/* loaded from: classes.dex */
public abstract class x {
    public static void a(Activity activity, s4.j jVar, CharSequence charSequence) {
        if (activity == null) {
            return;
        }
        if (activity instanceof GenexusActivity) {
            ((GenexusActivity) activity).y0(charSequence, jVar);
        } else {
            activity.setTitle(charSequence);
        }
    }
}
