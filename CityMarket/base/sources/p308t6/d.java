package p308t6;

import C0.h;
import E0.L;
import E0.V;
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
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;
import p022b6.b;
import p371x6.a;
import p371x6.g;

/* JADX INFO: compiled from: CollapsingTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public CharSequence f36063A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public CharSequence f36064B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f36065C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Bitmap f36067E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f36068F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public float f36069G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f36070H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public float f36071I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public float f36072J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f36073K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int[] f36074L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f36075M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    @NonNull
    public final TextPaint f36076N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    @NonNull
    public final TextPaint f36077O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public LinearInterpolator f36078P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public LinearInterpolator f36079Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public float f36080R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public float f36081S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f36082T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public ColorStateList f36083U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f36084V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f36085W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f36086X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public StaticLayout f36087Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public float f36088Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f36089a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f36090a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f36091b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f36092b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Rect f36093c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public CharSequence f36094c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Rect f36095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RectF f36097e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f36104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f36105k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f36106l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f36107m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f36108n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f36109o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f36110p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f36111q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Typeface f36112r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Typeface f36113s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Typeface f36114t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Typeface f36115u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Typeface f36116v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Typeface f36117w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Typeface f36118x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public a f36119y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36099f = 16;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36101g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f36102h = 15.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f36103i = 15.0f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextUtils.TruncateAt f36120z = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final boolean f36066D = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f36096d0 = 1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final float f36098e0 = 1.0f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f36100f0 = 1;

    public d(View view) {
        this.f36089a = view;
        TextPaint textPaint = new TextPaint(129);
        this.f36076N = textPaint;
        this.f36077O = new TextPaint(textPaint);
        this.f36095d = new Rect();
        this.f36093c = new Rect();
        this.f36097e = new RectF();
        g(view.getContext().getResources().getConfiguration());
    }

    public static int a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i11) * f10) + (Color.alpha(i10) * f11)), Math.round((Color.red(i11) * f10) + (Color.red(i10) * f11)), Math.round((Color.green(i11) * f10) + (Color.green(i10) * f11)), Math.round((Color.blue(i11) * f10) + (Color.blue(i10) * f11)));
    }

    public static float f(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return b.a(f10, f11, f12);
    }

    public final boolean b(@NonNull CharSequence charSequence) {
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        boolean z10 = this.f36089a.getLayoutDirection() == 1;
        if (this.f36066D) {
            return (z10 ? h.f940d : h.f939c).b(charSequence.length(), charSequence);
        }
        return z10;
    }

    public final void c(float f10, boolean z10) {
        float f11;
        float f12;
        Typeface typeface;
        boolean z11;
        StaticLayout staticLayoutA;
        Layout.Alignment alignment;
        if (this.f36063A == null) {
            return;
        }
        float fWidth = this.f36095d.width();
        float fWidth2 = this.f36093c.width();
        if (Math.abs(f10 - 1.0f) < 1.0E-5f) {
            f11 = this.f36103i;
            f12 = this.f36084V;
            this.f36068F = 1.0f;
            typeface = this.f36112r;
        } else {
            float f13 = this.f36102h;
            float f14 = this.f36085W;
            Typeface typeface2 = this.f36115u;
            if (Math.abs(f10 - 0.0f) < 1.0E-5f) {
                this.f36068F = 1.0f;
            } else {
                this.f36068F = f(this.f36102h, this.f36103i, f10, this.f36079Q) / this.f36102h;
            }
            float f15 = this.f36103i / this.f36102h;
            fWidth = (z10 || fWidth2 * f15 <= fWidth) ? fWidth2 : Math.min(fWidth / f15, fWidth2);
            f11 = f13;
            f12 = f14;
            typeface = typeface2;
        }
        TextPaint textPaint = this.f36076N;
        if (fWidth > 0.0f) {
            boolean z12 = this.f36069G != f11;
            boolean z13 = this.f36086X != f12;
            boolean z14 = this.f36118x != typeface;
            StaticLayout staticLayout = this.f36087Y;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || this.f36075M;
            this.f36069G = f11;
            this.f36086X = f12;
            this.f36118x = typeface;
            this.f36075M = false;
            textPaint.setLinearText(this.f36068F != 1.0f);
            z11 = z15;
        } else {
            z11 = false;
        }
        if (this.f36064B == null || z11) {
            textPaint.setTextSize(this.f36069G);
            textPaint.setTypeface(this.f36118x);
            textPaint.setLetterSpacing(this.f36086X);
            boolean zB = b(this.f36063A);
            this.f36065C = zB;
            int i10 = this.f36096d0;
            if (i10 <= 1 || zB) {
                i10 = 1;
            }
            try {
                if (i10 == 1) {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                } else {
                    int absoluteGravity = Gravity.getAbsoluteGravity(this.f36099f, zB ? 1 : 0) & 7;
                    if (absoluteGravity == 1) {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    } else if (absoluteGravity != 5) {
                        alignment = this.f36065C ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                    } else {
                        alignment = this.f36065C ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                    }
                }
                p pVarB = p.b(this.f36063A, textPaint, (int) fWidth);
                pVarB.f36161k = this.f36120z;
                pVarB.f36160j = zB;
                pVarB.f36155e = alignment;
                pVarB.f36159i = false;
                pVarB.f36156f = i10;
                pVarB.f36157g = this.f36098e0;
                pVarB.f36158h = this.f36100f0;
                staticLayoutA = pVarB.a();
            } catch (p.a e10) {
                Log.e("CollapsingTextHelper", e10.getCause().getMessage(), e10);
                staticLayoutA = null;
            }
            staticLayoutA.getClass();
            this.f36087Y = staticLayoutA;
            this.f36064B = staticLayoutA.getText();
        }
    }

    public final float d() {
        TextPaint textPaint = this.f36077O;
        textPaint.setTextSize(this.f36103i);
        textPaint.setTypeface(this.f36112r);
        textPaint.setLetterSpacing(this.f36084V);
        return -textPaint.ascent();
    }

    public final int e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f36074L;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void g(@NonNull Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f36114t;
            if (typeface != null) {
                this.f36113s = g.a(configuration, typeface);
            }
            Typeface typeface2 = this.f36117w;
            if (typeface2 != null) {
                this.f36116v = g.a(configuration, typeface2);
            }
            Typeface typeface3 = this.f36113s;
            if (typeface3 == null) {
                typeface3 = this.f36114t;
            }
            this.f36112r = typeface3;
            Typeface typeface4 = this.f36116v;
            if (typeface4 == null) {
                typeface4 = this.f36117w;
            }
            this.f36115u = typeface4;
            h(true);
        }
    }

    public final void h(boolean z10) {
        float fMeasureText;
        StaticLayout staticLayout;
        View view = this.f36089a;
        if ((view.getHeight() <= 0 || view.getWidth() <= 0) && !z10) {
            return;
        }
        c(1.0f, z10);
        CharSequence charSequence = this.f36064B;
        TextPaint textPaint = this.f36076N;
        if (charSequence != null && (staticLayout = this.f36087Y) != null) {
            this.f36094c0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), this.f36120z);
        }
        CharSequence charSequence2 = this.f36094c0;
        if (charSequence2 != null) {
            this.f36088Z = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f36088Z = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f36101g, this.f36065C ? 1 : 0);
        int i10 = absoluteGravity & 112;
        Rect rect = this.f36095d;
        if (i10 == 48) {
            this.f36107m = rect.top;
        } else if (i10 != 80) {
            this.f36107m = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.f36107m = textPaint.ascent() + rect.bottom;
        }
        int i11 = absoluteGravity & 8388615;
        if (i11 == 1) {
            this.f36109o = rect.centerX() - (this.f36088Z / 2.0f);
        } else if (i11 != 5) {
            this.f36109o = rect.left;
        } else {
            this.f36109o = rect.right - this.f36088Z;
        }
        c(0.0f, z10);
        StaticLayout staticLayout2 = this.f36087Y;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.f36087Y;
        if (staticLayout3 == null || this.f36096d0 <= 1) {
            CharSequence charSequence3 = this.f36064B;
            fMeasureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            fMeasureText = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.f36087Y;
        if (staticLayout4 != null) {
            staticLayout4.getLineCount();
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f36099f, this.f36065C ? 1 : 0);
        int i12 = absoluteGravity2 & 112;
        Rect rect2 = this.f36093c;
        if (i12 == 48) {
            this.f36106l = rect2.top;
        } else if (i12 != 80) {
            this.f36106l = rect2.centerY() - (height / 2.0f);
        } else {
            this.f36106l = textPaint.descent() + (rect2.bottom - height);
        }
        int i13 = absoluteGravity2 & 8388615;
        if (i13 == 1) {
            this.f36108n = rect2.centerX() - (fMeasureText / 2.0f);
        } else if (i13 != 5) {
            this.f36108n = rect2.left;
        } else {
            this.f36108n = rect2.right - fMeasureText;
        }
        Bitmap bitmap = this.f36067E;
        if (bitmap != null) {
            bitmap.recycle();
            this.f36067E = null;
        }
        l(this.f36091b);
        float f10 = this.f36091b;
        float f11 = f(rect2.left, rect.left, f10, this.f36078P);
        RectF rectF = this.f36097e;
        rectF.left = f11;
        rectF.top = f(this.f36106l, this.f36107m, f10, this.f36078P);
        rectF.right = f(rect2.right, rect.right, f10, this.f36078P);
        rectF.bottom = f(rect2.bottom, rect.bottom, f10, this.f36078P);
        this.f36110p = f(this.f36108n, this.f36109o, f10, this.f36078P);
        this.f36111q = f(this.f36106l, this.f36107m, f10, this.f36078P);
        l(f10);
        p001a1.b bVar = b.f16264b;
        this.f36090a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f10, bVar);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        view.postInvalidateOnAnimation();
        this.f36092b0 = f(1.0f, 0.0f, f10, bVar);
        view.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.f36105k;
        ColorStateList colorStateList2 = this.f36104j;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(a(e(colorStateList2), e(this.f36105k), f10));
        } else {
            textPaint.setColor(e(colorStateList));
        }
        float f12 = this.f36084V;
        float f13 = this.f36085W;
        if (f12 != f13) {
            textPaint.setLetterSpacing(f(f13, f12, f10, bVar));
        } else {
            textPaint.setLetterSpacing(f12);
        }
        this.f36070H = b.a(0.0f, this.f36080R, f10);
        this.f36071I = b.a(0.0f, this.f36081S, f10);
        this.f36072J = b.a(0.0f, this.f36082T, f10);
        int iA = a(0, e(this.f36083U), f10);
        this.f36073K = iA;
        textPaint.setShadowLayer(this.f36070H, this.f36071I, this.f36072J, iA);
        view.postInvalidateOnAnimation();
    }

    public final void i(ColorStateList colorStateList) {
        if (this.f36105k == colorStateList && this.f36104j == colorStateList) {
            return;
        }
        this.f36105k = colorStateList;
        this.f36104j = colorStateList;
        h(false);
    }

    public final boolean j(Typeface typeface) {
        a aVar = this.f36119y;
        if (aVar != null) {
            aVar.f37359c = true;
        }
        if (this.f36114t == typeface) {
            return false;
        }
        this.f36114t = typeface;
        Typeface typefaceA = g.a(this.f36089a.getContext().getResources().getConfiguration(), typeface);
        this.f36113s = typefaceA;
        if (typefaceA == null) {
            typefaceA = this.f36114t;
        }
        this.f36112r = typefaceA;
        return true;
    }

    public final void k(float f10) {
        float fA = p397z0.a.a(f10, 0.0f, 1.0f);
        if (fA != this.f36091b) {
            this.f36091b = fA;
            Rect rect = this.f36093c;
            float f11 = rect.left;
            Rect rect2 = this.f36095d;
            float f12 = f(f11, rect2.left, fA, this.f36078P);
            RectF rectF = this.f36097e;
            rectF.left = f12;
            rectF.top = f(this.f36106l, this.f36107m, fA, this.f36078P);
            rectF.right = f(rect.right, rect2.right, fA, this.f36078P);
            rectF.bottom = f(rect.bottom, rect2.bottom, fA, this.f36078P);
            this.f36110p = f(this.f36108n, this.f36109o, fA, this.f36078P);
            this.f36111q = f(this.f36106l, this.f36107m, fA, this.f36078P);
            l(fA);
            p001a1.b bVar = b.f16264b;
            this.f36090a0 = 1.0f - f(0.0f, 1.0f, 1.0f - fA, bVar);
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            View view = this.f36089a;
            view.postInvalidateOnAnimation();
            this.f36092b0 = f(1.0f, 0.0f, fA, bVar);
            view.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.f36105k;
            ColorStateList colorStateList2 = this.f36104j;
            TextPaint textPaint = this.f36076N;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(e(colorStateList2), e(this.f36105k), fA));
            } else {
                textPaint.setColor(e(colorStateList));
            }
            float f13 = this.f36084V;
            float f14 = this.f36085W;
            if (f13 != f14) {
                textPaint.setLetterSpacing(f(f14, f13, fA, bVar));
            } else {
                textPaint.setLetterSpacing(f13);
            }
            this.f36070H = b.a(0.0f, this.f36080R, fA);
            this.f36071I = b.a(0.0f, this.f36081S, fA);
            this.f36072J = b.a(0.0f, this.f36082T, fA);
            int iA = a(0, e(this.f36083U), fA);
            this.f36073K = iA;
            textPaint.setShadowLayer(this.f36070H, this.f36071I, this.f36072J, iA);
            view.postInvalidateOnAnimation();
        }
    }

    public final void l(float f10) {
        c(f10, false);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        this.f36089a.postInvalidateOnAnimation();
    }

    public final void m(Typeface typeface) {
        boolean z10;
        boolean zJ = j(typeface);
        if (this.f36117w != typeface) {
            this.f36117w = typeface;
            Typeface typefaceA = g.a(this.f36089a.getContext().getResources().getConfiguration(), typeface);
            this.f36116v = typefaceA;
            if (typefaceA == null) {
                typefaceA = this.f36117w;
            }
            this.f36115u = typefaceA;
            z10 = true;
        } else {
            z10 = false;
        }
        if (zJ || z10) {
            h(false);
        }
    }
}
