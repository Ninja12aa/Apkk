package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.content.res.h;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* loaded from: classes.dex */
class e0 {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f1769a;

    /* renamed from: b, reason: collision with root package name */
    private i1 f1770b;

    /* renamed from: c, reason: collision with root package name */
    private i1 f1771c;

    /* renamed from: d, reason: collision with root package name */
    private i1 f1772d;

    /* renamed from: e, reason: collision with root package name */
    private i1 f1773e;

    /* renamed from: f, reason: collision with root package name */
    private i1 f1774f;

    /* renamed from: g, reason: collision with root package name */
    private i1 f1775g;

    /* renamed from: h, reason: collision with root package name */
    private i1 f1776h;

    /* renamed from: i, reason: collision with root package name */
    private final g0 f1777i;

    /* renamed from: j, reason: collision with root package name */
    private int f1778j = 0;

    /* renamed from: k, reason: collision with root package name */
    private int f1779k = -1;

    /* renamed from: l, reason: collision with root package name */
    private Typeface f1780l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1781m;

    class a extends h.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1782a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1783b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f1784c;

        a(int i10, int i11, WeakReference weakReference) {
            this.f1782a = i10;
            this.f1783b = i11;
            this.f1784c = weakReference;
        }

        @Override // androidx.core.content.res.h.e
        /* renamed from: onFontRetrievalFailed */
        public void c(int i10) {
        }

        @Override // androidx.core.content.res.h.e
        /* renamed from: onFontRetrieved */
        public void d(Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f1782a) != -1) {
                typeface = g.a(typeface, i10, (this.f1783b & 2) != 0);
            }
            e0.this.n(this.f1784c, typeface);
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f1786a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f1787b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f1788c;

        b(TextView textView, Typeface typeface, int i10) {
            this.f1786a = textView;
            this.f1787b = typeface;
            this.f1788c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1786a.setTypeface(this.f1787b, this.f1788c);
        }
    }

    static class c {
        static Drawable[] a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        static void b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        static void c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    static class d {
        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    static class e {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    static class f {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    static class g {
        static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    e0(TextView textView) {
        this.f1769a = textView;
        this.f1777i = new g0(textView);
    }

    private void B(int i10, float f10) {
        this.f1777i.t(i10, f10);
    }

    private void C(Context context, k1 k1Var) {
        String o10;
        Typeface create;
        Typeface typeface;
        this.f1778j = k1Var.k(f.j.f27631f3, this.f1778j);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int k10 = k1Var.k(f.j.f27656k3, -1);
            this.f1779k = k10;
            if (k10 != -1) {
                this.f1778j &= 2;
            }
        }
        if (!k1Var.s(f.j.f27651j3) && !k1Var.s(f.j.f27661l3)) {
            if (k1Var.s(f.j.f27626e3)) {
                this.f1781m = false;
                int k11 = k1Var.k(f.j.f27626e3, 1);
                if (k11 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (k11 == 2) {
                    typeface = Typeface.SERIF;
                } else if (k11 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.f1780l = typeface;
                return;
            }
            return;
        }
        this.f1780l = null;
        int i11 = k1Var.s(f.j.f27661l3) ? f.j.f27661l3 : f.j.f27651j3;
        int i12 = this.f1779k;
        int i13 = this.f1778j;
        if (!context.isRestricted()) {
            try {
                Typeface j10 = k1Var.j(i11, this.f1778j, new a(i12, i13, new WeakReference(this.f1769a)));
                if (j10 != null) {
                    if (i10 >= 28 && this.f1779k != -1) {
                        j10 = g.a(Typeface.create(j10, 0), this.f1779k, (this.f1778j & 2) != 0);
                    }
                    this.f1780l = j10;
                }
                this.f1781m = this.f1780l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1780l != null || (o10 = k1Var.o(i11)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f1779k == -1) {
            create = Typeface.create(o10, this.f1778j);
        } else {
            create = g.a(Typeface.create(o10, 0), this.f1779k, (this.f1778j & 2) != 0);
        }
        this.f1780l = create;
    }

    private void a(Drawable drawable, i1 i1Var) {
        if (drawable == null || i1Var == null) {
            return;
        }
        l.i(drawable, i1Var, this.f1769a.getDrawableState());
    }

    private static i1 d(Context context, l lVar, int i10) {
        ColorStateList f10 = lVar.f(context, i10);
        if (f10 == null) {
            return null;
        }
        i1 i1Var = new i1();
        i1Var.f1857d = true;
        i1Var.f1854a = f10;
        return i1Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] a10 = c.a(this.f1769a);
            TextView textView = this.f1769a;
            if (drawable5 == null) {
                drawable5 = a10[0];
            }
            if (drawable2 == null) {
                drawable2 = a10[1];
            }
            if (drawable6 == null) {
                drawable6 = a10[2];
            }
            if (drawable4 == null) {
                drawable4 = a10[3];
            }
            c.b(textView, drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] a11 = c.a(this.f1769a);
        Drawable drawable7 = a11[0];
        if (drawable7 != null || a11[2] != null) {
            TextView textView2 = this.f1769a;
            if (drawable2 == null) {
                drawable2 = a11[1];
            }
            Drawable drawable8 = a11[2];
            if (drawable4 == null) {
                drawable4 = a11[3];
            }
            c.b(textView2, drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f1769a.getCompoundDrawables();
        TextView textView3 = this.f1769a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        i1 i1Var = this.f1776h;
        this.f1770b = i1Var;
        this.f1771c = i1Var;
        this.f1772d = i1Var;
        this.f1773e = i1Var;
        this.f1774f = i1Var;
        this.f1775g = i1Var;
    }

    void A(int i10, float f10) {
        if (u1.f1990b || l()) {
            return;
        }
        B(i10, f10);
    }

    void b() {
        if (this.f1770b != null || this.f1771c != null || this.f1772d != null || this.f1773e != null) {
            Drawable[] compoundDrawables = this.f1769a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1770b);
            a(compoundDrawables[1], this.f1771c);
            a(compoundDrawables[2], this.f1772d);
            a(compoundDrawables[3], this.f1773e);
        }
        if (this.f1774f == null && this.f1775g == null) {
            return;
        }
        Drawable[] a10 = c.a(this.f1769a);
        a(a10[0], this.f1774f);
        a(a10[2], this.f1775g);
    }

    void c() {
        this.f1777i.a();
    }

    int e() {
        return this.f1777i.f();
    }

    int f() {
        return this.f1777i.g();
    }

    int g() {
        return this.f1777i.h();
    }

    int[] h() {
        return this.f1777i.i();
    }

    int i() {
        return this.f1777i.j();
    }

    ColorStateList j() {
        i1 i1Var = this.f1776h;
        if (i1Var != null) {
            return i1Var.f1854a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        i1 i1Var = this.f1776h;
        if (i1Var != null) {
            return i1Var.f1855b;
        }
        return null;
    }

    boolean l() {
        return this.f1777i.n();
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m(AttributeSet attributeSet, int i10) {
        String str;
        String str2;
        ColorStateList colorStateList;
        boolean z10;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        boolean z11;
        int i11;
        l lVar;
        int i12;
        Context context = this.f1769a.getContext();
        l b10 = l.b();
        k1 v10 = k1.v(context, attributeSet, f.j.f27599a0, i10, 0);
        TextView textView = this.f1769a;
        androidx.core.view.k0.q0(textView, textView.getContext(), f.j.f27599a0, attributeSet, v10.r(), i10, 0);
        int n10 = v10.n(f.j.f27605b0, -1);
        if (v10.s(f.j.f27623e0)) {
            this.f1770b = d(context, b10, v10.n(f.j.f27623e0, 0));
        }
        if (v10.s(f.j.f27611c0)) {
            this.f1771c = d(context, b10, v10.n(f.j.f27611c0, 0));
        }
        if (v10.s(f.j.f27628f0)) {
            this.f1772d = d(context, b10, v10.n(f.j.f27628f0, 0));
        }
        if (v10.s(f.j.f27617d0)) {
            this.f1773e = d(context, b10, v10.n(f.j.f27617d0, 0));
        }
        int i13 = Build.VERSION.SDK_INT;
        if (v10.s(f.j.f27633g0)) {
            this.f1774f = d(context, b10, v10.n(f.j.f27633g0, 0));
        }
        if (v10.s(f.j.f27638h0)) {
            this.f1775g = d(context, b10, v10.n(f.j.f27638h0, 0));
        }
        v10.w();
        boolean z12 = this.f1769a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (n10 != -1) {
            k1 t10 = k1.t(context, n10, f.j.f27614c3);
            if (z12 || !t10.s(f.j.f27671n3)) {
                z10 = false;
                z11 = false;
            } else {
                z10 = t10.a(f.j.f27671n3, false);
                z11 = true;
            }
            C(context, t10);
            if (i13 < 23) {
                colorStateList = t10.s(f.j.f27636g3) ? t10.c(f.j.f27636g3) : null;
                colorStateList2 = t10.s(f.j.f27641h3) ? t10.c(f.j.f27641h3) : null;
                if (t10.s(f.j.f27646i3)) {
                    colorStateList3 = t10.c(f.j.f27646i3);
                    str2 = !t10.s(f.j.f27676o3) ? t10.o(f.j.f27676o3) : null;
                    str = (i13 >= 26 || !t10.s(f.j.f27666m3)) ? null : t10.o(f.j.f27666m3);
                    t10.w();
                }
            } else {
                colorStateList = null;
                colorStateList2 = null;
            }
            colorStateList3 = null;
            if (!t10.s(f.j.f27676o3)) {
            }
            if (i13 >= 26) {
            }
            t10.w();
        } else {
            str = null;
            str2 = null;
            colorStateList = null;
            z10 = false;
            colorStateList2 = null;
            colorStateList3 = null;
            z11 = false;
        }
        k1 v11 = k1.v(context, attributeSet, f.j.f27614c3, i10, 0);
        if (z12 || !v11.s(f.j.f27671n3)) {
            i11 = 23;
        } else {
            z10 = v11.a(f.j.f27671n3, false);
            i11 = 23;
            z11 = true;
        }
        if (i13 < i11) {
            if (v11.s(f.j.f27636g3)) {
                colorStateList = v11.c(f.j.f27636g3);
            }
            if (v11.s(f.j.f27641h3)) {
                colorStateList2 = v11.c(f.j.f27641h3);
            }
            if (v11.s(f.j.f27646i3)) {
                colorStateList3 = v11.c(f.j.f27646i3);
            }
        }
        if (v11.s(f.j.f27676o3)) {
            str2 = v11.o(f.j.f27676o3);
        }
        if (i13 >= 26 && v11.s(f.j.f27666m3)) {
            str = v11.o(f.j.f27666m3);
        }
        if (i13 < 28 || !v11.s(f.j.f27620d3)) {
            lVar = b10;
        } else {
            lVar = b10;
            if (v11.f(f.j.f27620d3, -1) == 0) {
                this.f1769a.setTextSize(0, 0.0f);
            }
        }
        C(context, v11);
        v11.w();
        if (colorStateList != null) {
            this.f1769a.setTextColor(colorStateList);
        }
        if (colorStateList2 != null) {
            this.f1769a.setHintTextColor(colorStateList2);
        }
        if (colorStateList3 != null) {
            this.f1769a.setLinkTextColor(colorStateList3);
        }
        if (!z12 && z11) {
            s(z10);
        }
        Typeface typeface = this.f1780l;
        if (typeface != null) {
            if (this.f1779k == -1) {
                this.f1769a.setTypeface(typeface, this.f1778j);
            } else {
                this.f1769a.setTypeface(typeface);
            }
        }
        if (str != null) {
            f.d(this.f1769a, str);
        }
        if (str2 != null) {
            if (i13 >= 24) {
                e.b(this.f1769a, e.a(str2));
            } else {
                c.c(this.f1769a, d.a(str2.split(",")[0]));
            }
        }
        this.f1777i.o(attributeSet, i10);
        if (u1.f1990b && this.f1777i.j() != 0) {
            int[] i14 = this.f1777i.i();
            if (i14.length > 0) {
                if (f.a(this.f1769a) != -1.0f) {
                    f.b(this.f1769a, this.f1777i.g(), this.f1777i.f(), this.f1777i.h(), 0);
                } else {
                    f.c(this.f1769a, i14, 0);
                }
            }
        }
        k1 u10 = k1.u(context, attributeSet, f.j.f27643i0);
        int n11 = u10.n(f.j.f27683q0, -1);
        l lVar2 = lVar;
        Drawable c10 = n11 != -1 ? lVar2.c(context, n11) : null;
        int n12 = u10.n(f.j.f27708v0, -1);
        Drawable c11 = n12 != -1 ? lVar2.c(context, n12) : null;
        int n13 = u10.n(f.j.f27688r0, -1);
        Drawable c12 = n13 != -1 ? lVar2.c(context, n13) : null;
        int n14 = u10.n(f.j.f27673o0, -1);
        Drawable c13 = n14 != -1 ? lVar2.c(context, n14) : null;
        int n15 = u10.n(f.j.f27693s0, -1);
        Drawable c14 = n15 != -1 ? lVar2.c(context, n15) : null;
        int n16 = u10.n(f.j.f27678p0, -1);
        y(c10, c11, c12, c13, c14, n16 != -1 ? lVar2.c(context, n16) : null);
        if (u10.s(f.j.f27698t0)) {
            androidx.core.widget.j.h(this.f1769a, u10.c(f.j.f27698t0));
        }
        if (u10.s(f.j.f27703u0)) {
            i12 = -1;
            androidx.core.widget.j.i(this.f1769a, r0.e(u10.k(f.j.f27703u0, -1), null));
        } else {
            i12 = -1;
        }
        int f10 = u10.f(f.j.f27718x0, i12);
        int f11 = u10.f(f.j.f27723y0, i12);
        int f12 = u10.f(f.j.f27728z0, i12);
        u10.w();
        if (f10 != i12) {
            androidx.core.widget.j.k(this.f1769a, f10);
        }
        if (f11 != i12) {
            androidx.core.widget.j.l(this.f1769a, f11);
        }
        if (f12 != i12) {
            androidx.core.widget.j.m(this.f1769a, f12);
        }
    }

    void n(WeakReference weakReference, Typeface typeface) {
        if (this.f1781m) {
            this.f1780l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (androidx.core.view.k0.V(textView)) {
                    textView.post(new b(textView, typeface, this.f1778j));
                } else {
                    textView.setTypeface(typeface, this.f1778j);
                }
            }
        }
    }

    void o(boolean z10, int i10, int i11, int i12, int i13) {
        if (u1.f1990b) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i10) {
        String o10;
        ColorStateList c10;
        ColorStateList c11;
        ColorStateList c12;
        k1 t10 = k1.t(context, i10, f.j.f27614c3);
        if (t10.s(f.j.f27671n3)) {
            s(t10.a(f.j.f27671n3, false));
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 23) {
            if (t10.s(f.j.f27636g3) && (c12 = t10.c(f.j.f27636g3)) != null) {
                this.f1769a.setTextColor(c12);
            }
            if (t10.s(f.j.f27646i3) && (c11 = t10.c(f.j.f27646i3)) != null) {
                this.f1769a.setLinkTextColor(c11);
            }
            if (t10.s(f.j.f27641h3) && (c10 = t10.c(f.j.f27641h3)) != null) {
                this.f1769a.setHintTextColor(c10);
            }
        }
        if (t10.s(f.j.f27620d3) && t10.f(f.j.f27620d3, -1) == 0) {
            this.f1769a.setTextSize(0, 0.0f);
        }
        C(context, t10);
        if (i11 >= 26 && t10.s(f.j.f27666m3) && (o10 = t10.o(f.j.f27666m3)) != null) {
            f.d(this.f1769a, o10);
        }
        t10.w();
        Typeface typeface = this.f1780l;
        if (typeface != null) {
            this.f1769a.setTypeface(typeface, this.f1778j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        z.c.f(editorInfo, textView.getText());
    }

    void s(boolean z10) {
        this.f1769a.setAllCaps(z10);
    }

    void t(int i10, int i11, int i12, int i13) {
        this.f1777i.p(i10, i11, i12, i13);
    }

    void u(int[] iArr, int i10) {
        this.f1777i.q(iArr, i10);
    }

    void v(int i10) {
        this.f1777i.r(i10);
    }

    void w(ColorStateList colorStateList) {
        if (this.f1776h == null) {
            this.f1776h = new i1();
        }
        i1 i1Var = this.f1776h;
        i1Var.f1854a = colorStateList;
        i1Var.f1857d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f1776h == null) {
            this.f1776h = new i1();
        }
        i1 i1Var = this.f1776h;
        i1Var.f1855b = mode;
        i1Var.f1856c = mode != null;
        z();
    }
}
