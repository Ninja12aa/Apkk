package com.google.android.material.floatingactionbutton;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a extends Drawable {

    /* renamed from: b, reason: collision with root package name */
    private final Paint f9591b;

    /* renamed from: h, reason: collision with root package name */
    float f9597h;

    /* renamed from: i, reason: collision with root package name */
    private int f9598i;

    /* renamed from: j, reason: collision with root package name */
    private int f9599j;

    /* renamed from: k, reason: collision with root package name */
    private int f9600k;

    /* renamed from: l, reason: collision with root package name */
    private int f9601l;

    /* renamed from: m, reason: collision with root package name */
    private int f9602m;

    /* renamed from: o, reason: collision with root package name */
    private ShapeAppearanceModel f9604o;

    /* renamed from: p, reason: collision with root package name */
    private ColorStateList f9605p;

    /* renamed from: a, reason: collision with root package name */
    private final ShapeAppearancePathProvider f9590a = ShapeAppearancePathProvider.k();

    /* renamed from: c, reason: collision with root package name */
    private final Path f9592c = new Path();

    /* renamed from: d, reason: collision with root package name */
    private final Rect f9593d = new Rect();

    /* renamed from: e, reason: collision with root package name */
    private final RectF f9594e = new RectF();

    /* renamed from: f, reason: collision with root package name */
    private final RectF f9595f = new RectF();

    /* renamed from: g, reason: collision with root package name */
    private final b f9596g = new b();

    /* renamed from: n, reason: collision with root package name */
    private boolean f9603n = true;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class b extends Drawable.ConstantState {
        private b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return a.this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(ShapeAppearanceModel shapeAppearanceModel) {
        this.f9604o = shapeAppearanceModel;
        Paint paint = new Paint(1);
        this.f9591b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    private Shader a() {
        copyBounds(this.f9593d);
        float height = this.f9597h / r1.height();
        return new LinearGradient(0.0f, r1.top, 0.0f, r1.bottom, new int[]{androidx.core.graphics.a.f(this.f9598i, this.f9602m), androidx.core.graphics.a.f(this.f9599j, this.f9602m), androidx.core.graphics.a.f(androidx.core.graphics.a.j(this.f9599j, 0), this.f9602m), androidx.core.graphics.a.f(androidx.core.graphics.a.j(this.f9601l, 0), this.f9602m), androidx.core.graphics.a.f(this.f9601l, this.f9602m), androidx.core.graphics.a.f(this.f9600k, this.f9602m)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP);
    }

    protected RectF b() {
        this.f9595f.set(getBounds());
        return this.f9595f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f9602m = colorStateList.getColorForState(getState(), this.f9602m);
        }
        this.f9605p = colorStateList;
        this.f9603n = true;
        invalidateSelf();
    }

    public void d(float f6) {
        if (this.f9597h != f6) {
            this.f9597h = f6;
            this.f9591b.setStrokeWidth(f6 * 1.3333f);
            this.f9603n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f9603n) {
            this.f9591b.setShader(a());
            this.f9603n = false;
        }
        float strokeWidth = this.f9591b.getStrokeWidth() / 2.0f;
        copyBounds(this.f9593d);
        this.f9594e.set(this.f9593d);
        float min = Math.min(this.f9604o.r().a(b()), this.f9594e.width() / 2.0f);
        if (this.f9604o.u(b())) {
            this.f9594e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f9594e, min, min, this.f9591b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(int i6, int i7, int i8, int i9) {
        this.f9598i = i6;
        this.f9599j = i7;
        this.f9600k = i8;
        this.f9601l = i9;
    }

    public void f(ShapeAppearanceModel shapeAppearanceModel) {
        this.f9604o = shapeAppearanceModel;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f9596g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f9597h > 0.0f) {
            return -3;
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f9604o.u(b())) {
            outline.setRoundRect(getBounds(), this.f9604o.r().a(b()));
        } else {
            copyBounds(this.f9593d);
            this.f9594e.set(this.f9593d);
            this.f9590a.d(this.f9604o, 1.0f, this.f9594e, this.f9592c);
            y2.a.e(outline, this.f9592c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (this.f9604o.u(b())) {
            int round = Math.round(this.f9597h);
            rect.set(round, round, round, round);
            return true;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f9605p;
        if ((colorStateList != null && colorStateList.isStateful()) || super.isStateful()) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f9603n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f9605p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f9602m)) != this.f9602m) {
            this.f9603n = true;
            this.f9602m = colorForState;
        }
        if (this.f9603n) {
            invalidateSelf();
        }
        return this.f9603n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f9591b.setAlpha(i6);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f9591b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
