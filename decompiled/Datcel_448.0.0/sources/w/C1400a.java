package w;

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

/* renamed from: w.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1400a extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public float f17212a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f17213b;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f17214c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f17215d;

    /* renamed from: e, reason: collision with root package name */
    public float f17216e;

    /* renamed from: h, reason: collision with root package name */
    public ColorStateList f17219h;

    /* renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f17220i;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f17221j;

    /* renamed from: f, reason: collision with root package name */
    public boolean f17217f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f17218g = true;

    /* renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f17222k = PorterDuff.Mode.SRC_IN;

    public C1400a(ColorStateList colorStateList, float f9) {
        this.f17212a = f9;
        Paint paint = new Paint(5);
        this.f17213b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f17219h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f17219h.getDefaultColor()));
        this.f17214c = new RectF();
        this.f17215d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.f17214c;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.f17215d;
        rect2.set(rect);
        if (this.f17217f) {
            rect2.inset((int) Math.ceil(AbstractC1401b.a(this.f17216e, this.f17212a, this.f17218g)), (int) Math.ceil(AbstractC1401b.b(this.f17216e, this.f17212a, this.f17218g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z8;
        Paint paint = this.f17213b;
        if (this.f17220i == null || paint.getColorFilter() != null) {
            z8 = false;
        } else {
            paint.setColorFilter(this.f17220i);
            z8 = true;
        }
        RectF rectF = this.f17214c;
        float f9 = this.f17212a;
        canvas.drawRoundRect(rectF, f9, f9, paint);
        if (z8) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f17215d, this.f17212a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f17221j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f17219h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f17219h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f17213b;
        boolean z8 = colorForState != paint.getColor();
        if (z8) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f17221j;
        if (colorStateList2 == null || (mode = this.f17222k) == null) {
            return z8;
        }
        this.f17220i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        this.f17213b.setAlpha(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f17213b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f17221j = colorStateList;
        this.f17220i = a(colorStateList, this.f17222k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f17222k = mode;
        this.f17220i = a(this.f17221j, mode);
        invalidateSelf();
    }
}
