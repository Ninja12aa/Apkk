package com.genexus.android.core.controls;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;

/* loaded from: classes.dex */
public class w extends GradientDrawable {

    /* renamed from: a, reason: collision with root package name */
    private Drawable f7077a;

    /* renamed from: b, reason: collision with root package name */
    private p3.d f7078b;

    /* renamed from: c, reason: collision with root package name */
    private Integer f7079c;

    /* renamed from: d, reason: collision with root package name */
    private p3.j f7080d;

    public void a(Drawable drawable) {
        this.f7077a = drawable;
    }

    public void b(p3.d dVar) {
        this.f7078b = dVar;
    }

    public void c(Context context, p3.j jVar, boolean z10, k3.d0 d0Var, p3.r rVar) {
        if (jVar == null) {
            throw new IllegalArgumentException("themeClass cannot be null.");
        }
        this.f7080d = jVar;
        String V0 = jVar.V0();
        if (rVar != null && x3.v.d(rVar.a())) {
            V0 = rVar.a();
        }
        if (z10 && x3.v.d(jVar.n1())) {
            V0 = jVar.n1();
        }
        Integer t10 = n5.t.t(V0);
        setColor(t10 != null ? t10.intValue() : androidx.core.content.a.getColor(context, R.color.transparent));
        Integer t11 = n5.t.t(jVar.Y0());
        String Z0 = jVar.Z0();
        if (t11 != null) {
            this.f7079c = Integer.valueOf(jVar.a1());
            if (Z0.equalsIgnoreCase("dotted")) {
                setStroke(this.f7079c.intValue(), t11.intValue(), this.f7079c.intValue(), this.f7079c.intValue() * 3);
            }
            if (Z0.equalsIgnoreCase("dashed")) {
                float f10 = u3.g0.f34458c.f(7);
                setStroke(this.f7079c.intValue(), t11.intValue(), f10, f10);
            }
            if (Z0.equalsIgnoreCase("solid") || Z0.equalsIgnoreCase("double")) {
                setStroke(this.f7079c.intValue(), t11.intValue());
            }
        }
        if (jVar.E1() > 0) {
            Integer[] e12 = jVar.e1();
            if (d0Var != null && Build.VERSION.SDK_INT <= 28) {
                int min = Math.min(d0Var.c(), d0Var.a()) / 2;
                for (int i10 = 0; i10 < 4; i10++) {
                    if (e12[i10].intValue() > min) {
                        e12[i10] = Integer.valueOf(min);
                    }
                }
            }
            setCornerRadii(new float[]{e12[0].intValue(), e12[0].intValue(), e12[1].intValue(), e12[1].intValue(), e12[2].intValue(), e12[2].intValue(), e12[3].intValue(), e12[3].intValue()});
        }
        this.f7078b = jVar.X0();
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f7077a != null) {
            if (this.f7079c == null) {
                this.f7079c = 0;
            }
            Rect copyBounds = copyBounds();
            copyBounds.left += this.f7079c.intValue();
            copyBounds.top += this.f7079c.intValue();
            copyBounds.right -= this.f7079c.intValue();
            copyBounds.bottom -= this.f7079c.intValue();
            Drawable drawable = this.f7077a;
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Shader.TileMode tileMode = this.f7078b == p3.d.TILE ? Shader.TileMode.REPEAT : null;
                bitmapDrawable.setTileModeXY(tileMode, tileMode);
            }
            this.f7077a.setBounds(copyBounds);
            this.f7077a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Drawable drawable = this.f7077a;
        if (drawable == null || !drawable.getPadding(rect)) {
            return super.getPadding(rect);
        }
        p3.j jVar = this.f7080d;
        if (jVar == null) {
            return true;
        }
        int a12 = jVar.a1();
        rect.top += a12;
        rect.left += a12;
        rect.right += a12;
        rect.bottom += a12;
        return true;
    }
}
