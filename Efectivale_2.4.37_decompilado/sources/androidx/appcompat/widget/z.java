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
import androidx.annotation.DoNotInline;
import androidx.core.content.res.g;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f1665a;

    /* renamed from: b, reason: collision with root package name */
    private n0 f1666b;

    /* renamed from: c, reason: collision with root package name */
    private n0 f1667c;

    /* renamed from: d, reason: collision with root package name */
    private n0 f1668d;

    /* renamed from: e, reason: collision with root package name */
    private n0 f1669e;

    /* renamed from: f, reason: collision with root package name */
    private n0 f1670f;

    /* renamed from: g, reason: collision with root package name */
    private n0 f1671g;

    /* renamed from: h, reason: collision with root package name */
    private n0 f1672h;

    /* renamed from: i, reason: collision with root package name */
    private final a0 f1673i;

    /* renamed from: j, reason: collision with root package name */
    private int f1674j = 0;

    /* renamed from: k, reason: collision with root package name */
    private int f1675k = -1;

    /* renamed from: l, reason: collision with root package name */
    private Typeface f1676l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1677m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f1682b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Typeface f1683e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f1684f;

        b(TextView textView, Typeface typeface, int i6) {
            this.f1682b = textView;
            this.f1683e = typeface;
            this.f1684f = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1682b.setTypeface(this.f1683e, this.f1684f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {
        @DoNotInline
        static Drawable[] a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        @DoNotInline
        static void b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        @DoNotInline
        static void c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d {
        @DoNotInline
        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e {
        @DoNotInline
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        @DoNotInline
        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class f {
        @DoNotInline
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        @DoNotInline
        static void b(TextView textView, int i6, int i7, int i8, int i9) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
        }

        @DoNotInline
        static void c(TextView textView, int[] iArr, int i6) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
        }

        @DoNotInline
        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class g {
        @DoNotInline
        static Typeface a(Typeface typeface, int i6, boolean z6) {
            return Typeface.create(typeface, i6, z6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(TextView textView) {
        this.f1665a = textView;
        this.f1673i = new a0(textView);
    }

    private void B(int i6, float f6) {
        this.f1673i.t(i6, f6);
    }

    private void C(Context context, p0 p0Var) {
        String o6;
        boolean z6;
        boolean z7;
        this.f1674j = p0Var.k(c.j.H2, this.f1674j);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 28) {
            int k6 = p0Var.k(c.j.J2, -1);
            this.f1675k = k6;
            if (k6 != -1) {
                this.f1674j &= 2;
            }
        }
        int i7 = c.j.I2;
        boolean z8 = true;
        if (!p0Var.s(i7) && !p0Var.s(c.j.K2)) {
            int i8 = c.j.G2;
            if (p0Var.s(i8)) {
                this.f1677m = false;
                int k7 = p0Var.k(i8, 1);
                if (k7 != 1) {
                    if (k7 != 2) {
                        if (k7 == 3) {
                            this.f1676l = Typeface.MONOSPACE;
                            return;
                        }
                        return;
                    }
                    this.f1676l = Typeface.SERIF;
                    return;
                }
                this.f1676l = Typeface.SANS_SERIF;
                return;
            }
            return;
        }
        this.f1676l = null;
        int i9 = c.j.K2;
        if (p0Var.s(i9)) {
            i7 = i9;
        }
        int i10 = this.f1675k;
        int i11 = this.f1674j;
        if (!context.isRestricted()) {
            try {
                Typeface j6 = p0Var.j(i7, this.f1674j, new a(i10, i11, new WeakReference(this.f1665a)));
                if (j6 != null) {
                    if (i6 >= 28 && this.f1675k != -1) {
                        Typeface create = Typeface.create(j6, 0);
                        int i12 = this.f1675k;
                        if ((this.f1674j & 2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        this.f1676l = g.a(create, i12, z7);
                    } else {
                        this.f1676l = j6;
                    }
                }
                if (this.f1676l == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                this.f1677m = z6;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1676l == null && (o6 = p0Var.o(i7)) != null) {
            if (Build.VERSION.SDK_INT >= 28 && this.f1675k != -1) {
                Typeface create2 = Typeface.create(o6, 0);
                int i13 = this.f1675k;
                if ((this.f1674j & 2) == 0) {
                    z8 = false;
                }
                this.f1676l = g.a(create2, i13, z8);
                return;
            }
            this.f1676l = Typeface.create(o6, this.f1674j);
        }
    }

    private void a(Drawable drawable, n0 n0Var) {
        if (drawable != null && n0Var != null) {
            j.i(drawable, n0Var, this.f1665a.getDrawableState());
        }
    }

    private static n0 d(Context context, j jVar, int i6) {
        ColorStateList f6 = jVar.f(context, i6);
        if (f6 != null) {
            n0 n0Var = new n0();
            n0Var.f1583d = true;
            n0Var.f1580a = f6;
            return n0Var;
        }
        return null;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 == null && drawable6 == null) {
            if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
                return;
            }
            Drawable[] a7 = c.a(this.f1665a);
            Drawable drawable7 = a7[0];
            if (drawable7 == null && a7[2] == null) {
                Drawable[] compoundDrawables = this.f1665a.getCompoundDrawables();
                TextView textView = this.f1665a;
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
                textView.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
                return;
            }
            TextView textView2 = this.f1665a;
            if (drawable2 == null) {
                drawable2 = a7[1];
            }
            Drawable drawable8 = a7[2];
            if (drawable4 == null) {
                drawable4 = a7[3];
            }
            c.b(textView2, drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] a8 = c.a(this.f1665a);
        TextView textView3 = this.f1665a;
        if (drawable5 == null) {
            drawable5 = a8[0];
        }
        if (drawable2 == null) {
            drawable2 = a8[1];
        }
        if (drawable6 == null) {
            drawable6 = a8[2];
        }
        if (drawable4 == null) {
            drawable4 = a8[3];
        }
        c.b(textView3, drawable5, drawable2, drawable6, drawable4);
    }

    private void z() {
        n0 n0Var = this.f1672h;
        this.f1666b = n0Var;
        this.f1667c = n0Var;
        this.f1668d = n0Var;
        this.f1669e = n0Var;
        this.f1670f = n0Var;
        this.f1671g = n0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A(int i6, float f6) {
        if (!a1.f1414b && !l()) {
            B(i6, f6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.f1666b != null || this.f1667c != null || this.f1668d != null || this.f1669e != null) {
            Drawable[] compoundDrawables = this.f1665a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1666b);
            a(compoundDrawables[1], this.f1667c);
            a(compoundDrawables[2], this.f1668d);
            a(compoundDrawables[3], this.f1669e);
        }
        if (this.f1670f == null && this.f1671g == null) {
            return;
        }
        Drawable[] a7 = c.a(this.f1665a);
        a(a7[0], this.f1670f);
        a(a7[2], this.f1671g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f1673i.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f1673i.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f1673i.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.f1673i.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] h() {
        return this.f1673i.i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i() {
        return this.f1673i.j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList j() {
        n0 n0Var = this.f1672h;
        if (n0Var != null) {
            return n0Var.f1580a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode k() {
        n0 n0Var = this.f1672h;
        if (n0Var != null) {
            return n0Var.f1581b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean l() {
        return this.f1673i.n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m(AttributeSet attributeSet, int i6) {
        boolean z6;
        boolean z7;
        String str;
        String str2;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        Drawable drawable6;
        int i7;
        Context context = this.f1665a.getContext();
        j b7 = j.b();
        int[] iArr = c.j.Y;
        p0 v6 = p0.v(context, attributeSet, iArr, i6, 0);
        TextView textView = this.f1665a;
        ViewCompat.n0(textView, textView.getContext(), iArr, attributeSet, v6.r(), i6, 0);
        int n6 = v6.n(c.j.Z, -1);
        int i8 = c.j.f5571c0;
        if (v6.s(i8)) {
            this.f1666b = d(context, b7, v6.n(i8, 0));
        }
        int i9 = c.j.f5561a0;
        if (v6.s(i9)) {
            this.f1667c = d(context, b7, v6.n(i9, 0));
        }
        int i10 = c.j.f5576d0;
        if (v6.s(i10)) {
            this.f1668d = d(context, b7, v6.n(i10, 0));
        }
        int i11 = c.j.f5566b0;
        if (v6.s(i11)) {
            this.f1669e = d(context, b7, v6.n(i11, 0));
        }
        int i12 = Build.VERSION.SDK_INT;
        int i13 = c.j.f5581e0;
        if (v6.s(i13)) {
            this.f1670f = d(context, b7, v6.n(i13, 0));
        }
        int i14 = c.j.f5586f0;
        if (v6.s(i14)) {
            this.f1671g = d(context, b7, v6.n(i14, 0));
        }
        v6.w();
        boolean z8 = this.f1665a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (n6 != -1) {
            p0 t6 = p0.t(context, n6, c.j.E2);
            if (!z8) {
                int i15 = c.j.M2;
                if (t6.s(i15)) {
                    z6 = t6.a(i15, false);
                    z7 = true;
                    C(context, t6);
                    i7 = c.j.N2;
                    if (!t6.s(i7)) {
                        str2 = t6.o(i7);
                    } else {
                        str2 = null;
                    }
                    if (i12 >= 26) {
                        int i16 = c.j.L2;
                        if (t6.s(i16)) {
                            str = t6.o(i16);
                            t6.w();
                        }
                    }
                    str = null;
                    t6.w();
                }
            }
            z6 = false;
            z7 = false;
            C(context, t6);
            i7 = c.j.N2;
            if (!t6.s(i7)) {
            }
            if (i12 >= 26) {
            }
            str = null;
            t6.w();
        } else {
            z6 = false;
            z7 = false;
            str = null;
            str2 = null;
        }
        p0 v7 = p0.v(context, attributeSet, c.j.E2, i6, 0);
        if (!z8) {
            int i17 = c.j.M2;
            if (v7.s(i17)) {
                z6 = v7.a(i17, false);
                z7 = true;
            }
        }
        int i18 = c.j.N2;
        if (v7.s(i18)) {
            str2 = v7.o(i18);
        }
        if (i12 >= 26) {
            int i19 = c.j.L2;
            if (v7.s(i19)) {
                str = v7.o(i19);
            }
        }
        if (i12 >= 28) {
            int i20 = c.j.F2;
            if (v7.s(i20) && v7.f(i20, -1) == 0) {
                this.f1665a.setTextSize(0, 0.0f);
            }
        }
        C(context, v7);
        v7.w();
        if (!z8 && z7) {
            s(z6);
        }
        Typeface typeface = this.f1676l;
        if (typeface != null) {
            if (this.f1675k == -1) {
                this.f1665a.setTypeface(typeface, this.f1674j);
            } else {
                this.f1665a.setTypeface(typeface);
            }
        }
        if (str != null) {
            f.d(this.f1665a, str);
        }
        if (str2 != null) {
            if (i12 >= 24) {
                e.b(this.f1665a, e.a(str2));
            } else {
                c.c(this.f1665a, d.a(str2.split(",")[0]));
            }
        }
        this.f1673i.o(attributeSet, i6);
        if (a1.f1414b && this.f1673i.j() != 0) {
            int[] i21 = this.f1673i.i();
            if (i21.length > 0) {
                if (f.a(this.f1665a) != -1.0f) {
                    f.b(this.f1665a, this.f1673i.g(), this.f1673i.f(), this.f1673i.h(), 0);
                } else {
                    f.c(this.f1665a, i21, 0);
                }
            }
        }
        p0 u6 = p0.u(context, attributeSet, c.j.f5591g0);
        int n7 = u6.n(c.j.f5631o0, -1);
        if (n7 != -1) {
            drawable = b7.c(context, n7);
        } else {
            drawable = null;
        }
        int n8 = u6.n(c.j.f5656t0, -1);
        if (n8 != -1) {
            drawable2 = b7.c(context, n8);
        } else {
            drawable2 = null;
        }
        int n9 = u6.n(c.j.f5636p0, -1);
        if (n9 != -1) {
            drawable3 = b7.c(context, n9);
        } else {
            drawable3 = null;
        }
        int n10 = u6.n(c.j.f5621m0, -1);
        if (n10 != -1) {
            drawable4 = b7.c(context, n10);
        } else {
            drawable4 = null;
        }
        int n11 = u6.n(c.j.f5641q0, -1);
        if (n11 != -1) {
            drawable5 = b7.c(context, n11);
        } else {
            drawable5 = null;
        }
        int n12 = u6.n(c.j.f5626n0, -1);
        if (n12 != -1) {
            drawable6 = b7.c(context, n12);
        } else {
            drawable6 = null;
        }
        y(drawable, drawable2, drawable3, drawable4, drawable5, drawable6);
        int i22 = c.j.f5646r0;
        if (u6.s(i22)) {
            TextViewCompat.g(this.f1665a, u6.c(i22));
        }
        int i23 = c.j.f5651s0;
        if (u6.s(i23)) {
            TextViewCompat.h(this.f1665a, c0.d(u6.k(i23, -1), null));
        }
        int f6 = u6.f(c.j.f5666v0, -1);
        int f7 = u6.f(c.j.f5671w0, -1);
        int f8 = u6.f(c.j.f5676x0, -1);
        u6.w();
        if (f6 != -1) {
            TextViewCompat.j(this.f1665a, f6);
        }
        if (f7 != -1) {
            TextViewCompat.k(this.f1665a, f7);
        }
        if (f8 != -1) {
            TextViewCompat.l(this.f1665a, f8);
        }
    }

    void n(WeakReference weakReference, Typeface typeface) {
        if (this.f1677m) {
            this.f1676l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (ViewCompat.T(textView)) {
                    textView.post(new b(textView, typeface, this.f1674j));
                } else {
                    textView.setTypeface(typeface, this.f1674j);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(boolean z6, int i6, int i7, int i8, int i9) {
        if (!a1.f1414b) {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p() {
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(Context context, int i6) {
        String o6;
        p0 t6 = p0.t(context, i6, c.j.E2);
        int i7 = c.j.M2;
        if (t6.s(i7)) {
            s(t6.a(i7, false));
        }
        int i8 = Build.VERSION.SDK_INT;
        int i9 = c.j.F2;
        if (t6.s(i9) && t6.f(i9, -1) == 0) {
            this.f1665a.setTextSize(0, 0.0f);
        }
        C(context, t6);
        if (i8 >= 26) {
            int i10 = c.j.L2;
            if (t6.s(i10) && (o6 = t6.o(i10)) != null) {
                f.d(this.f1665a, o6);
            }
        }
        t6.w();
        Typeface typeface = this.f1676l;
        if (typeface != null) {
            this.f1665a.setTypeface(typeface, this.f1674j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT < 30 && inputConnection != null) {
            androidx.core.view.inputmethod.c.f(editorInfo, textView.getText());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(boolean z6) {
        this.f1665a.setAllCaps(z6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(int i6, int i7, int i8, int i9) {
        this.f1673i.p(i6, i7, i8, i9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(int[] iArr, int i6) {
        this.f1673i.q(iArr, i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(int i6) {
        this.f1673i.r(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(ColorStateList colorStateList) {
        boolean z6;
        if (this.f1672h == null) {
            this.f1672h = new n0();
        }
        n0 n0Var = this.f1672h;
        n0Var.f1580a = colorStateList;
        if (colorStateList != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        n0Var.f1583d = z6;
        z();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(PorterDuff.Mode mode) {
        boolean z6;
        if (this.f1672h == null) {
            this.f1672h = new n0();
        }
        n0 n0Var = this.f1672h;
        n0Var.f1581b = mode;
        if (mode != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        n0Var.f1582c = z6;
        z();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends g.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1678a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1679b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f1680c;

        a(int i6, int i7, WeakReference weakReference) {
            this.f1678a = i6;
            this.f1679b = i7;
            this.f1680c = weakReference;
        }

        @Override // androidx.core.content.res.g.e
        public void g(Typeface typeface) {
            int i6;
            boolean z6;
            if (Build.VERSION.SDK_INT >= 28 && (i6 = this.f1678a) != -1) {
                if ((this.f1679b & 2) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                typeface = g.a(typeface, i6, z6);
            }
            z.this.n(this.f1680c, typeface);
        }

        @Override // androidx.core.content.res.g.e
        public void f(int i6) {
        }
    }
}
