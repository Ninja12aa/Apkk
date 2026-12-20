package com.genexus.android.core.usercontrols.rating;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.view.animation.Interpolator;
import com.google.android.gms.common.api.Api;
import com.medallia.digital.mobilesdk.j3;
import j5.j;
import j5.o;
import u3.g0;

/* loaded from: classes.dex */
public class SimpleRatingBar extends View {
    private Path A;
    private ValueAnimator B;
    private View.OnClickListener C;
    private boolean D;
    private float[] E;
    private RectF F;
    private RectF G;
    private Canvas H;
    private Bitmap I;

    /* renamed from: a, reason: collision with root package name */
    private int f7606a;

    /* renamed from: b, reason: collision with root package name */
    private int f7607b;

    /* renamed from: c, reason: collision with root package name */
    private int f7608c;

    /* renamed from: d, reason: collision with root package name */
    private int f7609d;

    /* renamed from: e, reason: collision with root package name */
    private int f7610e;

    /* renamed from: f, reason: collision with root package name */
    private int f7611f;

    /* renamed from: g, reason: collision with root package name */
    private int f7612g;

    /* renamed from: h, reason: collision with root package name */
    private int f7613h;

    /* renamed from: i, reason: collision with root package name */
    private int f7614i;

    /* renamed from: j, reason: collision with root package name */
    private float f7615j;

    /* renamed from: k, reason: collision with root package name */
    private float f7616k;

    /* renamed from: l, reason: collision with root package name */
    private float f7617l;

    /* renamed from: m, reason: collision with root package name */
    private float f7618m;

    /* renamed from: n, reason: collision with root package name */
    private float f7619n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f7620o;

    /* renamed from: p, reason: collision with root package name */
    private b f7621p;

    /* renamed from: q, reason: collision with root package name */
    private float f7622q;

    /* renamed from: r, reason: collision with root package name */
    private float f7623r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f7624s;

    /* renamed from: t, reason: collision with root package name */
    private float f7625t;

    /* renamed from: u, reason: collision with root package name */
    private float f7626u;

    /* renamed from: v, reason: collision with root package name */
    private Paint f7627v;

    /* renamed from: w, reason: collision with root package name */
    private Paint f7628w;

    /* renamed from: x, reason: collision with root package name */
    private Paint f7629x;

    /* renamed from: y, reason: collision with root package name */
    private Paint f7630y;

    /* renamed from: z, reason: collision with root package name */
    private CornerPathEffect f7631z;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private SimpleRatingBar f7632a;

        /* renamed from: b, reason: collision with root package name */
        private long f7633b;

        /* renamed from: c, reason: collision with root package name */
        private Interpolator f7634c;

        /* renamed from: d, reason: collision with root package name */
        private float f7635d;

        /* renamed from: e, reason: collision with root package name */
        private int f7636e;

        /* renamed from: f, reason: collision with root package name */
        private int f7637f;

        private a(SimpleRatingBar simpleRatingBar) {
            this.f7632a = simpleRatingBar;
            this.f7633b = 2000L;
            this.f7634c = new BounceInterpolator();
            this.f7635d = simpleRatingBar.getNumberOfStars();
            this.f7636e = 1;
            this.f7637f = 2;
        }

        /* synthetic */ a(SimpleRatingBar simpleRatingBar, com.genexus.android.core.usercontrols.rating.a aVar) {
            this(simpleRatingBar);
        }
    }

    public enum b {
        Left(0),
        Right(1);


        /* renamed from: a, reason: collision with root package name */
        final int f7641a;

        b(int i10) {
            this.f7641a = i10;
        }

        static b b(int i10) {
            for (b bVar : values()) {
                if (bVar.f7641a == i10) {
                    return bVar;
                }
            }
            g0.f34465j.t("SimpleRatingBar", String.format("Gravity chosen is neither 'left' nor 'right', I will set it to Left", new Object[0]));
            return Left;
        }
    }

    public interface c {
    }

    private static class d extends View.BaseSavedState {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        private float f7642a;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        protected d(Parcel parcel) {
            super(parcel);
            this.f7642a = 0.0f;
            this.f7642a = parcel.readFloat();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeFloat(this.f7642a);
        }

        protected d(Parcelable parcelable) {
            super(parcelable);
            this.f7642a = 0.0f;
        }
    }

    public SimpleRatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k(attributeSet);
        h();
    }

    private float a(int i10, int i11) {
        float f10 = this.f7617l;
        if (f10 != 2.1474836E9f) {
            float c10 = c(f10, this.f7614i, this.f7615j, true);
            float b10 = b(this.f7617l, this.f7614i, this.f7615j, true);
            if (c10 < i10 && b10 < i11) {
                return this.f7617l;
            }
        }
        float paddingLeft = (i10 - getPaddingLeft()) - getPaddingRight();
        float f11 = this.f7615j;
        return Math.min((paddingLeft - (f11 * (r1 - 1))) / this.f7614i, (i11 - getPaddingTop()) - getPaddingBottom());
    }

    private int b(float f10, int i10, float f11, boolean z10) {
        return Math.round(f10) + (z10 ? getPaddingTop() + getPaddingBottom() : 0);
    }

    private int c(float f10, int i10, float f11, boolean z10) {
        return Math.round((f10 * i10) + (f11 * (i10 - 1))) + (z10 ? getPaddingLeft() + getPaddingRight() : 0);
    }

    private void d(Canvas canvas) {
        float f10 = this.f7619n;
        RectF rectF = this.F;
        float f11 = rectF.left;
        float f12 = rectF.top;
        float f13 = f10;
        for (int i10 = 0; i10 < this.f7614i; i10++) {
            if (f13 >= 1.0f) {
                f(canvas, f11, f12, 1.0f, b.Left);
                f13 -= 1.0f;
            } else {
                f(canvas, f11, f12, f13, b.Left);
                f13 = 0.0f;
            }
            f11 += this.f7615j + this.f7625t;
        }
    }

    private void e(Canvas canvas) {
        float f10 = this.f7619n;
        RectF rectF = this.F;
        float f11 = rectF.right - this.f7625t;
        float f12 = rectF.top;
        float f13 = f10;
        for (int i10 = 0; i10 < this.f7614i; i10++) {
            if (f13 >= 1.0f) {
                f(canvas, f11, f12, 1.0f, b.Right);
                f13 -= 1.0f;
            } else {
                f(canvas, f11, f12, f13, b.Right);
                f13 = 0.0f;
            }
            f11 -= this.f7615j + this.f7625t;
        }
    }

    private void f(Canvas canvas, float f10, float f11, float f12, b bVar) {
        float f13 = this.f7625t * f12;
        this.A.reset();
        Path path = this.A;
        float[] fArr = this.E;
        path.moveTo(fArr[0] + f10, fArr[1] + f11);
        int i10 = 2;
        while (true) {
            float[] fArr2 = this.E;
            if (i10 >= fArr2.length) {
                break;
            }
            this.A.lineTo(fArr2[i10] + f10, fArr2[i10 + 1] + f11);
            i10 += 2;
        }
        this.A.close();
        canvas.drawPath(this.A, this.f7627v);
        if (bVar == b.Left) {
            float f14 = f10 + f13;
            float f15 = this.f7625t;
            canvas.drawRect(f10, f11, f14 + (0.02f * f15), f11 + f15, this.f7629x);
            float f16 = this.f7625t;
            canvas.drawRect(f14, f11, f10 + f16, f11 + f16, this.f7630y);
        } else {
            float f17 = this.f7625t;
            canvas.drawRect((f10 + f17) - ((0.02f * f17) + f13), f11, f10 + f17, f11 + f17, this.f7629x);
            float f18 = this.f7625t;
            canvas.drawRect(f10, f11, (f10 + f18) - f13, f11 + f18, this.f7630y);
        }
        if (this.f7624s) {
            canvas.drawPath(this.A, this.f7628w);
        }
    }

    private void g(int i10, int i11) {
        Bitmap bitmap = this.I;
        if (bitmap != null) {
            bitmap.recycle();
        }
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        Bitmap createBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        this.I = createBitmap;
        createBitmap.eraseColor(0);
        this.H = new Canvas(this.I);
    }

    private void h() {
        this.A = new Path();
        this.f7631z = new CornerPathEffect(this.f7623r);
        Paint paint = new Paint(5);
        this.f7627v = paint;
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        this.f7627v.setAntiAlias(true);
        this.f7627v.setDither(true);
        Paint paint2 = this.f7627v;
        Paint.Join join = Paint.Join.ROUND;
        paint2.setStrokeJoin(join);
        Paint paint3 = this.f7627v;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        this.f7627v.setColor(-16777216);
        this.f7627v.setPathEffect(this.f7631z);
        Paint paint4 = new Paint(5);
        this.f7628w = paint4;
        paint4.setStyle(Paint.Style.STROKE);
        this.f7628w.setStrokeJoin(join);
        this.f7628w.setStrokeCap(cap);
        this.f7628w.setStrokeWidth(this.f7622q);
        this.f7628w.setPathEffect(this.f7631z);
        Paint paint5 = new Paint(5);
        this.f7630y = paint5;
        paint5.setStyle(style);
        this.f7630y.setAntiAlias(true);
        this.f7630y.setDither(true);
        this.f7630y.setStrokeJoin(join);
        this.f7630y.setStrokeCap(cap);
        Paint paint6 = new Paint(5);
        this.f7629x = paint6;
        paint6.setStyle(style);
        this.f7629x.setAntiAlias(true);
        this.f7629x.setDither(true);
        this.f7629x.setStrokeJoin(join);
        this.f7629x.setStrokeCap(cap);
        this.f7626u = TypedValue.applyDimension(1, 30.0f, getResources().getDisplayMetrics());
    }

    private float j(float f10) {
        if (f10 < 0.0f) {
            g0.f34465j.t("SimpleRatingBar", String.format("Assigned rating is less than 0 (%f < 0), I will set it to exactly 0", Float.valueOf(f10)));
            return 0.0f;
        }
        if (f10 <= this.f7614i) {
            return f10;
        }
        g0.f34465j.t("SimpleRatingBar", String.format("Assigned rating is greater than numberOfStars (%f > %d), I will set it to exactly numberOfStars", Float.valueOf(f10), Integer.valueOf(this.f7614i)));
        return this.f7614i;
    }

    private void k(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, o.f29647p0);
        int color = obtainStyledAttributes.getColor(o.f29651r0, androidx.core.content.a.getColor(getContext(), j.f29586a));
        this.f7606a = color;
        this.f7607b = obtainStyledAttributes.getColor(o.f29655t0, color);
        this.f7609d = obtainStyledAttributes.getColor(o.D0, 0);
        this.f7608c = obtainStyledAttributes.getColor(o.f29649q0, 0);
        this.f7610e = obtainStyledAttributes.getColor(o.f29667z0, this.f7606a);
        this.f7611f = obtainStyledAttributes.getColor(o.A0, this.f7607b);
        this.f7613h = obtainStyledAttributes.getColor(o.B0, this.f7609d);
        this.f7612g = obtainStyledAttributes.getColor(o.f29665y0, this.f7608c);
        this.f7614i = obtainStyledAttributes.getInteger(o.f29663x0, 5);
        this.f7615j = obtainStyledAttributes.getDimensionPixelSize(o.H0, (int) p(4.0f, 0));
        this.f7617l = obtainStyledAttributes.getDimensionPixelSize(o.f29661w0, Api.BaseClientBuilder.API_PRIORITY_OTHER);
        this.f7616k = obtainStyledAttributes.getDimensionPixelSize(o.G0, Api.BaseClientBuilder.API_PRIORITY_OTHER);
        this.f7618m = obtainStyledAttributes.getFloat(o.I0, 0.1f);
        this.f7622q = obtainStyledAttributes.getFloat(o.E0, 5.0f);
        this.f7623r = obtainStyledAttributes.getFloat(o.F0, 6.0f);
        this.f7619n = j(obtainStyledAttributes.getFloat(o.C0, 0.0f));
        this.f7620o = obtainStyledAttributes.getBoolean(o.f29659v0, false);
        this.f7624s = obtainStyledAttributes.getBoolean(o.f29653s0, true);
        this.f7621p = b.b(obtainStyledAttributes.getInt(o.f29657u0, b.Left.f7641a));
        obtainStyledAttributes.recycle();
        o();
    }

    private void l(int i10, int i11) {
        float c10 = c(this.f7625t, this.f7614i, this.f7615j, false);
        float b10 = b(this.f7625t, this.f7614i, this.f7615j, false);
        float paddingLeft = ((((i10 - getPaddingLeft()) - getPaddingRight()) / 2) - (c10 / 2.0f)) + getPaddingLeft();
        float paddingTop = ((((i11 - getPaddingTop()) - getPaddingBottom()) / 2) - (b10 / 2.0f)) + getPaddingTop();
        RectF rectF = new RectF(paddingLeft, paddingTop, c10 + paddingLeft, b10 + paddingTop);
        this.F = rectF;
        float width = rectF.width() * 0.05f;
        RectF rectF2 = this.F;
        this.G = new RectF(rectF2.left - width, rectF2.top, rectF2.right + width, rectF2.bottom);
        float f10 = this.f7625t;
        float f11 = 0.2f * f10;
        float f12 = 0.35f * f10;
        float f13 = 0.5f * f10;
        float f14 = 0.05f * f10;
        float f15 = 0.03f * f10;
        float f16 = 0.38f * f10;
        float f17 = 0.32f * f10;
        float f18 = 0.6f * f10;
        this.E = new float[]{f15, f16, f15 + f12, f16, f13, f14, (f10 - f15) - f12, f16, f10 - f15, f16, f10 - f17, f18, f10 - f11, f10 - f14, f13, f10 - (0.27f * f10), f11, f10 - f14, f17, f18};
    }

    private void m(float f10, float f11) {
        float min;
        if (this.f7621p != b.Left) {
            f10 = getWidth() - f10;
        }
        RectF rectF = this.F;
        float f12 = rectF.left;
        if (f10 < f12) {
            this.f7619n = 0.0f;
            return;
        }
        if (f10 > rectF.right) {
            this.f7619n = this.f7614i;
            return;
        }
        float width = (this.f7614i / rectF.width()) * (f10 - f12);
        this.f7619n = width;
        float f13 = this.f7618m;
        float f14 = width % f13;
        float f15 = width - f14;
        if (f14 < f13 / 4.0f) {
            this.f7619n = f15;
            min = Math.max(0.0f, f15);
        } else {
            float f16 = f15 + f13;
            this.f7619n = f16;
            min = Math.min(this.f7614i, f16);
        }
        this.f7619n = min;
    }

    private void n() {
        Paint paint;
        PorterDuffXfermode porterDuffXfermode;
        Paint paint2;
        PorterDuffXfermode porterDuffXfermode2;
        Paint paint3;
        PorterDuffXfermode porterDuffXfermode3;
        if (this.D) {
            this.f7628w.setColor(this.f7610e);
            this.f7629x.setColor(this.f7611f);
            if (this.f7611f != 0) {
                paint3 = this.f7629x;
                porterDuffXfermode3 = new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP);
            } else {
                paint3 = this.f7629x;
                porterDuffXfermode3 = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
            }
            paint3.setXfermode(porterDuffXfermode3);
            this.f7630y.setColor(this.f7613h);
            if (this.f7613h != 0) {
                paint2 = this.f7630y;
                porterDuffXfermode2 = new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP);
            } else {
                paint2 = this.f7630y;
                porterDuffXfermode2 = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
            }
        } else {
            this.f7628w.setColor(this.f7606a);
            this.f7629x.setColor(this.f7607b);
            if (this.f7607b != 0) {
                paint = this.f7629x;
                porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP);
            } else {
                paint = this.f7629x;
                porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
            }
            paint.setXfermode(porterDuffXfermode);
            this.f7630y.setColor(this.f7609d);
            if (this.f7609d != 0) {
                paint2 = this.f7630y;
                porterDuffXfermode2 = new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP);
            } else {
                paint2 = this.f7630y;
                porterDuffXfermode2 = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
            }
        }
        paint2.setXfermode(porterDuffXfermode2);
    }

    private void o() {
        if (this.f7614i <= 0) {
            throw new IllegalArgumentException(String.format("SimpleRatingBar initialized with invalid value for numberOfStars. Found %d, but should be greater than 0", Integer.valueOf(this.f7614i)));
        }
        float f10 = this.f7616k;
        if (f10 != 2.1474836E9f) {
            float f11 = this.f7617l;
            if (f11 != 2.1474836E9f && f10 > f11) {
                g0.f34465j.t("SimpleRatingBar", String.format("Initialized with conflicting values: starSize is greater than maxStarSize (%f > %f). I will ignore maxStarSize", Float.valueOf(f10), Float.valueOf(this.f7617l)));
            }
        }
        if (this.f7618m <= 0.0f) {
            throw new IllegalArgumentException(String.format("SimpleRatingBar initialized with invalid value for stepSize. Found %f, but should be greater than 0", Float.valueOf(this.f7618m)));
        }
        if (this.f7622q <= 0.0f) {
            throw new IllegalArgumentException(String.format("SimpleRatingBar initialized with invalid value for starBorderWidth. Found %f, but should be greater than 0", Float.valueOf(this.f7622q)));
        }
        if (this.f7623r < 0.0f) {
            throw new IllegalArgumentException(String.format("SimpleRatingBar initialized with invalid value for starCornerRadius. Found %f, but should be greater or equal than 0", Float.valueOf(this.f7623r)));
        }
    }

    private float p(float f10, int i10) {
        DisplayMetrics displayMetrics;
        int i11;
        if (i10 != 0) {
            i11 = 2;
            if (i10 != 2) {
                return f10;
            }
            displayMetrics = getResources().getDisplayMetrics();
        } else {
            displayMetrics = getResources().getDisplayMetrics();
            i11 = 1;
        }
        return TypedValue.applyDimension(i11, f10, displayMetrics);
    }

    public a getAnimationBuilder() {
        return new a(this, null);
    }

    public int getBorderColor() {
        return this.f7606a;
    }

    public int getFillColor() {
        return this.f7607b;
    }

    public b getGravity() {
        return this.f7621p;
    }

    public float getMaxStarSize() {
        return this.f7617l;
    }

    public int getNumberOfStars() {
        return this.f7614i;
    }

    public int getPressedBorderColor() {
        return this.f7610e;
    }

    public int getPressedFillColor() {
        return this.f7611f;
    }

    public int getPressedStarBackgroundColor() {
        return this.f7613h;
    }

    public float getRating() {
        return this.f7619n;
    }

    public int getStarBackgroundColor() {
        return this.f7609d;
    }

    public float getStarBorderWidth() {
        return this.f7622q;
    }

    public float getStarCornerRadius() {
        return this.f7623r;
    }

    public float getStarSize() {
        return this.f7625t;
    }

    public float getStarsSeparation() {
        return this.f7615j;
    }

    public float getStepSize() {
        return this.f7618m;
    }

    public boolean i() {
        return this.f7620o;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        if (getWidth() == 0 || height == 0) {
            return;
        }
        this.H.drawColor(0, PorterDuff.Mode.CLEAR);
        n();
        if (this.f7621p == b.Left) {
            d(this.H);
        } else {
            e(this.H);
        }
        canvas.drawColor(this.D ? this.f7612g : this.f7608c);
        canvas.drawBitmap(this.I, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        int width = getWidth();
        int height = getHeight();
        float f10 = this.f7616k;
        if (f10 == 2.1474836E9f) {
            f10 = a(width, height);
        }
        this.f7625t = f10;
        l(width, height);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int b10;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824) {
            if (mode == Integer.MIN_VALUE) {
                float f10 = this.f7616k;
                if (f10 == 2.1474836E9f) {
                    f10 = this.f7617l;
                    if (f10 == 2.1474836E9f) {
                        f10 = this.f7626u;
                    }
                }
                size = Math.min(c(f10, this.f7614i, this.f7615j, true), size);
            } else {
                float f11 = this.f7616k;
                if (f11 == 2.1474836E9f) {
                    f11 = this.f7617l;
                    if (f11 == 2.1474836E9f) {
                        f11 = this.f7626u;
                    }
                }
                size = c(f11, this.f7614i, this.f7615j, true);
            }
        }
        float paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        float f12 = this.f7615j;
        int i12 = this.f7614i;
        float f13 = (paddingLeft - ((i12 - 1) * f12)) / i12;
        if (mode2 != 1073741824) {
            if (mode2 == Integer.MIN_VALUE) {
                float f14 = this.f7616k;
                if (f14 == 2.1474836E9f) {
                    f14 = this.f7617l;
                    if (f14 == 2.1474836E9f) {
                        b10 = b(f13, i12, f12, true);
                        size2 = Math.min(b10, size2);
                    }
                }
                b10 = b(f14, i12, f12, true);
                size2 = Math.min(b10, size2);
            } else {
                float f15 = this.f7616k;
                if (f15 == 2.1474836E9f) {
                    f15 = this.f7617l;
                    if (f15 == 2.1474836E9f) {
                        size2 = b(f13, i12, f12, true);
                    }
                }
                size2 = b(f15, i12, f12, true);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        setRating(dVar.f7642a);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f7642a = getRating();
        return dVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        g(i10, i11);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ValueAnimator valueAnimator;
        if (!this.f7620o && ((valueAnimator = this.B) == null || !valueAnimator.isRunning())) {
            int action = motionEvent.getAction() & j3.f23711c;
            if (action != 0) {
                if (action == 1) {
                    m(motionEvent.getX(), motionEvent.getY());
                    View.OnClickListener onClickListener = this.C;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                } else if (action != 2) {
                    if (action == 3) {
                        this.D = false;
                    }
                }
                invalidate();
                return true;
            }
            if (this.G.contains(motionEvent.getX(), motionEvent.getY())) {
                this.D = true;
                m(motionEvent.getX(), motionEvent.getY());
                invalidate();
                return true;
            }
            this.D = false;
        }
        return false;
    }

    public void setBorderColor(int i10) {
        this.f7606a = i10;
        invalidate();
    }

    public void setDrawBorderEnabled(boolean z10) {
        this.f7624s = z10;
        invalidate();
    }

    public void setFillColor(int i10) {
        this.f7607b = i10;
        invalidate();
    }

    public void setGravity(b bVar) {
        this.f7621p = bVar;
        invalidate();
    }

    public void setIndicator(boolean z10) {
        this.f7620o = z10;
        this.D = false;
    }

    public void setMaxStarSize(float f10) {
        this.f7617l = f10;
        if (this.f7625t > f10) {
            requestLayout();
            g(getWidth(), getHeight());
            invalidate();
        }
    }

    public void setNumberOfStars(int i10) {
        this.f7614i = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(String.format("SimpleRatingBar initialized with invalid value for numberOfStars. Found %d, but should be greater than 0", Integer.valueOf(i10)));
        }
        this.f7619n = 0.0f;
        requestLayout();
        g(getWidth(), getHeight());
        invalidate();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.C = onClickListener;
    }

    public void setOnRatingBarChangeListener(c cVar) {
    }

    public void setPressedBorderColor(int i10) {
        this.f7610e = i10;
        invalidate();
    }

    public void setPressedFillColor(int i10) {
        this.f7611f = i10;
        invalidate();
    }

    public void setPressedStarBackgroundColor(int i10) {
        this.f7613h = i10;
        invalidate();
    }

    public void setRating(float f10) {
        this.f7619n = j(f10);
        invalidate();
    }

    public void setStarBackgroundColor(int i10) {
        this.f7609d = i10;
        invalidate();
    }

    public void setStarBorderWidth(float f10) {
        this.f7622q = f10;
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException(String.format("SimpleRatingBar initialized with invalid value for starBorderWidth. Found %f, but should be greater than 0", Float.valueOf(f10)));
        }
        this.f7628w.setStrokeWidth(f10);
        invalidate();
    }

    public void setStarCornerRadius(float f10) {
        this.f7623r = f10;
        if (f10 < 0.0f) {
            throw new IllegalArgumentException(String.format("SimpleRatingBar initialized with invalid value for starCornerRadius. Found %f, but should be greater or equal than 0", Float.valueOf(f10)));
        }
        CornerPathEffect cornerPathEffect = new CornerPathEffect(f10);
        this.f7631z = cornerPathEffect;
        this.f7628w.setPathEffect(cornerPathEffect);
        this.f7627v.setPathEffect(this.f7631z);
        invalidate();
    }

    public void setStarSize(float f10) {
        this.f7616k = f10;
        if (f10 != 2.1474836E9f) {
            float f11 = this.f7617l;
            if (f11 != 2.1474836E9f && f10 > f11) {
                g0.f34465j.t("SimpleRatingBar", String.format("Initialized with conflicting values: starSize is greater than maxStarSize (%f > %f). I will ignore maxStarSize", Float.valueOf(f10), Float.valueOf(this.f7617l)));
            }
        }
        requestLayout();
        g(getWidth(), getHeight());
        invalidate();
    }

    public void setStarsSeparation(float f10) {
        this.f7615j = f10;
        requestLayout();
        g(getWidth(), getHeight());
        invalidate();
    }

    public void setStepSize(float f10) {
        this.f7618m = f10;
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException(String.format("SimpleRatingBar initialized with invalid value for stepSize. Found %f, but should be greater than 0", Float.valueOf(f10)));
        }
        invalidate();
    }
}
