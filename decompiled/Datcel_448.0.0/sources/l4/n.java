package l4;

import U.L;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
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
import c4.AbstractC0530k;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.linn.datcel.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import l0.ViewOnAttachStateChangeListenerC0936T;
import o4.C1035e;
import q.Z;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class n extends LinearLayout {

    /* renamed from: A, reason: collision with root package name */
    public ImageView.ScaleType f14075A;

    /* renamed from: B, reason: collision with root package name */
    public View.OnLongClickListener f14076B;

    /* renamed from: C, reason: collision with root package name */
    public CharSequence f14077C;

    /* renamed from: D, reason: collision with root package name */
    public final Z f14078D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f14079E;

    /* renamed from: F, reason: collision with root package name */
    public EditText f14080F;

    /* renamed from: G, reason: collision with root package name */
    public final AccessibilityManager f14081G;

    /* renamed from: H, reason: collision with root package name */
    public e3.g f14082H;

    /* renamed from: I, reason: collision with root package name */
    public final k f14083I;

    /* renamed from: a, reason: collision with root package name */
    public final TextInputLayout f14084a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f14085b;

    /* renamed from: c, reason: collision with root package name */
    public final CheckableImageButton f14086c;

    /* renamed from: d, reason: collision with root package name */
    public ColorStateList f14087d;

    /* renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f14088e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnLongClickListener f14089f;

    /* renamed from: t, reason: collision with root package name */
    public final CheckableImageButton f14090t;

    /* renamed from: u, reason: collision with root package name */
    public final m f14091u;

    /* renamed from: v, reason: collision with root package name */
    public int f14092v;

    /* renamed from: w, reason: collision with root package name */
    public final LinkedHashSet f14093w;

    /* renamed from: x, reason: collision with root package name */
    public ColorStateList f14094x;

    /* renamed from: y, reason: collision with root package name */
    public PorterDuff.Mode f14095y;

    /* renamed from: z, reason: collision with root package name */
    public int f14096z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(TextInputLayout textInputLayout, C1035e c1035e) {
        super(textInputLayout.getContext());
        CharSequence text;
        int i9 = 1;
        this.f14092v = 0;
        this.f14093w = new LinkedHashSet();
        this.f14083I = new k(this);
        l lVar = new l(this);
        this.f14081G = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f14084a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f14085b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton a2 = a(this, from, R.id.text_input_error_icon);
        this.f14086c = a2;
        CheckableImageButton a4 = a(frameLayout, from, R.id.text_input_end_icon);
        this.f14090t = a4;
        m mVar = new m();
        mVar.f14073c = new SparseArray();
        mVar.f14074d = this;
        TypedArray typedArray = (TypedArray) c1035e.f14638b;
        mVar.f14071a = typedArray.getResourceId(28, 0);
        mVar.f14072b = typedArray.getResourceId(52, 0);
        this.f14091u = mVar;
        Z z8 = new Z(getContext(), null);
        this.f14078D = z8;
        TypedArray typedArray2 = (TypedArray) c1035e.f14638b;
        if (typedArray2.hasValue(38)) {
            this.f14087d = D3.c.F(getContext(), c1035e, 38);
        }
        if (typedArray2.hasValue(39)) {
            this.f14088e = AbstractC0530k.g(typedArray2.getInt(39, -1), null);
        }
        if (typedArray2.hasValue(37)) {
            i(c1035e.u(37));
        }
        a2.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = L.f6624a;
        a2.setImportantForAccessibility(2);
        a2.setClickable(false);
        a2.setPressable(false);
        a2.setFocusable(false);
        if (!typedArray2.hasValue(53)) {
            if (typedArray2.hasValue(32)) {
                this.f14094x = D3.c.F(getContext(), c1035e, 32);
            }
            if (typedArray2.hasValue(33)) {
                this.f14095y = AbstractC0530k.g(typedArray2.getInt(33, -1), null);
            }
        }
        if (typedArray2.hasValue(30)) {
            g(typedArray2.getInt(30, 0));
            if (typedArray2.hasValue(27) && a4.getContentDescription() != (text = typedArray2.getText(27))) {
                a4.setContentDescription(text);
            }
            a4.setCheckable(typedArray2.getBoolean(26, true));
        } else if (typedArray2.hasValue(53)) {
            if (typedArray2.hasValue(54)) {
                this.f14094x = D3.c.F(getContext(), c1035e, 54);
            }
            if (typedArray2.hasValue(55)) {
                this.f14095y = AbstractC0530k.g(typedArray2.getInt(55, -1), null);
            }
            g(typedArray2.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray2.getText(51);
            if (a4.getContentDescription() != text2) {
                a4.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray2.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f14096z) {
            this.f14096z = dimensionPixelSize;
            a4.setMinimumWidth(dimensionPixelSize);
            a4.setMinimumHeight(dimensionPixelSize);
            a2.setMinimumWidth(dimensionPixelSize);
            a2.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray2.hasValue(31)) {
            ImageView.ScaleType e9 = P7.i.e(typedArray2.getInt(31, -1));
            this.f14075A = e9;
            a4.setScaleType(e9);
            a2.setScaleType(e9);
        }
        z8.setVisibility(8);
        z8.setId(R.id.textinput_suffix_text);
        z8.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        z8.setAccessibilityLiveRegion(1);
        z8.setTextAppearance(typedArray2.getResourceId(72, 0));
        if (typedArray2.hasValue(73)) {
            z8.setTextColor(c1035e.t(73));
        }
        CharSequence text3 = typedArray2.getText(71);
        this.f14077C = TextUtils.isEmpty(text3) ? null : text3;
        z8.setText(text3);
        n();
        frameLayout.addView(a4);
        addView(z8);
        addView(frameLayout);
        addView(a2);
        textInputLayout.f10552r0.add(lVar);
        if (textInputLayout.f10536d != null) {
            lVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0936T(this, i9));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i9) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i9);
        if (D3.c.O(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final o b() {
        o eVar;
        int i9 = this.f14092v;
        m mVar = this.f14091u;
        SparseArray sparseArray = (SparseArray) mVar.f14073c;
        o oVar = (o) sparseArray.get(i9);
        if (oVar != null) {
            return oVar;
        }
        n nVar = (n) mVar.f14074d;
        if (i9 == -1) {
            eVar = new e(nVar, 0);
        } else if (i9 == 0) {
            eVar = new e(nVar, 1);
        } else if (i9 == 1) {
            eVar = new v(nVar, mVar.f14072b);
        } else if (i9 == 2) {
            eVar = new d(nVar);
        } else {
            if (i9 != 3) {
                throw new IllegalArgumentException(h.e.i(i9, "Invalid end icon mode: "));
            }
            eVar = new j(nVar);
        }
        sparseArray.append(i9, eVar);
        return eVar;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.f14090t;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap weakHashMap = L.f6624a;
        return this.f14078D.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.f14085b.getVisibility() == 0 && this.f14090t.getVisibility() == 0;
    }

    public final boolean e() {
        return this.f14086c.getVisibility() == 0;
    }

    public final void f(boolean z8) {
        boolean z9;
        boolean isActivated;
        boolean z10;
        o b9 = b();
        boolean k2 = b9.k();
        CheckableImageButton checkableImageButton = this.f14090t;
        boolean z11 = true;
        if (!k2 || (z10 = checkableImageButton.f10452d) == b9.l()) {
            z9 = false;
        } else {
            checkableImageButton.setChecked(!z10);
            z9 = true;
        }
        if (!(b9 instanceof j) || (isActivated = checkableImageButton.isActivated()) == b9.j()) {
            z11 = z9;
        } else {
            checkableImageButton.setActivated(!isActivated);
        }
        if (z8 || z11) {
            P7.i.r(this.f14084a, checkableImageButton, this.f14094x);
        }
    }

    public final void g(int i9) {
        if (this.f14092v == i9) {
            return;
        }
        o b9 = b();
        e3.g gVar = this.f14082H;
        AccessibilityManager accessibilityManager = this.f14081G;
        if (gVar != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new V.b(gVar));
        }
        this.f14082H = null;
        b9.s();
        this.f14092v = i9;
        Iterator it = this.f14093w.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        h(i9 != 0);
        o b10 = b();
        int i10 = this.f14091u.f14071a;
        if (i10 == 0) {
            i10 = b10.d();
        }
        Drawable l = i10 != 0 ? AbstractC1404c.l(getContext(), i10) : null;
        CheckableImageButton checkableImageButton = this.f14090t;
        checkableImageButton.setImageDrawable(l);
        TextInputLayout textInputLayout = this.f14084a;
        if (l != null) {
            P7.i.c(textInputLayout, checkableImageButton, this.f14094x, this.f14095y);
            P7.i.r(textInputLayout, checkableImageButton, this.f14094x);
        }
        int c3 = b10.c();
        CharSequence text = c3 != 0 ? getResources().getText(c3) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(b10.k());
        if (!b10.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i9);
        }
        b10.r();
        e3.g h9 = b10.h();
        this.f14082H = h9;
        if (h9 != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = L.f6624a;
            if (isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new V.b(this.f14082H));
            }
        }
        View.OnClickListener f9 = b10.f();
        View.OnLongClickListener onLongClickListener = this.f14076B;
        checkableImageButton.setOnClickListener(f9);
        P7.i.v(checkableImageButton, onLongClickListener);
        EditText editText = this.f14080F;
        if (editText != null) {
            b10.m(editText);
            j(b10);
        }
        P7.i.c(textInputLayout, checkableImageButton, this.f14094x, this.f14095y);
        f(true);
    }

    public final void h(boolean z8) {
        if (d() != z8) {
            this.f14090t.setVisibility(z8 ? 0 : 8);
            k();
            m();
            this.f14084a.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f14086c;
        checkableImageButton.setImageDrawable(drawable);
        l();
        P7.i.c(this.f14084a, checkableImageButton, this.f14087d, this.f14088e);
    }

    public final void j(o oVar) {
        if (this.f14080F == null) {
            return;
        }
        if (oVar.e() != null) {
            this.f14080F.setOnFocusChangeListener(oVar.e());
        }
        if (oVar.g() != null) {
            this.f14090t.setOnFocusChangeListener(oVar.g());
        }
    }

    public final void k() {
        this.f14085b.setVisibility((this.f14090t.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || !((this.f14077C == null || this.f14079E) ? 8 : false)) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.f14086c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f14084a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f10560w.f14123q && textInputLayout.m()) ? 0 : 8);
        k();
        m();
        if (this.f14092v != 0) {
            return;
        }
        textInputLayout.q();
    }

    public final void m() {
        int i9;
        TextInputLayout textInputLayout = this.f14084a;
        if (textInputLayout.f10536d == null) {
            return;
        }
        if (d() || e()) {
            i9 = 0;
        } else {
            EditText editText = textInputLayout.f10536d;
            WeakHashMap weakHashMap = L.f6624a;
            i9 = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.f10536d.getPaddingTop();
        int paddingBottom = textInputLayout.f10536d.getPaddingBottom();
        WeakHashMap weakHashMap2 = L.f6624a;
        this.f14078D.setPaddingRelative(dimensionPixelSize, paddingTop, i9, paddingBottom);
    }

    public final void n() {
        Z z8 = this.f14078D;
        int visibility = z8.getVisibility();
        int i9 = (this.f14077C == null || this.f14079E) ? 8 : 0;
        if (visibility != i9) {
            b().p(i9 == 0);
        }
        k();
        z8.setVisibility(i9);
        this.f14084a.q();
    }
}
