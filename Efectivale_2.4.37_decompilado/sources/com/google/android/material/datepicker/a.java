package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a {

    /* renamed from: a, reason: collision with root package name */
    private final Rect f9449a;

    /* renamed from: b, reason: collision with root package name */
    private final ColorStateList f9450b;

    /* renamed from: c, reason: collision with root package name */
    private final ColorStateList f9451c;

    /* renamed from: d, reason: collision with root package name */
    private final ColorStateList f9452d;

    /* renamed from: e, reason: collision with root package name */
    private final int f9453e;

    /* renamed from: f, reason: collision with root package name */
    private final ShapeAppearanceModel f9454f;

    private a(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i6, ShapeAppearanceModel shapeAppearanceModel, Rect rect) {
        androidx.core.util.f.c(rect.left);
        androidx.core.util.f.c(rect.top);
        androidx.core.util.f.c(rect.right);
        androidx.core.util.f.c(rect.bottom);
        this.f9449a = rect;
        this.f9450b = colorStateList2;
        this.f9451c = colorStateList;
        this.f9452d = colorStateList3;
        this.f9453e = i6;
        this.f9454f = shapeAppearanceModel;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(Context context, int i6) {
        boolean z6;
        if (i6 != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        androidx.core.util.f.a(z6, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i6, t2.k.f14937h3);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(t2.k.f14944i3, 0), obtainStyledAttributes.getDimensionPixelOffset(t2.k.f14958k3, 0), obtainStyledAttributes.getDimensionPixelOffset(t2.k.f14951j3, 0), obtainStyledAttributes.getDimensionPixelOffset(t2.k.f14965l3, 0));
        ColorStateList a7 = e3.b.a(context, obtainStyledAttributes, t2.k.f14972m3);
        ColorStateList a8 = e3.b.a(context, obtainStyledAttributes, t2.k.f15007r3);
        ColorStateList a9 = e3.b.a(context, obtainStyledAttributes, t2.k.f14993p3);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(t2.k.f15000q3, 0);
        ShapeAppearanceModel m6 = ShapeAppearanceModel.b(context, obtainStyledAttributes.getResourceId(t2.k.f14979n3, 0), obtainStyledAttributes.getResourceId(t2.k.f14986o3, 0)).m();
        obtainStyledAttributes.recycle();
        return new a(a7, a8, a9, dimensionPixelSize, m6, rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f9449a.bottom;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f9449a.top;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(TextView textView) {
        e(textView, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(TextView textView, ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable();
        materialShapeDrawable.setShapeAppearanceModel(this.f9454f);
        materialShapeDrawable2.setShapeAppearanceModel(this.f9454f);
        if (colorStateList == null) {
            colorStateList = this.f9451c;
        }
        materialShapeDrawable.T(colorStateList);
        materialShapeDrawable.Y(this.f9453e, this.f9452d);
        textView.setTextColor(this.f9450b);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f9450b.withAlpha(30), materialShapeDrawable, materialShapeDrawable2);
        Rect rect = this.f9449a;
        ViewCompat.t0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
