package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.core.text.TextDirectionHeuristicCompat;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.resources.CancelableFontCallback;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: u0, reason: collision with root package name */
    private static final boolean f9669u0 = false;

    /* renamed from: v0, reason: collision with root package name */
    private static final Paint f9670v0 = null;
    private Typeface A;
    private Typeface B;
    private Typeface C;
    private CancelableFontCallback D;
    private CancelableFontCallback E;
    private CharSequence G;
    private CharSequence H;
    private boolean I;
    private boolean K;
    private Bitmap L;
    private Paint M;
    private float N;
    private float O;
    private float P;
    private float Q;
    private float R;
    private int S;
    private int[] T;
    private boolean U;
    private final TextPaint V;
    private final TextPaint W;
    private TimeInterpolator X;
    private TimeInterpolator Y;
    private float Z;

    /* renamed from: a, reason: collision with root package name */
    private final View f9671a;

    /* renamed from: a0, reason: collision with root package name */
    private float f9672a0;

    /* renamed from: b, reason: collision with root package name */
    private float f9673b;

    /* renamed from: b0, reason: collision with root package name */
    private float f9674b0;

    /* renamed from: c, reason: collision with root package name */
    private boolean f9675c;

    /* renamed from: c0, reason: collision with root package name */
    private ColorStateList f9676c0;

    /* renamed from: d, reason: collision with root package name */
    private float f9677d;

    /* renamed from: d0, reason: collision with root package name */
    private float f9678d0;

    /* renamed from: e, reason: collision with root package name */
    private float f9679e;

    /* renamed from: e0, reason: collision with root package name */
    private float f9680e0;

    /* renamed from: f, reason: collision with root package name */
    private int f9681f;

    /* renamed from: f0, reason: collision with root package name */
    private float f9682f0;

    /* renamed from: g, reason: collision with root package name */
    private final Rect f9683g;

    /* renamed from: g0, reason: collision with root package name */
    private ColorStateList f9684g0;

    /* renamed from: h, reason: collision with root package name */
    private final Rect f9685h;

    /* renamed from: h0, reason: collision with root package name */
    private float f9686h0;

    /* renamed from: i, reason: collision with root package name */
    private final RectF f9687i;

    /* renamed from: i0, reason: collision with root package name */
    private float f9688i0;

    /* renamed from: j0, reason: collision with root package name */
    private float f9690j0;

    /* renamed from: k0, reason: collision with root package name */
    private StaticLayout f9692k0;

    /* renamed from: l0, reason: collision with root package name */
    private float f9694l0;

    /* renamed from: m0, reason: collision with root package name */
    private float f9696m0;

    /* renamed from: n, reason: collision with root package name */
    private ColorStateList f9697n;

    /* renamed from: n0, reason: collision with root package name */
    private float f9698n0;

    /* renamed from: o, reason: collision with root package name */
    private ColorStateList f9699o;

    /* renamed from: o0, reason: collision with root package name */
    private CharSequence f9700o0;

    /* renamed from: p, reason: collision with root package name */
    private int f9701p;

    /* renamed from: q, reason: collision with root package name */
    private float f9703q;

    /* renamed from: r, reason: collision with root package name */
    private float f9705r;

    /* renamed from: s, reason: collision with root package name */
    private float f9707s;

    /* renamed from: t, reason: collision with root package name */
    private float f9709t;

    /* renamed from: t0, reason: collision with root package name */
    private StaticLayoutBuilderConfigurer f9710t0;

    /* renamed from: u, reason: collision with root package name */
    private float f9711u;

    /* renamed from: v, reason: collision with root package name */
    private float f9712v;

    /* renamed from: w, reason: collision with root package name */
    private Typeface f9713w;

    /* renamed from: x, reason: collision with root package name */
    private Typeface f9714x;

    /* renamed from: y, reason: collision with root package name */
    private Typeface f9715y;

    /* renamed from: z, reason: collision with root package name */
    private Typeface f9716z;

    /* renamed from: j, reason: collision with root package name */
    private int f9689j = 16;

    /* renamed from: k, reason: collision with root package name */
    private int f9691k = 16;

    /* renamed from: l, reason: collision with root package name */
    private float f9693l = 15.0f;

    /* renamed from: m, reason: collision with root package name */
    private float f9695m = 15.0f;
    private TextUtils.TruncateAt F = TextUtils.TruncateAt.END;
    private boolean J = true;

    /* renamed from: p0, reason: collision with root package name */
    private int f9702p0 = 1;

    /* renamed from: q0, reason: collision with root package name */
    private float f9704q0 = 0.0f;

    /* renamed from: r0, reason: collision with root package name */
    private float f9706r0 = 1.0f;

    /* renamed from: s0, reason: collision with root package name */
    private int f9708s0 = k.f9741o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0096a implements CancelableFontCallback.ApplyFont {
        C0096a() {
        }

        @Override // com.google.android.material.resources.CancelableFontCallback.ApplyFont
        public void a(Typeface typeface) {
            a.this.T(typeface);
        }
    }

    public a(View view) {
        this.f9671a = view;
        TextPaint textPaint = new TextPaint(129);
        this.V = textPaint;
        this.W = new TextPaint(textPaint);
        this.f9685h = new Rect();
        this.f9683g = new Rect();
        this.f9687i = new RectF();
        this.f9679e = e();
        H(view.getContext().getResources().getConfiguration());
    }

    private void A(TextPaint textPaint) {
        textPaint.setTextSize(this.f9693l);
        textPaint.setTypeface(this.f9716z);
        textPaint.setLetterSpacing(this.f9688i0);
    }

    private void B(float f6) {
        Rect rect;
        if (this.f9675c) {
            RectF rectF = this.f9687i;
            if (f6 < this.f9679e) {
                rect = this.f9683g;
            } else {
                rect = this.f9685h;
            }
            rectF.set(rect);
            return;
        }
        this.f9687i.left = G(this.f9683g.left, this.f9685h.left, f6, this.X);
        this.f9687i.top = G(this.f9703q, this.f9705r, f6, this.X);
        this.f9687i.right = G(this.f9683g.right, this.f9685h.right, f6, this.X);
        this.f9687i.bottom = G(this.f9683g.bottom, this.f9685h.bottom, f6, this.X);
    }

    private static boolean C(float f6, float f7) {
        if (Math.abs(f6 - f7) < 1.0E-5f) {
            return true;
        }
        return false;
    }

    private boolean D() {
        if (ViewCompat.B(this.f9671a) == 1) {
            return true;
        }
        return false;
    }

    private boolean F(CharSequence charSequence, boolean z6) {
        TextDirectionHeuristicCompat textDirectionHeuristicCompat;
        if (z6) {
            textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.f2855d;
        } else {
            textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.f2854c;
        }
        return textDirectionHeuristicCompat.isRtl(charSequence, 0, charSequence.length());
    }

    private static float G(float f6, float f7, float f8, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f8 = timeInterpolator.getInterpolation(f8);
        }
        return u2.a.a(f6, f7, f8);
    }

    private float I(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private static boolean L(Rect rect, int i6, int i7, int i8, int i9) {
        if (rect.left == i6 && rect.top == i7 && rect.right == i8 && rect.bottom == i9) {
            return true;
        }
        return false;
    }

    private void Q(float f6) {
        this.f9696m0 = f6;
        ViewCompat.g0(this.f9671a);
    }

    private boolean U(Typeface typeface) {
        CancelableFontCallback cancelableFontCallback = this.E;
        if (cancelableFontCallback != null) {
            cancelableFontCallback.c();
        }
        if (this.f9715y != typeface) {
            this.f9715y = typeface;
            Typeface b7 = e3.g.b(this.f9671a.getContext().getResources().getConfiguration(), typeface);
            this.f9714x = b7;
            if (b7 == null) {
                b7 = this.f9715y;
            }
            this.f9713w = b7;
            return true;
        }
        return false;
    }

    private void Y(float f6) {
        this.f9698n0 = f6;
        ViewCompat.g0(this.f9671a);
    }

    private static int a(int i6, int i7, float f6) {
        float f7 = 1.0f - f6;
        return Color.argb(Math.round((Color.alpha(i6) * f7) + (Color.alpha(i7) * f6)), Math.round((Color.red(i6) * f7) + (Color.red(i7) * f6)), Math.round((Color.green(i6) * f7) + (Color.green(i7) * f6)), Math.round((Color.blue(i6) * f7) + (Color.blue(i7) * f6)));
    }

    private void b(boolean z6) {
        float f6;
        int i6;
        StaticLayout staticLayout;
        i(1.0f, z6);
        CharSequence charSequence = this.H;
        if (charSequence != null && (staticLayout = this.f9692k0) != null) {
            this.f9700o0 = TextUtils.ellipsize(charSequence, this.V, staticLayout.getWidth(), this.F);
        }
        CharSequence charSequence2 = this.f9700o0;
        float f7 = 0.0f;
        if (charSequence2 != null) {
            this.f9694l0 = I(this.V, charSequence2);
        } else {
            this.f9694l0 = 0.0f;
        }
        int b7 = androidx.core.view.e.b(this.f9691k, this.I ? 1 : 0);
        int i7 = b7 & 112;
        if (i7 != 48) {
            if (i7 != 80) {
                this.f9705r = this.f9685h.centerY() - ((this.V.descent() - this.V.ascent()) / 2.0f);
            } else {
                this.f9705r = this.f9685h.bottom + this.V.ascent();
            }
        } else {
            this.f9705r = this.f9685h.top;
        }
        int i8 = b7 & 8388615;
        if (i8 != 1) {
            if (i8 != 5) {
                this.f9709t = this.f9685h.left;
            } else {
                this.f9709t = this.f9685h.right - this.f9694l0;
            }
        } else {
            this.f9709t = this.f9685h.centerX() - (this.f9694l0 / 2.0f);
        }
        i(0.0f, z6);
        StaticLayout staticLayout2 = this.f9692k0;
        if (staticLayout2 != null) {
            f6 = staticLayout2.getHeight();
        } else {
            f6 = 0.0f;
        }
        StaticLayout staticLayout3 = this.f9692k0;
        if (staticLayout3 != null && this.f9702p0 > 1) {
            f7 = staticLayout3.getWidth();
        } else {
            CharSequence charSequence3 = this.H;
            if (charSequence3 != null) {
                f7 = I(this.V, charSequence3);
            }
        }
        StaticLayout staticLayout4 = this.f9692k0;
        if (staticLayout4 != null) {
            i6 = staticLayout4.getLineCount();
        } else {
            i6 = 0;
        }
        this.f9701p = i6;
        int b8 = androidx.core.view.e.b(this.f9689j, this.I ? 1 : 0);
        int i9 = b8 & 112;
        if (i9 != 48) {
            if (i9 != 80) {
                this.f9703q = this.f9683g.centerY() - (f6 / 2.0f);
            } else {
                this.f9703q = (this.f9683g.bottom - f6) + this.V.descent();
            }
        } else {
            this.f9703q = this.f9683g.top;
        }
        int i10 = b8 & 8388615;
        if (i10 != 1) {
            if (i10 != 5) {
                this.f9707s = this.f9683g.left;
            } else {
                this.f9707s = this.f9683g.right - f7;
            }
        } else {
            this.f9707s = this.f9683g.centerX() - (f7 / 2.0f);
        }
        j();
        d0(this.f9673b);
    }

    private boolean b0(Typeface typeface) {
        CancelableFontCallback cancelableFontCallback = this.D;
        if (cancelableFontCallback != null) {
            cancelableFontCallback.c();
        }
        if (this.B != typeface) {
            this.B = typeface;
            Typeface b7 = e3.g.b(this.f9671a.getContext().getResources().getConfiguration(), typeface);
            this.A = b7;
            if (b7 == null) {
                b7 = this.B;
            }
            this.f9716z = b7;
            return true;
        }
        return false;
    }

    private void c() {
        g(this.f9673b);
    }

    private float d(float f6) {
        float f7 = this.f9679e;
        if (f6 <= f7) {
            return u2.a.b(1.0f, 0.0f, this.f9677d, f7, f6);
        }
        return u2.a.b(0.0f, 1.0f, f7, 1.0f, f6);
    }

    private void d0(float f6) {
        boolean z6;
        h(f6);
        if (f9669u0 && this.N != 1.0f) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.K = z6;
        if (z6) {
            n();
        }
        ViewCompat.g0(this.f9671a);
    }

    private float e() {
        float f6 = this.f9677d;
        return f6 + ((1.0f - f6) * 0.5f);
    }

    private boolean f(CharSequence charSequence) {
        boolean D = D();
        if (this.J) {
            return F(charSequence, D);
        }
        return D;
    }

    private void g(float f6) {
        float f7;
        B(f6);
        if (this.f9675c) {
            if (f6 < this.f9679e) {
                this.f9711u = this.f9707s;
                this.f9712v = this.f9703q;
                d0(0.0f);
                f7 = 0.0f;
            } else {
                this.f9711u = this.f9709t;
                this.f9712v = this.f9705r - Math.max(0, this.f9681f);
                d0(1.0f);
                f7 = 1.0f;
            }
        } else {
            this.f9711u = G(this.f9707s, this.f9709t, f6, this.X);
            this.f9712v = G(this.f9703q, this.f9705r, f6, this.X);
            d0(f6);
            f7 = f6;
        }
        TimeInterpolator timeInterpolator = u2.a.f15238b;
        Q(1.0f - G(0.0f, 1.0f, 1.0f - f6, timeInterpolator));
        Y(G(1.0f, 0.0f, f6, timeInterpolator));
        if (this.f9699o != this.f9697n) {
            this.V.setColor(a(v(), t(), f7));
        } else {
            this.V.setColor(t());
        }
        float f8 = this.f9686h0;
        float f9 = this.f9688i0;
        if (f8 != f9) {
            this.V.setLetterSpacing(G(f9, f8, f6, timeInterpolator));
        } else {
            this.V.setLetterSpacing(f8);
        }
        this.P = G(this.f9678d0, this.Z, f6, null);
        this.Q = G(this.f9680e0, this.f9672a0, f6, null);
        this.R = G(this.f9682f0, this.f9674b0, f6, null);
        int a7 = a(u(this.f9684g0), u(this.f9676c0), f6);
        this.S = a7;
        this.V.setShadowLayer(this.P, this.Q, this.R, a7);
        if (this.f9675c) {
            this.V.setAlpha((int) (d(f6) * this.V.getAlpha()));
        }
        ViewCompat.g0(this.f9671a);
    }

    private void h(float f6) {
        i(f6, false);
    }

    private void i(float f6, boolean z6) {
        float f7;
        float f8;
        Typeface typeface;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        if (this.G != null) {
            float width = this.f9685h.width();
            float width2 = this.f9683g.width();
            if (C(f6, 1.0f)) {
                f7 = this.f9695m;
                f8 = this.f9686h0;
                this.N = 1.0f;
                typeface = this.f9713w;
            } else {
                float f9 = this.f9693l;
                float f10 = this.f9688i0;
                Typeface typeface2 = this.f9716z;
                if (C(f6, 0.0f)) {
                    this.N = 1.0f;
                } else {
                    this.N = G(this.f9693l, this.f9695m, f6, this.Y) / this.f9693l;
                }
                float f11 = this.f9695m / this.f9693l;
                float f12 = width2 * f11;
                if (z6 || f12 <= width) {
                    width = width2;
                } else {
                    width = Math.min(width / f11, width2);
                }
                f7 = f9;
                f8 = f10;
                typeface = typeface2;
            }
            int i6 = 1;
            boolean z12 = false;
            if (width > 0.0f) {
                if (this.O != f7) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (this.f9690j0 != f8) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (this.C != typeface) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (this.f9692k0 != null && width != r8.getWidth()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z7 && !z8 && !z10 && !z9 && !this.U) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                this.O = f7;
                this.f9690j0 = f8;
                this.C = typeface;
                this.U = false;
                TextPaint textPaint = this.V;
                if (this.N != 1.0f) {
                    z12 = true;
                }
                textPaint.setLinearText(z12);
                z12 = z11;
            }
            if (this.H != null && !z12) {
                return;
            }
            this.V.setTextSize(this.O);
            this.V.setTypeface(this.C);
            this.V.setLetterSpacing(this.f9690j0);
            this.I = f(this.G);
            if (j0()) {
                i6 = this.f9702p0;
            }
            StaticLayout k6 = k(i6, width, this.I);
            this.f9692k0 = k6;
            this.H = k6.getText();
        }
    }

    private void j() {
        Bitmap bitmap = this.L;
        if (bitmap != null) {
            bitmap.recycle();
            this.L = null;
        }
    }

    private boolean j0() {
        if (this.f9702p0 > 1) {
            if ((!this.I || this.f9675c) && !this.K) {
                return true;
            }
            return false;
        }
        return false;
    }

    private StaticLayout k(int i6, float f6, boolean z6) {
        Layout.Alignment y6;
        if (i6 == 1) {
            y6 = Layout.Alignment.ALIGN_NORMAL;
        } else {
            y6 = y();
        }
        return (StaticLayout) androidx.core.util.f.f(k.b(this.G, this.V, (int) f6).d(this.F).g(z6).c(y6).f(false).i(i6).h(this.f9704q0, this.f9706r0).e(this.f9708s0).j(this.f9710t0).a());
    }

    private void m(Canvas canvas, float f6, float f7) {
        int alpha = this.V.getAlpha();
        canvas.translate(f6, f7);
        float f8 = alpha;
        this.V.setAlpha((int) (this.f9698n0 * f8));
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 31) {
            TextPaint textPaint = this.V;
            textPaint.setShadowLayer(this.P, this.Q, this.R, com.google.android.material.color.a.a(this.S, textPaint.getAlpha()));
        }
        this.f9692k0.draw(canvas);
        this.V.setAlpha((int) (this.f9696m0 * f8));
        if (i6 >= 31) {
            TextPaint textPaint2 = this.V;
            textPaint2.setShadowLayer(this.P, this.Q, this.R, com.google.android.material.color.a.a(this.S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f9692k0.getLineBaseline(0);
        CharSequence charSequence = this.f9700o0;
        float f9 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f9, this.V);
        if (i6 >= 31) {
            this.V.setShadowLayer(this.P, this.Q, this.R, this.S);
        }
        if (!this.f9675c) {
            String trim = this.f9700o0.toString().trim();
            if (trim.endsWith("…")) {
                trim = trim.substring(0, trim.length() - 1);
            }
            String str = trim;
            this.V.setAlpha(alpha);
            canvas.drawText(str, 0, Math.min(this.f9692k0.getLineEnd(0), str.length()), 0.0f, f9, (Paint) this.V);
        }
    }

    private void n() {
        if (this.L == null && !this.f9683g.isEmpty() && !TextUtils.isEmpty(this.H)) {
            g(0.0f);
            int width = this.f9692k0.getWidth();
            int height = this.f9692k0.getHeight();
            if (width > 0 && height > 0) {
                this.L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                this.f9692k0.draw(new Canvas(this.L));
                if (this.M == null) {
                    this.M = new Paint(3);
                }
            }
        }
    }

    private float r(int i6, int i7) {
        if (i7 != 17 && (i7 & 7) != 1) {
            if ((i7 & 8388613) != 8388613 && (i7 & 5) != 5) {
                if (this.I) {
                    return this.f9685h.right - this.f9694l0;
                }
                return this.f9685h.left;
            }
            if (this.I) {
                return this.f9685h.left;
            }
            return this.f9685h.right - this.f9694l0;
        }
        return (i6 / 2.0f) - (this.f9694l0 / 2.0f);
    }

    private float s(RectF rectF, int i6, int i7) {
        if (i7 != 17 && (i7 & 7) != 1) {
            if ((i7 & 8388613) != 8388613 && (i7 & 5) != 5) {
                if (this.I) {
                    return this.f9685h.right;
                }
                return rectF.left + this.f9694l0;
            }
            if (this.I) {
                return rectF.left + this.f9694l0;
            }
            return this.f9685h.right;
        }
        return (i6 / 2.0f) + (this.f9694l0 / 2.0f);
    }

    private int u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.T;
        if (iArr != null) {
            return colorStateList.getColorForState(iArr, 0);
        }
        return colorStateList.getDefaultColor();
    }

    private int v() {
        return u(this.f9697n);
    }

    private Layout.Alignment y() {
        int b7 = androidx.core.view.e.b(this.f9689j, this.I ? 1 : 0) & 7;
        if (b7 != 1) {
            if (b7 != 5) {
                if (this.I) {
                    return Layout.Alignment.ALIGN_OPPOSITE;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            }
            if (this.I) {
                return Layout.Alignment.ALIGN_NORMAL;
            }
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private void z(TextPaint textPaint) {
        textPaint.setTextSize(this.f9695m);
        textPaint.setTypeface(this.f9713w);
        textPaint.setLetterSpacing(this.f9686h0);
    }

    public final boolean E() {
        ColorStateList colorStateList = this.f9699o;
        if (colorStateList == null || !colorStateList.isStateful()) {
            ColorStateList colorStateList2 = this.f9697n;
            if (colorStateList2 != null && colorStateList2.isStateful()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void H(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f9715y;
            if (typeface != null) {
                this.f9714x = e3.g.b(configuration, typeface);
            }
            Typeface typeface2 = this.B;
            if (typeface2 != null) {
                this.A = e3.g.b(configuration, typeface2);
            }
            Typeface typeface3 = this.f9714x;
            if (typeface3 == null) {
                typeface3 = this.f9715y;
            }
            this.f9713w = typeface3;
            Typeface typeface4 = this.A;
            if (typeface4 == null) {
                typeface4 = this.B;
            }
            this.f9716z = typeface4;
            K(true);
        }
    }

    public void J() {
        K(false);
    }

    public void K(boolean z6) {
        if ((this.f9671a.getHeight() > 0 && this.f9671a.getWidth() > 0) || z6) {
            b(z6);
            c();
        }
    }

    public void M(ColorStateList colorStateList) {
        if (this.f9699o == colorStateList && this.f9697n == colorStateList) {
            return;
        }
        this.f9699o = colorStateList;
        this.f9697n = colorStateList;
        J();
    }

    public void N(int i6, int i7, int i8, int i9) {
        if (!L(this.f9685h, i6, i7, i8, i9)) {
            this.f9685h.set(i6, i7, i8, i9);
            this.U = true;
        }
    }

    public void O(Rect rect) {
        N(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void P(int i6) {
        e3.c cVar = new e3.c(this.f9671a.getContext(), i6);
        if (cVar.i() != null) {
            this.f9699o = cVar.i();
        }
        if (cVar.j() != 0.0f) {
            this.f9695m = cVar.j();
        }
        ColorStateList colorStateList = cVar.f11706c;
        if (colorStateList != null) {
            this.f9676c0 = colorStateList;
        }
        this.f9672a0 = cVar.f11711h;
        this.f9674b0 = cVar.f11712i;
        this.Z = cVar.f11713j;
        this.f9686h0 = cVar.f11715l;
        CancelableFontCallback cancelableFontCallback = this.E;
        if (cancelableFontCallback != null) {
            cancelableFontCallback.c();
        }
        this.E = new CancelableFontCallback(new C0096a(), cVar.e());
        cVar.h(this.f9671a.getContext(), this.E);
        J();
    }

    public void R(ColorStateList colorStateList) {
        if (this.f9699o != colorStateList) {
            this.f9699o = colorStateList;
            J();
        }
    }

    public void S(int i6) {
        if (this.f9691k != i6) {
            this.f9691k = i6;
            J();
        }
    }

    public void T(Typeface typeface) {
        if (U(typeface)) {
            J();
        }
    }

    public void V(int i6, int i7, int i8, int i9) {
        if (!L(this.f9683g, i6, i7, i8, i9)) {
            this.f9683g.set(i6, i7, i8, i9);
            this.U = true;
        }
    }

    public void W(Rect rect) {
        V(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void X(float f6) {
        if (this.f9688i0 != f6) {
            this.f9688i0 = f6;
            J();
        }
    }

    public void Z(int i6) {
        if (this.f9689j != i6) {
            this.f9689j = i6;
            J();
        }
    }

    public void a0(float f6) {
        if (this.f9693l != f6) {
            this.f9693l = f6;
            J();
        }
    }

    public void c0(float f6) {
        float a7 = q.a.a(f6, 0.0f, 1.0f);
        if (a7 != this.f9673b) {
            this.f9673b = a7;
            c();
        }
    }

    public void e0(TimeInterpolator timeInterpolator) {
        this.X = timeInterpolator;
        J();
    }

    public final boolean f0(int[] iArr) {
        this.T = iArr;
        if (E()) {
            J();
            return true;
        }
        return false;
    }

    public void g0(CharSequence charSequence) {
        if (charSequence != null && TextUtils.equals(this.G, charSequence)) {
            return;
        }
        this.G = charSequence;
        this.H = null;
        j();
        J();
    }

    public void h0(TimeInterpolator timeInterpolator) {
        this.Y = timeInterpolator;
        J();
    }

    public void i0(Typeface typeface) {
        boolean U = U(typeface);
        boolean b02 = b0(typeface);
        if (!U && !b02) {
            return;
        }
        J();
    }

    public void l(Canvas canvas) {
        boolean z6;
        int save = canvas.save();
        if (this.H != null && this.f9687i.width() > 0.0f && this.f9687i.height() > 0.0f) {
            this.V.setTextSize(this.O);
            float f6 = this.f9711u;
            float f7 = this.f9712v;
            if (this.K && this.L != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            float f8 = this.N;
            if (f8 != 1.0f && !this.f9675c) {
                canvas.scale(f8, f8, f6, f7);
            }
            if (z6) {
                canvas.drawBitmap(this.L, f6, f7, this.M);
                canvas.restoreToCount(save);
                return;
            }
            if (j0() && (!this.f9675c || this.f9673b > this.f9679e)) {
                m(canvas, this.f9711u - this.f9692k0.getLineStart(0), f7);
            } else {
                canvas.translate(f6, f7);
                this.f9692k0.draw(canvas);
            }
            canvas.restoreToCount(save);
        }
    }

    public void o(RectF rectF, int i6, int i7) {
        this.I = f(this.G);
        rectF.left = Math.max(r(i6, i7), this.f9685h.left);
        rectF.top = this.f9685h.top;
        rectF.right = Math.min(s(rectF, i6, i7), this.f9685h.right);
        rectF.bottom = this.f9685h.top + q();
    }

    public ColorStateList p() {
        return this.f9699o;
    }

    public float q() {
        z(this.W);
        return -this.W.ascent();
    }

    public int t() {
        return u(this.f9699o);
    }

    public float w() {
        A(this.W);
        return -this.W.ascent();
    }

    public float x() {
        return this.f9673b;
    }
}
