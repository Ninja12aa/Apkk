package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: compiled from: SmoothCalendarLayoutManager.java */
/* JADX INFO: loaded from: classes.dex */
public class z extends androidx.recyclerview.widget.l {
    public z(A a10, Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.l
    public final float j(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
