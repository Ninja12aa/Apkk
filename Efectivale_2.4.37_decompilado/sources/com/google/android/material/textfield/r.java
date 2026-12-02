package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.p0;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityManagerCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class r extends LinearLayout {

    /* renamed from: b, reason: collision with root package name */
    final TextInputLayout f10079b;

    /* renamed from: e, reason: collision with root package name */
    private final FrameLayout f10080e;

    /* renamed from: f, reason: collision with root package name */
    private final CheckableImageButton f10081f;

    /* renamed from: g, reason: collision with root package name */
    private ColorStateList f10082g;

    /* renamed from: h, reason: collision with root package name */
    private PorterDuff.Mode f10083h;

    /* renamed from: i, reason: collision with root package name */
    private View.OnLongClickListener f10084i;

    /* renamed from: j, reason: collision with root package name */
    private final CheckableImageButton f10085j;

    /* renamed from: k, reason: collision with root package name */
    private final d f10086k;

    /* renamed from: l, reason: collision with root package name */
    private int f10087l;

    /* renamed from: m, reason: collision with root package name */
    private final LinkedHashSet f10088m;

    /* renamed from: n, reason: collision with root package name */
    private ColorStateList f10089n;

    /* renamed from: o, reason: collision with root package name */
    private PorterDuff.Mode f10090o;

    /* renamed from: p, reason: collision with root package name */
    private int f10091p;

    /* renamed from: q, reason: collision with root package name */
    private ImageView.ScaleType f10092q;

    /* renamed from: r, reason: collision with root package name */
    private View.OnLongClickListener f10093r;

    /* renamed from: s, reason: collision with root package name */
    private CharSequence f10094s;

    /* renamed from: t, reason: collision with root package name */
    private final TextView f10095t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f10096u;

    /* renamed from: v, reason: collision with root package name */
    private EditText f10097v;

    /* renamed from: w, reason: collision with root package name */
    private final AccessibilityManager f10098w;

    /* renamed from: x, reason: collision with root package name */
    private AccessibilityManagerCompat.TouchExplorationStateChangeListener f10099x;

    /* renamed from: y, reason: collision with root package name */
    private final TextWatcher f10100y;

    /* renamed from: z, reason: collision with root package name */
    private final TextInputLayout.OnEditTextAttachedListener f10101z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends com.google.android.material.internal.l {
        a() {
        }

        @Override // com.google.android.material.internal.l, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            r.this.m().a(editable);
        }

        @Override // com.google.android.material.internal.l, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            r.this.m().b(charSequence, i6, i7, i8);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements TextInputLayout.OnEditTextAttachedListener {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.OnEditTextAttachedListener
        public void a(TextInputLayout textInputLayout) {
            if (r.this.f10097v == textInputLayout.getEditText()) {
                return;
            }
            if (r.this.f10097v != null) {
                r.this.f10097v.removeTextChangedListener(r.this.f10100y);
                if (r.this.f10097v.getOnFocusChangeListener() == r.this.m().e()) {
                    r.this.f10097v.setOnFocusChangeListener(null);
                }
            }
            r.this.f10097v = textInputLayout.getEditText();
            if (r.this.f10097v != null) {
                r.this.f10097v.addTextChangedListener(r.this.f10100y);
            }
            r.this.m().n(r.this.f10097v);
            r rVar = r.this;
            rVar.g0(rVar.m());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            r.this.g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            r.this.L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private final SparseArray f10105a = new SparseArray();

        /* renamed from: b, reason: collision with root package name */
        private final r f10106b;

        /* renamed from: c, reason: collision with root package name */
        private final int f10107c;

        /* renamed from: d, reason: collision with root package name */
        private final int f10108d;

        d(r rVar, p0 p0Var) {
            this.f10106b = rVar;
            this.f10107c = p0Var.n(t2.k.R6, 0);
            this.f10108d = p0Var.n(t2.k.p7, 0);
        }

        private s b(int i6) {
            if (i6 != -1) {
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 == 3) {
                                return new p(this.f10106b);
                            }
                            throw new IllegalArgumentException("Invalid end icon mode: " + i6);
                        }
                        return new f(this.f10106b);
                    }
                    return new y(this.f10106b, this.f10108d);
                }
                return new w(this.f10106b);
            }
            return new g(this.f10106b);
        }

        s c(int i6) {
            s sVar = (s) this.f10105a.get(i6);
            if (sVar == null) {
                s b7 = b(i6);
                this.f10105a.append(i6, b7);
                return b7;
            }
            return sVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(TextInputLayout textInputLayout, p0 p0Var) {
        super(textInputLayout.getContext());
        this.f10087l = 0;
        this.f10088m = new LinkedHashSet();
        this.f10100y = new a();
        b bVar = new b();
        this.f10101z = bVar;
        this.f10098w = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f10079b = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f10080e = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton i6 = i(this, from, t2.f.O);
        this.f10081f = i6;
        CheckableImageButton i7 = i(frameLayout, from, t2.f.N);
        this.f10085j = i7;
        this.f10086k = new d(this, p0Var);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f10095t = appCompatTextView;
        B(p0Var);
        A(p0Var);
        C(p0Var);
        frameLayout.addView(i7);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(i6);
        textInputLayout.h(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void A(p0 p0Var) {
        int i6 = t2.k.q7;
        if (!p0Var.s(i6)) {
            int i7 = t2.k.V6;
            if (p0Var.s(i7)) {
                this.f10089n = e3.b.b(getContext(), p0Var, i7);
            }
            int i8 = t2.k.W6;
            if (p0Var.s(i8)) {
                this.f10090o = ViewUtils.i(p0Var.k(i8, -1), null);
            }
        }
        int i9 = t2.k.T6;
        if (p0Var.s(i9)) {
            T(p0Var.k(i9, 0));
            int i10 = t2.k.Q6;
            if (p0Var.s(i10)) {
                P(p0Var.p(i10));
            }
            N(p0Var.a(t2.k.P6, true));
        } else if (p0Var.s(i6)) {
            int i11 = t2.k.r7;
            if (p0Var.s(i11)) {
                this.f10089n = e3.b.b(getContext(), p0Var, i11);
            }
            int i12 = t2.k.s7;
            if (p0Var.s(i12)) {
                this.f10090o = ViewUtils.i(p0Var.k(i12, -1), null);
            }
            T(p0Var.a(i6, false) ? 1 : 0);
            P(p0Var.p(t2.k.o7));
        }
        S(p0Var.f(t2.k.S6, getResources().getDimensionPixelSize(t2.d.P)));
        int i13 = t2.k.U6;
        if (p0Var.s(i13)) {
            W(t.b(p0Var.k(i13, -1)));
        }
    }

    private void B(p0 p0Var) {
        int i6 = t2.k.b7;
        if (p0Var.s(i6)) {
            this.f10082g = e3.b.b(getContext(), p0Var, i6);
        }
        int i7 = t2.k.c7;
        if (p0Var.s(i7)) {
            this.f10083h = ViewUtils.i(p0Var.k(i7, -1), null);
        }
        int i8 = t2.k.a7;
        if (p0Var.s(i8)) {
            b0(p0Var.g(i8));
        }
        this.f10081f.setContentDescription(getResources().getText(t2.i.f14840f));
        ViewCompat.z0(this.f10081f, 2);
        this.f10081f.setClickable(false);
        this.f10081f.setPressable(false);
        this.f10081f.setFocusable(false);
    }

    private void C(p0 p0Var) {
        this.f10095t.setVisibility(8);
        this.f10095t.setId(t2.f.U);
        this.f10095t.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        ViewCompat.r0(this.f10095t, 1);
        p0(p0Var.n(t2.k.H7, 0));
        int i6 = t2.k.I7;
        if (p0Var.s(i6)) {
            q0(p0Var.c(i6));
        }
        o0(p0Var.p(t2.k.G7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        AccessibilityManager accessibilityManager;
        AccessibilityManagerCompat.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.f10099x;
        if (touchExplorationStateChangeListener != null && (accessibilityManager = this.f10098w) != null) {
            AccessibilityManagerCompat.b(accessibilityManager, touchExplorationStateChangeListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f10099x != null && this.f10098w != null && ViewCompat.T(this)) {
            AccessibilityManagerCompat.a(this.f10098w, this.f10099x);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(s sVar) {
        if (this.f10097v != null) {
            if (sVar.e() != null) {
                this.f10097v.setOnFocusChangeListener(sVar.e());
            }
            if (sVar.g() != null) {
                this.f10085j.setOnFocusChangeListener(sVar.g());
            }
        }
    }

    private CheckableImageButton i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i6) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(t2.h.f14816g, viewGroup, false);
        checkableImageButton.setId(i6);
        t.e(checkableImageButton);
        if (e3.b.g(getContext())) {
            androidx.core.view.g.d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    private void j(int i6) {
        Iterator it = this.f10088m.iterator();
        while (it.hasNext()) {
            ((TextInputLayout.OnEndIconChangedListener) it.next()).a(this.f10079b, i6);
        }
    }

    private void r0(s sVar) {
        sVar.s();
        this.f10099x = sVar.h();
        g();
    }

    private void s0(s sVar) {
        L();
        this.f10099x = null;
        sVar.u();
    }

    private int t(s sVar) {
        int i6 = this.f10086k.f10107c;
        if (i6 == 0) {
            return sVar.d();
        }
        return i6;
    }

    private void t0(boolean z6) {
        if (z6 && n() != null) {
            Drawable mutate = androidx.core.graphics.drawable.a.r(n()).mutate();
            androidx.core.graphics.drawable.a.n(mutate, this.f10079b.getErrorCurrentTextColors());
            this.f10085j.setImageDrawable(mutate);
            return;
        }
        t.a(this.f10079b, this.f10085j, this.f10089n, this.f10090o);
    }

    private void u0() {
        int i6;
        boolean z6;
        FrameLayout frameLayout = this.f10080e;
        int i7 = 8;
        if (this.f10085j.getVisibility() == 0 && !F()) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        frameLayout.setVisibility(i6);
        if (this.f10094s != null && !this.f10096u) {
            z6 = false;
        } else {
            z6 = 8;
        }
        if (E() || F() || !z6) {
            i7 = 0;
        }
        setVisibility(i7);
    }

    private void v0() {
        boolean z6;
        int i6 = 0;
        if (s() != null && this.f10079b.M() && this.f10079b.Z()) {
            z6 = true;
        } else {
            z6 = false;
        }
        CheckableImageButton checkableImageButton = this.f10081f;
        if (!z6) {
            i6 = 8;
        }
        checkableImageButton.setVisibility(i6);
        u0();
        w0();
        if (!z()) {
            this.f10079b.k0();
        }
    }

    private void x0() {
        int i6;
        int visibility = this.f10095t.getVisibility();
        boolean z6 = false;
        if (this.f10094s != null && !this.f10096u) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        if (visibility != i6) {
            s m6 = m();
            if (i6 == 0) {
                z6 = true;
            }
            m6.q(z6);
        }
        u0();
        this.f10095t.setVisibility(i6);
        this.f10079b.k0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean D() {
        if (z() && this.f10085j.isChecked()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean E() {
        if (this.f10080e.getVisibility() == 0 && this.f10085j.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean F() {
        if (this.f10081f.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G(boolean z6) {
        this.f10096u = z6;
        x0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H() {
        v0();
        J();
        I();
        if (m().t()) {
            t0(this.f10079b.Z());
        }
    }

    void I() {
        t.d(this.f10079b, this.f10085j, this.f10089n);
    }

    void J() {
        t.d(this.f10079b, this.f10081f, this.f10082g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(boolean z6) {
        boolean z7;
        boolean isActivated;
        boolean isChecked;
        s m6 = m();
        boolean z8 = true;
        if (m6.l() && (isChecked = this.f10085j.isChecked()) != m6.m()) {
            this.f10085j.setChecked(!isChecked);
            z7 = true;
        } else {
            z7 = false;
        }
        if (m6.j() && (isActivated = this.f10085j.isActivated()) != m6.k()) {
            M(!isActivated);
        } else {
            z8 = z7;
        }
        if (!z6 && !z8) {
            return;
        }
        I();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void M(boolean z6) {
        this.f10085j.setActivated(z6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N(boolean z6) {
        this.f10085j.setCheckable(z6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void O(int i6) {
        CharSequence charSequence;
        if (i6 != 0) {
            charSequence = getResources().getText(i6);
        } else {
            charSequence = null;
        }
        P(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void P(CharSequence charSequence) {
        if (l() != charSequence) {
            this.f10085j.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Q(int i6) {
        Drawable drawable;
        if (i6 != 0) {
            drawable = d.a.b(getContext(), i6);
        } else {
            drawable = null;
        }
        R(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(Drawable drawable) {
        this.f10085j.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.f10079b, this.f10085j, this.f10089n, this.f10090o);
            I();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void S(int i6) {
        if (i6 >= 0) {
            if (i6 != this.f10091p) {
                this.f10091p = i6;
                t.g(this.f10085j, i6);
                t.g(this.f10081f, i6);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("endIconSize cannot be less than 0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T(int i6) {
        boolean z6;
        if (this.f10087l == i6) {
            return;
        }
        s0(m());
        int i7 = this.f10087l;
        this.f10087l = i6;
        j(i7);
        if (i6 != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        Z(z6);
        s m6 = m();
        Q(t(m6));
        O(m6.c());
        N(m6.l());
        if (m6.i(this.f10079b.getBoxBackgroundMode())) {
            r0(m6);
            U(m6.f());
            EditText editText = this.f10097v;
            if (editText != null) {
                m6.n(editText);
                g0(m6);
            }
            t.a(this.f10079b, this.f10085j, this.f10089n, this.f10090o);
            K(true);
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.f10079b.getBoxBackgroundMode() + " is not supported by the end icon mode " + i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U(View.OnClickListener onClickListener) {
        t.h(this.f10085j, onClickListener, this.f10093r);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V(View.OnLongClickListener onLongClickListener) {
        this.f10093r = onLongClickListener;
        t.i(this.f10085j, onLongClickListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W(ImageView.ScaleType scaleType) {
        this.f10092q = scaleType;
        t.j(this.f10085j, scaleType);
        t.j(this.f10081f, scaleType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X(ColorStateList colorStateList) {
        if (this.f10089n != colorStateList) {
            this.f10089n = colorStateList;
            t.a(this.f10079b, this.f10085j, colorStateList, this.f10090o);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Y(PorterDuff.Mode mode) {
        if (this.f10090o != mode) {
            this.f10090o = mode;
            t.a(this.f10079b, this.f10085j, this.f10089n, mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Z(boolean z6) {
        int i6;
        if (E() != z6) {
            CheckableImageButton checkableImageButton = this.f10085j;
            if (z6) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            checkableImageButton.setVisibility(i6);
            u0();
            w0();
            this.f10079b.k0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a0(int i6) {
        Drawable drawable;
        if (i6 != 0) {
            drawable = d.a.b(getContext(), i6);
        } else {
            drawable = null;
        }
        b0(drawable);
        J();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b0(Drawable drawable) {
        this.f10081f.setImageDrawable(drawable);
        v0();
        t.a(this.f10079b, this.f10081f, this.f10082g, this.f10083h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c0(View.OnClickListener onClickListener) {
        t.h(this.f10081f, onClickListener, this.f10084i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d0(View.OnLongClickListener onLongClickListener) {
        this.f10084i = onLongClickListener;
        t.i(this.f10081f, onLongClickListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e0(ColorStateList colorStateList) {
        if (this.f10082g != colorStateList) {
            this.f10082g = colorStateList;
            t.a(this.f10079b, this.f10081f, colorStateList, this.f10083h);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f0(PorterDuff.Mode mode) {
        if (this.f10083h != mode) {
            this.f10083h = mode;
            t.a(this.f10079b, this.f10081f, this.f10082g, mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        this.f10085j.performClick();
        this.f10085j.jumpDrawablesToCurrentState();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h0(int i6) {
        CharSequence charSequence;
        if (i6 != 0) {
            charSequence = getResources().getText(i6);
        } else {
            charSequence = null;
        }
        i0(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i0(CharSequence charSequence) {
        this.f10085j.setContentDescription(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j0(int i6) {
        Drawable drawable;
        if (i6 != 0) {
            drawable = d.a.b(getContext(), i6);
        } else {
            drawable = null;
        }
        k0(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CheckableImageButton k() {
        if (F()) {
            return this.f10081f;
        }
        if (z() && E()) {
            return this.f10085j;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k0(Drawable drawable) {
        this.f10085j.setImageDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence l() {
        return this.f10085j.getContentDescription();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l0(boolean z6) {
        if (z6 && this.f10087l != 1) {
            T(1);
        } else if (!z6) {
            T(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s m() {
        return this.f10086k.c(this.f10087l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m0(ColorStateList colorStateList) {
        this.f10089n = colorStateList;
        t.a(this.f10079b, this.f10085j, colorStateList, this.f10090o);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable n() {
        return this.f10085j.getDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n0(PorterDuff.Mode mode) {
        this.f10090o = mode;
        t.a(this.f10079b, this.f10085j, this.f10089n, mode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int o() {
        return this.f10091p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o0(CharSequence charSequence) {
        CharSequence charSequence2;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        this.f10094s = charSequence2;
        this.f10095t.setText(charSequence);
        x0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int p() {
        return this.f10087l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p0(int i6) {
        TextViewCompat.n(this.f10095t, i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImageView.ScaleType q() {
        return this.f10092q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q0(ColorStateList colorStateList) {
        this.f10095t.setTextColor(colorStateList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CheckableImageButton r() {
        return this.f10085j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable s() {
        return this.f10081f.getDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence u() {
        return this.f10085j.getContentDescription();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable v() {
        return this.f10085j.getDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence w() {
        return this.f10094s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w0() {
        int i6;
        if (this.f10079b.f9993g == null) {
            return;
        }
        if (!E() && !F()) {
            i6 = ViewCompat.F(this.f10079b.f9993g);
        } else {
            i6 = 0;
        }
        ViewCompat.D0(this.f10095t, getContext().getResources().getDimensionPixelSize(t2.d.f14768x), this.f10079b.f9993g.getPaddingTop(), i6, this.f10079b.f9993g.getPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList x() {
        return this.f10095t.getTextColors();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TextView y() {
        return this.f10095t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean z() {
        if (this.f10087l != 0) {
            return true;
        }
        return false;
    }
}
