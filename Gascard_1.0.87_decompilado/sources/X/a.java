package X;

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

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public float f5027a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f5028b;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f5029c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f5030d;

    /* renamed from: e, reason: collision with root package name */
    public float f5031e;

    /* renamed from: h, reason: collision with root package name */
    public ColorStateList f5034h;

    /* renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f5035i;
    public ColorStateList j;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5032f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5033g = true;

    /* renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f5036k = PorterDuff.Mode.SRC_IN;

    public a(ColorStateList colorStateList, float f2) {
        this.f5027a = f2;
        Paint paint = new Paint(5);
        this.f5028b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f5034h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f5034h.getDefaultColor()));
        this.f5029c = new RectF();
        this.f5030d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        float f2 = rect.left;
        float f6 = rect.top;
        float f7 = rect.right;
        float f8 = rect.bottom;
        RectF rectF = this.f5029c;
        rectF.set(f2, f6, f7, f8);
        Rect rect2 = this.f5030d;
        rect2.set(rect);
        if (this.f5032f) {
            rect2.inset((int) Math.ceil(b.a(this.f5031e, this.f5027a, this.f5033g)), (int) Math.ceil(b.b(this.f5031e, this.f5027a, this.f5033g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z3;
        PorterDuffColorFilter porterDuffColorFilter = this.f5035i;
        Paint paint = this.f5028b;
        if (porterDuffColorFilter != null && paint.getColorFilter() == null) {
            paint.setColorFilter(this.f5035i);
            z3 = true;
        } else {
            z3 = false;
        }
        RectF rectF = this.f5029c;
        float f2 = this.f5027a;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        if (z3) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f5030d, this.f5027a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.j;
        if (colorStateList == null || !colorStateList.isStateful()) {
            ColorStateList colorStateList2 = this.f5034h;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z3;
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f5034h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f5028b;
        if (colorForState != paint.getColor()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.j;
        if (colorStateList2 != null && (mode = this.f5036k) != null) {
            this.f5035i = a(colorStateList2, mode);
            return true;
        }
        return z3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        this.f5028b.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f5028b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.j = colorStateList;
        this.f5035i = a(colorStateList, this.f5036k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f5036k = mode;
        this.f5035i = a(this.j, mode);
        invalidateSelf();
    }
}
