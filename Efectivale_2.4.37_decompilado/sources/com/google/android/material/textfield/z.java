package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.p0;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.ViewUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class z extends LinearLayout {

    /* renamed from: b, reason: collision with root package name */
    private final TextInputLayout f10160b;

    /* renamed from: e, reason: collision with root package name */
    private final TextView f10161e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f10162f;

    /* renamed from: g, reason: collision with root package name */
    private final CheckableImageButton f10163g;

    /* renamed from: h, reason: collision with root package name */
    private ColorStateList f10164h;

    /* renamed from: i, reason: collision with root package name */
    private PorterDuff.Mode f10165i;

    /* renamed from: j, reason: collision with root package name */
    private int f10166j;

    /* renamed from: k, reason: collision with root package name */
    private ImageView.ScaleType f10167k;

    /* renamed from: l, reason: collision with root package name */
    private View.OnLongClickListener f10168l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f10169m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(TextInputLayout textInputLayout, p0 p0Var) {
        super(textInputLayout.getContext());
        this.f10160b = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(t2.h.f14817h, (ViewGroup) this, false);
        this.f10163g = checkableImageButton;
        t.e(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f10161e = appCompatTextView;
        i(p0Var);
        h(p0Var);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    private void B() {
        int i6;
        int i7 = 8;
        if (this.f10162f != null && !this.f10169m) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        if (this.f10163g.getVisibility() == 0 || i6 == 0) {
            i7 = 0;
        }
        setVisibility(i7);
        this.f10161e.setVisibility(i6);
        this.f10160b.k0();
    }

    private void h(p0 p0Var) {
        this.f10161e.setVisibility(8);
        this.f10161e.setId(t2.f.T);
        this.f10161e.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        ViewCompat.r0(this.f10161e, 1);
        n(p0Var.n(t2.k.x7, 0));
        int i6 = t2.k.y7;
        if (p0Var.s(i6)) {
            o(p0Var.c(i6));
        }
        m(p0Var.p(t2.k.w7));
    }

    private void i(p0 p0Var) {
        if (e3.b.g(getContext())) {
            androidx.core.view.g.c((ViewGroup.MarginLayoutParams) this.f10163g.getLayoutParams(), 0);
        }
        t(null);
        u(null);
        int i6 = t2.k.E7;
        if (p0Var.s(i6)) {
            this.f10164h = e3.b.b(getContext(), p0Var, i6);
        }
        int i7 = t2.k.F7;
        if (p0Var.s(i7)) {
            this.f10165i = ViewUtils.i(p0Var.k(i7, -1), null);
        }
        int i8 = t2.k.B7;
        if (p0Var.s(i8)) {
            r(p0Var.g(i8));
            int i9 = t2.k.A7;
            if (p0Var.s(i9)) {
                q(p0Var.p(i9));
            }
            p(p0Var.a(t2.k.z7, true));
        }
        s(p0Var.f(t2.k.C7, getResources().getDimensionPixelSize(t2.d.P)));
        int i10 = t2.k.D7;
        if (p0Var.s(i10)) {
            v(t.b(p0Var.k(i10, -1)));
        }
    }

    void A() {
        int G;
        EditText editText = this.f10160b.f9993g;
        if (editText == null) {
            return;
        }
        if (j()) {
            G = 0;
        } else {
            G = ViewCompat.G(editText);
        }
        ViewCompat.D0(this.f10161e, G, editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(t2.d.f14768x), editText.getCompoundPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence a() {
        return this.f10162f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList b() {
        return this.f10161e.getTextColors();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TextView c() {
        return this.f10161e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence d() {
        return this.f10163g.getContentDescription();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable e() {
        return this.f10163g.getDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f10166j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImageView.ScaleType g() {
        return this.f10167k;
    }

    boolean j() {
        if (this.f10163g.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(boolean z6) {
        this.f10169m = z6;
        B();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        t.d(this.f10160b, this.f10163g, this.f10164h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(CharSequence charSequence) {
        CharSequence charSequence2;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        this.f10162f = charSequence2;
        this.f10161e.setText(charSequence);
        B();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(int i6) {
        TextViewCompat.n(this.f10161e, i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(ColorStateList colorStateList) {
        this.f10161e.setTextColor(colorStateList);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        A();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(boolean z6) {
        this.f10163g.setCheckable(z6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(CharSequence charSequence) {
        if (d() != charSequence) {
            this.f10163g.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(Drawable drawable) {
        this.f10163g.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.f10160b, this.f10163g, this.f10164h, this.f10165i);
            y(true);
            l();
        } else {
            y(false);
            t(null);
            u(null);
            q(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(int i6) {
        if (i6 >= 0) {
            if (i6 != this.f10166j) {
                this.f10166j = i6;
                t.g(this.f10163g, i6);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("startIconSize cannot be less than 0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(View.OnClickListener onClickListener) {
        t.h(this.f10163g, onClickListener, this.f10168l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(View.OnLongClickListener onLongClickListener) {
        this.f10168l = onLongClickListener;
        t.i(this.f10163g, onLongClickListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(ImageView.ScaleType scaleType) {
        this.f10167k = scaleType;
        t.j(this.f10163g, scaleType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(ColorStateList colorStateList) {
        if (this.f10164h != colorStateList) {
            this.f10164h = colorStateList;
            t.a(this.f10160b, this.f10163g, colorStateList, this.f10165i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(PorterDuff.Mode mode) {
        if (this.f10165i != mode) {
            this.f10165i = mode;
            t.a(this.f10160b, this.f10163g, this.f10164h, mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(boolean z6) {
        int i6;
        if (j() != z6) {
            CheckableImageButton checkableImageButton = this.f10163g;
            if (z6) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            checkableImageButton.setVisibility(i6);
            A();
            B();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z(androidx.core.view.accessibility.p pVar) {
        if (this.f10161e.getVisibility() == 0) {
            pVar.m0(this.f10161e);
            pVar.A0(this.f10161e);
        } else {
            pVar.A0(this.f10163g);
        }
    }
}
