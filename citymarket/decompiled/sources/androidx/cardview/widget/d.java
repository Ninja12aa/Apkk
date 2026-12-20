package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
class d extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    private float f2173a;

    /* renamed from: c, reason: collision with root package name */
    private final RectF f2175c;

    /* renamed from: d, reason: collision with root package name */
    private final Rect f2176d;

    /* renamed from: e, reason: collision with root package name */
    private float f2177e;

    /* renamed from: h, reason: collision with root package name */
    private ColorStateList f2180h;

    /* renamed from: i, reason: collision with root package name */
    private PorterDuffColorFilter f2181i;

    /* renamed from: j, reason: collision with root package name */
    private ColorStateList f2182j;

    /* renamed from: f, reason: collision with root package name */
    private boolean f2178f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f2179g = true;

    /* renamed from: k, reason: collision with root package name */
    private PorterDuff.Mode f2183k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    private final Paint f2174b = new Paint(5);

    d(ColorStateList colorStateList, float f10) {
        this.f2173a = f10;
        e(colorStateList);
        this.f2175c = new RectF();
        this.f2176d = new Rect();
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f2180h = colorStateList;
        this.f2174b.setColor(colorStateList.getColorForState(getState(), this.f2180h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f2175c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f2176d.set(rect);
        if (this.f2178f) {
            this.f2176d.inset((int) Math.ceil(e.a(this.f2177e, this.f2173a, this.f2179g)), (int) Math.ceil(e.b(this.f2177e, this.f2173a, this.f2179g)));
            this.f2175c.set(this.f2176d);
        }
    }

    public ColorStateList b() {
        return this.f2180h;
    }

    float c() {
        return this.f2177e;
    }

    public float d() {
        return this.f2173a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f2174b;
        if (this.f2181i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f2181i);
            z10 = true;
        }
        RectF rectF = this.f2175c;
        float f10 = this.f2173a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    public void f(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    void g(float f10, boolean z10, boolean z11) {
        if (f10 == this.f2177e && this.f2178f == z10 && this.f2179g == z11) {
            return;
        }
        this.f2177e = f10;
        this.f2178f = z10;
        this.f2179g = z11;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f2176d, this.f2173a);
    }

    void h(float f10) {
        if (f10 == this.f2173a) {
            return;
        }
        this.f2173a = f10;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f2182j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f2180h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f2180h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z10 = colorForState != this.f2174b.getColor();
        if (z10) {
            this.f2174b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f2182j;
        if (colorStateList2 == null || (mode = this.f2183k) == null) {
            return z10;
        }
        this.f2181i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f2174b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2174b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f2182j = colorStateList;
        this.f2181i = a(colorStateList, this.f2183k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f2183k = mode;
        this.f2181i = a(this.f2182j, mode);
        invalidateSelf();
    }
}
