package com.genexus.android.core.usercontrols.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.s;
import u3.g0;

/* loaded from: classes.dex */
public abstract class k extends s {

    /* renamed from: a, reason: collision with root package name */
    protected com.genexus.android.core.usercontrols.image.b f7445a;

    /* renamed from: b, reason: collision with root package name */
    protected Matrix f7446b;

    /* renamed from: c, reason: collision with root package name */
    protected Matrix f7447c;

    /* renamed from: d, reason: collision with root package name */
    protected Handler f7448d;

    /* renamed from: e, reason: collision with root package name */
    protected Runnable f7449e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f7450f;

    /* renamed from: g, reason: collision with root package name */
    protected float f7451g;

    /* renamed from: h, reason: collision with root package name */
    protected float f7452h;

    /* renamed from: i, reason: collision with root package name */
    protected final Matrix f7453i;

    /* renamed from: j, reason: collision with root package name */
    protected final float[] f7454j;

    /* renamed from: k, reason: collision with root package name */
    protected int f7455k;

    /* renamed from: l, reason: collision with root package name */
    protected int f7456l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f7457m;

    /* renamed from: n, reason: collision with root package name */
    protected RectF f7458n;

    /* renamed from: o, reason: collision with root package name */
    protected RectF f7459o;

    /* renamed from: p, reason: collision with root package name */
    protected RectF f7460p;

    /* renamed from: q, reason: collision with root package name */
    private d f7461q;

    /* renamed from: r, reason: collision with root package name */
    v7.c f7462r;

    /* renamed from: s, reason: collision with root package name */
    private float f7463s;

    /* renamed from: t, reason: collision with root package name */
    private float f7464t;

    /* renamed from: u, reason: collision with root package name */
    private float f7465u;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Drawable f7466a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7467b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Matrix f7468c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f7469d;

        a(Drawable drawable, boolean z10, Matrix matrix, float f10) {
            this.f7466a = drawable;
            this.f7467b = z10;
            this.f7468c = matrix;
            this.f7469d = f10;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.V(this.f7466a, this.f7467b, this.f7468c, this.f7469d);
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        double f7471a = 0.0d;

        /* renamed from: b, reason: collision with root package name */
        double f7472b = 0.0d;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ double f7473c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f7474d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ double f7475e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ double f7476f;

        b(double d10, long j10, double d11, double d12) {
            this.f7473c = d10;
            this.f7474d = j10;
            this.f7475e = d11;
            this.f7476f = d12;
        }

        @Override // java.lang.Runnable
        public void run() {
            double min = Math.min(this.f7473c, System.currentTimeMillis() - this.f7474d);
            double b10 = k.this.f7445a.b(min, 0.0d, this.f7475e, this.f7473c);
            double b11 = k.this.f7445a.b(min, 0.0d, this.f7476f, this.f7473c);
            k.this.N(b10 - this.f7471a, b11 - this.f7472b);
            this.f7471a = b10;
            this.f7472b = b11;
            double d10 = this.f7473c;
            k kVar = k.this;
            if (min < d10) {
                kVar.f7448d.post(this);
                return;
            }
            RectF q10 = kVar.q(kVar.f7447c, true, true);
            float f10 = q10.left;
            if (f10 == 0.0f && q10.top == 0.0f) {
                return;
            }
            k.this.Q(f10, q10.top);
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f7478a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f7479b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f7480c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f7481d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f7482e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f7483f;

        c(float f10, long j10, float f11, float f12, float f13, float f14) {
            this.f7478a = f10;
            this.f7479b = j10;
            this.f7480c = f11;
            this.f7481d = f12;
            this.f7482e = f13;
            this.f7483f = f14;
        }

        @Override // java.lang.Runnable
        public void run() {
            float min = Math.min(this.f7478a, System.currentTimeMillis() - this.f7479b);
            k.this.b0(this.f7481d + ((float) k.this.f7445a.a(min, 0.0d, this.f7480c, this.f7478a)), this.f7482e, this.f7483f);
            if (min < this.f7478a) {
                k.this.f7448d.post(this);
                return;
            }
            k kVar = k.this;
            kVar.M(kVar.getScale());
            k.this.j(true, true);
        }
    }

    public interface d {
        void a(Drawable drawable);
    }

    public k(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7445a = new com.genexus.android.core.usercontrols.image.a();
        this.f7446b = new Matrix();
        this.f7447c = new Matrix();
        this.f7448d = new Handler(Looper.getMainLooper());
        this.f7449e = null;
        this.f7450f = false;
        this.f7452h = -1.0f;
        this.f7453i = new Matrix();
        this.f7454j = new float[9];
        this.f7455k = -1;
        this.f7456l = -1;
        this.f7457m = false;
        this.f7458n = new RectF();
        this.f7459o = new RectF();
        this.f7460p = new RectF();
        E();
    }

    protected float A(Matrix matrix, int i10) {
        matrix.getValues(this.f7454j);
        return this.f7454j[i10];
    }

    protected void E() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    protected float G() {
        if (getDrawable() == null) {
            return 1.0f;
        }
        return Math.max(r0.getIntrinsicWidth() / this.f7455k, r0.getIntrinsicHeight() / this.f7456l) * 4.0f;
    }

    protected float J() {
        return 1.0f;
    }

    protected void K(Drawable drawable) {
        d dVar = this.f7461q;
        if (dVar != null) {
            dVar.a(drawable);
        }
    }

    protected void L(float f10) {
    }

    protected void M(float f10) {
    }

    protected void N(double d10, double d11) {
        RectF bitmapRect = getBitmapRect();
        this.f7460p.set((float) d10, (float) d11, 0.0f, 0.0f);
        Y(bitmapRect, this.f7460p);
        RectF rectF = this.f7460p;
        P(rectF.left, rectF.top);
        j(true, true);
    }

    protected void O(float f10, float f11, float f12) {
        this.f7447c.postScale(f10, f10, f11, f12);
        setImageMatrix(getImageViewMatrix());
    }

    protected void P(float f10, float f11) {
        this.f7447c.postTranslate(f10, f11);
        setImageMatrix(getImageViewMatrix());
    }

    public void Q(float f10, float f11) {
        N(f10, f11);
    }

    protected void R(float f10, float f11, double d10) {
        this.f7448d.post(new b(d10, System.currentTimeMillis(), f10, f11));
    }

    public void S(Bitmap bitmap, boolean z10) {
        T(bitmap, z10, null);
    }

    public void T(Bitmap bitmap, boolean z10, Matrix matrix) {
        U(bitmap, z10, matrix, -1.0f);
    }

    public void U(Bitmap bitmap, boolean z10, Matrix matrix, float f10) {
        if (bitmap != null) {
            V(new com.genexus.android.core.usercontrols.image.c(bitmap), z10, matrix, f10);
        } else {
            V(null, z10, matrix, f10);
        }
    }

    public void V(Drawable drawable, boolean z10, Matrix matrix, float f10) {
        if (getWidth() <= 0) {
            this.f7449e = new a(drawable, z10, matrix, f10);
        } else {
            W(drawable, z10, matrix, f10);
        }
    }

    protected void W(Drawable drawable, boolean z10, Matrix matrix, float f10) {
        if (drawable != null) {
            if (this.f7457m) {
                u(drawable, this.f7446b);
                X(drawable, this.f7446b);
            } else {
                t(drawable, this.f7446b);
                setMinZoom(getMinZoom());
            }
            super.setImageDrawable(drawable);
        } else {
            this.f7446b.reset();
            super.setImageDrawable(null);
        }
        if (z10) {
            this.f7447c.reset();
            if (matrix != null) {
                this.f7447c = new Matrix(matrix);
            }
        }
        setImageMatrix(getImageViewMatrix());
        K(drawable);
    }

    protected void X(Drawable drawable, Matrix matrix) {
        setMinZoom(w(matrix));
    }

    protected void Y(RectF rectF, RectF rectF2) {
        if (rectF == null) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        if (rectF.top >= 0.0f && rectF.bottom <= height) {
            rectF2.top = 0.0f;
        }
        if (rectF.left >= 0.0f && rectF.right <= width) {
            rectF2.left = 0.0f;
        }
        if (rectF2.top + rectF.top >= 0.0f && rectF.bottom > height) {
            rectF2.top = (int) (0.0f - r2);
        }
        if (rectF2.top + rectF.bottom <= height - 0.0f && rectF.top < 0.0f) {
            rectF2.top = (int) (r1 - r2);
        }
        if (rectF2.left + rectF.left >= 0.0f) {
            rectF2.left = (int) (0.0f - r1);
        }
        if (rectF2.left + rectF.right <= width - 0.0f) {
            rectF2.left = (int) (r0 - r6);
        }
    }

    protected void Z(float f10) {
        b0(f10, getWidth() / 2.0f, getHeight() / 2.0f);
    }

    public void a0(float f10, float f11) {
        c0(f10, getWidth() / 2.0f, getHeight() / 2.0f, f11);
    }

    protected void b0(float f10, float f11, float f12) {
        if (getZoomOutsideControl()) {
            return;
        }
        float f13 = this.f7451g;
        if (f10 > f13) {
            f10 = f13;
        }
        O(f10 / getScale(), f11, f12);
        L(getScale());
        j(true, true);
    }

    protected void c0(float f10, float f11, float f12, float f13) {
        if (f10 > getMaxZoom()) {
            f10 = getMaxZoom();
        }
        long currentTimeMillis = System.currentTimeMillis();
        float scale = getScale();
        Matrix matrix = new Matrix(this.f7447c);
        matrix.postScale(f10, f10, f11, f12);
        RectF q10 = q(matrix, true, true);
        this.f7448d.post(new c(f13, currentTimeMillis, f10 - scale, scale, f11 + (q10.left * f10), f12 + (q10.top * f10)));
    }

    public RectF getBitmapRect() {
        return n(this.f7447c);
    }

    public Matrix getDisplayMatrix() {
        return new Matrix(this.f7447c);
    }

    public Matrix getImageViewMatrix() {
        return s(this.f7447c);
    }

    public float getMaxZoom() {
        if (this.f7451g < 1.0f) {
            this.f7451g = G();
        }
        return this.f7451g;
    }

    public float getMinZoom() {
        if (this.f7452h < 0.0f) {
            this.f7452h = J();
        }
        return this.f7452h;
    }

    public float getOffsetX() {
        return this.f7464t;
    }

    public float getOffsetY() {
        return this.f7465u;
    }

    @Override // android.view.View
    public float getRotation() {
        return 0.0f;
    }

    public float getScale() {
        return w(this.f7447c);
    }

    public float getScaleRatio() {
        return this.f7463s;
    }

    public RectF getScrollRect() {
        return this.f7460p;
    }

    public boolean getZoomOutsideControl() {
        return this.f7450f;
    }

    protected void j(boolean z10, boolean z11) {
        if (getDrawable() == null) {
            return;
        }
        RectF q10 = q(this.f7447c, z10, z11);
        float f10 = q10.left;
        if (f10 == 0.0f && q10.top == 0.0f) {
            return;
        }
        P(f10, q10.top);
    }

    protected RectF n(Matrix matrix) {
        if (getDrawable() == null) {
            return null;
        }
        Matrix s10 = s(matrix);
        this.f7458n.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        s10.mapRect(this.f7458n);
        return this.f7458n;
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        float minZoom;
        super.onLayout(z10, i10, i11, i12, i13);
        this.f7455k = i12 - i10;
        this.f7456l = i13 - i11;
        Runnable runnable = this.f7449e;
        if (runnable != null) {
            this.f7449e = null;
            runnable.run();
        }
        if (getDrawable() != null) {
            if (this.f7457m) {
                u(getDrawable(), this.f7446b);
                minZoom = 1.0f;
            } else {
                t(getDrawable(), this.f7446b);
                minZoom = getMinZoom();
            }
            setMinZoom(minZoom);
            setImageMatrix(getImageViewMatrix());
            Z(getMinZoom());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r6 < r7) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected RectF q(Matrix matrix, boolean z10, boolean z11) {
        float f10;
        float f11;
        float f12;
        float height;
        float f13;
        if (getDrawable() == null) {
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        this.f7459o.set(0.0f, 0.0f, 0.0f, 0.0f);
        RectF n10 = n(matrix);
        float height2 = n10.height();
        float width = n10.width();
        if (z11) {
            float height3 = getHeight();
            if (height2 < height3) {
                height = (height3 - height2) / 2.0f;
                f13 = n10.top;
            } else {
                float f14 = n10.top;
                if (f14 > 0.0f) {
                    f10 = -f14;
                    if (z10) {
                        float width2 = getWidth();
                        if (width < width2) {
                            width2 = (width2 - width) / 2.0f;
                            f12 = n10.left;
                        } else {
                            float f15 = n10.left;
                            if (f15 > 0.0f) {
                                f11 = -f15;
                                this.f7459o.set(f11, f10, 0.0f, 0.0f);
                                return this.f7459o;
                            }
                            f12 = n10.right;
                        }
                        f11 = width2 - f12;
                        this.f7459o.set(f11, f10, 0.0f, 0.0f);
                        return this.f7459o;
                    }
                    f11 = 0.0f;
                    this.f7459o.set(f11, f10, 0.0f, 0.0f);
                    return this.f7459o;
                }
                if (n10.bottom < height3) {
                    height = getHeight();
                    f13 = n10.bottom;
                }
            }
            f10 = height - f13;
            if (z10) {
            }
            f11 = 0.0f;
            this.f7459o.set(f11, f10, 0.0f, 0.0f);
            return this.f7459o;
        }
        f10 = 0.0f;
        if (z10) {
        }
        f11 = 0.0f;
        this.f7459o.set(f11, f10, 0.0f, 0.0f);
        return this.f7459o;
    }

    public Matrix s(Matrix matrix) {
        this.f7453i.set(this.f7446b);
        this.f7453i.postConcat(matrix);
        return this.f7453i;
    }

    public void setFitToScreen(boolean z10) {
        if (z10 != this.f7457m) {
            this.f7457m = z10;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.s, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        S(bitmap, true);
    }

    @Override // androidx.appcompat.widget.s, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        V(drawable, true, null, -1.0f);
    }

    @Override // androidx.appcompat.widget.s, android.widget.ImageView
    public void setImageResource(int i10) {
        setImageDrawable(getContext().getResources().getDrawable(i10));
    }

    public void setMaxZoom(float f10) {
        this.f7451g = f10;
    }

    public void setMinZoom(float f10) {
        this.f7452h = f10;
    }

    public void setOnBitmapChangedListener(d dVar) {
        this.f7461q = dVar;
    }

    public void setZoomOutsideControl(boolean z10) {
        this.f7450f = z10;
        if (z10) {
            this.f7462r = new v7.c(this);
            return;
        }
        v7.c cVar = this.f7462r;
        if (cVar != null) {
            cVar.s();
        }
    }

    protected void t(Drawable drawable, Matrix matrix) {
        float f10;
        float f11;
        g0.f34465j.v("image", "getProperBaseMatrix");
        float width = getWidth();
        float height = getHeight();
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        matrix.reset();
        if (intrinsicWidth > width || intrinsicHeight > height) {
            float min = Math.min(Math.min(width / intrinsicWidth, 2.0f), Math.min(height / intrinsicHeight, 2.0f));
            matrix.postScale(min, min);
            f10 = (width - (intrinsicWidth * min)) / 2.0f;
            f11 = (height - (intrinsicHeight * min)) / 2.0f;
            matrix.postTranslate(f10, f11);
            this.f7463s = min;
        } else {
            f10 = (width - intrinsicWidth) / 2.0f;
            f11 = (height - intrinsicHeight) / 2.0f;
            matrix.postTranslate(f10, f11);
            this.f7463s = 1.0f;
        }
        this.f7464t = f10;
        this.f7465u = f11;
    }

    protected void u(Drawable drawable, Matrix matrix) {
        float width = getWidth();
        float height = getHeight();
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        matrix.reset();
        float min = Math.min(Math.min(width / intrinsicWidth, 10.0f), Math.min(height / intrinsicHeight, 10.0f));
        matrix.postScale(min, min);
        matrix.postTranslate((width - (intrinsicWidth * min)) / 10.0f, (height - (intrinsicHeight * min)) / 10.0f);
    }

    protected float w(Matrix matrix) {
        return A(matrix, 0);
    }
}
