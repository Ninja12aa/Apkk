package com.genexus.android.core.controls;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class j1 implements g4.k {

    /* renamed from: a, reason: collision with root package name */
    private final ImageView f6823a;

    /* renamed from: b, reason: collision with root package name */
    private String f6824b;

    private j1(ImageView imageView) {
        this.f6823a = imageView;
    }

    public static j1 a(ImageView imageView) {
        return new j1(imageView);
    }

    @Override // g4.k
    public Context getContext() {
        return this.f6823a.getContext();
    }

    @Override // g4.k
    public String getImageTag() {
        return this.f6824b;
    }

    @Override // g4.k, com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return (p3.j) n5.d.a(p3.j.class, this.f6823a.getTag(com.genexus.android.layout.s.f7721b));
    }

    @Override // g4.k
    public void setImageBitmap(Bitmap bitmap) {
        this.f6823a.setImageBitmap(bitmap);
    }

    @Override // g4.k
    public void setImageDrawable(Drawable drawable) {
        this.f6823a.setImageDrawable(drawable);
    }

    @Override // g4.k
    public void setImageResource(int i10) {
        this.f6823a.setImageResource(i10);
    }

    @Override // g4.k
    public void setImageTag(String str) {
        this.f6824b = str;
    }

    @Override // g4.k
    public void setLayerType(int i10, Paint paint) {
        this.f6823a.setLayerType(i10, paint);
    }
}
