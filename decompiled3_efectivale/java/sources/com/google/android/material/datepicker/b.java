package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    final a f9455a;

    /* renamed from: b, reason: collision with root package name */
    final a f9456b;

    /* renamed from: c, reason: collision with root package name */
    final a f9457c;

    /* renamed from: d, reason: collision with root package name */
    final a f9458d;

    /* renamed from: e, reason: collision with root package name */
    final a f9459e;

    /* renamed from: f, reason: collision with root package name */
    final a f9460f;

    /* renamed from: g, reason: collision with root package name */
    final a f9461g;

    /* renamed from: h, reason: collision with root package name */
    final Paint f9462h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(e3.a.d(context, t2.b.f14729w, MaterialCalendar.class.getCanonicalName()), t2.k.Y2);
        this.f9455a = a.a(context, obtainStyledAttributes.getResourceId(t2.k.f14891b3, 0));
        this.f9461g = a.a(context, obtainStyledAttributes.getResourceId(t2.k.Z2, 0));
        this.f9456b = a.a(context, obtainStyledAttributes.getResourceId(t2.k.f14883a3, 0));
        this.f9457c = a.a(context, obtainStyledAttributes.getResourceId(t2.k.f14899c3, 0));
        ColorStateList a7 = e3.b.a(context, obtainStyledAttributes, t2.k.f14907d3);
        this.f9458d = a.a(context, obtainStyledAttributes.getResourceId(t2.k.f14921f3, 0));
        this.f9459e = a.a(context, obtainStyledAttributes.getResourceId(t2.k.f14914e3, 0));
        this.f9460f = a.a(context, obtainStyledAttributes.getResourceId(t2.k.f14928g3, 0));
        Paint paint = new Paint();
        this.f9462h = paint;
        paint.setColor(a7.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
