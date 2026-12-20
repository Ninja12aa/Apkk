package p292s6;

import B6.l;
import B6.m;
import android.annotation.TargetApi;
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
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: BorderDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Paint f35799b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f35805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f35806i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35807j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f35808k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f35809l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f35810m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public l f35812o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f35813p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f35798a = m.a.f452a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f35800c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f35801d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f35802e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f35803f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f35804g = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f35811n = true;

    /* JADX INFO: compiled from: BorderDrawable.java */
    public class b extends Drawable.ConstantState {
        private b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            return c.this;
        }
    }

    public c(l lVar) {
        this.f35812o = lVar;
        Paint paint = new Paint(1);
        this.f35799b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        boolean z10 = this.f35811n;
        Paint paint = this.f35799b;
        Rect rect = this.f35801d;
        if (z10) {
            copyBounds(rect);
            float fHeight = this.f35805h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{p318u0.a.b(this.f35806i, this.f35810m), p318u0.a.b(this.f35807j, this.f35810m), p318u0.a.b(p318u0.a.d(this.f35807j, 0), this.f35810m), p318u0.a.b(p318u0.a.d(this.f35809l, 0), this.f35810m), p318u0.a.b(this.f35809l, this.f35810m), p318u0.a.b(this.f35808k, this.f35810m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.f35811n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f35802e;
        rectF.set(rect);
        B6.c cVar = this.f35812o.f420e;
        RectF rectF2 = this.f35803f;
        rectF2.set(getBounds());
        float fMin = Math.min(cVar.a(rectF2), rectF.width() / 2.0f);
        l lVar = this.f35812o;
        rectF2.set(getBounds());
        if (lVar.e(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f35804g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f35805h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(@NonNull Outline outline) {
        l lVar = this.f35812o;
        RectF rectF = this.f35803f;
        rectF.set(getBounds());
        if (lVar.e(rectF)) {
            B6.c cVar = this.f35812o.f420e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), cVar.a(rectF));
            return;
        }
        Rect rect = this.f35801d;
        copyBounds(rect);
        RectF rectF2 = this.f35802e;
        rectF2.set(rect);
        l lVar2 = this.f35812o;
        Path path = this.f35800c;
        this.f35798a.a(lVar2, 1.0f, rectF2, null, path);
        p244p6.b.b(outline, path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(@NonNull Rect rect) {
        l lVar = this.f35812o;
        RectF rectF = this.f35803f;
        rectF.set(getBounds());
        if (!lVar.e(rectF)) {
            return true;
        }
        int iRound = Math.round(this.f35805h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f35813p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f35811n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f35813p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f35810m)) != this.f35810m) {
            this.f35811n = true;
            this.f35810m = colorForState;
        }
        if (this.f35811n) {
            invalidateSelf();
        }
        return this.f35811n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f35799b.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f35799b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
