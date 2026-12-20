package p064e0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.citymarket.nuevaapp.R;

/* JADX INFO: compiled from: RoundRectDrawableWithShadow.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends Drawable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final double f26632q = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f26634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f26635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f26636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f26637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f26638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Path f26639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f26640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f26641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f26642j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ColorStateList f26643k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f26644l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f26645m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f26646n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f26647o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f26648p;

    public d(Resources resources, ColorStateList colorStateList, float f10, float f11, float f12) {
        this.f26644l = true;
        this.f26648p = false;
        this.f26645m = resources.getColor(R.color.cardview_shadow_start_color);
        this.f26646n = resources.getColor(R.color.cardview_shadow_end_color);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.cardview_compat_inset_shadow);
        this.f26633a = dimensionPixelSize;
        this.f26634b = new Paint(5);
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f26643k = colorStateList;
        this.f26634b.setColor(colorStateList.getColorForState(getState(), this.f26643k.getDefaultColor()));
        Paint paint = new Paint(5);
        this.f26635c = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f26638f = (int) (f10 + 0.5f);
        this.f26637e = new RectF();
        Paint paint2 = new Paint(paint);
        this.f26636d = paint2;
        paint2.setAntiAlias(false);
        if (f11 < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f11 + ". Must be >= 0");
        }
        if (f12 < 0.0f) {
            throw new IllegalArgumentException("Invalid max shadow size " + f12 + ". Must be >= 0");
        }
        int i10 = (int) (f11 + 0.5f);
        float f13 = i10 % 2 == 1 ? i10 - 1 : i10;
        int i11 = (int) (f12 + 0.5f);
        float f14 = i11 % 2 == 1 ? i11 - 1 : i11;
        if (f13 > f14) {
            if (!this.f26648p) {
                this.f26648p = true;
            }
            f13 = f14;
        }
        if (this.f26642j == f13 && this.f26640h == f14) {
            return;
        }
        this.f26642j = f13;
        this.f26640h = f14;
        this.f26641i = (int) ((f13 * 1.5f) + dimensionPixelSize + 0.5f);
        this.f26644l = true;
        invalidateSelf();
    }

    public static float a(float f10, float f11, boolean z10) {
        if (!z10) {
            return f10;
        }
        return (float) (((1.0d - f26632q) * ((double) f11)) + ((double) f10));
    }

    public static float b(float f10, float f11, boolean z10) {
        if (!z10) {
            return f10 * 1.5f;
        }
        return (float) (((1.0d - f26632q) * ((double) f11)) + ((double) (f10 * 1.5f)));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z10;
        boolean z11;
        float f10 = this.f26642j;
        float f11 = this.f26641i;
        float f12 = this.f26638f;
        boolean z12 = this.f26644l;
        Paint paint = this.f26636d;
        Paint paint2 = this.f26635c;
        RectF rectF = this.f26637e;
        if (z12) {
            Rect bounds = getBounds();
            float f13 = this.f26640h;
            float f14 = 1.5f * f13;
            rectF.set(bounds.left + f13, bounds.top + f14, bounds.right - f13, bounds.bottom - f14);
            float f15 = -f12;
            RectF rectF2 = new RectF(f15, f15, f12, f12);
            RectF rectF3 = new RectF(rectF2);
            float f16 = -f11;
            rectF3.inset(f16, f16);
            Path path = this.f26639g;
            if (path == null) {
                this.f26639g = new Path();
            } else {
                path.reset();
            }
            this.f26639g.setFillType(Path.FillType.EVEN_ODD);
            this.f26639g.moveTo(-f12, 0.0f);
            this.f26639g.rLineTo(-f11, 0.0f);
            this.f26639g.arcTo(rectF3, 180.0f, 90.0f, false);
            this.f26639g.arcTo(rectF2, 270.0f, -90.0f, false);
            this.f26639g.close();
            int i10 = this.f26645m;
            int i11 = this.f26646n;
            z11 = true;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint2.setShader(new RadialGradient(0.0f, 0.0f, f12 + f11, new int[]{i10, i10, i11}, new float[]{0.0f, f12 / (f12 + f11), 1.0f}, tileMode));
            float f17 = -f12;
            paint.setShader(new LinearGradient(0.0f, f17 + f11, 0.0f, f17 - f11, new int[]{i10, i10, i11}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
            z10 = false;
            paint.setAntiAlias(false);
            this.f26644l = false;
        } else {
            z10 = false;
            z11 = true;
        }
        canvas.translate(0.0f, f10 / 2.0f);
        float f18 = (-f12) - f11;
        float f19 = (f10 / 2.0f) + this.f26633a + f12;
        float f20 = f19 * 2.0f;
        boolean z13 = rectF.width() - f20 > 0.0f ? z11 : z10;
        boolean z14 = rectF.height() - f20 > 0.0f ? z11 : z10;
        int iSave = canvas.save();
        canvas.translate(rectF.left + f19, rectF.top + f19);
        canvas.drawPath(this.f26639g, paint2);
        if (z13) {
            canvas.drawRect(0.0f, f18, rectF.width() - f20, -f12, paint);
        }
        canvas.restoreToCount(iSave);
        int iSave2 = canvas.save();
        canvas.translate(rectF.right - f19, rectF.bottom - f19);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f26639g, paint2);
        if (z13) {
            canvas.drawRect(0.0f, f18, rectF.width() - f20, (-f12) + f11, paint);
        }
        canvas.restoreToCount(iSave2);
        int iSave3 = canvas.save();
        canvas.translate(rectF.left + f19, rectF.bottom - f19);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f26639g, paint2);
        if (z14) {
            canvas.drawRect(0.0f, f18, rectF.height() - f20, -f12, paint);
        }
        canvas.restoreToCount(iSave3);
        int iSave4 = canvas.save();
        canvas.translate(rectF.right - f19, rectF.top + f19);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f26639g, paint2);
        if (z14) {
            canvas.drawRect(0.0f, f18, rectF.height() - f20, -f12, paint);
        }
        canvas.restoreToCount(iSave4);
        canvas.translate(0.0f, (-f10) / 2.0f);
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        int iCeil = (int) Math.ceil(b(this.f26640h, this.f26638f, this.f26647o));
        int iCeil2 = (int) Math.ceil(a(this.f26640h, this.f26638f, this.f26647o));
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f26643k;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f26644l = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f26643k;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f26634b;
        if (paint.getColor() == colorForState) {
            return false;
        }
        paint.setColor(colorForState);
        this.f26644l = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f26634b.setAlpha(i10);
        this.f26635c.setAlpha(i10);
        this.f26636d.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f26634b.setColorFilter(colorFilter);
    }
}
