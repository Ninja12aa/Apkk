package com.google.android.material.chip;

import B6.g;
import B6.l;
import android.R;
import android.annotation.TargetApi;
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
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import com.medallia.digital.mobilesdk.C2606t1;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p022b6.i;
import p308t6.q;
import p308t6.s;
import p371x6.c;
import p371x6.d;
import p387y6.b;

/* JADX INFO: compiled from: ChipDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends g implements Drawable.Callback, q.b {

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final int[] f19807G0 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final ShapeDrawable f19808H0 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f19809A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public ColorStateList f19810A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f19811B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    @NonNull
    public WeakReference<InterfaceC0226a> f19812B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ColorStateList f19813C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public TextUtils.TruncateAt f19814C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public float f19815D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public boolean f19816D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public ColorStateList f19817E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f19818E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public CharSequence f19819F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public boolean f19820F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f19821G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Drawable f19822H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public ColorStateList f19823I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public float f19824J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f19825K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f19826L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Drawable f19827M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public RippleDrawable f19828N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public ColorStateList f19829O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public float f19830P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public SpannableStringBuilder f19831Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f19832R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f19833S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Drawable f19834T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public ColorStateList f19835U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public i f19836V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public i f19837W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f19838X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public float f19839Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public float f19840Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f19841a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f19842b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f19843c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f19844d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f19845e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    @NonNull
    public final Context f19846f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Paint f19847g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Paint.FontMetrics f19848h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final RectF f19849i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final PointF f19850j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Path f19851k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    @NonNull
    public final q f19852l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f19853m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f19854n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f19855o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f19856p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f19857q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f19858r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f19859s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f19860t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f19861u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public ColorFilter f19862v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public PorterDuffColorFilter f19863w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public ColorStateList f19864x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f19865y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public PorterDuff.Mode f19866y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f19867z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int[] f19868z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChipDrawable.java */
    public interface InterfaceC0226a {
        void a();
    }

    private a(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f19811B = -1.0f;
        this.f19847g0 = new Paint(1);
        this.f19848h0 = new Paint.FontMetrics();
        this.f19849i0 = new RectF();
        this.f19850j0 = new PointF();
        this.f19851k0 = new Path();
        this.f19861u0 = C2606t1.f25309c;
        this.f19866y0 = PorterDuff.Mode.SRC_IN;
        this.f19812B0 = new WeakReference<>(null);
        k(context);
        this.f19846f0 = context;
        q qVar = new q(this);
        this.f19852l0 = qVar;
        this.f19819F = "";
        qVar.f36162a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f19807G0;
        setState(iArr);
        if (!Arrays.equals(this.f19868z0, iArr)) {
            this.f19868z0 = iArr;
            if (e0()) {
                G(getState(), iArr);
            }
        }
        this.f19816D0 = true;
        int[] iArr2 = b.f37850a;
        f19808H0.setTint(-1);
    }

    @NonNull
    public static a B(@NonNull Context context, AttributeSet attributeSet, int i10) {
        int resourceId;
        a aVar = new a(context, attributeSet, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_Chip_Action);
        TypedArray typedArrayD = s.d(aVar.f19846f0, attributeSet, p006a6.a.f10557g, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        aVar.f19820F0 = typedArrayD.hasValue(37);
        Context context2 = aVar.f19846f0;
        ColorStateList colorStateListA = c.a(context2, typedArrayD, 24);
        if (aVar.f19865y != colorStateListA) {
            aVar.f19865y = colorStateListA;
            aVar.onStateChange(aVar.getState());
        }
        ColorStateList colorStateListA2 = c.a(context2, typedArrayD, 11);
        if (aVar.f19867z != colorStateListA2) {
            aVar.f19867z = colorStateListA2;
            aVar.onStateChange(aVar.getState());
        }
        float dimension = typedArrayD.getDimension(19, 0.0f);
        if (aVar.f19809A != dimension) {
            aVar.f19809A = dimension;
            aVar.invalidateSelf();
            aVar.F();
        }
        if (typedArrayD.hasValue(12)) {
            aVar.L(typedArrayD.getDimension(12, 0.0f));
        }
        aVar.Q(c.a(context2, typedArrayD, 22));
        aVar.R(typedArrayD.getDimension(23, 0.0f));
        aVar.a0(c.a(context2, typedArrayD, 36));
        CharSequence text = typedArrayD.getText(5);
        if (text == null) {
            text = "";
        }
        if (!TextUtils.equals(aVar.f19819F, text)) {
            aVar.f19819F = text;
            aVar.f19852l0.f36165d = true;
            aVar.invalidateSelf();
            aVar.F();
        }
        d dVar = (!typedArrayD.hasValue(0) || (resourceId = typedArrayD.getResourceId(0, 0)) == 0) ? null : new d(context2, resourceId);
        dVar.f37370k = typedArrayD.getDimension(1, dVar.f37370k);
        aVar.b0(dVar);
        int i11 = typedArrayD.getInt(3, 0);
        if (i11 == 1) {
            aVar.f19814C0 = TextUtils.TruncateAt.START;
        } else if (i11 == 2) {
            aVar.f19814C0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i11 == 3) {
            aVar.f19814C0 = TextUtils.TruncateAt.END;
        }
        aVar.P(typedArrayD.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            aVar.P(typedArrayD.getBoolean(15, false));
        }
        aVar.M(c.c(context2, typedArrayD, 14));
        if (typedArrayD.hasValue(17)) {
            aVar.O(c.a(context2, typedArrayD, 17));
        }
        aVar.N(typedArrayD.getDimension(16, -1.0f));
        aVar.X(typedArrayD.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            aVar.X(typedArrayD.getBoolean(26, false));
        }
        aVar.S(c.c(context2, typedArrayD, 25));
        aVar.W(c.a(context2, typedArrayD, 30));
        aVar.U(typedArrayD.getDimension(28, 0.0f));
        aVar.H(typedArrayD.getBoolean(6, false));
        aVar.K(typedArrayD.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            aVar.K(typedArrayD.getBoolean(8, false));
        }
        aVar.I(c.c(context2, typedArrayD, 7));
        if (typedArrayD.hasValue(9)) {
            aVar.J(c.a(context2, typedArrayD, 9));
        }
        aVar.f19836V = i.a(context2, typedArrayD, 39);
        aVar.f19837W = i.a(context2, typedArrayD, 33);
        float dimension2 = typedArrayD.getDimension(21, 0.0f);
        if (aVar.f19838X != dimension2) {
            aVar.f19838X = dimension2;
            aVar.invalidateSelf();
            aVar.F();
        }
        aVar.Z(typedArrayD.getDimension(35, 0.0f));
        aVar.Y(typedArrayD.getDimension(34, 0.0f));
        float dimension3 = typedArrayD.getDimension(41, 0.0f);
        if (aVar.f19841a0 != dimension3) {
            aVar.f19841a0 = dimension3;
            aVar.invalidateSelf();
            aVar.F();
        }
        float dimension4 = typedArrayD.getDimension(40, 0.0f);
        if (aVar.f19842b0 != dimension4) {
            aVar.f19842b0 = dimension4;
            aVar.invalidateSelf();
            aVar.F();
        }
        aVar.V(typedArrayD.getDimension(29, 0.0f));
        aVar.T(typedArrayD.getDimension(27, 0.0f));
        float dimension5 = typedArrayD.getDimension(13, 0.0f);
        if (aVar.f19845e0 != dimension5) {
            aVar.f19845e0 = dimension5;
            aVar.invalidateSelf();
            aVar.F();
        }
        aVar.f19818E0 = typedArrayD.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayD.recycle();
        return aVar;
    }

    public static boolean D(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean E(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static void f0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public final float A() {
        if (e0()) {
            return this.f19843c0 + this.f19830P + this.f19844d0;
        }
        return 0.0f;
    }

    public final float C() {
        return this.f19820F0 ? i() : this.f19811B;
    }

    public final void F() {
        InterfaceC0226a interfaceC0226a = this.f19812B0.get();
        if (interfaceC0226a != null) {
            interfaceC0226a.a();
        }
    }

    public final boolean G(@NonNull int[] iArr, @NonNull int[] iArr2) {
        boolean z10;
        boolean z11;
        ColorStateList colorStateList;
        boolean state = true;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.f19865y;
        int iC = c(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f19853m0) : 0);
        if (this.f19853m0 != iC) {
            this.f19853m0 = iC;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f19867z;
        int iC2 = c(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f19854n0) : 0);
        if (this.f19854n0 != iC2) {
            this.f19854n0 = iC2;
            zOnStateChange = true;
        }
        int iB = p318u0.a.b(iC2, iC);
        if ((this.f19855o0 != iB) | (this.f370a.f396c == null)) {
            this.f19855o0 = iB;
            n(ColorStateList.valueOf(iB));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.f19813C;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f19856p0) : 0;
        if (this.f19856p0 != colorForState) {
            this.f19856p0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f19810A0 == null || !b.b(iArr)) ? 0 : this.f19810A0.getColorForState(iArr, this.f19857q0);
        if (this.f19857q0 != colorForState2) {
            this.f19857q0 = colorForState2;
        }
        d dVar = this.f19852l0.f36167f;
        int colorForState3 = (dVar == null || (colorStateList = dVar.f37369j) == null) ? 0 : colorStateList.getColorForState(iArr, this.f19858r0);
        if (this.f19858r0 != colorForState3) {
            this.f19858r0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 != null) {
            int length = state2.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    if (state2[i10] != 16842912) {
                        i10++;
                    } else if (this.f19832R) {
                        z10 = true;
                        break;
                    }
                }
                z10 = false;
                break;
            }
        } else {
            z10 = false;
            break;
        }
        if (this.f19859s0 == z10 || this.f19834T == null) {
            z11 = false;
        } else {
            float fZ = z();
            this.f19859s0 = z10;
            if (fZ != z()) {
                zOnStateChange = true;
                z11 = true;
            } else {
                zOnStateChange = true;
                z11 = false;
            }
        }
        ColorStateList colorStateList5 = this.f19864x0;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.f19860t0) : 0;
        if (this.f19860t0 != colorForState4) {
            this.f19860t0 = colorForState4;
            ColorStateList colorStateList6 = this.f19864x0;
            PorterDuff.Mode mode = this.f19866y0;
            this.f19863w0 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (E(this.f19822H)) {
            state |= this.f19822H.setState(iArr);
        }
        if (E(this.f19834T)) {
            state |= this.f19834T.setState(iArr);
        }
        if (E(this.f19827M)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f19827M.setState(iArr3);
        }
        int[] iArr4 = b.f37850a;
        if (E(this.f19828N)) {
            state |= this.f19828N.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z11) {
            F();
        }
        return state;
    }

    public final void H(boolean z10) {
        if (this.f19832R != z10) {
            this.f19832R = z10;
            float fZ = z();
            if (!z10 && this.f19859s0) {
                this.f19859s0 = false;
            }
            float fZ2 = z();
            invalidateSelf();
            if (fZ != fZ2) {
                F();
            }
        }
    }

    public final void I(Drawable drawable) {
        if (this.f19834T != drawable) {
            float fZ = z();
            this.f19834T = drawable;
            float fZ2 = z();
            f0(this.f19834T);
            x(this.f19834T);
            invalidateSelf();
            if (fZ != fZ2) {
                F();
            }
        }
    }

    public final void J(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f19835U != colorStateList) {
            this.f19835U = colorStateList;
            if (this.f19833S && (drawable = this.f19834T) != null && this.f19832R) {
                p334v0.a.C0478a.h(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void K(boolean z10) {
        if (this.f19833S != z10) {
            boolean zC0 = c0();
            this.f19833S = z10;
            boolean zC1 = c0();
            if (zC0 != zC1) {
                if (zC1) {
                    x(this.f19834T);
                } else {
                    f0(this.f19834T);
                }
                invalidateSelf();
                F();
            }
        }
    }

    @Deprecated
    public final void L(float f10) {
        if (this.f19811B != f10) {
            this.f19811B = f10;
            l lVar = this.f370a.f394a;
            lVar.getClass();
            l.b bVar = new l.b(lVar);
            bVar.e(f10);
            bVar.f(f10);
            bVar.d(f10);
            bVar.c(f10);
            setShapeAppearanceModel(bVar.a());
        }
    }

    public final void M(Drawable drawable) {
        Drawable drawable2 = this.f19822H;
        Drawable drawableB = drawable2 != null ? p334v0.a.b(drawable2) : null;
        if (drawableB != drawable) {
            float fZ = z();
            this.f19822H = drawable != null ? drawable.mutate() : null;
            float fZ2 = z();
            f0(drawableB);
            if (d0()) {
                x(this.f19822H);
            }
            invalidateSelf();
            if (fZ != fZ2) {
                F();
            }
        }
    }

    public final void N(float f10) {
        if (this.f19824J != f10) {
            float fZ = z();
            this.f19824J = f10;
            float fZ2 = z();
            invalidateSelf();
            if (fZ != fZ2) {
                F();
            }
        }
    }

    public final void O(ColorStateList colorStateList) {
        this.f19825K = true;
        if (this.f19823I != colorStateList) {
            this.f19823I = colorStateList;
            if (d0()) {
                p334v0.a.C0478a.h(this.f19822H, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void P(boolean z10) {
        if (this.f19821G != z10) {
            boolean zD0 = d0();
            this.f19821G = z10;
            boolean zD1 = d0();
            if (zD0 != zD1) {
                if (zD1) {
                    x(this.f19822H);
                } else {
                    f0(this.f19822H);
                }
                invalidateSelf();
                F();
            }
        }
    }

    public final void Q(ColorStateList colorStateList) {
        if (this.f19813C != colorStateList) {
            this.f19813C = colorStateList;
            if (this.f19820F0) {
                t(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void R(float f10) {
        if (this.f19815D != f10) {
            this.f19815D = f10;
            this.f19847g0.setStrokeWidth(f10);
            if (this.f19820F0) {
                this.f370a.f403j = f10;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    public final void S(Drawable drawable) {
        Drawable drawable2 = this.f19827M;
        Drawable drawableB = drawable2 != null ? p334v0.a.b(drawable2) : null;
        if (drawableB != drawable) {
            float fA = A();
            this.f19827M = drawable != null ? drawable.mutate() : null;
            int[] iArr = b.f37850a;
            this.f19828N = new RippleDrawable(b.a(this.f19817E), this.f19827M, f19808H0);
            float fA2 = A();
            f0(drawableB);
            if (e0()) {
                x(this.f19827M);
            }
            invalidateSelf();
            if (fA != fA2) {
                F();
            }
        }
    }

    public final void T(float f10) {
        if (this.f19844d0 != f10) {
            this.f19844d0 = f10;
            invalidateSelf();
            if (e0()) {
                F();
            }
        }
    }

    public final void U(float f10) {
        if (this.f19830P != f10) {
            this.f19830P = f10;
            invalidateSelf();
            if (e0()) {
                F();
            }
        }
    }

    public final void V(float f10) {
        if (this.f19843c0 != f10) {
            this.f19843c0 = f10;
            invalidateSelf();
            if (e0()) {
                F();
            }
        }
    }

    public final void W(ColorStateList colorStateList) {
        if (this.f19829O != colorStateList) {
            this.f19829O = colorStateList;
            if (e0()) {
                p334v0.a.C0478a.h(this.f19827M, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void X(boolean z10) {
        if (this.f19826L != z10) {
            boolean zE0 = e0();
            this.f19826L = z10;
            boolean zE1 = e0();
            if (zE0 != zE1) {
                if (zE1) {
                    x(this.f19827M);
                } else {
                    f0(this.f19827M);
                }
                invalidateSelf();
                F();
            }
        }
    }

    public final void Y(float f10) {
        if (this.f19840Z != f10) {
            float fZ = z();
            this.f19840Z = f10;
            float fZ2 = z();
            invalidateSelf();
            if (fZ != fZ2) {
                F();
            }
        }
    }

    public final void Z(float f10) {
        if (this.f19839Y != f10) {
            float fZ = z();
            this.f19839Y = f10;
            float fZ2 = z();
            invalidateSelf();
            if (fZ != fZ2) {
                F();
            }
        }
    }

    @Override // t6.q.b
    public final void a() {
        F();
        invalidateSelf();
    }

    public final void a0(ColorStateList colorStateList) {
        if (this.f19817E != colorStateList) {
            this.f19817E = colorStateList;
            this.f19810A0 = null;
            onStateChange(getState());
        }
    }

    public final void b0(d dVar) {
        q qVar = this.f19852l0;
        if (qVar.f36167f != dVar) {
            qVar.f36167f = dVar;
            if (dVar != null) {
                TextPaint textPaint = qVar.f36162a;
                q.a aVar = qVar.f36163b;
                Context context = this.f19846f0;
                dVar.f(context, textPaint, aVar);
                q.b bVar = qVar.f36166e.get();
                if (bVar != null) {
                    textPaint.drawableState = bVar.getState();
                }
                dVar.e(context, textPaint, aVar);
                qVar.f36165d = true;
            }
            q.b bVar2 = qVar.f36166e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public final boolean c0() {
        return this.f19833S && this.f19834T != null && this.f19859s0;
    }

    public final boolean d0() {
        return this.f19821G && this.f19822H != null;
    }

    @Override // B6.g, android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        int i10;
        RectF rectF;
        int i11;
        int i12;
        int i13;
        RectF rectF2;
        int iSave;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i10 = this.f19861u0) == 0) {
            return;
        }
        int iSaveLayerAlpha = i10 < 255 ? canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i10) : 0;
        boolean z10 = this.f19820F0;
        Paint paint = this.f19847g0;
        RectF rectF3 = this.f19849i0;
        if (!z10) {
            paint.setColor(this.f19853m0);
            paint.setStyle(Paint.Style.FILL);
            rectF3.set(bounds);
            canvas.drawRoundRect(rectF3, C(), C(), paint);
        }
        if (!this.f19820F0) {
            paint.setColor(this.f19854n0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f19862v0;
            if (colorFilter == null) {
                colorFilter = this.f19863w0;
            }
            paint.setColorFilter(colorFilter);
            rectF3.set(bounds);
            canvas.drawRoundRect(rectF3, C(), C(), paint);
        }
        if (this.f19820F0) {
            super.draw(canvas);
        }
        if (this.f19815D > 0.0f && !this.f19820F0) {
            paint.setColor(this.f19856p0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.f19820F0) {
                ColorFilter colorFilter2 = this.f19862v0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f19863w0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f10 = bounds.left;
            float f11 = this.f19815D / 2.0f;
            rectF3.set(f10 + f11, bounds.top + f11, bounds.right - f11, bounds.bottom - f11);
            float f12 = this.f19811B - (this.f19815D / 2.0f);
            canvas.drawRoundRect(rectF3, f12, f12, paint);
        }
        paint.setColor(this.f19857q0);
        paint.setStyle(Paint.Style.FILL);
        rectF3.set(bounds);
        if (this.f19820F0) {
            RectF rectF4 = new RectF(bounds);
            Path path = this.f19851k0;
            g.b bVar = this.f370a;
            this.f387r.a(bVar.f394a, bVar.f402i, rectF4, this.f386q, path);
            e(canvas, paint, path, this.f370a.f394a, g());
        } else {
            canvas.drawRoundRect(rectF3, C(), C(), paint);
        }
        if (d0()) {
            y(bounds, rectF3);
            float f13 = rectF3.left;
            float f14 = rectF3.top;
            canvas.translate(f13, f14);
            this.f19822H.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
            this.f19822H.draw(canvas);
            canvas.translate(-f13, -f14);
        }
        if (c0()) {
            y(bounds, rectF3);
            float f15 = rectF3.left;
            float f16 = rectF3.top;
            canvas.translate(f15, f16);
            this.f19834T.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
            this.f19834T.draw(canvas);
            canvas.translate(-f15, -f16);
        }
        if (!this.f19816D0 || this.f19819F == null) {
            rectF = rectF3;
            i11 = iSaveLayerAlpha;
            i12 = 0;
            i13 = 255;
        } else {
            PointF pointF = this.f19850j0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.f19819F;
            q qVar = this.f19852l0;
            if (charSequence != null) {
                float fZ = z() + this.f19838X + this.f19841a0;
                if (v0.a.b.a(this) == 0) {
                    pointF.x = bounds.left + fZ;
                } else {
                    pointF.x = bounds.right - fZ;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = qVar.f36162a;
                Paint.FontMetrics fontMetrics = this.f19848h0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF3.setEmpty();
            if (this.f19819F != null) {
                float fZ2 = z() + this.f19838X + this.f19841a0;
                float fA = A() + this.f19845e0 + this.f19842b0;
                if (v0.a.b.a(this) == 0) {
                    rectF3.left = bounds.left + fZ2;
                    rectF3.right = bounds.right - fA;
                } else {
                    rectF3.left = bounds.left + fA;
                    rectF3.right = bounds.right - fZ2;
                }
                rectF3.top = bounds.top;
                rectF3.bottom = bounds.bottom;
            }
            d dVar = qVar.f36167f;
            TextPaint textPaint2 = qVar.f36162a;
            if (dVar != null) {
                textPaint2.drawableState = getState();
                qVar.f36167f.e(this.f19846f0, textPaint2, qVar.f36163b);
            }
            textPaint2.setTextAlign(align);
            boolean z11 = Math.round(qVar.a(this.f19819F.toString())) > Math.round(rectF3.width());
            if (z11) {
                iSave = canvas.save();
                canvas.clipRect(rectF3);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.f19819F;
            if (z11 && this.f19814C0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF3.width(), this.f19814C0);
            }
            CharSequence charSequence2 = charSequenceEllipsize;
            int length = charSequence2.length();
            float f17 = pointF.x;
            float f18 = pointF.y;
            rectF = rectF3;
            i11 = iSaveLayerAlpha;
            i12 = 0;
            i13 = 255;
            canvas.drawText(charSequence2, 0, length, f17, f18, textPaint2);
            if (z11) {
                canvas.restoreToCount(iSave);
            }
        }
        if (e0()) {
            rectF.setEmpty();
            if (e0()) {
                float f19 = this.f19845e0 + this.f19844d0;
                if (v0.a.b.a(this) == 0) {
                    float f20 = bounds.right - f19;
                    rectF2 = rectF;
                    rectF2.right = f20;
                    rectF2.left = f20 - this.f19830P;
                } else {
                    rectF2 = rectF;
                    float f21 = bounds.left + f19;
                    rectF2.left = f21;
                    rectF2.right = f21 + this.f19830P;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f22 = this.f19830P;
                float f23 = fExactCenterY - (f22 / 2.0f);
                rectF2.top = f23;
                rectF2.bottom = f23 + f22;
            } else {
                rectF2 = rectF;
            }
            float f24 = rectF2.left;
            float f25 = rectF2.top;
            canvas.translate(f24, f25);
            this.f19827M.setBounds(i12, i12, (int) rectF2.width(), (int) rectF2.height());
            int[] iArr = b.f37850a;
            this.f19828N.setBounds(this.f19827M.getBounds());
            this.f19828N.jumpToCurrentState();
            this.f19828N.draw(canvas);
            canvas.translate(-f24, -f25);
        }
        if (this.f19861u0 < i13) {
            canvas.restoreToCount(i11);
        }
    }

    public final boolean e0() {
        return this.f19826L && this.f19827M != null;
    }

    @Override // B6.g, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f19861u0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f19862v0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f19809A;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(A() + this.f19852l0.a(this.f19819F.toString()) + z() + this.f19838X + this.f19841a0 + this.f19842b0 + this.f19845e0), this.f19818E0);
    }

    @Override // B6.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // B6.g, android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(@NonNull Outline outline) {
        if (this.f19820F0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f19809A, this.f19811B);
        } else {
            outline.setRoundRect(bounds, this.f19811B);
        }
        outline.setAlpha(this.f19861u0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // B6.g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        d dVar;
        ColorStateList colorStateList;
        return D(this.f19865y) || D(this.f19867z) || D(this.f19813C) || !((dVar = this.f19852l0.f36167f) == null || (colorStateList = dVar.f37369j) == null || !colorStateList.isStateful()) || ((this.f19833S && this.f19834T != null && this.f19832R) || E(this.f19822H) || E(this.f19834T) || D(this.f19864x0));
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (d0()) {
            zOnLayoutDirectionChanged |= v0.a.b.b(this.f19822H, i10);
        }
        if (c0()) {
            zOnLayoutDirectionChanged |= v0.a.b.b(this.f19834T, i10);
        }
        if (e0()) {
            zOnLayoutDirectionChanged |= v0.a.b.b(this.f19827M, i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (d0()) {
            zOnLevelChange |= this.f19822H.setLevel(i10);
        }
        if (c0()) {
            zOnLevelChange |= this.f19834T.setLevel(i10);
        }
        if (e0()) {
            zOnLevelChange |= this.f19827M.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // B6.g, android.graphics.drawable.Drawable
    public final boolean onStateChange(@NonNull int[] iArr) {
        if (this.f19820F0) {
            super.onStateChange(iArr);
        }
        return G(iArr, this.f19868z0);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // B6.g, android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.f19861u0 != i10) {
            this.f19861u0 = i10;
            invalidateSelf();
        }
    }

    @Override // B6.g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f19862v0 != colorFilter) {
            this.f19862v0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // B6.g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f19864x0 != colorStateList) {
            this.f19864x0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // B6.g, android.graphics.drawable.Drawable
    public final void setTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f19866y0 != mode) {
            this.f19866y0 = mode;
            ColorStateList colorStateList = this.f19864x0;
            this.f19863w0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (d0()) {
            visible |= this.f19822H.setVisible(z10, z11);
        }
        if (c0()) {
            visible |= this.f19834T.setVisible(z10, z11);
        }
        if (e0()) {
            visible |= this.f19827M.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void x(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        v0.a.b.b(drawable, v0.a.b.a(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f19827M) {
            if (drawable.isStateful()) {
                drawable.setState(this.f19868z0);
            }
            p334v0.a.C0478a.h(drawable, this.f19829O);
            return;
        }
        Drawable drawable2 = this.f19822H;
        if (drawable == drawable2 && this.f19825K) {
            p334v0.a.C0478a.h(drawable2, this.f19823I);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void y(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (d0() || c0()) {
            float f10 = this.f19838X + this.f19839Y;
            Drawable drawable = this.f19859s0 ? this.f19834T : this.f19822H;
            float intrinsicWidth = this.f19824J;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (v0.a.b.a(this) == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + intrinsicWidth;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - intrinsicWidth;
            }
            Drawable drawable2 = this.f19859s0 ? this.f19834T : this.f19822H;
            float fCeil = this.f19824J;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(TypedValue.applyDimension(1, 24, this.f19846f0.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float z() {
        if (!d0() && !c0()) {
            return 0.0f;
        }
        float f10 = this.f19839Y;
        Drawable drawable = this.f19859s0 ? this.f19834T : this.f19822H;
        float intrinsicWidth = this.f19824J;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f10 + this.f19840Z;
    }
}
