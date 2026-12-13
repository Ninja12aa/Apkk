package X3;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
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
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import c4.C0528i;
import c4.InterfaceC0527h;
import com.google.android.material.chip.Chip;
import g4.AbstractC0755a;
import i4.C0811a;
import i4.g;
import i4.j;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class f extends g implements Drawable.Callback, InterfaceC0527h {

    /* renamed from: S0, reason: collision with root package name */
    public static final int[] f7417S0 = {R.attr.state_enabled};

    /* renamed from: T0, reason: collision with root package name */
    public static final ShapeDrawable f7418T0 = new ShapeDrawable(new OvalShape());

    /* renamed from: A0, reason: collision with root package name */
    public int f7419A0;

    /* renamed from: B0, reason: collision with root package name */
    public int f7420B0;

    /* renamed from: C0, reason: collision with root package name */
    public int f7421C0;

    /* renamed from: D0, reason: collision with root package name */
    public int f7422D0;

    /* renamed from: E0, reason: collision with root package name */
    public boolean f7423E0;

    /* renamed from: F0, reason: collision with root package name */
    public int f7424F0;

    /* renamed from: G0, reason: collision with root package name */
    public int f7425G0;

    /* renamed from: H0, reason: collision with root package name */
    public ColorFilter f7426H0;

    /* renamed from: I0, reason: collision with root package name */
    public PorterDuffColorFilter f7427I0;

    /* renamed from: J0, reason: collision with root package name */
    public ColorStateList f7428J0;

    /* renamed from: K, reason: collision with root package name */
    public ColorStateList f7429K;

    /* renamed from: K0, reason: collision with root package name */
    public PorterDuff.Mode f7430K0;

    /* renamed from: L, reason: collision with root package name */
    public ColorStateList f7431L;

    /* renamed from: L0, reason: collision with root package name */
    public int[] f7432L0;

    /* renamed from: M, reason: collision with root package name */
    public float f7433M;

    /* renamed from: M0, reason: collision with root package name */
    public ColorStateList f7434M0;

    /* renamed from: N, reason: collision with root package name */
    public float f7435N;

    /* renamed from: N0, reason: collision with root package name */
    public WeakReference f7436N0;

    /* renamed from: O, reason: collision with root package name */
    public ColorStateList f7437O;

    /* renamed from: O0, reason: collision with root package name */
    public TextUtils.TruncateAt f7438O0;
    public float P;

    /* renamed from: P0, reason: collision with root package name */
    public boolean f7439P0;

    /* renamed from: Q, reason: collision with root package name */
    public ColorStateList f7440Q;

    /* renamed from: Q0, reason: collision with root package name */
    public int f7441Q0;

    /* renamed from: R, reason: collision with root package name */
    public CharSequence f7442R;

    /* renamed from: R0, reason: collision with root package name */
    public boolean f7443R0;

    /* renamed from: S, reason: collision with root package name */
    public boolean f7444S;

    /* renamed from: T, reason: collision with root package name */
    public Drawable f7445T;

    /* renamed from: U, reason: collision with root package name */
    public ColorStateList f7446U;

    /* renamed from: V, reason: collision with root package name */
    public float f7447V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f7448W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f7449X;

    /* renamed from: Y, reason: collision with root package name */
    public Drawable f7450Y;

    /* renamed from: Z, reason: collision with root package name */
    public RippleDrawable f7451Z;

    /* renamed from: a0, reason: collision with root package name */
    public ColorStateList f7452a0;

    /* renamed from: b0, reason: collision with root package name */
    public float f7453b0;

    /* renamed from: c0, reason: collision with root package name */
    public SpannableStringBuilder f7454c0;
    public boolean d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f7455e0;

    /* renamed from: f0, reason: collision with root package name */
    public Drawable f7456f0;

    /* renamed from: g0, reason: collision with root package name */
    public ColorStateList f7457g0;

    /* renamed from: h0, reason: collision with root package name */
    public P3.b f7458h0;

    /* renamed from: i0, reason: collision with root package name */
    public P3.b f7459i0;

    /* renamed from: j0, reason: collision with root package name */
    public float f7460j0;

    /* renamed from: k0, reason: collision with root package name */
    public float f7461k0;

    /* renamed from: l0, reason: collision with root package name */
    public float f7462l0;

    /* renamed from: m0, reason: collision with root package name */
    public float f7463m0;

    /* renamed from: n0, reason: collision with root package name */
    public float f7464n0;

    /* renamed from: o0, reason: collision with root package name */
    public float f7465o0;

    /* renamed from: p0, reason: collision with root package name */
    public float f7466p0;

    /* renamed from: q0, reason: collision with root package name */
    public float f7467q0;

    /* renamed from: r0, reason: collision with root package name */
    public final Context f7468r0;

    /* renamed from: s0, reason: collision with root package name */
    public final Paint f7469s0;

    /* renamed from: t0, reason: collision with root package name */
    public final Paint.FontMetrics f7470t0;

    /* renamed from: u0, reason: collision with root package name */
    public final RectF f7471u0;

    /* renamed from: v0, reason: collision with root package name */
    public final PointF f7472v0;

    /* renamed from: w0, reason: collision with root package name */
    public final Path f7473w0;

    /* renamed from: x0, reason: collision with root package name */
    public final C0528i f7474x0;

    /* renamed from: y0, reason: collision with root package name */
    public int f7475y0;

    /* renamed from: z0, reason: collision with root package name */
    public int f7476z0;

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.linn.datcel.R.attr.chipStyle, com.linn.datcel.R.style.Widget_MaterialComponents_Chip_Action);
        this.f7435N = -1.0f;
        this.f7469s0 = new Paint(1);
        this.f7470t0 = new Paint.FontMetrics();
        this.f7471u0 = new RectF();
        this.f7472v0 = new PointF();
        this.f7473w0 = new Path();
        this.f7425G0 = 255;
        this.f7430K0 = PorterDuff.Mode.SRC_IN;
        this.f7436N0 = new WeakReference(null);
        h(context);
        this.f7468r0 = context;
        C0528i c0528i = new C0528i(this);
        this.f7474x0 = c0528i;
        this.f7442R = StringUtils.EMPTY;
        c0528i.f9822a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f7417S0;
        setState(iArr);
        if (!Arrays.equals(this.f7432L0, iArr)) {
            this.f7432L0 = iArr;
            if (T()) {
                v(getState(), iArr);
            }
        }
        this.f7439P0 = true;
        int[] iArr2 = AbstractC0755a.f12125a;
        f7418T0.setTint(-1);
    }

    public static void U(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean s(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean t(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void A(float f9) {
        if (this.f7435N != f9) {
            this.f7435N = f9;
            j e9 = this.f12493a.f12469a.e();
            e9.f12511e = new C0811a(f9);
            e9.f12512f = new C0811a(f9);
            e9.f12513g = new C0811a(f9);
            e9.f12514h = new C0811a(f9);
            setShapeAppearanceModel(e9.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f7445T;
        if (drawable3 != 0) {
            boolean z8 = drawable3 instanceof M.d;
            drawable2 = drawable3;
            if (z8) {
                drawable2 = null;
            }
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float p9 = p();
            this.f7445T = drawable != null ? drawable.mutate() : null;
            float p10 = p();
            U(drawable2);
            if (S()) {
                n(this.f7445T);
            }
            invalidateSelf();
            if (p9 != p10) {
                u();
            }
        }
    }

    public final void C(float f9) {
        if (this.f7447V != f9) {
            float p9 = p();
            this.f7447V = f9;
            float p10 = p();
            invalidateSelf();
            if (p9 != p10) {
                u();
            }
        }
    }

    public final void D(ColorStateList colorStateList) {
        this.f7448W = true;
        if (this.f7446U != colorStateList) {
            this.f7446U = colorStateList;
            if (S()) {
                this.f7445T.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void E(boolean z8) {
        if (this.f7444S != z8) {
            boolean S8 = S();
            this.f7444S = z8;
            boolean S9 = S();
            if (S8 != S9) {
                if (S9) {
                    n(this.f7445T);
                } else {
                    U(this.f7445T);
                }
                invalidateSelf();
                u();
            }
        }
    }

    public final void F(ColorStateList colorStateList) {
        if (this.f7437O != colorStateList) {
            this.f7437O = colorStateList;
            if (this.f7443R0) {
                i4.f fVar = this.f12493a;
                if (fVar.f12472d != colorStateList) {
                    fVar.f12472d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void G(float f9) {
        if (this.P != f9) {
            this.P = f9;
            this.f7469s0.setStrokeWidth(f9);
            if (this.f7443R0) {
                this.f12493a.f12478j = f9;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f7450Y;
        if (drawable3 != 0) {
            boolean z8 = drawable3 instanceof M.d;
            drawable2 = drawable3;
            if (z8) {
            }
            if (drawable2 == drawable) {
                float q4 = q();
                this.f7450Y = drawable != null ? drawable.mutate() : null;
                int[] iArr = AbstractC0755a.f12125a;
                this.f7451Z = new RippleDrawable(AbstractC0755a.a(this.f7440Q), this.f7450Y, f7418T0);
                float q5 = q();
                U(drawable2);
                if (T()) {
                    n(this.f7450Y);
                }
                invalidateSelf();
                if (q4 != q5) {
                    u();
                    return;
                }
                return;
            }
            return;
        }
        drawable2 = null;
        if (drawable2 == drawable) {
        }
    }

    public final void I(float f9) {
        if (this.f7466p0 != f9) {
            this.f7466p0 = f9;
            invalidateSelf();
            if (T()) {
                u();
            }
        }
    }

    public final void J(float f9) {
        if (this.f7453b0 != f9) {
            this.f7453b0 = f9;
            invalidateSelf();
            if (T()) {
                u();
            }
        }
    }

    public final void K(float f9) {
        if (this.f7465o0 != f9) {
            this.f7465o0 = f9;
            invalidateSelf();
            if (T()) {
                u();
            }
        }
    }

    public final void L(ColorStateList colorStateList) {
        if (this.f7452a0 != colorStateList) {
            this.f7452a0 = colorStateList;
            if (T()) {
                this.f7450Y.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void M(boolean z8) {
        if (this.f7449X != z8) {
            boolean T2 = T();
            this.f7449X = z8;
            boolean T4 = T();
            if (T2 != T4) {
                if (T4) {
                    n(this.f7450Y);
                } else {
                    U(this.f7450Y);
                }
                invalidateSelf();
                u();
            }
        }
    }

    public final void N(float f9) {
        if (this.f7462l0 != f9) {
            float p9 = p();
            this.f7462l0 = f9;
            float p10 = p();
            invalidateSelf();
            if (p9 != p10) {
                u();
            }
        }
    }

    public final void O(float f9) {
        if (this.f7461k0 != f9) {
            float p9 = p();
            this.f7461k0 = f9;
            float p10 = p();
            invalidateSelf();
            if (p9 != p10) {
                u();
            }
        }
    }

    public final void P(ColorStateList colorStateList) {
        if (this.f7440Q != colorStateList) {
            this.f7440Q = colorStateList;
            this.f7434M0 = null;
            onStateChange(getState());
        }
    }

    public final void Q(f4.d dVar) {
        C0528i c0528i = this.f7474x0;
        if (c0528i.f9827f != dVar) {
            c0528i.f9827f = dVar;
            if (dVar != null) {
                TextPaint textPaint = c0528i.f9822a;
                Context context = this.f7468r0;
                b bVar = c0528i.f9823b;
                dVar.f(context, textPaint, bVar);
                InterfaceC0527h interfaceC0527h = (InterfaceC0527h) c0528i.f9826e.get();
                if (interfaceC0527h != null) {
                    textPaint.drawableState = interfaceC0527h.getState();
                }
                dVar.e(context, textPaint, bVar);
                c0528i.f9825d = true;
            }
            InterfaceC0527h interfaceC0527h2 = (InterfaceC0527h) c0528i.f9826e.get();
            if (interfaceC0527h2 != null) {
                f fVar = (f) interfaceC0527h2;
                fVar.u();
                fVar.invalidateSelf();
                fVar.onStateChange(interfaceC0527h2.getState());
            }
        }
    }

    public final boolean R() {
        return this.f7455e0 && this.f7456f0 != null && this.f7423E0;
    }

    public final boolean S() {
        return this.f7444S && this.f7445T != null;
    }

    public final boolean T() {
        return this.f7449X && this.f7450Y != null;
    }

    @Override // i4.g, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i9;
        Canvas canvas2;
        int i10;
        int i11;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i9 = this.f7425G0) == 0) {
            return;
        }
        if (i9 < 255) {
            canvas2 = canvas;
            i10 = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i9);
        } else {
            canvas2 = canvas;
            i10 = 0;
        }
        boolean z8 = this.f7443R0;
        Paint paint = this.f7469s0;
        RectF rectF = this.f7471u0;
        if (!z8) {
            paint.setColor(this.f7475y0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, r(), r(), paint);
        }
        if (!this.f7443R0) {
            paint.setColor(this.f7476z0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f7426H0;
            if (colorFilter == null) {
                colorFilter = this.f7427I0;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, r(), r(), paint);
        }
        if (this.f7443R0) {
            super.draw(canvas);
        }
        if (this.P > 0.0f && !this.f7443R0) {
            paint.setColor(this.f7420B0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.f7443R0) {
                ColorFilter colorFilter2 = this.f7426H0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f7427I0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f9 = bounds.left;
            float f10 = this.P / 2.0f;
            rectF.set(f9 + f10, bounds.top + f10, bounds.right - f10, bounds.bottom - f10);
            float f11 = this.f7435N - (this.P / 2.0f);
            canvas2.drawRoundRect(rectF, f11, f11, paint);
        }
        paint.setColor(this.f7421C0);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.f7443R0) {
            RectF rectF2 = new RectF(bounds);
            Path path = this.f7473w0;
            i4.f fVar = this.f12493a;
            this.f12488E.b(fVar.f12469a, fVar.f12477i, rectF2, this.f12487D, path);
            d(canvas2, paint, path, this.f12493a.f12469a, f());
        } else {
            canvas2.drawRoundRect(rectF, r(), r(), paint);
        }
        if (S()) {
            o(bounds, rectF);
            float f12 = rectF.left;
            float f13 = rectF.top;
            canvas2.translate(f12, f13);
            this.f7445T.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f7445T.draw(canvas2);
            canvas2.translate(-f12, -f13);
        }
        if (R()) {
            o(bounds, rectF);
            float f14 = rectF.left;
            float f15 = rectF.top;
            canvas2.translate(f14, f15);
            this.f7456f0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f7456f0.draw(canvas2);
            canvas2.translate(-f14, -f15);
        }
        if (this.f7439P0 && this.f7442R != null) {
            PointF pointF = this.f7472v0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.f7442R;
            C0528i c0528i = this.f7474x0;
            if (charSequence != null) {
                float p9 = p() + this.f7460j0 + this.f7463m0;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + p9;
                } else {
                    pointF.x = bounds.right - p9;
                    align = Paint.Align.RIGHT;
                }
                float centerY = bounds.centerY();
                TextPaint textPaint = c0528i.f9822a;
                Paint.FontMetrics fontMetrics = this.f7470t0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = centerY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.f7442R != null) {
                float p10 = p() + this.f7460j0 + this.f7463m0;
                float q4 = q() + this.f7467q0 + this.f7464n0;
                if (getLayoutDirection() == 0) {
                    rectF.left = bounds.left + p10;
                    rectF.right = bounds.right - q4;
                } else {
                    rectF.left = bounds.left + q4;
                    rectF.right = bounds.right - p10;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            f4.d dVar = c0528i.f9827f;
            TextPaint textPaint2 = c0528i.f9822a;
            if (dVar != null) {
                textPaint2.drawableState = getState();
                c0528i.f9827f.e(this.f7468r0, textPaint2, c0528i.f9823b);
            }
            textPaint2.setTextAlign(align);
            boolean z9 = Math.round(c0528i.a(this.f7442R.toString())) > Math.round(rectF.width());
            if (z9) {
                int save = canvas2.save();
                canvas2.clipRect(rectF);
                i11 = save;
            } else {
                i11 = 0;
            }
            CharSequence charSequence2 = this.f7442R;
            if (z9 && this.f7438O0 != null) {
                charSequence2 = TextUtils.ellipsize(charSequence2, textPaint2, rectF.width(), this.f7438O0);
            }
            canvas.drawText(charSequence2, 0, charSequence2.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z9) {
                canvas2.restoreToCount(i11);
            }
        }
        if (T()) {
            rectF.setEmpty();
            if (T()) {
                float f16 = this.f7467q0 + this.f7466p0;
                if (getLayoutDirection() == 0) {
                    float f17 = bounds.right - f16;
                    rectF.right = f17;
                    rectF.left = f17 - this.f7453b0;
                } else {
                    float f18 = bounds.left + f16;
                    rectF.left = f18;
                    rectF.right = f18 + this.f7453b0;
                }
                float exactCenterY = bounds.exactCenterY();
                float f19 = this.f7453b0;
                float f20 = exactCenterY - (f19 / 2.0f);
                rectF.top = f20;
                rectF.bottom = f20 + f19;
            }
            float f21 = rectF.left;
            float f22 = rectF.top;
            canvas2.translate(f21, f22);
            this.f7450Y.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            int[] iArr = AbstractC0755a.f12125a;
            this.f7451Z.setBounds(this.f7450Y.getBounds());
            this.f7451Z.jumpToCurrentState();
            this.f7451Z.draw(canvas2);
            canvas2.translate(-f21, -f22);
        }
        if (this.f7425G0 < 255) {
            canvas2.restoreToCount(i10);
        }
    }

    @Override // i4.g, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f7425G0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f7426H0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f7433M;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(q() + this.f7474x0.a(this.f7442R.toString()) + p() + this.f7460j0 + this.f7463m0 + this.f7464n0 + this.f7467q0), this.f7441Q0);
    }

    @Override // i4.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // i4.g, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.f7443R0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f7433M, this.f7435N);
        } else {
            outline.setRoundRect(bounds, this.f7435N);
            outline2 = outline;
        }
        outline2.setAlpha(this.f7425G0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // i4.g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (s(this.f7429K) || s(this.f7431L) || s(this.f7437O)) {
            return true;
        }
        f4.d dVar = this.f7474x0.f9827f;
        if (dVar == null || (colorStateList = dVar.f11986j) == null || !colorStateList.isStateful()) {
            return (this.f7455e0 && this.f7456f0 != null && this.d0) || t(this.f7445T) || t(this.f7456f0) || s(this.f7428J0);
        }
        return true;
    }

    public final void n(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f7450Y) {
            if (drawable.isStateful()) {
                drawable.setState(this.f7432L0);
            }
            drawable.setTintList(this.f7452a0);
            return;
        }
        Drawable drawable2 = this.f7445T;
        if (drawable == drawable2 && this.f7448W) {
            drawable2.setTintList(this.f7446U);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void o(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (S() || R()) {
            float f9 = this.f7460j0 + this.f7461k0;
            Drawable drawable = this.f7423E0 ? this.f7456f0 : this.f7445T;
            float f10 = this.f7447V;
            if (f10 <= 0.0f && drawable != null) {
                f10 = drawable.getIntrinsicWidth();
            }
            if (getLayoutDirection() == 0) {
                float f11 = rect.left + f9;
                rectF.left = f11;
                rectF.right = f11 + f10;
            } else {
                float f12 = rect.right - f9;
                rectF.right = f12;
                rectF.left = f12 - f10;
            }
            Drawable drawable2 = this.f7423E0 ? this.f7456f0 : this.f7445T;
            float f13 = this.f7447V;
            if (f13 <= 0.0f && drawable2 != null) {
                f13 = (float) Math.ceil(TypedValue.applyDimension(1, 24, this.f7468r0.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= f13) {
                    f13 = drawable2.getIntrinsicHeight();
                }
            }
            float exactCenterY = rect.exactCenterY() - (f13 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + f13;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i9) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i9);
        if (S()) {
            onLayoutDirectionChanged |= this.f7445T.setLayoutDirection(i9);
        }
        if (R()) {
            onLayoutDirectionChanged |= this.f7456f0.setLayoutDirection(i9);
        }
        if (T()) {
            onLayoutDirectionChanged |= this.f7450Y.setLayoutDirection(i9);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i9) {
        boolean onLevelChange = super.onLevelChange(i9);
        if (S()) {
            onLevelChange |= this.f7445T.setLevel(i9);
        }
        if (R()) {
            onLevelChange |= this.f7456f0.setLevel(i9);
        }
        if (T()) {
            onLevelChange |= this.f7450Y.setLevel(i9);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // i4.g, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.f7443R0) {
            super.onStateChange(iArr);
        }
        return v(iArr, this.f7432L0);
    }

    public final float p() {
        if (!S() && !R()) {
            return 0.0f;
        }
        float f9 = this.f7461k0;
        Drawable drawable = this.f7423E0 ? this.f7456f0 : this.f7445T;
        float f10 = this.f7447V;
        if (f10 <= 0.0f && drawable != null) {
            f10 = drawable.getIntrinsicWidth();
        }
        return f10 + f9 + this.f7462l0;
    }

    public final float q() {
        if (T()) {
            return this.f7465o0 + this.f7453b0 + this.f7466p0;
        }
        return 0.0f;
    }

    public final float r() {
        return this.f7443R0 ? this.f12493a.f12469a.f12522e.a(f()) : this.f7435N;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j9) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j9);
        }
    }

    @Override // i4.g, android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        if (this.f7425G0 != i9) {
            this.f7425G0 = i9;
            invalidateSelf();
        }
    }

    @Override // i4.g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f7426H0 != colorFilter) {
            this.f7426H0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // i4.g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f7428J0 != colorStateList) {
            this.f7428J0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // i4.g, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.f7430K0 != mode) {
            this.f7430K0 = mode;
            ColorStateList colorStateList = this.f7428J0;
            this.f7427I0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z8, boolean z9) {
        boolean visible = super.setVisible(z8, z9);
        if (S()) {
            visible |= this.f7445T.setVisible(z8, z9);
        }
        if (R()) {
            visible |= this.f7456f0.setVisible(z8, z9);
        }
        if (T()) {
            visible |= this.f7450Y.setVisible(z8, z9);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void u() {
        e eVar = (e) this.f7436N0.get();
        if (eVar != null) {
            Chip chip = (Chip) eVar;
            chip.b(chip.f10345C);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v(int[] iArr, int[] iArr2) {
        boolean z8;
        boolean z9;
        int colorForState;
        ColorStateList colorStateList;
        boolean z10 = true;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.f7429K;
        int b9 = b(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f7475y0) : 0);
        if (this.f7475y0 != b9) {
            this.f7475y0 = b9;
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.f7431L;
        int b10 = b(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f7476z0) : 0);
        if (this.f7476z0 != b10) {
            this.f7476z0 = b10;
            onStateChange = true;
        }
        int b11 = L.a.b(b10, b9);
        if ((this.f7419A0 != b11) | (this.f12493a.f12471c == null)) {
            this.f7419A0 = b11;
            j(ColorStateList.valueOf(b11));
            onStateChange = true;
        }
        ColorStateList colorStateList4 = this.f7437O;
        int colorForState2 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f7420B0) : 0;
        if (this.f7420B0 != colorForState2) {
            this.f7420B0 = colorForState2;
            onStateChange = true;
        }
        int colorForState3 = (this.f7434M0 == null || !AbstractC0755a.b(iArr)) ? 0 : this.f7434M0.getColorForState(iArr, this.f7421C0);
        if (this.f7421C0 != colorForState3) {
            this.f7421C0 = colorForState3;
        }
        f4.d dVar = this.f7474x0.f9827f;
        int colorForState4 = (dVar == null || (colorStateList = dVar.f11986j) == null) ? 0 : colorStateList.getColorForState(iArr, this.f7422D0);
        if (this.f7422D0 != colorForState4) {
            this.f7422D0 = colorForState4;
            onStateChange = true;
        }
        int[] state = getState();
        if (state != null) {
            int length = state.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    break;
                }
                if (state[i9] != 16842912) {
                    i9++;
                } else if (this.d0) {
                    z8 = true;
                }
            }
        }
        z8 = false;
        if (this.f7423E0 != z8 && this.f7456f0 != null) {
            float p9 = p();
            this.f7423E0 = z8;
            if (p9 != p()) {
                onStateChange = true;
                z9 = true;
                ColorStateList colorStateList5 = this.f7428J0;
                colorForState = colorStateList5 == null ? colorStateList5.getColorForState(iArr, this.f7424F0) : 0;
                if (this.f7424F0 == colorForState) {
                    this.f7424F0 = colorForState;
                    ColorStateList colorStateList6 = this.f7428J0;
                    PorterDuff.Mode mode = this.f7430K0;
                    this.f7427I0 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
                } else {
                    z10 = onStateChange;
                }
                if (t(this.f7445T)) {
                    z10 |= this.f7445T.setState(iArr);
                }
                if (t(this.f7456f0)) {
                    z10 |= this.f7456f0.setState(iArr);
                }
                if (t(this.f7450Y)) {
                    int[] iArr3 = new int[iArr.length + iArr2.length];
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                    System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
                    z10 |= this.f7450Y.setState(iArr3);
                }
                int[] iArr4 = AbstractC0755a.f12125a;
                if (t(this.f7451Z)) {
                    z10 |= this.f7451Z.setState(iArr2);
                }
                if (z10) {
                    invalidateSelf();
                }
                if (z9) {
                    u();
                }
                return z10;
            }
            onStateChange = true;
        }
        z9 = false;
        ColorStateList colorStateList52 = this.f7428J0;
        if (colorStateList52 == null) {
        }
        if (this.f7424F0 == colorForState) {
        }
        if (t(this.f7445T)) {
        }
        if (t(this.f7456f0)) {
        }
        if (t(this.f7450Y)) {
        }
        int[] iArr42 = AbstractC0755a.f12125a;
        if (t(this.f7451Z)) {
        }
        if (z10) {
        }
        if (z9) {
        }
        return z10;
    }

    public final void w(boolean z8) {
        if (this.d0 != z8) {
            this.d0 = z8;
            float p9 = p();
            if (!z8 && this.f7423E0) {
                this.f7423E0 = false;
            }
            float p10 = p();
            invalidateSelf();
            if (p9 != p10) {
                u();
            }
        }
    }

    public final void x(Drawable drawable) {
        if (this.f7456f0 != drawable) {
            float p9 = p();
            this.f7456f0 = drawable;
            float p10 = p();
            U(this.f7456f0);
            n(this.f7456f0);
            invalidateSelf();
            if (p9 != p10) {
                u();
            }
        }
    }

    public final void y(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f7457g0 != colorStateList) {
            this.f7457g0 = colorStateList;
            if (this.f7455e0 && (drawable = this.f7456f0) != null && this.d0) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void z(boolean z8) {
        if (this.f7455e0 != z8) {
            boolean R8 = R();
            this.f7455e0 = z8;
            boolean R9 = R();
            if (R8 != R9) {
                if (R9) {
                    n(this.f7456f0);
                } else {
                    U(this.f7456f0);
                }
                invalidateSelf();
                u();
            }
        }
    }
}
