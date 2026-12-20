package com.genexus.android.core.usercontrols.image;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public class c extends Drawable implements i {

    /* renamed from: a, reason: collision with root package name */
    protected Bitmap f7403a;

    /* renamed from: b, reason: collision with root package name */
    protected Paint f7404b;

    public c(Bitmap bitmap) {
        this.f7403a = bitmap;
        Paint paint = new Paint();
        this.f7404b = paint;
        paint.setDither(true);
        this.f7404b.setFilterBitmap(true);
    }

    @Override // com.genexus.android.core.usercontrols.image.i
    public Bitmap a() {
        return this.f7403a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawBitmap(this.f7403a, 0.0f, 0.0f, this.f7404b);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f7403a.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f7403a.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f7403a.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f7403a.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f7404b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f7404b.setColorFilter(colorFilter);
    }
}
