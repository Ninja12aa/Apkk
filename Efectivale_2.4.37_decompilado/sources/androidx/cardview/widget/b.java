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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class b extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    private float f1855a;

    /* renamed from: c, reason: collision with root package name */
    private final RectF f1857c;

    /* renamed from: d, reason: collision with root package name */
    private final Rect f1858d;

    /* renamed from: e, reason: collision with root package name */
    private float f1859e;

    /* renamed from: h, reason: collision with root package name */
    private ColorStateList f1862h;

    /* renamed from: i, reason: collision with root package name */
    private PorterDuffColorFilter f1863i;

    /* renamed from: j, reason: collision with root package name */
    private ColorStateList f1864j;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1860f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1861g = true;

    /* renamed from: k, reason: collision with root package name */
    private PorterDuff.Mode f1865k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    private final Paint f1856b = new Paint(5);

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(ColorStateList colorStateList, float f6) {
        this.f1855a = f6;
        e(colorStateList);
        this.f1857c = new RectF();
        this.f1858d = new Rect();
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f1862h = colorStateList;
        this.f1856b.setColor(colorStateList.getColorForState(getState(), this.f1862h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f1857c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f1858d.set(rect);
        if (this.f1860f) {
            this.f1858d.inset((int) Math.ceil(RoundRectDrawableWithShadow.a(this.f1859e, this.f1855a, this.f1861g)), (int) Math.ceil(RoundRectDrawableWithShadow.b(this.f1859e, this.f1855a, this.f1861g)));
            this.f1857c.set(this.f1858d);
        }
    }

    public ColorStateList b() {
        return this.f1862h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float c() {
        return this.f1859e;
    }

    public float d() {
        return this.f1855a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z6;
        Paint paint = this.f1856b;
        if (this.f1863i != null && paint.getColorFilter() == null) {
            paint.setColorFilter(this.f1863i);
            z6 = true;
        } else {
            z6 = false;
        }
        RectF rectF = this.f1857c;
        float f6 = this.f1855a;
        canvas.drawRoundRect(rectF, f6, f6, paint);
        if (z6) {
            paint.setColorFilter(null);
        }
    }

    public void f(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(float f6, boolean z6, boolean z7) {
        if (f6 == this.f1859e && this.f1860f == z6 && this.f1861g == z7) {
            return;
        }
        this.f1859e = f6;
        this.f1860f = z6;
        this.f1861g = z7;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f1858d, this.f1855a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(float f6) {
        if (f6 == this.f1855a) {
            return;
        }
        this.f1855a = f6;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f1864j;
        if (colorStateList == null || !colorStateList.isStateful()) {
            ColorStateList colorStateList2 = this.f1862h;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z6;
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f1862h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState != this.f1856b.getColor()) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            this.f1856b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f1864j;
        if (colorStateList2 != null && (mode = this.f1865k) != null) {
            this.f1863i = a(colorStateList2, mode);
            return true;
        }
        return z6;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f1856b.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1856b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f1864j = colorStateList;
        this.f1863i = a(colorStateList, this.f1865k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f1865k = mode;
        this.f1863i = a(this.f1864j, mode);
        invalidateSelf();
    }
}
