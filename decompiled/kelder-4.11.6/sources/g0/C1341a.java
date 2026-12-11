package g0;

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

/* renamed from: g0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1341a extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public float f8940a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f8941b;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f8942c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f8943d;

    /* renamed from: e, reason: collision with root package name */
    public float f8944e;

    /* renamed from: h, reason: collision with root package name */
    public ColorStateList f8947h;

    /* renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f8948i;
    public ColorStateList j;

    /* renamed from: f, reason: collision with root package name */
    public boolean f8945f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f8946g = true;

    /* renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f8949k = PorterDuff.Mode.SRC_IN;

    public C1341a(ColorStateList colorStateList, float f6) {
        this.f8940a = f6;
        Paint paint = new Paint(5);
        this.f8941b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f8947h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f8947h.getDefaultColor()));
        this.f8942c = new RectF();
        this.f8943d = new Rect();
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
        RectF rectF = this.f8942c;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.f8943d;
        rect2.set(rect);
        if (this.f8945f) {
            rect2.inset((int) Math.ceil(AbstractC1342b.a(this.f8944e, this.f8940a, this.f8946g)), (int) Math.ceil(AbstractC1342b.b(this.f8944e, this.f8940a, this.f8946g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z2;
        Paint paint = this.f8941b;
        if (this.f8948i == null || paint.getColorFilter() != null) {
            z2 = false;
        } else {
            paint.setColorFilter(this.f8948i);
            z2 = true;
        }
        RectF rectF = this.f8942c;
        float f6 = this.f8940a;
        canvas.drawRoundRect(rectF, f6, f6, paint);
        if (z2) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f8943d, this.f8940a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f8947h;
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
        ColorStateList colorStateList = this.f8947h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f8941b;
        boolean z2 = colorForState != paint.getColor();
        if (z2) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.j;
        if (colorStateList2 == null || (mode = this.f8949k) == null) {
            return z2;
        }
        this.f8948i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i5) {
        this.f8941b.setAlpha(i5);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f8941b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.j = colorStateList;
        this.f8948i = a(colorStateList, this.f8949k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f8949k = mode;
        this.f8948i = a(this.j, mode);
        invalidateSelf();
    }
}
