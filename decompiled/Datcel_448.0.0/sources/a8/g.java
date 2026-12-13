package a8;

import a.AbstractC0345a;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* loaded from: classes.dex */
public final class g extends View implements f {

    /* renamed from: w, reason: collision with root package name */
    public static final int[] f8496w = {0, 64, 128, 192, 255, 192, 128, 64};

    /* renamed from: a, reason: collision with root package name */
    public Rect f8497a;

    /* renamed from: b, reason: collision with root package name */
    public int f8498b;

    /* renamed from: c, reason: collision with root package name */
    public Paint f8499c;

    /* renamed from: d, reason: collision with root package name */
    public Paint f8500d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f8501e;

    /* renamed from: f, reason: collision with root package name */
    public int f8502f;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8503t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f8504u;

    /* renamed from: v, reason: collision with root package name */
    public int f8505v;

    public final void a() {
        b();
        invalidate();
    }

    public final synchronized void b() {
        int width;
        int i9;
        try {
            Point point = new Point(getWidth(), getHeight());
            int l = AbstractC0345a.l(getContext());
            if (this.f8503t) {
                width = (int) ((l != 1 ? getHeight() : getWidth()) * 0.625f);
                i9 = width;
            } else if (l != 1) {
                int height = (int) (getHeight() * 0.625f);
                i9 = height;
                width = (int) (height * 1.4f);
            } else {
                width = (int) (getWidth() * 0.75f);
                i9 = (int) (width * 0.75f);
            }
            if (width > getWidth()) {
                width = getWidth() - 50;
            }
            if (i9 > getHeight()) {
                i9 = getHeight() - 50;
            }
            int i10 = (point.x - width) / 2;
            int i11 = (point.y - i9) / 2;
            int i12 = this.f8505v;
            this.f8497a = new Rect(i10 + i12, i11 + i12, (i10 + width) - i12, (i11 + i9) - i12);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // a8.f
    public Rect getFramingRect() {
        return this.f8497a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (getFramingRect() == null) {
            return;
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        Rect framingRect = getFramingRect();
        float f9 = width;
        canvas.drawRect(0.0f, 0.0f, f9, framingRect.top, this.f8500d);
        canvas.drawRect(0.0f, framingRect.top, framingRect.left, framingRect.bottom + 1, this.f8500d);
        canvas.drawRect(framingRect.right + 1, framingRect.top, f9, framingRect.bottom + 1, this.f8500d);
        canvas.drawRect(0.0f, framingRect.bottom + 1, f9, height, this.f8500d);
        Rect framingRect2 = getFramingRect();
        Path path = new Path();
        path.moveTo(framingRect2.left, framingRect2.top + this.f8502f);
        path.lineTo(framingRect2.left, framingRect2.top);
        path.lineTo(framingRect2.left + this.f8502f, framingRect2.top);
        canvas.drawPath(path, this.f8501e);
        path.moveTo(framingRect2.right, framingRect2.top + this.f8502f);
        path.lineTo(framingRect2.right, framingRect2.top);
        path.lineTo(framingRect2.right - this.f8502f, framingRect2.top);
        canvas.drawPath(path, this.f8501e);
        path.moveTo(framingRect2.right, framingRect2.bottom - this.f8502f);
        path.lineTo(framingRect2.right, framingRect2.bottom);
        path.lineTo(framingRect2.right - this.f8502f, framingRect2.bottom);
        canvas.drawPath(path, this.f8501e);
        path.moveTo(framingRect2.left, framingRect2.bottom - this.f8502f);
        path.lineTo(framingRect2.left, framingRect2.bottom);
        path.lineTo(framingRect2.left + this.f8502f, framingRect2.bottom);
        canvas.drawPath(path, this.f8501e);
        if (this.f8504u) {
            Rect framingRect3 = getFramingRect();
            this.f8499c.setAlpha(f8496w[this.f8498b]);
            this.f8498b = (this.f8498b + 1) % 8;
            int height2 = (framingRect3.height() / 2) + framingRect3.top;
            canvas.drawRect(framingRect3.left + 2, height2 - 1, framingRect3.right - 1, height2 + 2, this.f8499c);
            postInvalidateDelayed(80L, framingRect3.left - 10, framingRect3.top - 10, framingRect3.right + 10, framingRect3.bottom + 10);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        b();
    }

    @Override // a8.f
    public void setBorderAlpha(float f9) {
        this.f8501e.setAlpha((int) (f9 * 255.0f));
    }

    @Override // a8.f
    public void setBorderColor(int i9) {
        this.f8501e.setColor(i9);
    }

    @Override // a8.f
    public void setBorderCornerRadius(int i9) {
        this.f8501e.setPathEffect(new CornerPathEffect(i9));
    }

    @Override // a8.f
    public void setBorderCornerRounded(boolean z8) {
        if (z8) {
            this.f8501e.setStrokeJoin(Paint.Join.ROUND);
        } else {
            this.f8501e.setStrokeJoin(Paint.Join.BEVEL);
        }
    }

    @Override // a8.f
    public void setBorderLineLength(int i9) {
        this.f8502f = i9;
    }

    @Override // a8.f
    public void setBorderStrokeWidth(int i9) {
        this.f8501e.setStrokeWidth(i9);
    }

    @Override // a8.f
    public void setLaserColor(int i9) {
        this.f8499c.setColor(i9);
    }

    @Override // a8.f
    public void setLaserEnabled(boolean z8) {
        this.f8504u = z8;
    }

    @Override // a8.f
    public void setMaskColor(int i9) {
        this.f8500d.setColor(i9);
    }

    @Override // a8.f
    public void setSquareViewFinder(boolean z8) {
        this.f8503t = z8;
    }

    public void setViewFinderOffset(int i9) {
        this.f8505v = i9;
    }
}
