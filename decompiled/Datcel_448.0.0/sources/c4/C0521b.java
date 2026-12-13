package c4;

import U.L;
import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.animation.LinearInterpolator;
import com.google.android.material.textfield.TextInputLayout;
import f4.C0723a;
import java.util.WeakHashMap;
import n0.C1002a;

/* renamed from: c4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0521b {

    /* renamed from: A, reason: collision with root package name */
    public CharSequence f9749A;

    /* renamed from: B, reason: collision with root package name */
    public CharSequence f9750B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f9751C;

    /* renamed from: E, reason: collision with root package name */
    public Bitmap f9753E;

    /* renamed from: F, reason: collision with root package name */
    public float f9754F;

    /* renamed from: G, reason: collision with root package name */
    public float f9755G;

    /* renamed from: H, reason: collision with root package name */
    public float f9756H;

    /* renamed from: I, reason: collision with root package name */
    public float f9757I;

    /* renamed from: J, reason: collision with root package name */
    public float f9758J;

    /* renamed from: K, reason: collision with root package name */
    public int f9759K;

    /* renamed from: L, reason: collision with root package name */
    public int[] f9760L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f9761M;

    /* renamed from: N, reason: collision with root package name */
    public final TextPaint f9762N;

    /* renamed from: O, reason: collision with root package name */
    public final TextPaint f9763O;
    public LinearInterpolator P;

    /* renamed from: Q, reason: collision with root package name */
    public LinearInterpolator f9764Q;

    /* renamed from: R, reason: collision with root package name */
    public float f9765R;

    /* renamed from: S, reason: collision with root package name */
    public float f9766S;

    /* renamed from: T, reason: collision with root package name */
    public float f9767T;

    /* renamed from: U, reason: collision with root package name */
    public ColorStateList f9768U;

    /* renamed from: V, reason: collision with root package name */
    public float f9769V;

    /* renamed from: W, reason: collision with root package name */
    public float f9770W;

    /* renamed from: X, reason: collision with root package name */
    public float f9771X;

    /* renamed from: Y, reason: collision with root package name */
    public StaticLayout f9772Y;

    /* renamed from: Z, reason: collision with root package name */
    public float f9773Z;

    /* renamed from: a, reason: collision with root package name */
    public final TextInputLayout f9774a;

    /* renamed from: a0, reason: collision with root package name */
    public float f9775a0;

    /* renamed from: b, reason: collision with root package name */
    public float f9776b;

    /* renamed from: b0, reason: collision with root package name */
    public float f9777b0;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f9778c;

    /* renamed from: c0, reason: collision with root package name */
    public CharSequence f9779c0;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f9780d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f9781e;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f9788j;

    /* renamed from: k, reason: collision with root package name */
    public ColorStateList f9789k;
    public float l;
    public float m;

    /* renamed from: n, reason: collision with root package name */
    public float f9790n;

    /* renamed from: o, reason: collision with root package name */
    public float f9791o;

    /* renamed from: p, reason: collision with root package name */
    public float f9792p;

    /* renamed from: q, reason: collision with root package name */
    public float f9793q;

    /* renamed from: r, reason: collision with root package name */
    public Typeface f9794r;

    /* renamed from: s, reason: collision with root package name */
    public Typeface f9795s;

    /* renamed from: t, reason: collision with root package name */
    public Typeface f9796t;

    /* renamed from: u, reason: collision with root package name */
    public Typeface f9797u;

    /* renamed from: v, reason: collision with root package name */
    public Typeface f9798v;

    /* renamed from: w, reason: collision with root package name */
    public Typeface f9799w;

    /* renamed from: x, reason: collision with root package name */
    public Typeface f9800x;

    /* renamed from: y, reason: collision with root package name */
    public C0723a f9801y;

    /* renamed from: f, reason: collision with root package name */
    public int f9783f = 16;

    /* renamed from: g, reason: collision with root package name */
    public int f9785g = 16;

    /* renamed from: h, reason: collision with root package name */
    public float f9786h = 15.0f;

    /* renamed from: i, reason: collision with root package name */
    public float f9787i = 15.0f;

    /* renamed from: z, reason: collision with root package name */
    public final TextUtils.TruncateAt f9802z = TextUtils.TruncateAt.END;

    /* renamed from: D, reason: collision with root package name */
    public final boolean f9752D = true;
    public final int d0 = 1;

    /* renamed from: e0, reason: collision with root package name */
    public final float f9782e0 = 1.0f;

    /* renamed from: f0, reason: collision with root package name */
    public final int f9784f0 = 1;

    public C0521b(TextInputLayout textInputLayout) {
        this.f9774a = textInputLayout;
        TextPaint textPaint = new TextPaint(129);
        this.f9762N = textPaint;
        this.f9763O = new TextPaint(textPaint);
        this.f9780d = new Rect();
        this.f9778c = new Rect();
        this.f9781e = new RectF();
        g(textInputLayout.getContext().getResources().getConfiguration());
    }

    public static int a(float f9, int i9, int i10) {
        float f10 = 1.0f - f9;
        return Color.argb(Math.round((Color.alpha(i10) * f9) + (Color.alpha(i9) * f10)), Math.round((Color.red(i10) * f9) + (Color.red(i9) * f10)), Math.round((Color.green(i10) * f9) + (Color.green(i9) * f10)), Math.round((Color.blue(i10) * f9) + (Color.blue(i9) * f10)));
    }

    public static float f(float f9, float f10, float f11, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f11 = timeInterpolator.getInterpolation(f11);
        }
        return P3.a.a(f9, f10, f11);
    }

    public final boolean b(CharSequence charSequence) {
        WeakHashMap weakHashMap = L.f6624a;
        boolean z8 = this.f9774a.getLayoutDirection() == 1;
        if (this.f9752D) {
            return (z8 ? S.g.f5871d : S.g.f5870c).g(charSequence.length(), charSequence);
        }
        return z8;
    }

    public final void c(float f9, boolean z8) {
        float f10;
        float f11;
        Typeface typeface;
        boolean z9;
        Layout.Alignment alignment;
        if (this.f9749A == null) {
            return;
        }
        float width = this.f9780d.width();
        float width2 = this.f9778c.width();
        if (Math.abs(f9 - 1.0f) < 1.0E-5f) {
            f10 = this.f9787i;
            f11 = this.f9769V;
            this.f9754F = 1.0f;
            typeface = this.f9794r;
        } else {
            float f12 = this.f9786h;
            float f13 = this.f9770W;
            Typeface typeface2 = this.f9797u;
            if (Math.abs(f9 - 0.0f) < 1.0E-5f) {
                this.f9754F = 1.0f;
            } else {
                this.f9754F = f(this.f9786h, this.f9787i, f9, this.f9764Q) / this.f9786h;
            }
            float f14 = this.f9787i / this.f9786h;
            width = (z8 || width2 * f14 <= width) ? width2 : Math.min(width / f14, width2);
            f10 = f12;
            f11 = f13;
            typeface = typeface2;
        }
        TextPaint textPaint = this.f9762N;
        if (width > 0.0f) {
            boolean z10 = this.f9755G != f10;
            boolean z11 = this.f9771X != f11;
            boolean z12 = this.f9800x != typeface;
            StaticLayout staticLayout = this.f9772Y;
            boolean z13 = z10 || z11 || (staticLayout != null && (width > ((float) staticLayout.getWidth()) ? 1 : (width == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z12 || this.f9761M;
            this.f9755G = f10;
            this.f9771X = f11;
            this.f9800x = typeface;
            this.f9761M = false;
            textPaint.setLinearText(this.f9754F != 1.0f);
            z9 = z13;
        } else {
            z9 = false;
        }
        if (this.f9750B == null || z9) {
            textPaint.setTextSize(this.f9755G);
            textPaint.setTypeface(this.f9800x);
            textPaint.setLetterSpacing(this.f9771X);
            boolean b9 = b(this.f9749A);
            this.f9751C = b9;
            int i9 = this.d0;
            if (i9 <= 1 || b9) {
                i9 = 1;
            }
            if (i9 == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(this.f9783f, b9 ? 1 : 0) & 7;
                alignment = absoluteGravity != 1 ? absoluteGravity != 5 ? this.f9751C ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.f9751C ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
            }
            C0526g c0526g = new C0526g(this.f9749A, textPaint, (int) width);
            c0526g.f9821k = this.f9802z;
            c0526g.f9820j = b9;
            c0526g.f9815e = alignment;
            c0526g.f9819i = false;
            c0526g.f9816f = i9;
            c0526g.f9817g = this.f9782e0;
            c0526g.f9818h = this.f9784f0;
            StaticLayout a2 = c0526g.a();
            a2.getClass();
            this.f9772Y = a2;
            this.f9750B = a2.getText();
        }
    }

    public final float d() {
        TextPaint textPaint = this.f9763O;
        textPaint.setTextSize(this.f9787i);
        textPaint.setTypeface(this.f9794r);
        textPaint.setLetterSpacing(this.f9769V);
        return -textPaint.ascent();
    }

    public final int e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f9760L;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void g(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f9796t;
            if (typeface != null) {
                this.f9795s = P7.i.q(configuration, typeface);
            }
            Typeface typeface2 = this.f9799w;
            if (typeface2 != null) {
                this.f9798v = P7.i.q(configuration, typeface2);
            }
            Typeface typeface3 = this.f9795s;
            if (typeface3 == null) {
                typeface3 = this.f9796t;
            }
            this.f9794r = typeface3;
            Typeface typeface4 = this.f9798v;
            if (typeface4 == null) {
                typeface4 = this.f9799w;
            }
            this.f9797u = typeface4;
            h(true);
        }
    }

    public final void h(boolean z8) {
        float measureText;
        StaticLayout staticLayout;
        TextInputLayout textInputLayout = this.f9774a;
        if ((textInputLayout.getHeight() <= 0 || textInputLayout.getWidth() <= 0) && !z8) {
            return;
        }
        c(1.0f, z8);
        CharSequence charSequence = this.f9750B;
        TextPaint textPaint = this.f9762N;
        if (charSequence != null && (staticLayout = this.f9772Y) != null) {
            this.f9779c0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), this.f9802z);
        }
        CharSequence charSequence2 = this.f9779c0;
        if (charSequence2 != null) {
            this.f9773Z = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f9773Z = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f9785g, this.f9751C ? 1 : 0);
        int i9 = absoluteGravity & 112;
        Rect rect = this.f9780d;
        if (i9 == 48) {
            this.m = rect.top;
        } else if (i9 != 80) {
            this.m = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.m = textPaint.ascent() + rect.bottom;
        }
        int i10 = absoluteGravity & 8388615;
        if (i10 == 1) {
            this.f9791o = rect.centerX() - (this.f9773Z / 2.0f);
        } else if (i10 != 5) {
            this.f9791o = rect.left;
        } else {
            this.f9791o = rect.right - this.f9773Z;
        }
        c(0.0f, z8);
        float height = this.f9772Y != null ? r1.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f9772Y;
        if (staticLayout2 == null || this.d0 <= 1) {
            CharSequence charSequence3 = this.f9750B;
            measureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            measureText = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f9772Y;
        if (staticLayout3 != null) {
            staticLayout3.getLineCount();
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f9783f, this.f9751C ? 1 : 0);
        int i11 = absoluteGravity2 & 112;
        Rect rect2 = this.f9778c;
        if (i11 == 48) {
            this.l = rect2.top;
        } else if (i11 != 80) {
            this.l = rect2.centerY() - (height / 2.0f);
        } else {
            this.l = textPaint.descent() + (rect2.bottom - height);
        }
        int i12 = absoluteGravity2 & 8388615;
        if (i12 == 1) {
            this.f9790n = rect2.centerX() - (measureText / 2.0f);
        } else if (i12 != 5) {
            this.f9790n = rect2.left;
        } else {
            this.f9790n = rect2.right - measureText;
        }
        Bitmap bitmap = this.f9753E;
        if (bitmap != null) {
            bitmap.recycle();
            this.f9753E = null;
        }
        l(this.f9776b);
        float f9 = this.f9776b;
        float f10 = f(rect2.left, rect.left, f9, this.P);
        RectF rectF = this.f9781e;
        rectF.left = f10;
        rectF.top = f(this.l, this.m, f9, this.P);
        rectF.right = f(rect2.right, rect.right, f9, this.P);
        rectF.bottom = f(rect2.bottom, rect.bottom, f9, this.P);
        this.f9792p = f(this.f9790n, this.f9791o, f9, this.P);
        this.f9793q = f(this.l, this.m, f9, this.P);
        l(f9);
        C1002a c1002a = P3.a.f5306b;
        this.f9775a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f9, c1002a);
        WeakHashMap weakHashMap = L.f6624a;
        textInputLayout.postInvalidateOnAnimation();
        this.f9777b0 = f(1.0f, 0.0f, f9, c1002a);
        textInputLayout.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.f9789k;
        ColorStateList colorStateList2 = this.f9788j;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(a(f9, e(colorStateList2), e(this.f9789k)));
        } else {
            textPaint.setColor(e(colorStateList));
        }
        float f11 = this.f9769V;
        float f12 = this.f9770W;
        if (f11 != f12) {
            textPaint.setLetterSpacing(f(f12, f11, f9, c1002a));
        } else {
            textPaint.setLetterSpacing(f11);
        }
        this.f9756H = P3.a.a(0.0f, this.f9765R, f9);
        this.f9757I = P3.a.a(0.0f, this.f9766S, f9);
        this.f9758J = P3.a.a(0.0f, this.f9767T, f9);
        int a2 = a(f9, 0, e(this.f9768U));
        this.f9759K = a2;
        textPaint.setShadowLayer(this.f9756H, this.f9757I, this.f9758J, a2);
        textInputLayout.postInvalidateOnAnimation();
    }

    public final void i(ColorStateList colorStateList) {
        if (this.f9789k == colorStateList && this.f9788j == colorStateList) {
            return;
        }
        this.f9789k = colorStateList;
        this.f9788j = colorStateList;
        h(false);
    }

    public final boolean j(Typeface typeface) {
        C0723a c0723a = this.f9801y;
        if (c0723a != null) {
            c0723a.f11970e = true;
        }
        if (this.f9796t == typeface) {
            return false;
        }
        this.f9796t = typeface;
        Typeface q4 = P7.i.q(this.f9774a.getContext().getResources().getConfiguration(), typeface);
        this.f9795s = q4;
        if (q4 == null) {
            q4 = this.f9796t;
        }
        this.f9794r = q4;
        return true;
    }

    public final void k(float f9) {
        if (f9 < 0.0f) {
            f9 = 0.0f;
        } else if (f9 > 1.0f) {
            f9 = 1.0f;
        }
        if (f9 != this.f9776b) {
            this.f9776b = f9;
            float f10 = this.f9778c.left;
            Rect rect = this.f9780d;
            float f11 = f(f10, rect.left, f9, this.P);
            RectF rectF = this.f9781e;
            rectF.left = f11;
            rectF.top = f(this.l, this.m, f9, this.P);
            rectF.right = f(r1.right, rect.right, f9, this.P);
            rectF.bottom = f(r1.bottom, rect.bottom, f9, this.P);
            this.f9792p = f(this.f9790n, this.f9791o, f9, this.P);
            this.f9793q = f(this.l, this.m, f9, this.P);
            l(f9);
            C1002a c1002a = P3.a.f5306b;
            this.f9775a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f9, c1002a);
            WeakHashMap weakHashMap = L.f6624a;
            TextInputLayout textInputLayout = this.f9774a;
            textInputLayout.postInvalidateOnAnimation();
            this.f9777b0 = f(1.0f, 0.0f, f9, c1002a);
            textInputLayout.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.f9789k;
            ColorStateList colorStateList2 = this.f9788j;
            TextPaint textPaint = this.f9762N;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(f9, e(colorStateList2), e(this.f9789k)));
            } else {
                textPaint.setColor(e(colorStateList));
            }
            float f12 = this.f9769V;
            float f13 = this.f9770W;
            if (f12 != f13) {
                textPaint.setLetterSpacing(f(f13, f12, f9, c1002a));
            } else {
                textPaint.setLetterSpacing(f12);
            }
            this.f9756H = P3.a.a(0.0f, this.f9765R, f9);
            this.f9757I = P3.a.a(0.0f, this.f9766S, f9);
            this.f9758J = P3.a.a(0.0f, this.f9767T, f9);
            int a2 = a(f9, 0, e(this.f9768U));
            this.f9759K = a2;
            textPaint.setShadowLayer(this.f9756H, this.f9757I, this.f9758J, a2);
            textInputLayout.postInvalidateOnAnimation();
        }
    }

    public final void l(float f9) {
        c(f9, false);
        WeakHashMap weakHashMap = L.f6624a;
        this.f9774a.postInvalidateOnAnimation();
    }

    public final void m(Typeface typeface) {
        boolean z8;
        boolean j9 = j(typeface);
        if (this.f9799w != typeface) {
            this.f9799w = typeface;
            Typeface q4 = P7.i.q(this.f9774a.getContext().getResources().getConfiguration(), typeface);
            this.f9798v = q4;
            if (q4 == null) {
                q4 = this.f9799w;
            }
            this.f9797u = q4;
            z8 = true;
        } else {
            z8 = false;
        }
        if (j9 || z8) {
            h(false);
        }
    }
}
