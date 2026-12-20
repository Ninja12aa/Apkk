package com.google.android.material.textfield;

import E0.L;
import E0.V;
import F6.f;
import F6.g;
import F6.o;
import F6.q;
import F6.w;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p253q.D;
import p253q.d0;
import p308t6.r;
import p308t6.v;

/* JADX INFO: compiled from: EndCompoundLayout.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class a extends LinearLayout {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f20395w = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f20396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f20397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CheckableImageButton f20398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f20399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f20400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View.OnLongClickListener f20401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final CheckableImageButton f20402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f20403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f20404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashSet<TextInputLayout.g> f20405j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f20406k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PorterDuff.Mode f20407l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f20408m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    public ImageView.ScaleType f20409n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View.OnLongClickListener f20410o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f20411p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final D f20412q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f20413r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public EditText f20414s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AccessibilityManager f20415t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public F0.b f20416u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0231a f20417v;

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EndCompoundLayout.java */
    public class C0231a extends r {
        public C0231a() {
        }

        @Override // p308t6.r, android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            a.this.b().a();
        }

        @Override // p308t6.r, android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            a.this.b().b();
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    public class b implements TextInputLayout.f {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public final void a(@NonNull TextInputLayout textInputLayout) {
            a aVar = a.this;
            if (aVar.f20414s == textInputLayout.getEditText()) {
                return;
            }
            EditText editText = aVar.f20414s;
            C0231a c0231a = aVar.f20417v;
            if (editText != null) {
                editText.removeTextChangedListener(c0231a);
                if (aVar.f20414s.getOnFocusChangeListener() == aVar.b().e()) {
                    aVar.f20414s.setOnFocusChangeListener(null);
                }
            }
            EditText editText2 = textInputLayout.getEditText();
            aVar.f20414s = editText2;
            if (editText2 != null) {
                editText2.addTextChangedListener(c0231a);
            }
            aVar.b().m(aVar.f20414s);
            aVar.j(aVar.b());
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    public class c implements View.OnAttachStateChangeListener {
        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            AccessibilityManager accessibilityManager;
            int i10 = a.f20395w;
            a aVar = a.this;
            if (aVar.f20416u == null || (accessibilityManager = aVar.f20415t) == null) {
                return;
            }
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            if (aVar.isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new F0.c(aVar.f20416u));
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            AccessibilityManager accessibilityManager;
            int i10 = a.f20395w;
            a aVar = a.this;
            F0.b bVar = aVar.f20416u;
            if (bVar == null || (accessibilityManager = aVar.f20415t) == null) {
                return;
            }
            accessibilityManager.removeTouchExplorationStateChangeListener(new F0.c(bVar));
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseArray<q> f20421a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f20422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f20423c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f20424d;

        public d(a aVar, d0 d0Var) {
            this.f20422b = aVar;
            this.f20423c = d0Var.f34760b.getResourceId(28, 0);
            this.f20424d = d0Var.f34760b.getResourceId(52, 0);
        }
    }

    public a(TextInputLayout textInputLayout, d0 d0Var) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f20404i = 0;
        this.f20405j = new LinkedHashSet<>();
        this.f20417v = new C0231a();
        b bVar = new b();
        this.f20415t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f20396a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f20397b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.f20398c = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.f20402g = checkableImageButtonA2;
        this.f20403h = new d(this, d0Var);
        D d10 = new D(getContext());
        this.f20412q = d10;
        if (d0Var.f34760b.hasValue(38)) {
            this.f20399d = p371x6.c.b(getContext(), d0Var, 38);
        }
        TypedArray typedArray = d0Var.f34760b;
        if (typedArray.hasValue(39)) {
            this.f20400e = v.d(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            i(d0Var.b(37));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        checkableImageButtonA.setImportantForAccessibility(2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setFocusable(false);
        if (!typedArray.hasValue(53)) {
            if (typedArray.hasValue(32)) {
                this.f20406k = p371x6.c.b(getContext(), d0Var, 32);
            }
            if (typedArray.hasValue(33)) {
                this.f20407l = v.d(typedArray.getInt(33, -1), null);
            }
        }
        if (typedArray.hasValue(30)) {
            g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && checkableImageButtonA2.getContentDescription() != (text = typedArray.getText(27))) {
                checkableImageButtonA2.setContentDescription(text);
            }
            checkableImageButtonA2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(53)) {
            if (typedArray.hasValue(54)) {
                this.f20406k = p371x6.c.b(getContext(), d0Var, 54);
            }
            if (typedArray.hasValue(55)) {
                this.f20407l = v.d(typedArray.getInt(55, -1), null);
            }
            g(typedArray.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(51);
            if (checkableImageButtonA2.getContentDescription() != text2) {
                checkableImageButtonA2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f20408m) {
            this.f20408m = dimensionPixelSize;
            checkableImageButtonA2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonA.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType scaleTypeB = F6.r.b(typedArray.getInt(31, -1));
            this.f20409n = scaleTypeB;
            checkableImageButtonA2.setScaleType(scaleTypeB);
            checkableImageButtonA.setScaleType(scaleTypeB);
        }
        d10.setVisibility(8);
        d10.setId(R.id.textinput_suffix_text);
        d10.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        d10.setAccessibilityLiveRegion(1);
        d10.setTextAppearance(typedArray.getResourceId(72, 0));
        if (typedArray.hasValue(73)) {
            d10.setTextColor(d0Var.a(73));
        }
        CharSequence text3 = typedArray.getText(71);
        this.f20411p = TextUtils.isEmpty(text3) ? null : text3;
        d10.setText(text3);
        n();
        frameLayout.addView(checkableImageButtonA2);
        addView(d10);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.f20346e0.add(bVar);
        if (textInputLayout.f20343d != null) {
            bVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new c());
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i10);
        if (p371x6.c.d(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final q b() {
        q gVar;
        int i10 = this.f20404i;
        d dVar = this.f20403h;
        SparseArray<q> sparseArray = dVar.f20421a;
        q wVar = sparseArray.get(i10);
        if (wVar == null) {
            a aVar = dVar.f20422b;
            if (i10 == -1) {
                gVar = new g(aVar);
            } else if (i10 != 0) {
                if (i10 == 1) {
                    wVar = new w(aVar, dVar.f20424d);
                } else if (i10 == 2) {
                    gVar = new f(aVar);
                } else {
                    if (i10 != 3) {
                        throw new IllegalArgumentException(Dc.a.k(i10, "Invalid end icon mode: "));
                    }
                    gVar = new o(aVar);
                }
                sparseArray.append(i10, wVar);
            } else {
                gVar = new F6.v(aVar);
            }
            wVar = gVar;
            sparseArray.append(i10, wVar);
        }
        return wVar;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.f20402g;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        return this.f20412q.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.f20397b.getVisibility() == 0 && this.f20402g.getVisibility() == 0;
    }

    public final boolean e() {
        return this.f20398c.getVisibility() == 0;
    }

    public final void f(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean z12;
        q qVarB = b();
        boolean zK = qVarB.k();
        CheckableImageButton checkableImageButton = this.f20402g;
        boolean z13 = true;
        if (!zK || (z12 = checkableImageButton.f20130d) == qVarB.l()) {
            z11 = false;
        } else {
            checkableImageButton.setChecked(!z12);
            z11 = true;
        }
        if (!(qVarB instanceof o) || (zIsActivated = checkableImageButton.isActivated()) == qVarB.j()) {
            z13 = z11;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z10 || z13) {
            F6.r.c(this.f20396a, checkableImageButton, this.f20406k);
        }
    }

    public final void g(int i10) {
        if (this.f20404i == i10) {
            return;
        }
        q qVarB = b();
        F0.b bVar = this.f20416u;
        AccessibilityManager accessibilityManager = this.f20415t;
        if (bVar != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new F0.c(bVar));
        }
        this.f20416u = null;
        qVarB.s();
        this.f20404i = i10;
        Iterator<TextInputLayout.g> it = this.f20405j.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        h(i10 != 0);
        q qVarB2 = b();
        int iD = this.f20403h.f20423c;
        if (iD == 0) {
            iD = qVarB2.d();
        }
        Drawable drawableA = iD != 0 ? p175l.a.a(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.f20402g;
        checkableImageButton.setImageDrawable(drawableA);
        TextInputLayout textInputLayout = this.f20396a;
        if (drawableA != null) {
            F6.r.a(textInputLayout, checkableImageButton, this.f20406k, this.f20407l);
            F6.r.c(textInputLayout, checkableImageButton, this.f20406k);
        }
        int iC = qVarB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(qVarB2.k());
        if (!qVarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        qVarB2.r();
        F0.b bVarH = qVarB2.h();
        this.f20416u = bVarH;
        if (bVarH != null && accessibilityManager != null) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            if (isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new F0.c(this.f20416u));
            }
        }
        View.OnClickListener onClickListenerF = qVarB2.f();
        View.OnLongClickListener onLongClickListener = this.f20410o;
        checkableImageButton.setOnClickListener(onClickListenerF);
        F6.r.d(checkableImageButton, onLongClickListener);
        EditText editText = this.f20414s;
        if (editText != null) {
            qVarB2.m(editText);
            j(qVarB2);
        }
        F6.r.a(textInputLayout, checkableImageButton, this.f20406k, this.f20407l);
        f(true);
    }

    public final void h(boolean z10) {
        if (d() != z10) {
            this.f20402g.setVisibility(z10 ? 0 : 8);
            k();
            m();
            this.f20396a.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f20398c;
        checkableImageButton.setImageDrawable(drawable);
        l();
        F6.r.a(this.f20396a, checkableImageButton, this.f20399d, this.f20400e);
    }

    public final void j(q qVar) {
        if (this.f20414s == null) {
            return;
        }
        if (qVar.e() != null) {
            this.f20414s.setOnFocusChangeListener(qVar.e());
        }
        if (qVar.g() != null) {
            this.f20402g.setOnFocusChangeListener(qVar.g());
        }
    }

    public final void k() {
        this.f20397b.setVisibility((this.f20402g.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || ((this.f20411p == null || this.f20413r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.f20398c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f20396a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f20355j.f2068q && textInputLayout.m()) ? 0 : 8);
        k();
        m();
        if (this.f20404i != 0) {
            return;
        }
        textInputLayout.q();
    }

    public final void m() {
        int paddingEnd;
        TextInputLayout textInputLayout = this.f20396a;
        if (textInputLayout.f20343d == null) {
            return;
        }
        if (d() || e()) {
            paddingEnd = 0;
        } else {
            EditText editText = textInputLayout.f20343d;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            paddingEnd = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.f20343d.getPaddingTop();
        int paddingBottom = textInputLayout.f20343d.getPaddingBottom();
        WeakHashMap<View, V> weakHashMap2 = L.f1469a;
        this.f20412q.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void n() {
        D d10 = this.f20412q;
        int visibility = d10.getVisibility();
        int i10 = (this.f20411p == null || this.f20413r) ? 8 : 0;
        if (visibility != i10) {
            b().p(i10 == 0);
        }
        k();
        d10.setVisibility(i10);
        this.f20396a.q();
    }
}
