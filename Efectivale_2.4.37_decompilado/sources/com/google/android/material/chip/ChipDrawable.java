package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.graphics.drawable.a;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.internal.m;
import com.google.android.material.shape.MaterialShapeDrawable;
import e3.c;
import f3.b;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import t2.k;
import u2.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ChipDrawable extends MaterialShapeDrawable implements TintAwareDrawable, Drawable.Callback, TextDrawableHelper.TextDrawableDelegate {
    private static final int[] M0 = {R.attr.state_enabled};
    private static final ShapeDrawable N0 = new ShapeDrawable(new OvalShape());
    private ColorFilter A0;
    private PorterDuffColorFilter B0;
    private ColorStateList C;
    private ColorStateList C0;
    private ColorStateList D;
    private PorterDuff.Mode D0;
    private float E;
    private int[] E0;
    private float F;
    private boolean F0;
    private ColorStateList G;
    private ColorStateList G0;
    private float H;
    private WeakReference H0;
    private ColorStateList I;
    private TextUtils.TruncateAt I0;
    private CharSequence J;
    private boolean J0;
    private boolean K;
    private int K0;
    private Drawable L;
    private boolean L0;
    private ColorStateList M;
    private float N;
    private boolean O;
    private boolean P;
    private Drawable Q;
    private Drawable R;
    private ColorStateList S;
    private float T;
    private CharSequence U;
    private boolean V;
    private boolean W;
    private Drawable X;
    private ColorStateList Y;
    private h Z;

    /* renamed from: a0, reason: collision with root package name */
    private h f9309a0;

    /* renamed from: b0, reason: collision with root package name */
    private float f9310b0;

    /* renamed from: c0, reason: collision with root package name */
    private float f9311c0;

    /* renamed from: d0, reason: collision with root package name */
    private float f9312d0;

    /* renamed from: e0, reason: collision with root package name */
    private float f9313e0;

    /* renamed from: f0, reason: collision with root package name */
    private float f9314f0;

    /* renamed from: g0, reason: collision with root package name */
    private float f9315g0;

    /* renamed from: h0, reason: collision with root package name */
    private float f9316h0;

    /* renamed from: i0, reason: collision with root package name */
    private float f9317i0;

    /* renamed from: j0, reason: collision with root package name */
    private final Context f9318j0;

    /* renamed from: k0, reason: collision with root package name */
    private final Paint f9319k0;

    /* renamed from: l0, reason: collision with root package name */
    private final Paint f9320l0;

    /* renamed from: m0, reason: collision with root package name */
    private final Paint.FontMetrics f9321m0;

    /* renamed from: n0, reason: collision with root package name */
    private final RectF f9322n0;

    /* renamed from: o0, reason: collision with root package name */
    private final PointF f9323o0;

    /* renamed from: p0, reason: collision with root package name */
    private final Path f9324p0;

    /* renamed from: q0, reason: collision with root package name */
    private final TextDrawableHelper f9325q0;

    /* renamed from: r0, reason: collision with root package name */
    private int f9326r0;

    /* renamed from: s0, reason: collision with root package name */
    private int f9327s0;

    /* renamed from: t0, reason: collision with root package name */
    private int f9328t0;

    /* renamed from: u0, reason: collision with root package name */
    private int f9329u0;

    /* renamed from: v0, reason: collision with root package name */
    private int f9330v0;

    /* renamed from: w0, reason: collision with root package name */
    private int f9331w0;

    /* renamed from: x0, reason: collision with root package name */
    private boolean f9332x0;

    /* renamed from: y0, reason: collision with root package name */
    private int f9333y0;

    /* renamed from: z0, reason: collision with root package name */
    private int f9334z0;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Delegate {
        void a();
    }

    private ChipDrawable(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        this.F = -1.0f;
        this.f9319k0 = new Paint(1);
        this.f9321m0 = new Paint.FontMetrics();
        this.f9322n0 = new RectF();
        this.f9323o0 = new PointF();
        this.f9324p0 = new Path();
        this.f9334z0 = 255;
        this.D0 = PorterDuff.Mode.SRC_IN;
        this.H0 = new WeakReference(null);
        J(context);
        this.f9318j0 = context;
        TextDrawableHelper textDrawableHelper = new TextDrawableHelper(this);
        this.f9325q0 = textDrawableHelper;
        this.J = "";
        textDrawableHelper.e().density = context.getResources().getDisplayMetrics().density;
        this.f9320l0 = null;
        int[] iArr = M0;
        setState(iArr);
        f2(iArr);
        this.J0 = true;
        if (b.f11776a) {
            N0.setTint(-1);
        }
    }

    private boolean H2() {
        if (this.W && this.X != null && this.f9332x0) {
            return true;
        }
        return false;
    }

    private boolean I2() {
        if (this.K && this.L != null) {
            return true;
        }
        return false;
    }

    private boolean J2() {
        if (this.P && this.Q != null) {
            return true;
        }
        return false;
    }

    private void K2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void L2() {
        ColorStateList colorStateList;
        if (this.F0) {
            colorStateList = b.a(this.I);
        } else {
            colorStateList = null;
        }
        this.G0 = colorStateList;
    }

    private void M2() {
        this.R = new RippleDrawable(b.a(Z0()), this.Q, N0);
    }

    private float T0() {
        Drawable drawable;
        if (this.f9332x0) {
            drawable = this.X;
        } else {
            drawable = this.L;
        }
        float f6 = this.N;
        if (f6 <= 0.0f && drawable != null) {
            f6 = (float) Math.ceil(ViewUtils.b(this.f9318j0, 24));
            if (drawable.getIntrinsicHeight() <= f6) {
                return drawable.getIntrinsicHeight();
            }
        }
        return f6;
    }

    private float U0() {
        Drawable drawable;
        if (this.f9332x0) {
            drawable = this.X;
        } else {
            drawable = this.L;
        }
        float f6 = this.N;
        if (f6 <= 0.0f && drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return f6;
    }

    private void V1(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            onStateChange(getState());
        }
    }

    private void e0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            a.m(drawable, a.f(this));
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.Q) {
                if (drawable.isStateful()) {
                    drawable.setState(Q0());
                }
                a.o(drawable, this.S);
                return;
            }
            Drawable drawable2 = this.L;
            if (drawable == drawable2 && this.O) {
                a.o(drawable2, this.M);
            }
            if (drawable.isStateful()) {
                drawable.setState(getState());
            }
        }
    }

    private void f0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (!I2() && !H2()) {
            return;
        }
        float f6 = this.f9310b0 + this.f9311c0;
        float U0 = U0();
        if (a.f(this) == 0) {
            float f7 = rect.left + f6;
            rectF.left = f7;
            rectF.right = f7 + U0;
        } else {
            float f8 = rect.right - f6;
            rectF.right = f8;
            rectF.left = f8 - U0;
        }
        float T0 = T0();
        float exactCenterY = rect.exactCenterY() - (T0 / 2.0f);
        rectF.top = exactCenterY;
        rectF.bottom = exactCenterY + T0;
    }

    private ColorFilter f1() {
        ColorFilter colorFilter = this.A0;
        if (colorFilter != null) {
            return colorFilter;
        }
        return this.B0;
    }

    private void h0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (J2()) {
            float f6 = this.f9317i0 + this.f9316h0 + this.T + this.f9315g0 + this.f9314f0;
            if (a.f(this) == 0) {
                rectF.right = rect.right - f6;
            } else {
                rectF.left = rect.left + f6;
            }
        }
    }

    private static boolean h1(int[] iArr, int i6) {
        if (iArr == null) {
            return false;
        }
        for (int i7 : iArr) {
            if (i7 == i6) {
                return true;
            }
        }
        return false;
    }

    private void i0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (J2()) {
            float f6 = this.f9317i0 + this.f9316h0;
            if (a.f(this) == 0) {
                float f7 = rect.right - f6;
                rectF.right = f7;
                rectF.left = f7 - this.T;
            } else {
                float f8 = rect.left + f6;
                rectF.left = f8;
                rectF.right = f8 + this.T;
            }
            float exactCenterY = rect.exactCenterY();
            float f9 = this.T;
            float f10 = exactCenterY - (f9 / 2.0f);
            rectF.top = f10;
            rectF.bottom = f10 + f9;
        }
    }

    private void j0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (J2()) {
            float f6 = this.f9317i0 + this.f9316h0 + this.T + this.f9315g0 + this.f9314f0;
            if (a.f(this) == 0) {
                float f7 = rect.right;
                rectF.right = f7;
                rectF.left = f7 - f6;
            } else {
                int i6 = rect.left;
                rectF.left = i6;
                rectF.right = i6 + f6;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void l0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.J != null) {
            float g02 = this.f9310b0 + g0() + this.f9313e0;
            float k02 = this.f9317i0 + k0() + this.f9314f0;
            if (a.f(this) == 0) {
                rectF.left = rect.left + g02;
                rectF.right = rect.right - k02;
            } else {
                rectF.left = rect.left + k02;
                rectF.right = rect.right - g02;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean l1(ColorStateList colorStateList) {
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }

    private float m0() {
        this.f9325q0.e().getFontMetrics(this.f9321m0);
        Paint.FontMetrics fontMetrics = this.f9321m0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean m1(Drawable drawable) {
        if (drawable != null && drawable.isStateful()) {
            return true;
        }
        return false;
    }

    private static boolean n1(c cVar) {
        if (cVar != null && cVar.i() != null && cVar.i().isStateful()) {
            return true;
        }
        return false;
    }

    private boolean o0() {
        if (this.W && this.X != null && this.V) {
            return true;
        }
        return false;
    }

    private void o1(AttributeSet attributeSet, int i6, int i7) {
        TypedArray i8 = m.i(this.f9318j0, attributeSet, k.f14962l0, i6, i7, new int[0]);
        this.L0 = i8.hasValue(k.W0);
        V1(e3.b.a(this.f9318j0, i8, k.J0));
        z1(e3.b.a(this.f9318j0, i8, k.f15039w0));
        N1(i8.getDimension(k.E0, 0.0f));
        int i9 = k.f15046x0;
        if (i8.hasValue(i9)) {
            B1(i8.getDimension(i9, 0.0f));
        }
        R1(e3.b.a(this.f9318j0, i8, k.H0));
        T1(i8.getDimension(k.I0, 0.0f));
        s2(e3.b.a(this.f9318j0, i8, k.V0));
        x2(i8.getText(k.f14997q0));
        c f6 = e3.b.f(this.f9318j0, i8, k.f14969m0);
        f6.l(i8.getDimension(k.f14976n0, f6.j()));
        y2(f6);
        int i10 = i8.getInt(k.f14983o0, 0);
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    k2(TextUtils.TruncateAt.END);
                }
            } else {
                k2(TextUtils.TruncateAt.MIDDLE);
            }
        } else {
            k2(TextUtils.TruncateAt.START);
        }
        M1(i8.getBoolean(k.D0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            M1(i8.getBoolean(k.A0, false));
        }
        F1(e3.b.d(this.f9318j0, i8, k.f15060z0));
        int i11 = k.C0;
        if (i8.hasValue(i11)) {
            J1(e3.b.a(this.f9318j0, i8, i11));
        }
        H1(i8.getDimension(k.B0, -1.0f));
        i2(i8.getBoolean(k.Q0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            i2(i8.getBoolean(k.L0, false));
        }
        W1(e3.b.d(this.f9318j0, i8, k.K0));
        g2(e3.b.a(this.f9318j0, i8, k.P0));
        b2(i8.getDimension(k.N0, 0.0f));
        r1(i8.getBoolean(k.f15004r0, false));
        y1(i8.getBoolean(k.f15032v0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            y1(i8.getBoolean(k.f15018t0, false));
        }
        t1(e3.b.d(this.f9318j0, i8, k.f15011s0));
        int i12 = k.f15025u0;
        if (i8.hasValue(i12)) {
            v1(e3.b.a(this.f9318j0, i8, i12));
        }
        v2(h.b(this.f9318j0, i8, k.X0));
        l2(h.b(this.f9318j0, i8, k.S0));
        P1(i8.getDimension(k.G0, 0.0f));
        p2(i8.getDimension(k.U0, 0.0f));
        n2(i8.getDimension(k.T0, 0.0f));
        D2(i8.getDimension(k.Z0, 0.0f));
        A2(i8.getDimension(k.Y0, 0.0f));
        d2(i8.getDimension(k.O0, 0.0f));
        Y1(i8.getDimension(k.M0, 0.0f));
        D1(i8.getDimension(k.f15053y0, 0.0f));
        r2(i8.getDimensionPixelSize(k.f14990p0, Integer.MAX_VALUE));
        i8.recycle();
    }

    public static ChipDrawable p0(Context context, AttributeSet attributeSet, int i6, int i7) {
        ChipDrawable chipDrawable = new ChipDrawable(context, attributeSet, i6, i7);
        chipDrawable.o1(attributeSet, i6, i7);
        return chipDrawable;
    }

    private void q0(Canvas canvas, Rect rect) {
        if (H2()) {
            f0(rect, this.f9322n0);
            RectF rectF = this.f9322n0;
            float f6 = rectF.left;
            float f7 = rectF.top;
            canvas.translate(f6, f7);
            this.X.setBounds(0, 0, (int) this.f9322n0.width(), (int) this.f9322n0.height());
            this.X.draw(canvas);
            canvas.translate(-f6, -f7);
        }
    }

    private boolean q1(int[] iArr, int[] iArr2) {
        int i6;
        int i7;
        boolean z6;
        boolean z7;
        int i8;
        int i9;
        int i10;
        boolean z8;
        boolean z9;
        int i11;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            i6 = colorStateList.getColorForState(iArr, this.f9326r0);
        } else {
            i6 = 0;
        }
        int l6 = l(i6);
        boolean z10 = true;
        if (this.f9326r0 != l6) {
            this.f9326r0 = l6;
            onStateChange = true;
        }
        ColorStateList colorStateList2 = this.D;
        if (colorStateList2 != null) {
            i7 = colorStateList2.getColorForState(iArr, this.f9327s0);
        } else {
            i7 = 0;
        }
        int l7 = l(i7);
        if (this.f9327s0 != l7) {
            this.f9327s0 = l7;
            onStateChange = true;
        }
        int h6 = com.google.android.material.color.a.h(l6, l7);
        if (this.f9328t0 != h6) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (v() == null) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z6 | z7) {
            this.f9328t0 = h6;
            T(ColorStateList.valueOf(h6));
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.G;
        if (colorStateList3 != null) {
            i8 = colorStateList3.getColorForState(iArr, this.f9329u0);
        } else {
            i8 = 0;
        }
        if (this.f9329u0 != i8) {
            this.f9329u0 = i8;
            onStateChange = true;
        }
        if (this.G0 != null && b.b(iArr)) {
            i9 = this.G0.getColorForState(iArr, this.f9330v0);
        } else {
            i9 = 0;
        }
        if (this.f9330v0 != i9) {
            this.f9330v0 = i9;
            if (this.F0) {
                onStateChange = true;
            }
        }
        if (this.f9325q0.d() != null && this.f9325q0.d().i() != null) {
            i10 = this.f9325q0.d().i().getColorForState(iArr, this.f9331w0);
        } else {
            i10 = 0;
        }
        if (this.f9331w0 != i10) {
            this.f9331w0 = i10;
            onStateChange = true;
        }
        if (h1(getState(), R.attr.state_checked) && this.V) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (this.f9332x0 != z8 && this.X != null) {
            float g02 = g0();
            this.f9332x0 = z8;
            if (g02 != g0()) {
                onStateChange = true;
                z9 = true;
            } else {
                z9 = false;
                onStateChange = true;
            }
        } else {
            z9 = false;
        }
        ColorStateList colorStateList4 = this.C0;
        if (colorStateList4 != null) {
            i11 = colorStateList4.getColorForState(iArr, this.f9333y0);
        } else {
            i11 = 0;
        }
        if (this.f9333y0 != i11) {
            this.f9333y0 = i11;
            this.B0 = y2.a.f(this, this.C0, this.D0);
        } else {
            z10 = onStateChange;
        }
        if (m1(this.L)) {
            z10 |= this.L.setState(iArr);
        }
        if (m1(this.X)) {
            z10 |= this.X.setState(iArr);
        }
        if (m1(this.Q)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            z10 |= this.Q.setState(iArr3);
        }
        if (b.f11776a && m1(this.R)) {
            z10 |= this.R.setState(iArr2);
        }
        if (z10) {
            invalidateSelf();
        }
        if (z9) {
            p1();
        }
        return z10;
    }

    private void r0(Canvas canvas, Rect rect) {
        if (!this.L0) {
            this.f9319k0.setColor(this.f9327s0);
            this.f9319k0.setStyle(Paint.Style.FILL);
            this.f9319k0.setColorFilter(f1());
            this.f9322n0.set(rect);
            canvas.drawRoundRect(this.f9322n0, C0(), C0(), this.f9319k0);
        }
    }

    private void s0(Canvas canvas, Rect rect) {
        if (I2()) {
            f0(rect, this.f9322n0);
            RectF rectF = this.f9322n0;
            float f6 = rectF.left;
            float f7 = rectF.top;
            canvas.translate(f6, f7);
            this.L.setBounds(0, 0, (int) this.f9322n0.width(), (int) this.f9322n0.height());
            this.L.draw(canvas);
            canvas.translate(-f6, -f7);
        }
    }

    private void t0(Canvas canvas, Rect rect) {
        if (this.H > 0.0f && !this.L0) {
            this.f9319k0.setColor(this.f9329u0);
            this.f9319k0.setStyle(Paint.Style.STROKE);
            if (!this.L0) {
                this.f9319k0.setColorFilter(f1());
            }
            RectF rectF = this.f9322n0;
            float f6 = rect.left;
            float f7 = this.H;
            rectF.set(f6 + (f7 / 2.0f), rect.top + (f7 / 2.0f), rect.right - (f7 / 2.0f), rect.bottom - (f7 / 2.0f));
            float f8 = this.F - (this.H / 2.0f);
            canvas.drawRoundRect(this.f9322n0, f8, f8, this.f9319k0);
        }
    }

    private void u0(Canvas canvas, Rect rect) {
        if (!this.L0) {
            this.f9319k0.setColor(this.f9326r0);
            this.f9319k0.setStyle(Paint.Style.FILL);
            this.f9322n0.set(rect);
            canvas.drawRoundRect(this.f9322n0, C0(), C0(), this.f9319k0);
        }
    }

    private void v0(Canvas canvas, Rect rect) {
        if (J2()) {
            i0(rect, this.f9322n0);
            RectF rectF = this.f9322n0;
            float f6 = rectF.left;
            float f7 = rectF.top;
            canvas.translate(f6, f7);
            this.Q.setBounds(0, 0, (int) this.f9322n0.width(), (int) this.f9322n0.height());
            if (b.f11776a) {
                this.R.setBounds(this.Q.getBounds());
                this.R.jumpToCurrentState();
                this.R.draw(canvas);
            } else {
                this.Q.draw(canvas);
            }
            canvas.translate(-f6, -f7);
        }
    }

    private void w0(Canvas canvas, Rect rect) {
        this.f9319k0.setColor(this.f9330v0);
        this.f9319k0.setStyle(Paint.Style.FILL);
        this.f9322n0.set(rect);
        if (!this.L0) {
            canvas.drawRoundRect(this.f9322n0, C0(), C0(), this.f9319k0);
        } else {
            h(new RectF(rect), this.f9324p0);
            super.p(canvas, this.f9319k0, this.f9324p0, s());
        }
    }

    private void x0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.f9320l0;
        if (paint != null) {
            paint.setColor(androidx.core.graphics.a.j(-16777216, 127));
            canvas.drawRect(rect, this.f9320l0);
            if (I2() || H2()) {
                f0(rect, this.f9322n0);
                canvas.drawRect(this.f9322n0, this.f9320l0);
            }
            if (this.J != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f9320l0);
            } else {
                canvas2 = canvas;
            }
            if (J2()) {
                i0(rect, this.f9322n0);
                canvas2.drawRect(this.f9322n0, this.f9320l0);
            }
            this.f9320l0.setColor(androidx.core.graphics.a.j(-65536, 127));
            h0(rect, this.f9322n0);
            canvas2.drawRect(this.f9322n0, this.f9320l0);
            this.f9320l0.setColor(androidx.core.graphics.a.j(-16711936, 127));
            j0(rect, this.f9322n0);
            canvas2.drawRect(this.f9322n0, this.f9320l0);
        }
    }

    private void y0(Canvas canvas, Rect rect) {
        boolean z6;
        if (this.J != null) {
            Paint.Align n02 = n0(rect, this.f9323o0);
            l0(rect, this.f9322n0);
            if (this.f9325q0.d() != null) {
                this.f9325q0.e().drawableState = getState();
                this.f9325q0.j(this.f9318j0);
            }
            this.f9325q0.e().setTextAlign(n02);
            int i6 = 0;
            if (Math.round(this.f9325q0.f(b1().toString())) > Math.round(this.f9322n0.width())) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                i6 = canvas.save();
                canvas.clipRect(this.f9322n0);
            }
            CharSequence charSequence = this.J;
            if (z6 && this.I0 != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.f9325q0.e(), this.f9322n0.width(), this.I0);
            }
            CharSequence charSequence2 = charSequence;
            int length = charSequence2.length();
            PointF pointF = this.f9323o0;
            canvas.drawText(charSequence2, 0, length, pointF.x, pointF.y, this.f9325q0.e());
            if (z6) {
                canvas.restoreToCount(i6);
            }
        }
    }

    public ColorStateList A0() {
        return this.Y;
    }

    public void A1(int i6) {
        z1(d.a.a(this.f9318j0, i6));
    }

    public void A2(float f6) {
        if (this.f9314f0 != f6) {
            this.f9314f0 = f6;
            invalidateSelf();
            p1();
        }
    }

    public ColorStateList B0() {
        return this.D;
    }

    public void B1(float f6) {
        if (this.F != f6) {
            this.F = f6;
            setShapeAppearanceModel(B().w(f6));
        }
    }

    public void B2(int i6) {
        A2(this.f9318j0.getResources().getDimension(i6));
    }

    public float C0() {
        if (this.L0) {
            return D();
        }
        return this.F;
    }

    public void C1(int i6) {
        B1(this.f9318j0.getResources().getDimension(i6));
    }

    public void C2(float f6) {
        c c12 = c1();
        if (c12 != null) {
            c12.l(f6);
            this.f9325q0.e().setTextSize(f6);
            a();
        }
    }

    public float D0() {
        return this.f9317i0;
    }

    public void D1(float f6) {
        if (this.f9317i0 != f6) {
            this.f9317i0 = f6;
            invalidateSelf();
            p1();
        }
    }

    public void D2(float f6) {
        if (this.f9313e0 != f6) {
            this.f9313e0 = f6;
            invalidateSelf();
            p1();
        }
    }

    public Drawable E0() {
        Drawable drawable = this.L;
        if (drawable != null) {
            return a.q(drawable);
        }
        return null;
    }

    public void E1(int i6) {
        D1(this.f9318j0.getResources().getDimension(i6));
    }

    public void E2(int i6) {
        D2(this.f9318j0.getResources().getDimension(i6));
    }

    public float F0() {
        return this.N;
    }

    public void F1(Drawable drawable) {
        Drawable drawable2;
        Drawable E0 = E0();
        if (E0 != drawable) {
            float g02 = g0();
            if (drawable != null) {
                drawable2 = a.r(drawable).mutate();
            } else {
                drawable2 = null;
            }
            this.L = drawable2;
            float g03 = g0();
            K2(E0);
            if (I2()) {
                e0(this.L);
            }
            invalidateSelf();
            if (g02 != g03) {
                p1();
            }
        }
    }

    public void F2(boolean z6) {
        if (this.F0 != z6) {
            this.F0 = z6;
            L2();
            onStateChange(getState());
        }
    }

    public ColorStateList G0() {
        return this.M;
    }

    public void G1(int i6) {
        F1(d.a.b(this.f9318j0, i6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean G2() {
        return this.J0;
    }

    public float H0() {
        return this.E;
    }

    public void H1(float f6) {
        if (this.N != f6) {
            float g02 = g0();
            this.N = f6;
            float g03 = g0();
            invalidateSelf();
            if (g02 != g03) {
                p1();
            }
        }
    }

    public float I0() {
        return this.f9310b0;
    }

    public void I1(int i6) {
        H1(this.f9318j0.getResources().getDimension(i6));
    }

    public ColorStateList J0() {
        return this.G;
    }

    public void J1(ColorStateList colorStateList) {
        this.O = true;
        if (this.M != colorStateList) {
            this.M = colorStateList;
            if (I2()) {
                a.o(this.L, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float K0() {
        return this.H;
    }

    public void K1(int i6) {
        J1(d.a.a(this.f9318j0, i6));
    }

    public Drawable L0() {
        Drawable drawable = this.Q;
        if (drawable != null) {
            return a.q(drawable);
        }
        return null;
    }

    public void L1(int i6) {
        M1(this.f9318j0.getResources().getBoolean(i6));
    }

    public CharSequence M0() {
        return this.U;
    }

    public void M1(boolean z6) {
        if (this.K != z6) {
            boolean I2 = I2();
            this.K = z6;
            boolean I22 = I2();
            if (I2 != I22) {
                if (I22) {
                    e0(this.L);
                } else {
                    K2(this.L);
                }
                invalidateSelf();
                p1();
            }
        }
    }

    public float N0() {
        return this.f9316h0;
    }

    public void N1(float f6) {
        if (this.E != f6) {
            this.E = f6;
            invalidateSelf();
            p1();
        }
    }

    public float O0() {
        return this.T;
    }

    public void O1(int i6) {
        N1(this.f9318j0.getResources().getDimension(i6));
    }

    public float P0() {
        return this.f9315g0;
    }

    public void P1(float f6) {
        if (this.f9310b0 != f6) {
            this.f9310b0 = f6;
            invalidateSelf();
            p1();
        }
    }

    public int[] Q0() {
        return this.E0;
    }

    public void Q1(int i6) {
        P1(this.f9318j0.getResources().getDimension(i6));
    }

    public ColorStateList R0() {
        return this.S;
    }

    public void R1(ColorStateList colorStateList) {
        if (this.G != colorStateList) {
            this.G = colorStateList;
            if (this.L0) {
                Z(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void S0(RectF rectF) {
        j0(getBounds(), rectF);
    }

    public void S1(int i6) {
        R1(d.a.a(this.f9318j0, i6));
    }

    public void T1(float f6) {
        if (this.H != f6) {
            this.H = f6;
            this.f9319k0.setStrokeWidth(f6);
            if (this.L0) {
                super.a0(f6);
            }
            invalidateSelf();
        }
    }

    public void U1(int i6) {
        T1(this.f9318j0.getResources().getDimension(i6));
    }

    public TextUtils.TruncateAt V0() {
        return this.I0;
    }

    public h W0() {
        return this.f9309a0;
    }

    public void W1(Drawable drawable) {
        Drawable drawable2;
        Drawable L0 = L0();
        if (L0 != drawable) {
            float k02 = k0();
            if (drawable != null) {
                drawable2 = a.r(drawable).mutate();
            } else {
                drawable2 = null;
            }
            this.Q = drawable2;
            if (b.f11776a) {
                M2();
            }
            float k03 = k0();
            K2(L0);
            if (J2()) {
                e0(this.Q);
            }
            invalidateSelf();
            if (k02 != k03) {
                p1();
            }
        }
    }

    public float X0() {
        return this.f9312d0;
    }

    public void X1(CharSequence charSequence) {
        if (this.U != charSequence) {
            this.U = androidx.core.text.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public float Y0() {
        return this.f9311c0;
    }

    public void Y1(float f6) {
        if (this.f9316h0 != f6) {
            this.f9316h0 = f6;
            invalidateSelf();
            if (J2()) {
                p1();
            }
        }
    }

    public ColorStateList Z0() {
        return this.I;
    }

    public void Z1(int i6) {
        Y1(this.f9318j0.getResources().getDimension(i6));
    }

    @Override // com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public void a() {
        p1();
        invalidateSelf();
    }

    public h a1() {
        return this.Z;
    }

    public void a2(int i6) {
        W1(d.a.b(this.f9318j0, i6));
    }

    public CharSequence b1() {
        return this.J;
    }

    public void b2(float f6) {
        if (this.T != f6) {
            this.T = f6;
            invalidateSelf();
            if (J2()) {
                p1();
            }
        }
    }

    public c c1() {
        return this.f9325q0.d();
    }

    public void c2(int i6) {
        b2(this.f9318j0.getResources().getDimension(i6));
    }

    public float d1() {
        return this.f9314f0;
    }

    public void d2(float f6) {
        if (this.f9315g0 != f6) {
            this.f9315g0 = f6;
            invalidateSelf();
            if (J2()) {
                p1();
            }
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int i6;
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && getAlpha() != 0) {
            int i7 = this.f9334z0;
            if (i7 < 255) {
                canvas2 = canvas;
                i6 = v2.a.a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i7);
            } else {
                canvas2 = canvas;
                i6 = 0;
            }
            u0(canvas2, bounds);
            r0(canvas2, bounds);
            if (this.L0) {
                super.draw(canvas2);
            }
            t0(canvas2, bounds);
            w0(canvas2, bounds);
            s0(canvas2, bounds);
            q0(canvas2, bounds);
            if (this.J0) {
                y0(canvas2, bounds);
            }
            v0(canvas2, bounds);
            x0(canvas2, bounds);
            if (this.f9334z0 < 255) {
                canvas2.restoreToCount(i6);
            }
        }
    }

    public float e1() {
        return this.f9313e0;
    }

    public void e2(int i6) {
        d2(this.f9318j0.getResources().getDimension(i6));
    }

    public boolean f2(int[] iArr) {
        if (!Arrays.equals(this.E0, iArr)) {
            this.E0 = iArr;
            if (J2()) {
                return q1(getState(), iArr);
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float g0() {
        if (!I2() && !H2()) {
            return 0.0f;
        }
        return this.f9311c0 + U0() + this.f9312d0;
    }

    public boolean g1() {
        return this.F0;
    }

    public void g2(ColorStateList colorStateList) {
        if (this.S != colorStateList) {
            this.S = colorStateList;
            if (J2()) {
                a.o(this.Q, colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f9334z0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.A0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.E;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f9310b0 + g0() + this.f9313e0 + this.f9325q0.f(b1().toString()) + this.f9314f0 + k0() + this.f9317i0), this.K0);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.L0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.F);
            outline2 = outline;
        } else {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.F);
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    public void h2(int i6) {
        g2(d.a.a(this.f9318j0, i6));
    }

    public boolean i1() {
        return this.V;
    }

    public void i2(boolean z6) {
        if (this.P != z6) {
            boolean J2 = J2();
            this.P = z6;
            boolean J22 = J2();
            if (J2 != J22) {
                if (J22) {
                    e0(this.Q);
                } else {
                    K2(this.Q);
                }
                invalidateSelf();
                p1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!l1(this.C) && !l1(this.D) && !l1(this.G)) {
            if ((!this.F0 || !l1(this.G0)) && !n1(this.f9325q0.d()) && !o0() && !m1(this.L) && !m1(this.X) && !l1(this.C0)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public boolean j1() {
        return m1(this.Q);
    }

    public void j2(Delegate delegate) {
        this.H0 = new WeakReference(delegate);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float k0() {
        if (J2()) {
            return this.f9315g0 + this.T + this.f9316h0;
        }
        return 0.0f;
    }

    public boolean k1() {
        return this.P;
    }

    public void k2(TextUtils.TruncateAt truncateAt) {
        this.I0 = truncateAt;
    }

    public void l2(h hVar) {
        this.f9309a0 = hVar;
    }

    public void m2(int i6) {
        l2(h.c(this.f9318j0, i6));
    }

    Paint.Align n0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.J != null) {
            float g02 = this.f9310b0 + g0() + this.f9313e0;
            if (a.f(this) == 0) {
                pointF.x = rect.left + g02;
            } else {
                pointF.x = rect.right - g02;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m0();
        }
        return align;
    }

    public void n2(float f6) {
        if (this.f9312d0 != f6) {
            float g02 = g0();
            this.f9312d0 = f6;
            float g03 = g0();
            invalidateSelf();
            if (g02 != g03) {
                p1();
            }
        }
    }

    public void o2(int i6) {
        n2(this.f9318j0.getResources().getDimension(i6));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i6) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i6);
        if (I2()) {
            onLayoutDirectionChanged |= a.m(this.L, i6);
        }
        if (H2()) {
            onLayoutDirectionChanged |= a.m(this.X, i6);
        }
        if (J2()) {
            onLayoutDirectionChanged |= a.m(this.Q, i6);
        }
        if (onLayoutDirectionChanged) {
            invalidateSelf();
            return true;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i6) {
        boolean onLevelChange = super.onLevelChange(i6);
        if (I2()) {
            onLevelChange |= this.L.setLevel(i6);
        }
        if (H2()) {
            onLevelChange |= this.X.setLevel(i6);
        }
        if (J2()) {
            onLevelChange |= this.Q.setLevel(i6);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public boolean onStateChange(int[] iArr) {
        if (this.L0) {
            super.onStateChange(iArr);
        }
        return q1(iArr, Q0());
    }

    protected void p1() {
        Delegate delegate = (Delegate) this.H0.get();
        if (delegate != null) {
            delegate.a();
        }
    }

    public void p2(float f6) {
        if (this.f9311c0 != f6) {
            float g02 = g0();
            this.f9311c0 = f6;
            float g03 = g0();
            invalidateSelf();
            if (g02 != g03) {
                p1();
            }
        }
    }

    public void q2(int i6) {
        p2(this.f9318j0.getResources().getDimension(i6));
    }

    public void r1(boolean z6) {
        if (this.V != z6) {
            this.V = z6;
            float g02 = g0();
            if (!z6 && this.f9332x0) {
                this.f9332x0 = false;
            }
            float g03 = g0();
            invalidateSelf();
            if (g02 != g03) {
                p1();
            }
        }
    }

    public void r2(int i6) {
        this.K0 = i6;
    }

    public void s1(int i6) {
        r1(this.f9318j0.getResources().getBoolean(i6));
    }

    public void s2(ColorStateList colorStateList) {
        if (this.I != colorStateList) {
            this.I = colorStateList;
            L2();
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j6);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (this.f9334z0 != i6) {
            this.f9334z0 = i6;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.A0 != colorFilter) {
            this.A0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.C0 != colorStateList) {
            this.C0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.D0 != mode) {
            this.D0 = mode;
            this.B0 = y2.a.f(this, this.C0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z6, boolean z7) {
        boolean visible = super.setVisible(z6, z7);
        if (I2()) {
            visible |= this.L.setVisible(z6, z7);
        }
        if (H2()) {
            visible |= this.X.setVisible(z6, z7);
        }
        if (J2()) {
            visible |= this.Q.setVisible(z6, z7);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void t1(Drawable drawable) {
        if (this.X != drawable) {
            float g02 = g0();
            this.X = drawable;
            float g03 = g0();
            K2(this.X);
            e0(this.X);
            invalidateSelf();
            if (g02 != g03) {
                p1();
            }
        }
    }

    public void t2(int i6) {
        s2(d.a.a(this.f9318j0, i6));
    }

    public void u1(int i6) {
        t1(d.a.b(this.f9318j0, i6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u2(boolean z6) {
        this.J0 = z6;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public void v1(ColorStateList colorStateList) {
        if (this.Y != colorStateList) {
            this.Y = colorStateList;
            if (o0()) {
                a.o(this.X, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void v2(h hVar) {
        this.Z = hVar;
    }

    public void w1(int i6) {
        v1(d.a.a(this.f9318j0, i6));
    }

    public void w2(int i6) {
        v2(h.c(this.f9318j0, i6));
    }

    public void x1(int i6) {
        y1(this.f9318j0.getResources().getBoolean(i6));
    }

    public void x2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.equals(this.J, charSequence)) {
            this.J = charSequence;
            this.f9325q0.i(true);
            invalidateSelf();
            p1();
        }
    }

    public void y1(boolean z6) {
        if (this.W != z6) {
            boolean H2 = H2();
            this.W = z6;
            boolean H22 = H2();
            if (H2 != H22) {
                if (H22) {
                    e0(this.X);
                } else {
                    K2(this.X);
                }
                invalidateSelf();
                p1();
            }
        }
    }

    public void y2(c cVar) {
        this.f9325q0.h(cVar, this.f9318j0);
    }

    public Drawable z0() {
        return this.X;
    }

    public void z1(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            onStateChange(getState());
        }
    }

    public void z2(int i6) {
        y2(new c(this.f9318j0, i6));
    }
}
