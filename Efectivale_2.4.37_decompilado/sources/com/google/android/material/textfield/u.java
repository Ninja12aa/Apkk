package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class u {
    private ColorStateList A;
    private Typeface B;

    /* renamed from: a, reason: collision with root package name */
    private final int f10113a;

    /* renamed from: b, reason: collision with root package name */
    private final int f10114b;

    /* renamed from: c, reason: collision with root package name */
    private final int f10115c;

    /* renamed from: d, reason: collision with root package name */
    private final TimeInterpolator f10116d;

    /* renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f10117e;

    /* renamed from: f, reason: collision with root package name */
    private final TimeInterpolator f10118f;

    /* renamed from: g, reason: collision with root package name */
    private final Context f10119g;

    /* renamed from: h, reason: collision with root package name */
    private final TextInputLayout f10120h;

    /* renamed from: i, reason: collision with root package name */
    private LinearLayout f10121i;

    /* renamed from: j, reason: collision with root package name */
    private int f10122j;

    /* renamed from: k, reason: collision with root package name */
    private FrameLayout f10123k;

    /* renamed from: l, reason: collision with root package name */
    private Animator f10124l;

    /* renamed from: m, reason: collision with root package name */
    private final float f10125m;

    /* renamed from: n, reason: collision with root package name */
    private int f10126n;

    /* renamed from: o, reason: collision with root package name */
    private int f10127o;

    /* renamed from: p, reason: collision with root package name */
    private CharSequence f10128p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f10129q;

    /* renamed from: r, reason: collision with root package name */
    private TextView f10130r;

    /* renamed from: s, reason: collision with root package name */
    private CharSequence f10131s;

    /* renamed from: t, reason: collision with root package name */
    private int f10132t;

    /* renamed from: u, reason: collision with root package name */
    private int f10133u;

    /* renamed from: v, reason: collision with root package name */
    private ColorStateList f10134v;

    /* renamed from: w, reason: collision with root package name */
    private CharSequence f10135w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f10136x;

    /* renamed from: y, reason: collision with root package name */
    private TextView f10137y;

    /* renamed from: z, reason: collision with root package name */
    private int f10138z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f10139a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f10140b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10141c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f10142d;

        a(int i6, TextView textView, int i7, TextView textView2) {
            this.f10139a = i6;
            this.f10140b = textView;
            this.f10141c = i7;
            this.f10142d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u.this.f10126n = this.f10139a;
            u.this.f10124l = null;
            TextView textView = this.f10140b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f10141c == 1 && u.this.f10130r != null) {
                    u.this.f10130r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f10142d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f10142d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f10142d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f10142d.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = u.this.f10120h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public u(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f10119g = context;
        this.f10120h = textInputLayout;
        this.f10125m = context.getResources().getDimensionPixelSize(t2.d.f14753i);
        int i6 = t2.b.G;
        this.f10113a = c3.a.f(context, i6, 217);
        this.f10114b = c3.a.f(context, t2.b.D, 167);
        this.f10115c = c3.a.f(context, i6, 167);
        int i7 = t2.b.I;
        this.f10116d = c3.a.g(context, i7, u2.a.f15240d);
        TimeInterpolator timeInterpolator = u2.a.f15237a;
        this.f10117e = c3.a.g(context, i7, timeInterpolator);
        this.f10118f = c3.a.g(context, t2.b.K, timeInterpolator);
    }

    private void D(int i6, int i7) {
        TextView m6;
        TextView m7;
        if (i6 == i7) {
            return;
        }
        if (i7 != 0 && (m7 = m(i7)) != null) {
            m7.setVisibility(0);
            m7.setAlpha(1.0f);
        }
        if (i6 != 0 && (m6 = m(i6)) != null) {
            m6.setVisibility(4);
            if (i6 == 1) {
                m6.setText((CharSequence) null);
            }
        }
        this.f10126n = i7;
    }

    private void M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void O(ViewGroup viewGroup, int i6) {
        if (i6 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean P(TextView textView, CharSequence charSequence) {
        if (ViewCompat.U(this.f10120h) && this.f10120h.isEnabled()) {
            if (this.f10127o != this.f10126n || textView == null || !TextUtils.equals(textView.getText(), charSequence)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private void S(int i6, int i7, boolean z6) {
        u uVar;
        if (i6 == i7) {
            return;
        }
        if (z6) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f10124l = animatorSet;
            ArrayList arrayList = new ArrayList();
            uVar = this;
            uVar.i(arrayList, this.f10136x, this.f10137y, 2, i6, i7);
            uVar.i(arrayList, uVar.f10129q, uVar.f10130r, 1, i6, i7);
            u2.b.a(animatorSet, arrayList);
            animatorSet.addListener(new a(i7, m(i6), i6, m(i7)));
            animatorSet.start();
        } else {
            uVar = this;
            D(i6, i7);
        }
        uVar.f10120h.l0();
        uVar.f10120h.p0(z6);
        uVar.f10120h.v0();
    }

    private boolean g() {
        if (this.f10121i != null && this.f10120h.getEditText() != null) {
            return true;
        }
        return false;
    }

    private void i(List list, boolean z6, TextView textView, int i6, int i7, int i8) {
        boolean z7;
        if (textView != null && z6) {
            if (i6 != i8 && i6 != i7) {
                return;
            }
            if (i8 == i6) {
                z7 = true;
            } else {
                z7 = false;
            }
            ObjectAnimator j6 = j(textView, z7);
            if (i6 == i8 && i7 != 0) {
                j6.setStartDelay(this.f10115c);
            }
            list.add(j6);
            if (i8 == i6 && i7 != 0) {
                ObjectAnimator k6 = k(textView);
                k6.setStartDelay(this.f10115c);
                list.add(k6);
            }
        }
    }

    private ObjectAnimator j(TextView textView, boolean z6) {
        float f6;
        int i6;
        TimeInterpolator timeInterpolator;
        if (z6) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, f6);
        if (z6) {
            i6 = this.f10114b;
        } else {
            i6 = this.f10115c;
        }
        ofFloat.setDuration(i6);
        if (z6) {
            timeInterpolator = this.f10117e;
        } else {
            timeInterpolator = this.f10118f;
        }
        ofFloat.setInterpolator(timeInterpolator);
        return ofFloat;
    }

    private ObjectAnimator k(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f10125m, 0.0f);
        ofFloat.setDuration(this.f10113a);
        ofFloat.setInterpolator(this.f10116d);
        return ofFloat;
    }

    private TextView m(int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                return null;
            }
            return this.f10137y;
        }
        return this.f10130r;
    }

    private int v(boolean z6, int i6, int i7) {
        if (z6) {
            return this.f10119g.getResources().getDimensionPixelSize(i6);
        }
        return i7;
    }

    private boolean y(int i6) {
        if (i6 == 1 && this.f10130r != null && !TextUtils.isEmpty(this.f10128p)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A() {
        return this.f10129q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean B() {
        return this.f10136x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C(TextView textView, int i6) {
        FrameLayout frameLayout;
        if (this.f10121i == null) {
            return;
        }
        if (z(i6) && (frameLayout = this.f10123k) != null) {
            frameLayout.removeView(textView);
        } else {
            this.f10121i.removeView(textView);
        }
        int i7 = this.f10122j - 1;
        this.f10122j = i7;
        O(this.f10121i, i7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E(int i6) {
        this.f10132t = i6;
        TextView textView = this.f10130r;
        if (textView != null) {
            ViewCompat.r0(textView, i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F(CharSequence charSequence) {
        this.f10131s = charSequence;
        TextView textView = this.f10130r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G(boolean z6) {
        if (this.f10129q == z6) {
            return;
        }
        h();
        if (z6) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f10119g);
            this.f10130r = appCompatTextView;
            appCompatTextView.setId(t2.f.Q);
            this.f10130r.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f10130r.setTypeface(typeface);
            }
            H(this.f10133u);
            I(this.f10134v);
            F(this.f10131s);
            E(this.f10132t);
            this.f10130r.setVisibility(4);
            e(this.f10130r, 0);
        } else {
            w();
            C(this.f10130r, 0);
            this.f10130r = null;
            this.f10120h.l0();
            this.f10120h.v0();
        }
        this.f10129q = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H(int i6) {
        this.f10133u = i6;
        TextView textView = this.f10130r;
        if (textView != null) {
            this.f10120h.Y(textView, i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I(ColorStateList colorStateList) {
        this.f10134v = colorStateList;
        TextView textView = this.f10130r;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J(int i6) {
        this.f10138z = i6;
        TextView textView = this.f10137y;
        if (textView != null) {
            TextViewCompat.n(textView, i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(boolean z6) {
        if (this.f10136x == z6) {
            return;
        }
        h();
        if (z6) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f10119g);
            this.f10137y = appCompatTextView;
            appCompatTextView.setId(t2.f.R);
            this.f10137y.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f10137y.setTypeface(typeface);
            }
            this.f10137y.setVisibility(4);
            ViewCompat.r0(this.f10137y, 1);
            J(this.f10138z);
            L(this.A);
            e(this.f10137y, 1);
            this.f10137y.setAccessibilityDelegate(new b());
        } else {
            x();
            C(this.f10137y, 1);
            this.f10137y = null;
            this.f10120h.l0();
            this.f10120h.v0();
        }
        this.f10136x = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void L(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f10137y;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N(Typeface typeface) {
        if (typeface != this.B) {
            this.B = typeface;
            M(this.f10130r, typeface);
            M(this.f10137y, typeface);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Q(CharSequence charSequence) {
        h();
        this.f10128p = charSequence;
        this.f10130r.setText(charSequence);
        int i6 = this.f10126n;
        if (i6 != 1) {
            this.f10127o = 1;
        }
        S(i6, this.f10127o, P(this.f10130r, charSequence));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(CharSequence charSequence) {
        h();
        this.f10135w = charSequence;
        this.f10137y.setText(charSequence);
        int i6 = this.f10126n;
        if (i6 != 2) {
            this.f10127o = 2;
        }
        S(i6, this.f10127o, P(this.f10137y, charSequence));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(TextView textView, int i6) {
        if (this.f10121i == null && this.f10123k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f10119g);
            this.f10121i = linearLayout;
            linearLayout.setOrientation(0);
            this.f10120h.addView(this.f10121i, -1, -2);
            this.f10123k = new FrameLayout(this.f10119g);
            this.f10121i.addView(this.f10123k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f10120h.getEditText() != null) {
                f();
            }
        }
        if (z(i6)) {
            this.f10123k.setVisibility(0);
            this.f10123k.addView(textView);
        } else {
            this.f10121i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f10121i.setVisibility(0);
        this.f10122j++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        if (g()) {
            EditText editText = this.f10120h.getEditText();
            boolean g6 = e3.b.g(this.f10119g);
            LinearLayout linearLayout = this.f10121i;
            int i6 = t2.d.f14766v;
            ViewCompat.D0(linearLayout, v(g6, i6, ViewCompat.G(editText)), v(g6, t2.d.f14767w, this.f10119g.getResources().getDimensionPixelSize(t2.d.f14765u)), v(g6, i6, ViewCompat.F(editText)), 0);
        }
    }

    void h() {
        Animator animator = this.f10124l;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean l() {
        return y(this.f10127o);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int n() {
        return this.f10132t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence o() {
        return this.f10131s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence p() {
        return this.f10128p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int q() {
        TextView textView = this.f10130r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList r() {
        TextView textView = this.f10130r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence s() {
        return this.f10135w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View t() {
        return this.f10137y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int u() {
        TextView textView = this.f10137y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w() {
        this.f10128p = null;
        h();
        if (this.f10126n == 1) {
            if (this.f10136x && !TextUtils.isEmpty(this.f10135w)) {
                this.f10127o = 2;
            } else {
                this.f10127o = 0;
            }
        }
        S(this.f10126n, this.f10127o, P(this.f10130r, ""));
    }

    void x() {
        h();
        int i6 = this.f10126n;
        if (i6 == 2) {
            this.f10127o = 0;
        }
        S(i6, this.f10127o, P(this.f10137y, ""));
    }

    boolean z(int i6) {
        if (i6 == 0 || i6 == 1) {
            return true;
        }
        return false;
    }
}
