package h;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import f.i;
import f.j;

/* loaded from: classes.dex */
public class d extends Drawable {

    /* renamed from: m, reason: collision with root package name */
    private static final float f28311m = (float) Math.toRadians(45.0d);

    /* renamed from: a, reason: collision with root package name */
    private final Paint f28312a;

    /* renamed from: b, reason: collision with root package name */
    private float f28313b;

    /* renamed from: c, reason: collision with root package name */
    private float f28314c;

    /* renamed from: d, reason: collision with root package name */
    private float f28315d;

    /* renamed from: e, reason: collision with root package name */
    private float f28316e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f28317f;

    /* renamed from: g, reason: collision with root package name */
    private final Path f28318g;

    /* renamed from: h, reason: collision with root package name */
    private final int f28319h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f28320i;

    /* renamed from: j, reason: collision with root package name */
    private float f28321j;

    /* renamed from: k, reason: collision with root package name */
    private float f28322k;

    /* renamed from: l, reason: collision with root package name */
    private int f28323l;

    public d(Context context) {
        Paint paint = new Paint();
        this.f28312a = paint;
        this.f28318g = new Path();
        this.f28320i = false;
        this.f28323l = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, j.f27606b1, f.a.f27477z, i.f27593b);
        c(obtainStyledAttributes.getColor(j.f27629f1, 0));
        b(obtainStyledAttributes.getDimension(j.f27649j1, 0.0f));
        f(obtainStyledAttributes.getBoolean(j.f27644i1, true));
        d(Math.round(obtainStyledAttributes.getDimension(j.f27639h1, 0.0f)));
        this.f28319h = obtainStyledAttributes.getDimensionPixelSize(j.f27634g1, 0);
        this.f28314c = Math.round(obtainStyledAttributes.getDimension(j.f27624e1, 0.0f));
        this.f28313b = Math.round(obtainStyledAttributes.getDimension(j.f27612c1, 0.0f));
        this.f28315d = obtainStyledAttributes.getDimension(j.f27618d1, 0.0f);
        obtainStyledAttributes.recycle();
    }

    private static float a(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    public void b(float f10) {
        if (this.f28312a.getStrokeWidth() != f10) {
            this.f28312a.setStrokeWidth(f10);
            this.f28322k = (float) ((f10 / 2.0f) * Math.cos(f28311m));
            invalidateSelf();
        }
    }

    public void c(int i10) {
        if (i10 != this.f28312a.getColor()) {
            this.f28312a.setColor(i10);
            invalidateSelf();
        }
    }

    public void d(float f10) {
        if (f10 != this.f28316e) {
            this.f28316e = f10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i10 = this.f28323l;
        boolean z10 = false;
        if (i10 != 0 && (i10 == 1 || (i10 == 3 ? androidx.core.graphics.drawable.a.f(this) == 0 : androidx.core.graphics.drawable.a.f(this) == 1))) {
            z10 = true;
        }
        float f10 = this.f28313b;
        float a10 = a(this.f28314c, (float) Math.sqrt(f10 * f10 * 2.0f), this.f28321j);
        float a11 = a(this.f28314c, this.f28315d, this.f28321j);
        float round = Math.round(a(0.0f, this.f28322k, this.f28321j));
        float a12 = a(0.0f, f28311m, this.f28321j);
        float a13 = a(z10 ? 0.0f : -180.0f, z10 ? 180.0f : 0.0f, this.f28321j);
        double d10 = a10;
        double d11 = a12;
        boolean z11 = z10;
        float round2 = Math.round(Math.cos(d11) * d10);
        float round3 = Math.round(d10 * Math.sin(d11));
        this.f28318g.rewind();
        float a14 = a(this.f28316e + this.f28312a.getStrokeWidth(), -this.f28322k, this.f28321j);
        float f11 = (-a11) / 2.0f;
        this.f28318g.moveTo(f11 + round, 0.0f);
        this.f28318g.rLineTo(a11 - (round * 2.0f), 0.0f);
        this.f28318g.moveTo(f11, a14);
        this.f28318g.rLineTo(round2, round3);
        this.f28318g.moveTo(f11, -a14);
        this.f28318g.rLineTo(round2, -round3);
        this.f28318g.close();
        canvas.save();
        float strokeWidth = this.f28312a.getStrokeWidth();
        float height = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (height - (2.0f * r5))) / 4) * 2) + (strokeWidth * 1.5f) + this.f28316e);
        if (this.f28317f) {
            canvas.rotate(a13 * (this.f28320i ^ z11 ? -1 : 1));
        } else if (z11) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f28318g, this.f28312a);
        canvas.restore();
    }

    public void e(float f10) {
        if (this.f28321j != f10) {
            this.f28321j = f10;
            invalidateSelf();
        }
    }

    public void f(boolean z10) {
        if (this.f28317f != z10) {
            this.f28317f = z10;
            invalidateSelf();
        }
    }

    public void g(boolean z10) {
        if (this.f28320i != z10) {
            this.f28320i = z10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f28319h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f28319h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f28312a.getAlpha()) {
            this.f28312a.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f28312a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
