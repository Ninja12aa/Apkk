package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.linn.datcel.R;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Y7.b f10371a;

    /* renamed from: b, reason: collision with root package name */
    public final Y7.b f10372b;

    public c(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(D2.e.A(R.attr.materialCalendarStyle, context, k.class.getCanonicalName()).data, O3.a.l);
        Y7.b.l(context, obtainStyledAttributes.getResourceId(4, 0));
        Y7.b.l(context, obtainStyledAttributes.getResourceId(2, 0));
        Y7.b.l(context, obtainStyledAttributes.getResourceId(3, 0));
        Y7.b.l(context, obtainStyledAttributes.getResourceId(5, 0));
        ColorStateList E8 = D3.c.E(context, obtainStyledAttributes, 7);
        this.f10371a = Y7.b.l(context, obtainStyledAttributes.getResourceId(9, 0));
        Y7.b.l(context, obtainStyledAttributes.getResourceId(8, 0));
        this.f10372b = Y7.b.l(context, obtainStyledAttributes.getResourceId(10, 0));
        new Paint().setColor(E8.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
