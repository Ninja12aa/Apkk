package p190m;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import p142j.a;

/* JADX INFO: compiled from: DrawerArrowDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f33154l = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f33155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f33156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f33157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f33158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f33159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f33161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f33162h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f33163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f33164j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f33165k;

    public b(Context context) {
        Paint paint = new Paint();
        this.f33155a = paint;
        this.f33161g = new Path();
        this.f33165k = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, a.f30500n, R.attr.drawerArrowStyle, R.style.Base_Widget_AppCompat_DrawerArrowToggle);
        int color = typedArrayObtainStyledAttributes.getColor(3, 0);
        if (color != paint.getColor()) {
            paint.setColor(color);
            invalidateSelf();
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        if (paint.getStrokeWidth() != dimension) {
            paint.setStrokeWidth(dimension);
            this.f33164j = (float) (Math.cos(f33154l) * ((double) (dimension / 2.0f)));
            invalidateSelf();
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f33160f != z10) {
            this.f33160f = z10;
            invalidateSelf();
        }
        float fRound = Math.round(typedArrayObtainStyledAttributes.getDimension(5, 0.0f));
        if (fRound != this.f33159e) {
            this.f33159e = fRound;
            invalidateSelf();
        }
        this.f33162h = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f33157c = Math.round(typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
        this.f33156b = Math.round(typedArrayObtainStyledAttributes.getDimension(0, 0.0f));
        this.f33158d = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float a(float f10, float f11, float f12) {
        return ((f11 - f10) * f12) + f10;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int i10 = this.f33165k;
        boolean z10 = false;
        if (i10 != 0 && (i10 == 1 || (i10 == 3 ? v0.a.b.a(this) == 0 : v0.a.b.a(this) == 1))) {
            z10 = true;
        }
        float f10 = this.f33156b;
        float fSqrt = (float) Math.sqrt(f10 * f10 * 2.0f);
        float f11 = this.f33163i;
        float f12 = this.f33157c;
        float fA = a(f12, fSqrt, f11);
        float fA2 = a(f12, this.f33158d, this.f33163i);
        float fRound = Math.round(a(0.0f, this.f33164j, this.f33163i));
        float fA3 = a(0.0f, f33154l, this.f33163i);
        float fA4 = a(z10 ? 0.0f : -180.0f, z10 ? 180.0f : 0.0f, this.f33163i);
        double d10 = fA;
        double d11 = fA3;
        boolean z11 = z10;
        float fRound2 = Math.round(Math.cos(d11) * d10);
        float fRound3 = Math.round(Math.sin(d11) * d10);
        Path path = this.f33161g;
        path.rewind();
        float f13 = this.f33159e;
        Paint paint = this.f33155a;
        float fA5 = a(paint.getStrokeWidth() + f13, -this.f33164j, this.f33163i);
        float f14 = (-fA2) / 2.0f;
        path.moveTo(f14 + fRound, 0.0f);
        path.rLineTo(fA2 - (fRound * 2.0f), 0.0f);
        path.moveTo(f14, fA5);
        path.rLineTo(fRound2, fRound3);
        path.moveTo(f14, -fA5);
        path.rLineTo(fRound2, -fRound3);
        path.close();
        canvas.save();
        float strokeWidth = paint.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f15 = this.f33159e;
        canvas.translate(bounds.centerX(), (strokeWidth * 1.5f) + f15 + ((((int) (fHeight - (2.0f * f15))) / 4) * 2));
        if (this.f33160f) {
            canvas.rotate(fA4 * (z11 ? -1 : 1));
        } else if (z11) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(path, paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f33162h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f33162h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Paint paint = this.f33155a;
        if (i10 != paint.getAlpha()) {
            paint.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f33155a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
