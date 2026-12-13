package com.google.android.material.textfield;

import B2.v;
import D2.p;
import D3.c;
import E2.e;
import J.d;
import N1.C0150k;
import P3.a;
import S.b;
import S0.f0;
import S1.i;
import U.F;
import U.L;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.G;
import c4.AbstractC0522c;
import c4.AbstractC0530k;
import c4.C0521b;
import com.google.android.material.internal.CheckableImageButton;
import f4.C0723a;
import i4.C0811a;
import i4.InterfaceC0813c;
import i4.f;
import i4.g;
import i4.j;
import i4.k;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import l4.C0975A;
import l4.l;
import l4.n;
import l4.q;
import l4.r;
import l4.u;
import l4.w;
import l4.x;
import l4.y;
import l4.z;
import n4.AbstractC1008a;
import o4.C1035e;
import org.apache.tika.utils.StringUtils;
import q.AbstractC1125m0;
import q.C1137t;
import q.Z;
import r2.AbstractC1192f;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: O0, reason: collision with root package name */
    public static final int[][] f10493O0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* renamed from: A, reason: collision with root package name */
    public z f10494A;

    /* renamed from: A0, reason: collision with root package name */
    public ColorStateList f10495A0;

    /* renamed from: B, reason: collision with root package name */
    public Z f10496B;

    /* renamed from: B0, reason: collision with root package name */
    public int f10497B0;

    /* renamed from: C, reason: collision with root package name */
    public int f10498C;

    /* renamed from: C0, reason: collision with root package name */
    public int f10499C0;

    /* renamed from: D, reason: collision with root package name */
    public int f10500D;

    /* renamed from: D0, reason: collision with root package name */
    public int f10501D0;

    /* renamed from: E, reason: collision with root package name */
    public CharSequence f10502E;

    /* renamed from: E0, reason: collision with root package name */
    public int f10503E0;

    /* renamed from: F, reason: collision with root package name */
    public boolean f10504F;

    /* renamed from: F0, reason: collision with root package name */
    public int f10505F0;

    /* renamed from: G, reason: collision with root package name */
    public Z f10506G;

    /* renamed from: G0, reason: collision with root package name */
    public boolean f10507G0;

    /* renamed from: H, reason: collision with root package name */
    public ColorStateList f10508H;

    /* renamed from: H0, reason: collision with root package name */
    public final C0521b f10509H0;

    /* renamed from: I, reason: collision with root package name */
    public int f10510I;

    /* renamed from: I0, reason: collision with root package name */
    public boolean f10511I0;

    /* renamed from: J, reason: collision with root package name */
    public i f10512J;

    /* renamed from: J0, reason: collision with root package name */
    public boolean f10513J0;

    /* renamed from: K, reason: collision with root package name */
    public i f10514K;

    /* renamed from: K0, reason: collision with root package name */
    public ValueAnimator f10515K0;

    /* renamed from: L, reason: collision with root package name */
    public ColorStateList f10516L;

    /* renamed from: L0, reason: collision with root package name */
    public boolean f10517L0;

    /* renamed from: M, reason: collision with root package name */
    public ColorStateList f10518M;

    /* renamed from: M0, reason: collision with root package name */
    public boolean f10519M0;

    /* renamed from: N, reason: collision with root package name */
    public ColorStateList f10520N;

    /* renamed from: N0, reason: collision with root package name */
    public boolean f10521N0;

    /* renamed from: O, reason: collision with root package name */
    public ColorStateList f10522O;
    public boolean P;

    /* renamed from: Q, reason: collision with root package name */
    public CharSequence f10523Q;

    /* renamed from: R, reason: collision with root package name */
    public boolean f10524R;

    /* renamed from: S, reason: collision with root package name */
    public g f10525S;

    /* renamed from: T, reason: collision with root package name */
    public g f10526T;

    /* renamed from: U, reason: collision with root package name */
    public StateListDrawable f10527U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f10528V;

    /* renamed from: W, reason: collision with root package name */
    public g f10529W;

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f10530a;

    /* renamed from: a0, reason: collision with root package name */
    public g f10531a0;

    /* renamed from: b, reason: collision with root package name */
    public final w f10532b;

    /* renamed from: b0, reason: collision with root package name */
    public k f10533b0;

    /* renamed from: c, reason: collision with root package name */
    public final n f10534c;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f10535c0;

    /* renamed from: d, reason: collision with root package name */
    public EditText f10536d;
    public final int d0;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f10537e;

    /* renamed from: e0, reason: collision with root package name */
    public int f10538e0;

    /* renamed from: f, reason: collision with root package name */
    public int f10539f;

    /* renamed from: f0, reason: collision with root package name */
    public int f10540f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f10541g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f10542h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f10543i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f10544j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f10545k0;

    /* renamed from: l0, reason: collision with root package name */
    public final Rect f10546l0;

    /* renamed from: m0, reason: collision with root package name */
    public final Rect f10547m0;

    /* renamed from: n0, reason: collision with root package name */
    public final RectF f10548n0;

    /* renamed from: o0, reason: collision with root package name */
    public Typeface f10549o0;

    /* renamed from: p0, reason: collision with root package name */
    public ColorDrawable f10550p0;

    /* renamed from: q0, reason: collision with root package name */
    public int f10551q0;

    /* renamed from: r0, reason: collision with root package name */
    public final LinkedHashSet f10552r0;

    /* renamed from: s0, reason: collision with root package name */
    public ColorDrawable f10553s0;

    /* renamed from: t, reason: collision with root package name */
    public int f10554t;

    /* renamed from: t0, reason: collision with root package name */
    public int f10555t0;

    /* renamed from: u, reason: collision with root package name */
    public int f10556u;

    /* renamed from: u0, reason: collision with root package name */
    public Drawable f10557u0;

    /* renamed from: v, reason: collision with root package name */
    public int f10558v;

    /* renamed from: v0, reason: collision with root package name */
    public ColorStateList f10559v0;

    /* renamed from: w, reason: collision with root package name */
    public final r f10560w;

    /* renamed from: w0, reason: collision with root package name */
    public ColorStateList f10561w0;

    /* renamed from: x, reason: collision with root package name */
    public boolean f10562x;

    /* renamed from: x0, reason: collision with root package name */
    public int f10563x0;

    /* renamed from: y, reason: collision with root package name */
    public int f10564y;

    /* renamed from: y0, reason: collision with root package name */
    public int f10565y0;

    /* renamed from: z, reason: collision with root package name */
    public boolean f10566z;

    /* renamed from: z0, reason: collision with root package name */
    public int f10567z0;

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        super(AbstractC1008a.a(context, attributeSet, com.linn.datcel.R.attr.textInputStyle, com.linn.datcel.R.style.Widget_Design_TextInputLayout), attributeSet, com.linn.datcel.R.attr.textInputStyle);
        this.f10539f = -1;
        this.f10554t = -1;
        this.f10556u = -1;
        this.f10558v = -1;
        this.f10560w = new r(this);
        this.f10494A = new f0(27);
        this.f10546l0 = new Rect();
        this.f10547m0 = new Rect();
        this.f10548n0 = new RectF();
        this.f10552r0 = new LinkedHashSet();
        C0521b c0521b = new C0521b(this);
        this.f10509H0 = c0521b;
        this.f10521N0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f10530a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = a.f5305a;
        c0521b.f9764Q = linearInterpolator;
        c0521b.h(false);
        c0521b.P = linearInterpolator;
        c0521b.h(false);
        if (c0521b.f9785g != 8388659) {
            c0521b.f9785g = 8388659;
            c0521b.h(false);
        }
        int[] iArr = O3.a.f4985A;
        AbstractC0530k.a(context2, attributeSet, com.linn.datcel.R.attr.textInputStyle, com.linn.datcel.R.style.Widget_Design_TextInputLayout);
        AbstractC0530k.b(context2, attributeSet, iArr, com.linn.datcel.R.attr.textInputStyle, com.linn.datcel.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.linn.datcel.R.attr.textInputStyle, com.linn.datcel.R.style.Widget_Design_TextInputLayout);
        C1035e c1035e = new C1035e(context2, obtainStyledAttributes);
        w wVar = new w(this, c1035e);
        this.f10532b = wVar;
        this.P = obtainStyledAttributes.getBoolean(48, true);
        setHint(obtainStyledAttributes.getText(4));
        this.f10513J0 = obtainStyledAttributes.getBoolean(47, true);
        this.f10511I0 = obtainStyledAttributes.getBoolean(42, true);
        if (obtainStyledAttributes.hasValue(6)) {
            setMinEms(obtainStyledAttributes.getInt(6, -1));
        } else if (obtainStyledAttributes.hasValue(3)) {
            setMinWidth(obtainStyledAttributes.getDimensionPixelSize(3, -1));
        }
        if (obtainStyledAttributes.hasValue(5)) {
            setMaxEms(obtainStyledAttributes.getInt(5, -1));
        } else if (obtainStyledAttributes.hasValue(2)) {
            setMaxWidth(obtainStyledAttributes.getDimensionPixelSize(2, -1));
        }
        this.f10533b0 = k.b(context2, attributeSet, com.linn.datcel.R.attr.textInputStyle, com.linn.datcel.R.style.Widget_Design_TextInputLayout).a();
        this.d0 = context2.getResources().getDimensionPixelOffset(com.linn.datcel.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f10540f0 = obtainStyledAttributes.getDimensionPixelOffset(9, 0);
        this.f10542h0 = obtainStyledAttributes.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.linn.datcel.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f10543i0 = obtainStyledAttributes.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.linn.datcel.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f10541g0 = this.f10542h0;
        float dimension = obtainStyledAttributes.getDimension(13, -1.0f);
        float dimension2 = obtainStyledAttributes.getDimension(12, -1.0f);
        float dimension3 = obtainStyledAttributes.getDimension(10, -1.0f);
        float dimension4 = obtainStyledAttributes.getDimension(11, -1.0f);
        j e9 = this.f10533b0.e();
        if (dimension >= 0.0f) {
            e9.f12511e = new C0811a(dimension);
        }
        if (dimension2 >= 0.0f) {
            e9.f12512f = new C0811a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            e9.f12513g = new C0811a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            e9.f12514h = new C0811a(dimension4);
        }
        this.f10533b0 = e9.a();
        ColorStateList F5 = c.F(context2, c1035e, 7);
        if (F5 != null) {
            int defaultColor = F5.getDefaultColor();
            this.f10497B0 = defaultColor;
            this.f10545k0 = defaultColor;
            if (F5.isStateful()) {
                this.f10499C0 = F5.getColorForState(new int[]{-16842910}, -1);
                this.f10501D0 = F5.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f10503E0 = F5.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f10501D0 = this.f10497B0;
                ColorStateList c3 = d.c(context2, com.linn.datcel.R.color.mtrl_filled_background_color);
                this.f10499C0 = c3.getColorForState(new int[]{-16842910}, -1);
                this.f10503E0 = c3.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f10545k0 = 0;
            this.f10497B0 = 0;
            this.f10499C0 = 0;
            this.f10501D0 = 0;
            this.f10503E0 = 0;
        }
        if (obtainStyledAttributes.hasValue(1)) {
            ColorStateList t5 = c1035e.t(1);
            this.f10561w0 = t5;
            this.f10559v0 = t5;
        }
        ColorStateList F8 = c.F(context2, c1035e, 14);
        this.f10567z0 = obtainStyledAttributes.getColor(14, 0);
        this.f10563x0 = context2.getColor(com.linn.datcel.R.color.mtrl_textinput_default_box_stroke_color);
        this.f10505F0 = context2.getColor(com.linn.datcel.R.color.mtrl_textinput_disabled_color);
        this.f10565y0 = context2.getColor(com.linn.datcel.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (F8 != null) {
            setBoxStrokeColorStateList(F8);
        }
        if (obtainStyledAttributes.hasValue(15)) {
            setBoxStrokeErrorColor(c.F(context2, c1035e, 15));
        }
        if (obtainStyledAttributes.getResourceId(49, -1) != -1) {
            setHintTextAppearance(obtainStyledAttributes.getResourceId(49, 0));
        }
        this.f10520N = c1035e.t(24);
        this.f10522O = c1035e.t(25);
        int resourceId = obtainStyledAttributes.getResourceId(40, 0);
        CharSequence text = obtainStyledAttributes.getText(35);
        int i9 = obtainStyledAttributes.getInt(34, 1);
        boolean z8 = obtainStyledAttributes.getBoolean(36, false);
        int resourceId2 = obtainStyledAttributes.getResourceId(45, 0);
        boolean z9 = obtainStyledAttributes.getBoolean(44, false);
        CharSequence text2 = obtainStyledAttributes.getText(43);
        int resourceId3 = obtainStyledAttributes.getResourceId(57, 0);
        CharSequence text3 = obtainStyledAttributes.getText(56);
        boolean z10 = obtainStyledAttributes.getBoolean(18, false);
        setCounterMaxLength(obtainStyledAttributes.getInt(19, -1));
        this.f10500D = obtainStyledAttributes.getResourceId(22, 0);
        this.f10498C = obtainStyledAttributes.getResourceId(20, 0);
        setBoxBackgroundMode(obtainStyledAttributes.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i9);
        setCounterOverflowTextAppearance(this.f10498C);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f10500D);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (obtainStyledAttributes.hasValue(41)) {
            setErrorTextColor(c1035e.t(41));
        }
        if (obtainStyledAttributes.hasValue(46)) {
            setHelperTextColor(c1035e.t(46));
        }
        if (obtainStyledAttributes.hasValue(50)) {
            setHintTextColor(c1035e.t(50));
        }
        if (obtainStyledAttributes.hasValue(23)) {
            setCounterTextColor(c1035e.t(23));
        }
        if (obtainStyledAttributes.hasValue(21)) {
            setCounterOverflowTextColor(c1035e.t(21));
        }
        if (obtainStyledAttributes.hasValue(58)) {
            setPlaceholderTextColor(c1035e.t(58));
        }
        n nVar = new n(this, c1035e);
        this.f10534c = nVar;
        boolean z11 = obtainStyledAttributes.getBoolean(0, true);
        c1035e.A();
        setImportantForAccessibility(2);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26 && i10 >= 26) {
            F.b(this, 1);
        }
        frameLayout.addView(wVar);
        frameLayout.addView(nVar);
        addView(frameLayout);
        setEnabled(z11);
        setHelperTextEnabled(z9);
        setErrorEnabled(z8);
        setCounterEnabled(z10);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f10536d;
        if (!(editText instanceof AutoCompleteTextView) || e.s(editText)) {
            return this.f10525S;
        }
        int g2 = AbstractC1192f.g(this.f10536d, com.linn.datcel.R.attr.colorControlHighlight);
        int i9 = this.f10538e0;
        int[][] iArr = f10493O0;
        if (i9 != 2) {
            if (i9 != 1) {
                return null;
            }
            g gVar = this.f10525S;
            int i10 = this.f10545k0;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{AbstractC1192f.l(0.1f, g2, i10), i10}), gVar, gVar);
        }
        Context context = getContext();
        g gVar2 = this.f10525S;
        TypedValue A8 = D2.e.A(com.linn.datcel.R.attr.colorSurface, context, "TextInputLayout");
        int i11 = A8.resourceId;
        int color = i11 != 0 ? context.getColor(i11) : A8.data;
        g gVar3 = new g(gVar2.f12493a.f12469a);
        int l = AbstractC1192f.l(0.1f, g2, color);
        gVar3.j(new ColorStateList(iArr, new int[]{l, 0}));
        gVar3.setTint(color);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{l, color});
        g gVar4 = new g(gVar2.f12493a.f12469a);
        gVar4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar3, gVar4), gVar2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f10527U == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f10527U = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f10527U.addState(new int[0], f(false));
        }
        return this.f10527U;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f10526T == null) {
            this.f10526T = f(true);
        }
        return this.f10526T;
    }

    public static void k(ViewGroup viewGroup, boolean z8) {
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = viewGroup.getChildAt(i9);
            childAt.setEnabled(z8);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z8);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f10536d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f10536d = editText;
        int i9 = this.f10539f;
        if (i9 != -1) {
            setMinEms(i9);
        } else {
            setMinWidth(this.f10556u);
        }
        int i10 = this.f10554t;
        if (i10 != -1) {
            setMaxEms(i10);
        } else {
            setMaxWidth(this.f10558v);
        }
        this.f10528V = false;
        i();
        setTextInputAccessibilityDelegate(new y(this));
        Typeface typeface = this.f10536d.getTypeface();
        C0521b c0521b = this.f10509H0;
        c0521b.m(typeface);
        float textSize = this.f10536d.getTextSize();
        if (c0521b.f9786h != textSize) {
            c0521b.f9786h = textSize;
            c0521b.h(false);
        }
        int i11 = Build.VERSION.SDK_INT;
        float letterSpacing = this.f10536d.getLetterSpacing();
        if (c0521b.f9770W != letterSpacing) {
            c0521b.f9770W = letterSpacing;
            c0521b.h(false);
        }
        int gravity = this.f10536d.getGravity();
        int i12 = (gravity & (-113)) | 48;
        if (c0521b.f9785g != i12) {
            c0521b.f9785g = i12;
            c0521b.h(false);
        }
        if (c0521b.f9783f != gravity) {
            c0521b.f9783f = gravity;
            c0521b.h(false);
        }
        this.f10536d.addTextChangedListener(new x(this));
        if (this.f10559v0 == null) {
            this.f10559v0 = this.f10536d.getHintTextColors();
        }
        if (this.P) {
            if (TextUtils.isEmpty(this.f10523Q)) {
                CharSequence hint = this.f10536d.getHint();
                this.f10537e = hint;
                setHint(hint);
                this.f10536d.setHint((CharSequence) null);
            }
            this.f10524R = true;
        }
        if (i11 >= 29) {
            p();
        }
        if (this.f10496B != null) {
            n(this.f10536d.getText());
        }
        r();
        this.f10560w.b();
        this.f10532b.bringToFront();
        n nVar = this.f10534c;
        nVar.bringToFront();
        Iterator it = this.f10552r0.iterator();
        while (it.hasNext()) {
            ((l) it.next()).a(this);
        }
        nVar.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f10523Q)) {
            return;
        }
        this.f10523Q = charSequence;
        C0521b c0521b = this.f10509H0;
        if (charSequence == null || !TextUtils.equals(c0521b.f9749A, charSequence)) {
            c0521b.f9749A = charSequence;
            c0521b.f9750B = null;
            Bitmap bitmap = c0521b.f9753E;
            if (bitmap != null) {
                bitmap.recycle();
                c0521b.f9753E = null;
            }
            c0521b.h(false);
        }
        if (this.f10507G0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z8) {
        if (this.f10504F == z8) {
            return;
        }
        if (z8) {
            Z z9 = this.f10506G;
            if (z9 != null) {
                this.f10530a.addView(z9);
                this.f10506G.setVisibility(0);
            }
        } else {
            Z z10 = this.f10506G;
            if (z10 != null) {
                z10.setVisibility(8);
            }
            this.f10506G = null;
        }
        this.f10504F = z8;
    }

    public final void a(float f9) {
        int i9 = 2;
        C0521b c0521b = this.f10509H0;
        if (c0521b.f9776b == f9) {
            return;
        }
        if (this.f10515K0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f10515K0 = valueAnimator;
            valueAnimator.setInterpolator(p8.a.y(getContext(), com.linn.datcel.R.attr.motionEasingEmphasizedInterpolator, a.f5306b));
            this.f10515K0.setDuration(p8.a.x(com.linn.datcel.R.attr.motionDurationMedium4, 167, getContext()));
            this.f10515K0.addUpdateListener(new C0150k(this, i9));
        }
        this.f10515K0.setFloatValues(c0521b.f9776b, f9);
        this.f10515K0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i9, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f10530a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        t();
        setEditText((EditText) view);
    }

    public final void b() {
        int i9;
        int i10;
        g gVar = this.f10525S;
        if (gVar == null) {
            return;
        }
        k kVar = gVar.f12493a.f12469a;
        k kVar2 = this.f10533b0;
        if (kVar != kVar2) {
            gVar.setShapeAppearanceModel(kVar2);
        }
        if (this.f10538e0 == 2 && (i9 = this.f10541g0) > -1 && (i10 = this.f10544j0) != 0) {
            g gVar2 = this.f10525S;
            gVar2.f12493a.f12478j = i9;
            gVar2.invalidateSelf();
            ColorStateList valueOf = ColorStateList.valueOf(i10);
            f fVar = gVar2.f12493a;
            if (fVar.f12472d != valueOf) {
                fVar.f12472d = valueOf;
                gVar2.onStateChange(gVar2.getState());
            }
        }
        int i11 = this.f10545k0;
        if (this.f10538e0 == 1) {
            i11 = L.a.b(this.f10545k0, AbstractC1192f.f(com.linn.datcel.R.attr.colorSurface, 0, getContext()));
        }
        this.f10545k0 = i11;
        this.f10525S.j(ColorStateList.valueOf(i11));
        g gVar3 = this.f10529W;
        if (gVar3 != null && this.f10531a0 != null) {
            if (this.f10541g0 > -1 && this.f10544j0 != 0) {
                gVar3.j(this.f10536d.isFocused() ? ColorStateList.valueOf(this.f10563x0) : ColorStateList.valueOf(this.f10544j0));
                this.f10531a0.j(ColorStateList.valueOf(this.f10544j0));
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float d4;
        if (!this.P) {
            return 0;
        }
        int i9 = this.f10538e0;
        C0521b c0521b = this.f10509H0;
        if (i9 == 0) {
            d4 = c0521b.d();
        } else {
            if (i9 != 2) {
                return 0;
            }
            d4 = c0521b.d() / 2.0f;
        }
        return (int) d4;
    }

    public final i d() {
        i iVar = new i();
        iVar.f6246c = p8.a.x(com.linn.datcel.R.attr.motionDurationShort2, 87, getContext());
        iVar.f6247d = p8.a.y(getContext(), com.linn.datcel.R.attr.motionEasingLinearInterpolator, a.f5305a);
        return iVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i9) {
        EditText editText = this.f10536d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i9);
            return;
        }
        if (this.f10537e != null) {
            boolean z8 = this.f10524R;
            this.f10524R = false;
            CharSequence hint = editText.getHint();
            this.f10536d.setHint(this.f10537e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i9);
                return;
            } finally {
                this.f10536d.setHint(hint);
                this.f10524R = z8;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i9);
        onProvideAutofillVirtualStructure(viewStructure, i9);
        FrameLayout frameLayout = this.f10530a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i10 = 0; i10 < frameLayout.getChildCount(); i10++) {
            View childAt = frameLayout.getChildAt(i10);
            ViewStructure newChild = viewStructure.newChild(i10);
            childAt.dispatchProvideAutofillStructure(newChild, i9);
            if (childAt == this.f10536d) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f10519M0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f10519M0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        g gVar;
        Canvas canvas2 = canvas;
        super.draw(canvas);
        boolean z8 = this.P;
        C0521b c0521b = this.f10509H0;
        if (z8) {
            c0521b.getClass();
            int save = canvas2.save();
            if (c0521b.f9750B != null) {
                RectF rectF = c0521b.f9781e;
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    TextPaint textPaint = c0521b.f9762N;
                    textPaint.setTextSize(c0521b.f9755G);
                    float f9 = c0521b.f9792p;
                    float f10 = c0521b.f9793q;
                    float f11 = c0521b.f9754F;
                    if (f11 != 1.0f) {
                        canvas2.scale(f11, f11, f9, f10);
                    }
                    if (c0521b.d0 <= 1 || c0521b.f9751C) {
                        canvas2.translate(f9, f10);
                        c0521b.f9772Y.draw(canvas2);
                    } else {
                        float lineStart = c0521b.f9792p - c0521b.f9772Y.getLineStart(0);
                        int alpha = textPaint.getAlpha();
                        canvas2.translate(lineStart, f10);
                        float f12 = alpha;
                        textPaint.setAlpha((int) (c0521b.f9777b0 * f12));
                        int i9 = Build.VERSION.SDK_INT;
                        if (i9 >= 31) {
                            float f13 = c0521b.f9756H;
                            float f14 = c0521b.f9757I;
                            float f15 = c0521b.f9758J;
                            int i10 = c0521b.f9759K;
                            textPaint.setShadowLayer(f13, f14, f15, L.a.d(i10, (textPaint.getAlpha() * Color.alpha(i10)) / 255));
                        }
                        c0521b.f9772Y.draw(canvas2);
                        textPaint.setAlpha((int) (c0521b.f9775a0 * f12));
                        if (i9 >= 31) {
                            float f16 = c0521b.f9756H;
                            float f17 = c0521b.f9757I;
                            float f18 = c0521b.f9758J;
                            int i11 = c0521b.f9759K;
                            textPaint.setShadowLayer(f16, f17, f18, L.a.d(i11, (Color.alpha(i11) * textPaint.getAlpha()) / 255));
                        }
                        int lineBaseline = c0521b.f9772Y.getLineBaseline(0);
                        CharSequence charSequence = c0521b.f9779c0;
                        float f19 = lineBaseline;
                        canvas2.drawText(charSequence, 0, charSequence.length(), 0.0f, f19, textPaint);
                        if (i9 >= 31) {
                            textPaint.setShadowLayer(c0521b.f9756H, c0521b.f9757I, c0521b.f9758J, c0521b.f9759K);
                        }
                        String trim = c0521b.f9779c0.toString().trim();
                        if (trim.endsWith("…")) {
                            trim = v.j(1, 0, trim);
                        }
                        String str = trim;
                        textPaint.setAlpha(alpha);
                        canvas2 = canvas;
                        canvas2.drawText(str, 0, Math.min(c0521b.f9772Y.getLineEnd(0), str.length()), 0.0f, f19, (Paint) textPaint);
                    }
                    canvas2.restoreToCount(save);
                }
            }
        }
        if (this.f10531a0 == null || (gVar = this.f10529W) == null) {
            return;
        }
        gVar.draw(canvas2);
        if (this.f10536d.isFocused()) {
            Rect bounds = this.f10531a0.getBounds();
            Rect bounds2 = this.f10529W.getBounds();
            float f20 = c0521b.f9776b;
            int centerX = bounds2.centerX();
            bounds.left = a.c(f20, centerX, bounds2.left);
            bounds.right = a.c(f20, centerX, bounds2.right);
            this.f10531a0.draw(canvas2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void drawableStateChanged() {
        boolean z8;
        ColorStateList colorStateList;
        if (this.f10517L0) {
            return;
        }
        this.f10517L0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C0521b c0521b = this.f10509H0;
        if (c0521b != null) {
            c0521b.f9760L = drawableState;
            ColorStateList colorStateList2 = c0521b.f9789k;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = c0521b.f9788j) != null && colorStateList.isStateful())) {
                c0521b.h(false);
                z8 = true;
                if (this.f10536d != null) {
                    WeakHashMap weakHashMap = L.f6624a;
                    u(isLaidOut() && isEnabled(), false);
                }
                r();
                x();
                if (z8) {
                    invalidate();
                }
                this.f10517L0 = false;
            }
        }
        z8 = false;
        if (this.f10536d != null) {
        }
        r();
        x();
        if (z8) {
        }
        this.f10517L0 = false;
    }

    public final boolean e() {
        return this.P && !TextUtils.isEmpty(this.f10523Q) && (this.f10525S instanceof l4.g);
    }

    public final g f(boolean z8) {
        int i9 = 0;
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.linn.datcel.R.dimen.mtrl_shape_corner_size_small_component);
        float f9 = z8 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f10536d;
        float popupElevation = editText instanceof u ? ((u) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.linn.datcel.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.linn.datcel.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        i4.i iVar = new i4.i();
        i4.i iVar2 = new i4.i();
        i4.i iVar3 = new i4.i();
        i4.i iVar4 = new i4.i();
        i4.e eVar = new i4.e(i9);
        i4.e eVar2 = new i4.e(i9);
        i4.e eVar3 = new i4.e(i9);
        i4.e eVar4 = new i4.e(i9);
        C0811a c0811a = new C0811a(f9);
        C0811a c0811a2 = new C0811a(f9);
        C0811a c0811a3 = new C0811a(dimensionPixelOffset);
        C0811a c0811a4 = new C0811a(dimensionPixelOffset);
        k kVar = new k();
        kVar.f12518a = iVar;
        kVar.f12519b = iVar2;
        kVar.f12520c = iVar3;
        kVar.f12521d = iVar4;
        kVar.f12522e = c0811a;
        kVar.f12523f = c0811a2;
        kVar.f12524g = c0811a4;
        kVar.f12525h = c0811a3;
        kVar.f12526i = eVar;
        kVar.f12527j = eVar2;
        kVar.f12528k = eVar3;
        kVar.l = eVar4;
        EditText editText2 = this.f10536d;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof u ? ((u) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = g.f12483J;
            TypedValue A8 = D2.e.A(com.linn.datcel.R.attr.colorSurface, context, g.class.getSimpleName());
            int i10 = A8.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i10 != 0 ? context.getColor(i10) : A8.data);
        }
        g gVar = new g();
        gVar.h(context);
        gVar.j(dropDownBackgroundTintList);
        gVar.i(popupElevation);
        gVar.setShapeAppearanceModel(kVar);
        f fVar = gVar.f12493a;
        if (fVar.f12475g == null) {
            fVar.f12475g = new Rect();
        }
        gVar.f12493a.f12475g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        gVar.invalidateSelf();
        return gVar;
    }

    public final int g(int i9, boolean z8) {
        return ((z8 || getPrefixText() == null) ? (!z8 || getSuffixText() == null) ? this.f10536d.getCompoundPaddingLeft() : this.f10534c.c() : this.f10532b.a()) + i9;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f10536d;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public g getBoxBackground() {
        int i9 = this.f10538e0;
        if (i9 == 1 || i9 == 2) {
            return this.f10525S;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f10545k0;
    }

    public int getBoxBackgroundMode() {
        return this.f10538e0;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f10540f0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean e9 = AbstractC0530k.e(this);
        RectF rectF = this.f10548n0;
        return e9 ? this.f10533b0.f12525h.a(rectF) : this.f10533b0.f12524g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean e9 = AbstractC0530k.e(this);
        RectF rectF = this.f10548n0;
        return e9 ? this.f10533b0.f12524g.a(rectF) : this.f10533b0.f12525h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean e9 = AbstractC0530k.e(this);
        RectF rectF = this.f10548n0;
        return e9 ? this.f10533b0.f12522e.a(rectF) : this.f10533b0.f12523f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean e9 = AbstractC0530k.e(this);
        RectF rectF = this.f10548n0;
        return e9 ? this.f10533b0.f12523f.a(rectF) : this.f10533b0.f12522e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f10567z0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f10495A0;
    }

    public int getBoxStrokeWidth() {
        return this.f10542h0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f10543i0;
    }

    public int getCounterMaxLength() {
        return this.f10564y;
    }

    public CharSequence getCounterOverflowDescription() {
        Z z8;
        if (this.f10562x && this.f10566z && (z8 = this.f10496B) != null) {
            return z8.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f10518M;
    }

    public ColorStateList getCounterTextColor() {
        return this.f10516L;
    }

    public ColorStateList getCursorColor() {
        return this.f10520N;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f10522O;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f10559v0;
    }

    public EditText getEditText() {
        return this.f10536d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f10534c.f14090t.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f10534c.f14090t.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f10534c.f14096z;
    }

    public int getEndIconMode() {
        return this.f10534c.f14092v;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f10534c.f14075A;
    }

    public CheckableImageButton getEndIconView() {
        return this.f10534c.f14090t;
    }

    public CharSequence getError() {
        r rVar = this.f10560w;
        if (rVar.f14123q) {
            return rVar.f14122p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f10560w.f14126t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f10560w.f14125s;
    }

    public int getErrorCurrentTextColors() {
        Z z8 = this.f10560w.f14124r;
        if (z8 != null) {
            return z8.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f10534c.f14086c.getDrawable();
    }

    public CharSequence getHelperText() {
        r rVar = this.f10560w;
        if (rVar.f14130x) {
            return rVar.f14129w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        Z z8 = this.f10560w.f14131y;
        if (z8 != null) {
            return z8.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.P) {
            return this.f10523Q;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f10509H0.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        C0521b c0521b = this.f10509H0;
        return c0521b.e(c0521b.f9789k);
    }

    public ColorStateList getHintTextColor() {
        return this.f10561w0;
    }

    public z getLengthCounter() {
        return this.f10494A;
    }

    public int getMaxEms() {
        return this.f10554t;
    }

    public int getMaxWidth() {
        return this.f10558v;
    }

    public int getMinEms() {
        return this.f10539f;
    }

    public int getMinWidth() {
        return this.f10556u;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f10534c.f14090t.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f10534c.f14090t.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f10504F) {
            return this.f10502E;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f10510I;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f10508H;
    }

    public CharSequence getPrefixText() {
        return this.f10532b.f14151c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f10532b.f14150b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f10532b.f14150b;
    }

    public k getShapeAppearanceModel() {
        return this.f10533b0;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f10532b.f14152d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f10532b.f14152d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f10532b.f14155t;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f10532b.f14156u;
    }

    public CharSequence getSuffixText() {
        return this.f10534c.f14077C;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f10534c.f14078D.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f10534c.f14078D;
    }

    public Typeface getTypeface() {
        return this.f10549o0;
    }

    public final int h(int i9, boolean z8) {
        return i9 - ((z8 || getSuffixText() == null) ? (!z8 || getPrefixText() == null) ? this.f10536d.getCompoundPaddingRight() : this.f10532b.a() : this.f10534c.c());
    }

    public final void i() {
        int i9 = this.f10538e0;
        if (i9 == 0) {
            this.f10525S = null;
            this.f10529W = null;
            this.f10531a0 = null;
        } else if (i9 == 1) {
            this.f10525S = new g(this.f10533b0);
            this.f10529W = new g();
            this.f10531a0 = new g();
        } else {
            if (i9 != 2) {
                throw new IllegalArgumentException(v.m(new StringBuilder(), this.f10538e0, " is illegal; only @BoxBackgroundMode constants are supported."));
            }
            if (!this.P || (this.f10525S instanceof l4.g)) {
                this.f10525S = new g(this.f10533b0);
            } else {
                k kVar = this.f10533b0;
                int i10 = l4.g.f14053L;
                if (kVar == null) {
                    kVar = new k();
                }
                l4.f fVar = new l4.f(kVar, new RectF());
                l4.g gVar = new l4.g(fVar);
                gVar.f14054K = fVar;
                this.f10525S = gVar;
            }
            this.f10529W = null;
            this.f10531a0 = null;
        }
        s();
        x();
        if (this.f10538e0 == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f10540f0 = getResources().getDimensionPixelSize(com.linn.datcel.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (c.O(getContext())) {
                this.f10540f0 = getResources().getDimensionPixelSize(com.linn.datcel.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f10536d != null && this.f10538e0 == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.f10536d;
                WeakHashMap weakHashMap = L.f6624a;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(com.linn.datcel.R.dimen.material_filled_edittext_font_2_0_padding_top), this.f10536d.getPaddingEnd(), getResources().getDimensionPixelSize(com.linn.datcel.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (c.O(getContext())) {
                EditText editText2 = this.f10536d;
                WeakHashMap weakHashMap2 = L.f6624a;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(com.linn.datcel.R.dimen.material_filled_edittext_font_1_3_padding_top), this.f10536d.getPaddingEnd(), getResources().getDimensionPixelSize(com.linn.datcel.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f10538e0 != 0) {
            t();
        }
        EditText editText3 = this.f10536d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i11 = this.f10538e0;
                if (i11 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i11 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    public final void j() {
        float f9;
        float f10;
        float f11;
        RectF rectF;
        float f12;
        int i9;
        float f13;
        int i10;
        if (e()) {
            int width = this.f10536d.getWidth();
            int gravity = this.f10536d.getGravity();
            C0521b c0521b = this.f10509H0;
            boolean b9 = c0521b.b(c0521b.f9749A);
            c0521b.f9751C = b9;
            Rect rect = c0521b.f9780d;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (b9) {
                        i10 = rect.left;
                        f11 = i10;
                    } else {
                        f9 = rect.right;
                        f10 = c0521b.f9773Z;
                    }
                } else if (b9) {
                    f9 = rect.right;
                    f10 = c0521b.f9773Z;
                } else {
                    i10 = rect.left;
                    f11 = i10;
                }
                float max = Math.max(f11, rect.left);
                rectF = this.f10548n0;
                rectF.left = max;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f12 = (width / 2.0f) + (c0521b.f9773Z / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (c0521b.f9751C) {
                        f13 = c0521b.f9773Z;
                        f12 = f13 + max;
                    } else {
                        i9 = rect.right;
                        f12 = i9;
                    }
                } else if (c0521b.f9751C) {
                    i9 = rect.right;
                    f12 = i9;
                } else {
                    f13 = c0521b.f9773Z;
                    f12 = f13 + max;
                }
                rectF.right = Math.min(f12, rect.right);
                rectF.bottom = c0521b.d() + rect.top;
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f14 = rectF.left;
                float f15 = this.d0;
                rectF.left = f14 - f15;
                rectF.right += f15;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f10541g0);
                l4.g gVar = (l4.g) this.f10525S;
                gVar.getClass();
                gVar.n(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f9 = width / 2.0f;
            f10 = c0521b.f9773Z / 2.0f;
            f11 = f9 - f10;
            float max2 = Math.max(f11, rect.left);
            rectF = this.f10548n0;
            rectF.left = max2;
            rectF.top = rect.top;
            if (gravity != 17) {
            }
            f12 = (width / 2.0f) + (c0521b.f9773Z / 2.0f);
            rectF.right = Math.min(f12, rect.right);
            rectF.bottom = c0521b.d() + rect.top;
            if (rectF.width() > 0.0f) {
            }
        }
    }

    public final void l(Z z8, int i9) {
        try {
            z8.setTextAppearance(i9);
            if (z8.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        z8.setTextAppearance(com.linn.datcel.R.style.TextAppearance_AppCompat_Caption);
        z8.setTextColor(getContext().getColor(com.linn.datcel.R.color.design_error));
    }

    public final boolean m() {
        r rVar = this.f10560w;
        return (rVar.f14121o != 1 || rVar.f14124r == null || TextUtils.isEmpty(rVar.f14122p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((f0) this.f10494A).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z8 = this.f10566z;
        int i9 = this.f10564y;
        String str = null;
        if (i9 == -1) {
            this.f10496B.setText(String.valueOf(length));
            this.f10496B.setContentDescription(null);
            this.f10566z = false;
        } else {
            this.f10566z = length > i9;
            Context context = getContext();
            this.f10496B.setContentDescription(context.getString(this.f10566z ? com.linn.datcel.R.string.character_counter_overflowed_content_description : com.linn.datcel.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f10564y)));
            if (z8 != this.f10566z) {
                o();
            }
            b c3 = b.c();
            Z z9 = this.f10496B;
            String string = getContext().getString(com.linn.datcel.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f10564y));
            if (string == null) {
                c3.getClass();
            } else {
                c3.getClass();
                p pVar = S.g.f5868a;
                str = c3.d(string).toString();
            }
            z9.setText(str);
        }
        if (this.f10536d == null || z8 == this.f10566z) {
            return;
        }
        u(false, false);
        x();
        r();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Z z8 = this.f10496B;
        if (z8 != null) {
            l(z8, this.f10566z ? this.f10498C : this.f10500D);
            if (!this.f10566z && (colorStateList2 = this.f10516L) != null) {
                this.f10496B.setTextColor(colorStateList2);
            }
            if (!this.f10566z || (colorStateList = this.f10518M) == null) {
                return;
            }
            this.f10496B.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f10509H0.g(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int max;
        n nVar = this.f10534c;
        nVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z8 = false;
        this.f10521N0 = false;
        if (this.f10536d != null && this.f10536d.getMeasuredHeight() < (max = Math.max(nVar.getMeasuredHeight(), this.f10532b.getMeasuredHeight()))) {
            this.f10536d.setMinimumHeight(max);
            z8 = true;
        }
        boolean q4 = q();
        if (z8 || q4) {
            this.f10536d.post(new com.google.android.material.timepicker.e(this, 12));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        super.onLayout(z8, i9, i10, i11, i12);
        EditText editText = this.f10536d;
        if (editText != null) {
            ThreadLocal threadLocal = AbstractC0522c.f9803a;
            int width = editText.getWidth();
            int height = editText.getHeight();
            Rect rect = this.f10546l0;
            rect.set(0, 0, width, height);
            ThreadLocal threadLocal2 = AbstractC0522c.f9803a;
            Matrix matrix = (Matrix) threadLocal2.get();
            if (matrix == null) {
                matrix = new Matrix();
                threadLocal2.set(matrix);
            } else {
                matrix.reset();
            }
            AbstractC0522c.a(this, editText, matrix);
            ThreadLocal threadLocal3 = AbstractC0522c.f9804b;
            RectF rectF = (RectF) threadLocal3.get();
            if (rectF == null) {
                rectF = new RectF();
                threadLocal3.set(rectF);
            }
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
            g gVar = this.f10529W;
            if (gVar != null) {
                int i13 = rect.bottom;
                gVar.setBounds(rect.left, i13 - this.f10542h0, rect.right, i13);
            }
            g gVar2 = this.f10531a0;
            if (gVar2 != null) {
                int i14 = rect.bottom;
                gVar2.setBounds(rect.left, i14 - this.f10543i0, rect.right, i14);
            }
            if (this.P) {
                float textSize = this.f10536d.getTextSize();
                C0521b c0521b = this.f10509H0;
                if (c0521b.f9786h != textSize) {
                    c0521b.f9786h = textSize;
                    c0521b.h(false);
                }
                int gravity = this.f10536d.getGravity();
                int i15 = (gravity & (-113)) | 48;
                if (c0521b.f9785g != i15) {
                    c0521b.f9785g = i15;
                    c0521b.h(false);
                }
                if (c0521b.f9783f != gravity) {
                    c0521b.f9783f = gravity;
                    c0521b.h(false);
                }
                if (this.f10536d == null) {
                    throw new IllegalStateException();
                }
                boolean e9 = AbstractC0530k.e(this);
                int i16 = rect.bottom;
                Rect rect2 = this.f10547m0;
                rect2.bottom = i16;
                int i17 = this.f10538e0;
                if (i17 == 1) {
                    rect2.left = g(rect.left, e9);
                    rect2.top = rect.top + this.f10540f0;
                    rect2.right = h(rect.right, e9);
                } else if (i17 != 2) {
                    rect2.left = g(rect.left, e9);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, e9);
                } else {
                    rect2.left = this.f10536d.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.f10536d.getPaddingRight();
                }
                int i18 = rect2.left;
                int i19 = rect2.top;
                int i20 = rect2.right;
                int i21 = rect2.bottom;
                Rect rect3 = c0521b.f9780d;
                if (rect3.left != i18 || rect3.top != i19 || rect3.right != i20 || rect3.bottom != i21) {
                    rect3.set(i18, i19, i20, i21);
                    c0521b.f9761M = true;
                }
                if (this.f10536d == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = c0521b.f9763O;
                textPaint.setTextSize(c0521b.f9786h);
                textPaint.setTypeface(c0521b.f9797u);
                textPaint.setLetterSpacing(c0521b.f9770W);
                float f9 = -textPaint.ascent();
                rect2.left = this.f10536d.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.f10538e0 != 1 || this.f10536d.getMinLines() > 1) ? rect.top + this.f10536d.getCompoundPaddingTop() : (int) (rect.centerY() - (f9 / 2.0f));
                rect2.right = rect.right - this.f10536d.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.f10538e0 != 1 || this.f10536d.getMinLines() > 1) ? rect.bottom - this.f10536d.getCompoundPaddingBottom() : (int) (rect2.top + f9);
                rect2.bottom = compoundPaddingBottom;
                int i22 = rect2.left;
                int i23 = rect2.top;
                int i24 = rect2.right;
                Rect rect4 = c0521b.f9778c;
                if (rect4.left != i22 || rect4.top != i23 || rect4.right != i24 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i22, i23, i24, compoundPaddingBottom);
                    c0521b.f9761M = true;
                }
                c0521b.h(false);
                if (!e() || this.f10507G0) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        EditText editText;
        super.onMeasure(i9, i10);
        boolean z8 = this.f10521N0;
        n nVar = this.f10534c;
        if (!z8) {
            nVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f10521N0 = true;
        }
        if (this.f10506G != null && (editText = this.f10536d) != null) {
            this.f10506G.setGravity(editText.getGravity());
            this.f10506G.setPadding(this.f10536d.getCompoundPaddingLeft(), this.f10536d.getCompoundPaddingTop(), this.f10536d.getCompoundPaddingRight(), this.f10536d.getCompoundPaddingBottom());
        }
        nVar.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0975A)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0975A c0975a = (C0975A) parcelable;
        super.onRestoreInstanceState(c0975a.f8251a);
        setError(c0975a.f14036c);
        if (c0975a.f14037d) {
            post(new C6.c(this, 22));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i9) {
        super.onRtlPropertiesChanged(i9);
        boolean z8 = i9 == 1;
        if (z8 != this.f10535c0) {
            InterfaceC0813c interfaceC0813c = this.f10533b0.f12522e;
            RectF rectF = this.f10548n0;
            float a2 = interfaceC0813c.a(rectF);
            float a4 = this.f10533b0.f12523f.a(rectF);
            float a6 = this.f10533b0.f12525h.a(rectF);
            float a9 = this.f10533b0.f12524g.a(rectF);
            k kVar = this.f10533b0;
            B2.x xVar = kVar.f12518a;
            B2.x xVar2 = kVar.f12519b;
            B2.x xVar3 = kVar.f12521d;
            B2.x xVar4 = kVar.f12520c;
            i4.e eVar = new i4.e(0);
            i4.e eVar2 = new i4.e(0);
            i4.e eVar3 = new i4.e(0);
            i4.e eVar4 = new i4.e(0);
            j.b(xVar2);
            j.b(xVar);
            j.b(xVar4);
            j.b(xVar3);
            C0811a c0811a = new C0811a(a4);
            C0811a c0811a2 = new C0811a(a2);
            C0811a c0811a3 = new C0811a(a9);
            C0811a c0811a4 = new C0811a(a6);
            k kVar2 = new k();
            kVar2.f12518a = xVar2;
            kVar2.f12519b = xVar;
            kVar2.f12520c = xVar3;
            kVar2.f12521d = xVar4;
            kVar2.f12522e = c0811a;
            kVar2.f12523f = c0811a2;
            kVar2.f12524g = c0811a4;
            kVar2.f12525h = c0811a3;
            kVar2.f12526i = eVar;
            kVar2.f12527j = eVar2;
            kVar2.f12528k = eVar3;
            kVar2.l = eVar4;
            this.f10535c0 = z8;
            setShapeAppearanceModel(kVar2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0975A c0975a = new C0975A(super.onSaveInstanceState());
        if (m()) {
            c0975a.f14036c = getError();
        }
        n nVar = this.f10534c;
        c0975a.f14037d = nVar.f14092v != 0 && nVar.f14090t.f10452d;
        return c0975a;
    }

    public final void p() {
        Drawable textCursorDrawable;
        Drawable textCursorDrawable2;
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f10520N;
        if (colorStateList2 == null) {
            Context context = getContext();
            TypedValue x8 = D2.e.x(context, com.linn.datcel.R.attr.colorControlActivated);
            if (x8 != null) {
                int i9 = x8.resourceId;
                if (i9 != 0) {
                    colorStateList2 = d.c(context, i9);
                } else {
                    int i10 = x8.data;
                    if (i10 != 0) {
                        colorStateList2 = ColorStateList.valueOf(i10);
                    }
                }
            }
            colorStateList2 = null;
        }
        EditText editText = this.f10536d;
        if (editText != null) {
            textCursorDrawable = editText.getTextCursorDrawable();
            if (textCursorDrawable == null) {
                return;
            }
            textCursorDrawable2 = this.f10536d.getTextCursorDrawable();
            Drawable mutate = textCursorDrawable2.mutate();
            if ((m() || (this.f10496B != null && this.f10566z)) && (colorStateList = this.f10522O) != null) {
                colorStateList2 = colorStateList;
            }
            mutate.setTintList(colorStateList2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q() {
        boolean z8;
        n nVar;
        Drawable[] compoundDrawablesRelative;
        ColorDrawable colorDrawable;
        Drawable drawable;
        ColorDrawable colorDrawable2;
        if (this.f10536d == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z9 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            w wVar = this.f10532b;
            if (wVar.getMeasuredWidth() > 0) {
                int measuredWidth = wVar.getMeasuredWidth() - this.f10536d.getPaddingLeft();
                if (this.f10550p0 == null || this.f10551q0 != measuredWidth) {
                    ColorDrawable colorDrawable3 = new ColorDrawable();
                    this.f10550p0 = colorDrawable3;
                    this.f10551q0 = measuredWidth;
                    colorDrawable3.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] compoundDrawablesRelative2 = this.f10536d.getCompoundDrawablesRelative();
                Drawable drawable2 = compoundDrawablesRelative2[0];
                ColorDrawable colorDrawable4 = this.f10550p0;
                if (drawable2 != colorDrawable4) {
                    this.f10536d.setCompoundDrawablesRelative(colorDrawable4, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                    z8 = true;
                    nVar = this.f10534c;
                    if ((!nVar.e() || ((nVar.f14092v != 0 && nVar.d()) || nVar.f14077C != null)) && nVar.getMeasuredWidth() > 0) {
                        int measuredWidth2 = nVar.f14078D.getMeasuredWidth() - this.f10536d.getPaddingRight();
                        if (!nVar.e()) {
                            checkableImageButton = nVar.f14086c;
                        } else if (nVar.f14092v != 0 && nVar.d()) {
                            checkableImageButton = nVar.f14090t;
                        }
                        if (checkableImageButton != null) {
                            measuredWidth2 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth() + measuredWidth2;
                        }
                        compoundDrawablesRelative = this.f10536d.getCompoundDrawablesRelative();
                        colorDrawable = this.f10553s0;
                        if (colorDrawable == null && this.f10555t0 != measuredWidth2) {
                            this.f10555t0 = measuredWidth2;
                            colorDrawable.setBounds(0, 0, measuredWidth2, 1);
                            this.f10536d.setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], this.f10553s0, compoundDrawablesRelative[3]);
                            return true;
                        }
                        if (colorDrawable == null) {
                            ColorDrawable colorDrawable5 = new ColorDrawable();
                            this.f10553s0 = colorDrawable5;
                            this.f10555t0 = measuredWidth2;
                            colorDrawable5.setBounds(0, 0, measuredWidth2, 1);
                        }
                        drawable = compoundDrawablesRelative[2];
                        colorDrawable2 = this.f10553s0;
                        if (drawable != colorDrawable2) {
                            this.f10557u0 = drawable;
                            this.f10536d.setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], colorDrawable2, compoundDrawablesRelative[3]);
                            return true;
                        }
                    } else if (this.f10553s0 != null) {
                        Drawable[] compoundDrawablesRelative3 = this.f10536d.getCompoundDrawablesRelative();
                        if (compoundDrawablesRelative3[2] == this.f10553s0) {
                            this.f10536d.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.f10557u0, compoundDrawablesRelative3[3]);
                        } else {
                            z9 = z8;
                        }
                        this.f10553s0 = null;
                        return z9;
                    }
                    return z8;
                }
                z8 = false;
                nVar = this.f10534c;
                if (nVar.e()) {
                }
                int measuredWidth22 = nVar.f14078D.getMeasuredWidth() - this.f10536d.getPaddingRight();
                if (!nVar.e()) {
                }
                if (checkableImageButton != null) {
                }
                compoundDrawablesRelative = this.f10536d.getCompoundDrawablesRelative();
                colorDrawable = this.f10553s0;
                if (colorDrawable == null) {
                }
                if (colorDrawable == null) {
                }
                drawable = compoundDrawablesRelative[2];
                colorDrawable2 = this.f10553s0;
                if (drawable != colorDrawable2) {
                }
                return z8;
            }
        }
        if (this.f10550p0 != null) {
            Drawable[] compoundDrawablesRelative4 = this.f10536d.getCompoundDrawablesRelative();
            this.f10536d.setCompoundDrawablesRelative(null, compoundDrawablesRelative4[1], compoundDrawablesRelative4[2], compoundDrawablesRelative4[3]);
            this.f10550p0 = null;
            z8 = true;
            nVar = this.f10534c;
            if (nVar.e()) {
            }
            int measuredWidth222 = nVar.f14078D.getMeasuredWidth() - this.f10536d.getPaddingRight();
            if (!nVar.e()) {
            }
            if (checkableImageButton != null) {
            }
            compoundDrawablesRelative = this.f10536d.getCompoundDrawablesRelative();
            colorDrawable = this.f10553s0;
            if (colorDrawable == null) {
            }
            if (colorDrawable == null) {
            }
            drawable = compoundDrawablesRelative[2];
            colorDrawable2 = this.f10553s0;
            if (drawable != colorDrawable2) {
            }
            return z8;
        }
        z8 = false;
        nVar = this.f10534c;
        if (nVar.e()) {
        }
        int measuredWidth2222 = nVar.f14078D.getMeasuredWidth() - this.f10536d.getPaddingRight();
        if (!nVar.e()) {
        }
        if (checkableImageButton != null) {
        }
        compoundDrawablesRelative = this.f10536d.getCompoundDrawablesRelative();
        colorDrawable = this.f10553s0;
        if (colorDrawable == null) {
        }
        if (colorDrawable == null) {
        }
        drawable = compoundDrawablesRelative[2];
        colorDrawable2 = this.f10553s0;
        if (drawable != colorDrawable2) {
        }
        return z8;
    }

    public final void r() {
        Drawable background;
        Z z8;
        EditText editText = this.f10536d;
        if (editText == null || this.f10538e0 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = AbstractC1125m0.f15332a;
        Drawable mutate = background.mutate();
        if (m()) {
            mutate.setColorFilter(C1137t.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f10566z && (z8 = this.f10496B) != null) {
            mutate.setColorFilter(C1137t.c(z8.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            mutate.clearColorFilter();
            this.f10536d.refreshDrawableState();
        }
    }

    public final void s() {
        EditText editText = this.f10536d;
        if (editText == null || this.f10525S == null) {
            return;
        }
        if ((this.f10528V || editText.getBackground() == null) && this.f10538e0 != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.f10536d;
            WeakHashMap weakHashMap = L.f6624a;
            editText2.setBackground(editTextBoxBackground);
            this.f10528V = true;
        }
    }

    public void setBoxBackgroundColor(int i9) {
        if (this.f10545k0 != i9) {
            this.f10545k0 = i9;
            this.f10497B0 = i9;
            this.f10501D0 = i9;
            this.f10503E0 = i9;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i9) {
        setBoxBackgroundColor(getContext().getColor(i9));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f10497B0 = defaultColor;
        this.f10545k0 = defaultColor;
        this.f10499C0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f10501D0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f10503E0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i9) {
        if (i9 == this.f10538e0) {
            return;
        }
        this.f10538e0 = i9;
        if (this.f10536d != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i9) {
        this.f10540f0 = i9;
    }

    public void setBoxCornerFamily(int i9) {
        j e9 = this.f10533b0.e();
        InterfaceC0813c interfaceC0813c = this.f10533b0.f12522e;
        B2.x h9 = D2.e.h(i9);
        e9.f12507a = h9;
        j.b(h9);
        e9.f12511e = interfaceC0813c;
        InterfaceC0813c interfaceC0813c2 = this.f10533b0.f12523f;
        B2.x h10 = D2.e.h(i9);
        e9.f12508b = h10;
        j.b(h10);
        e9.f12512f = interfaceC0813c2;
        InterfaceC0813c interfaceC0813c3 = this.f10533b0.f12525h;
        B2.x h11 = D2.e.h(i9);
        e9.f12510d = h11;
        j.b(h11);
        e9.f12514h = interfaceC0813c3;
        InterfaceC0813c interfaceC0813c4 = this.f10533b0.f12524g;
        B2.x h12 = D2.e.h(i9);
        e9.f12509c = h12;
        j.b(h12);
        e9.f12513g = interfaceC0813c4;
        this.f10533b0 = e9.a();
        b();
    }

    public void setBoxStrokeColor(int i9) {
        if (this.f10567z0 != i9) {
            this.f10567z0 = i9;
            x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f10563x0 = colorStateList.getDefaultColor();
            this.f10505F0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f10565y0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f10567z0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f10567z0 != colorStateList.getDefaultColor()) {
            this.f10567z0 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f10495A0 != colorStateList) {
            this.f10495A0 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i9) {
        this.f10542h0 = i9;
        x();
    }

    public void setBoxStrokeWidthFocused(int i9) {
        this.f10543i0 = i9;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i9) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i9));
    }

    public void setBoxStrokeWidthResource(int i9) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i9));
    }

    public void setCounterEnabled(boolean z8) {
        if (this.f10562x != z8) {
            r rVar = this.f10560w;
            if (z8) {
                Z z9 = new Z(getContext(), null);
                this.f10496B = z9;
                z9.setId(com.linn.datcel.R.id.textinput_counter);
                Typeface typeface = this.f10549o0;
                if (typeface != null) {
                    this.f10496B.setTypeface(typeface);
                }
                this.f10496B.setMaxLines(1);
                rVar.a(this.f10496B, 2);
                ((ViewGroup.MarginLayoutParams) this.f10496B.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.linn.datcel.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.f10496B != null) {
                    EditText editText = this.f10536d;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                rVar.g(this.f10496B, 2);
                this.f10496B = null;
            }
            this.f10562x = z8;
        }
    }

    public void setCounterMaxLength(int i9) {
        if (this.f10564y != i9) {
            if (i9 > 0) {
                this.f10564y = i9;
            } else {
                this.f10564y = -1;
            }
            if (!this.f10562x || this.f10496B == null) {
                return;
            }
            EditText editText = this.f10536d;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i9) {
        if (this.f10498C != i9) {
            this.f10498C = i9;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f10518M != colorStateList) {
            this.f10518M = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i9) {
        if (this.f10500D != i9) {
            this.f10500D = i9;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f10516L != colorStateList) {
            this.f10516L = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f10520N != colorStateList) {
            this.f10520N = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f10522O != colorStateList) {
            this.f10522O = colorStateList;
            if (m() || (this.f10496B != null && this.f10566z)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f10559v0 = colorStateList;
        this.f10561w0 = colorStateList;
        if (this.f10536d != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z8) {
        k(this, z8);
        super.setEnabled(z8);
    }

    public void setEndIconActivated(boolean z8) {
        this.f10534c.f14090t.setActivated(z8);
    }

    public void setEndIconCheckable(boolean z8) {
        this.f10534c.f14090t.setCheckable(z8);
    }

    public void setEndIconContentDescription(int i9) {
        n nVar = this.f10534c;
        CharSequence text = i9 != 0 ? nVar.getResources().getText(i9) : null;
        CheckableImageButton checkableImageButton = nVar.f14090t;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i9) {
        n nVar = this.f10534c;
        Drawable l = i9 != 0 ? AbstractC1404c.l(nVar.getContext(), i9) : null;
        CheckableImageButton checkableImageButton = nVar.f14090t;
        checkableImageButton.setImageDrawable(l);
        if (l != null) {
            ColorStateList colorStateList = nVar.f14094x;
            PorterDuff.Mode mode = nVar.f14095y;
            TextInputLayout textInputLayout = nVar.f14084a;
            P7.i.c(textInputLayout, checkableImageButton, colorStateList, mode);
            P7.i.r(textInputLayout, checkableImageButton, nVar.f14094x);
        }
    }

    public void setEndIconMinSize(int i9) {
        n nVar = this.f10534c;
        if (i9 < 0) {
            nVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i9 != nVar.f14096z) {
            nVar.f14096z = i9;
            CheckableImageButton checkableImageButton = nVar.f14090t;
            checkableImageButton.setMinimumWidth(i9);
            checkableImageButton.setMinimumHeight(i9);
            CheckableImageButton checkableImageButton2 = nVar.f14086c;
            checkableImageButton2.setMinimumWidth(i9);
            checkableImageButton2.setMinimumHeight(i9);
        }
    }

    public void setEndIconMode(int i9) {
        this.f10534c.g(i9);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        n nVar = this.f10534c;
        View.OnLongClickListener onLongClickListener = nVar.f14076B;
        CheckableImageButton checkableImageButton = nVar.f14090t;
        checkableImageButton.setOnClickListener(onClickListener);
        P7.i.v(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        n nVar = this.f10534c;
        nVar.f14076B = onLongClickListener;
        CheckableImageButton checkableImageButton = nVar.f14090t;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        P7.i.v(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        n nVar = this.f10534c;
        nVar.f14075A = scaleType;
        nVar.f14090t.setScaleType(scaleType);
        nVar.f14086c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        n nVar = this.f10534c;
        if (nVar.f14094x != colorStateList) {
            nVar.f14094x = colorStateList;
            P7.i.c(nVar.f14084a, nVar.f14090t, colorStateList, nVar.f14095y);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        n nVar = this.f10534c;
        if (nVar.f14095y != mode) {
            nVar.f14095y = mode;
            P7.i.c(nVar.f14084a, nVar.f14090t, nVar.f14094x, mode);
        }
    }

    public void setEndIconVisible(boolean z8) {
        this.f10534c.h(z8);
    }

    public void setError(CharSequence charSequence) {
        r rVar = this.f10560w;
        if (!rVar.f14123q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            rVar.f();
            return;
        }
        rVar.c();
        rVar.f14122p = charSequence;
        rVar.f14124r.setText(charSequence);
        int i9 = rVar.f14120n;
        if (i9 != 1) {
            rVar.f14121o = 1;
        }
        rVar.i(i9, rVar.f14121o, rVar.h(rVar.f14124r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i9) {
        r rVar = this.f10560w;
        rVar.f14126t = i9;
        Z z8 = rVar.f14124r;
        if (z8 != null) {
            WeakHashMap weakHashMap = L.f6624a;
            z8.setAccessibilityLiveRegion(i9);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        r rVar = this.f10560w;
        rVar.f14125s = charSequence;
        Z z8 = rVar.f14124r;
        if (z8 != null) {
            z8.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z8) {
        r rVar = this.f10560w;
        if (rVar.f14123q == z8) {
            return;
        }
        rVar.c();
        TextInputLayout textInputLayout = rVar.f14116h;
        if (z8) {
            Z z9 = new Z(rVar.f14115g, null);
            rVar.f14124r = z9;
            z9.setId(com.linn.datcel.R.id.textinput_error);
            rVar.f14124r.setTextAlignment(5);
            Typeface typeface = rVar.f14108B;
            if (typeface != null) {
                rVar.f14124r.setTypeface(typeface);
            }
            int i9 = rVar.f14127u;
            rVar.f14127u = i9;
            Z z10 = rVar.f14124r;
            if (z10 != null) {
                textInputLayout.l(z10, i9);
            }
            ColorStateList colorStateList = rVar.f14128v;
            rVar.f14128v = colorStateList;
            Z z11 = rVar.f14124r;
            if (z11 != null && colorStateList != null) {
                z11.setTextColor(colorStateList);
            }
            CharSequence charSequence = rVar.f14125s;
            rVar.f14125s = charSequence;
            Z z12 = rVar.f14124r;
            if (z12 != null) {
                z12.setContentDescription(charSequence);
            }
            int i10 = rVar.f14126t;
            rVar.f14126t = i10;
            Z z13 = rVar.f14124r;
            if (z13 != null) {
                WeakHashMap weakHashMap = L.f6624a;
                z13.setAccessibilityLiveRegion(i10);
            }
            rVar.f14124r.setVisibility(4);
            rVar.a(rVar.f14124r, 0);
        } else {
            rVar.f();
            rVar.g(rVar.f14124r, 0);
            rVar.f14124r = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        rVar.f14123q = z8;
    }

    public void setErrorIconDrawable(int i9) {
        n nVar = this.f10534c;
        nVar.i(i9 != 0 ? AbstractC1404c.l(nVar.getContext(), i9) : null);
        P7.i.r(nVar.f14084a, nVar.f14086c, nVar.f14087d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        n nVar = this.f10534c;
        CheckableImageButton checkableImageButton = nVar.f14086c;
        View.OnLongClickListener onLongClickListener = nVar.f14089f;
        checkableImageButton.setOnClickListener(onClickListener);
        P7.i.v(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        n nVar = this.f10534c;
        nVar.f14089f = onLongClickListener;
        CheckableImageButton checkableImageButton = nVar.f14086c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        P7.i.v(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        n nVar = this.f10534c;
        if (nVar.f14087d != colorStateList) {
            nVar.f14087d = colorStateList;
            P7.i.c(nVar.f14084a, nVar.f14086c, colorStateList, nVar.f14088e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        n nVar = this.f10534c;
        if (nVar.f14088e != mode) {
            nVar.f14088e = mode;
            P7.i.c(nVar.f14084a, nVar.f14086c, nVar.f14087d, mode);
        }
    }

    public void setErrorTextAppearance(int i9) {
        r rVar = this.f10560w;
        rVar.f14127u = i9;
        Z z8 = rVar.f14124r;
        if (z8 != null) {
            rVar.f14116h.l(z8, i9);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        r rVar = this.f10560w;
        rVar.f14128v = colorStateList;
        Z z8 = rVar.f14124r;
        if (z8 == null || colorStateList == null) {
            return;
        }
        z8.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z8) {
        if (this.f10511I0 != z8) {
            this.f10511I0 = z8;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        r rVar = this.f10560w;
        if (isEmpty) {
            if (rVar.f14130x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!rVar.f14130x) {
            setHelperTextEnabled(true);
        }
        rVar.c();
        rVar.f14129w = charSequence;
        rVar.f14131y.setText(charSequence);
        int i9 = rVar.f14120n;
        if (i9 != 2) {
            rVar.f14121o = 2;
        }
        rVar.i(i9, rVar.f14121o, rVar.h(rVar.f14131y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        r rVar = this.f10560w;
        rVar.f14107A = colorStateList;
        Z z8 = rVar.f14131y;
        if (z8 == null || colorStateList == null) {
            return;
        }
        z8.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z8) {
        r rVar = this.f10560w;
        if (rVar.f14130x == z8) {
            return;
        }
        rVar.c();
        if (z8) {
            Z z9 = new Z(rVar.f14115g, null);
            rVar.f14131y = z9;
            z9.setId(com.linn.datcel.R.id.textinput_helper_text);
            rVar.f14131y.setTextAlignment(5);
            Typeface typeface = rVar.f14108B;
            if (typeface != null) {
                rVar.f14131y.setTypeface(typeface);
            }
            rVar.f14131y.setVisibility(4);
            rVar.f14131y.setAccessibilityLiveRegion(1);
            int i9 = rVar.f14132z;
            rVar.f14132z = i9;
            Z z10 = rVar.f14131y;
            if (z10 != null) {
                z10.setTextAppearance(i9);
            }
            ColorStateList colorStateList = rVar.f14107A;
            rVar.f14107A = colorStateList;
            Z z11 = rVar.f14131y;
            if (z11 != null && colorStateList != null) {
                z11.setTextColor(colorStateList);
            }
            rVar.a(rVar.f14131y, 1);
            rVar.f14131y.setAccessibilityDelegate(new q(rVar));
        } else {
            rVar.c();
            int i10 = rVar.f14120n;
            if (i10 == 2) {
                rVar.f14121o = 0;
            }
            rVar.i(i10, rVar.f14121o, rVar.h(rVar.f14131y, StringUtils.EMPTY));
            rVar.g(rVar.f14131y, 1);
            rVar.f14131y = null;
            TextInputLayout textInputLayout = rVar.f14116h;
            textInputLayout.r();
            textInputLayout.x();
        }
        rVar.f14130x = z8;
    }

    public void setHelperTextTextAppearance(int i9) {
        r rVar = this.f10560w;
        rVar.f14132z = i9;
        Z z8 = rVar.f14131y;
        if (z8 != null) {
            z8.setTextAppearance(i9);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.P) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z8) {
        this.f10513J0 = z8;
    }

    public void setHintEnabled(boolean z8) {
        if (z8 != this.P) {
            this.P = z8;
            if (z8) {
                CharSequence hint = this.f10536d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f10523Q)) {
                        setHint(hint);
                    }
                    this.f10536d.setHint((CharSequence) null);
                }
                this.f10524R = true;
            } else {
                this.f10524R = false;
                if (!TextUtils.isEmpty(this.f10523Q) && TextUtils.isEmpty(this.f10536d.getHint())) {
                    this.f10536d.setHint(this.f10523Q);
                }
                setHintInternal(null);
            }
            if (this.f10536d != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i9) {
        C0521b c0521b = this.f10509H0;
        TextInputLayout textInputLayout = c0521b.f9774a;
        f4.d dVar = new f4.d(textInputLayout.getContext(), i9);
        ColorStateList colorStateList = dVar.f11986j;
        if (colorStateList != null) {
            c0521b.f9789k = colorStateList;
        }
        float f9 = dVar.f11987k;
        if (f9 != 0.0f) {
            c0521b.f9787i = f9;
        }
        ColorStateList colorStateList2 = dVar.f11977a;
        if (colorStateList2 != null) {
            c0521b.f9768U = colorStateList2;
        }
        c0521b.f9766S = dVar.f11981e;
        c0521b.f9767T = dVar.f11982f;
        c0521b.f9765R = dVar.f11983g;
        c0521b.f9769V = dVar.f11985i;
        C0723a c0723a = c0521b.f9801y;
        if (c0723a != null) {
            c0723a.f11970e = true;
        }
        G g2 = new G(c0521b, 2);
        dVar.a();
        c0521b.f9801y = new C0723a(g2, dVar.f11988n);
        dVar.c(textInputLayout.getContext(), c0521b.f9801y);
        c0521b.h(false);
        this.f10561w0 = c0521b.f9789k;
        if (this.f10536d != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f10561w0 != colorStateList) {
            if (this.f10559v0 == null) {
                C0521b c0521b = this.f10509H0;
                if (c0521b.f9789k != colorStateList) {
                    c0521b.f9789k = colorStateList;
                    c0521b.h(false);
                }
            }
            this.f10561w0 = colorStateList;
            if (this.f10536d != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(z zVar) {
        this.f10494A = zVar;
    }

    public void setMaxEms(int i9) {
        this.f10554t = i9;
        EditText editText = this.f10536d;
        if (editText == null || i9 == -1) {
            return;
        }
        editText.setMaxEms(i9);
    }

    public void setMaxWidth(int i9) {
        this.f10558v = i9;
        EditText editText = this.f10536d;
        if (editText == null || i9 == -1) {
            return;
        }
        editText.setMaxWidth(i9);
    }

    public void setMaxWidthResource(int i9) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i9));
    }

    public void setMinEms(int i9) {
        this.f10539f = i9;
        EditText editText = this.f10536d;
        if (editText == null || i9 == -1) {
            return;
        }
        editText.setMinEms(i9);
    }

    public void setMinWidth(int i9) {
        this.f10556u = i9;
        EditText editText = this.f10536d;
        if (editText == null || i9 == -1) {
            return;
        }
        editText.setMinWidth(i9);
    }

    public void setMinWidthResource(int i9) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i9));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i9) {
        n nVar = this.f10534c;
        nVar.f14090t.setContentDescription(i9 != 0 ? nVar.getResources().getText(i9) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i9) {
        n nVar = this.f10534c;
        nVar.f14090t.setImageDrawable(i9 != 0 ? AbstractC1404c.l(nVar.getContext(), i9) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z8) {
        n nVar = this.f10534c;
        if (z8 && nVar.f14092v != 1) {
            nVar.g(1);
        } else if (z8) {
            nVar.getClass();
        } else {
            nVar.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        n nVar = this.f10534c;
        nVar.f14094x = colorStateList;
        P7.i.c(nVar.f14084a, nVar.f14090t, colorStateList, nVar.f14095y);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        n nVar = this.f10534c;
        nVar.f14095y = mode;
        P7.i.c(nVar.f14084a, nVar.f14090t, nVar.f14094x, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f10506G == null) {
            Z z8 = new Z(getContext(), null);
            this.f10506G = z8;
            z8.setId(com.linn.datcel.R.id.textinput_placeholder);
            this.f10506G.setImportantForAccessibility(2);
            i d4 = d();
            this.f10512J = d4;
            d4.f6245b = 67L;
            this.f10514K = d();
            setPlaceholderTextAppearance(this.f10510I);
            setPlaceholderTextColor(this.f10508H);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f10504F) {
                setPlaceholderTextEnabled(true);
            }
            this.f10502E = charSequence;
        }
        EditText editText = this.f10536d;
        v(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i9) {
        this.f10510I = i9;
        Z z8 = this.f10506G;
        if (z8 != null) {
            z8.setTextAppearance(i9);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f10508H != colorStateList) {
            this.f10508H = colorStateList;
            Z z8 = this.f10506G;
            if (z8 == null || colorStateList == null) {
                return;
            }
            z8.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        w wVar = this.f10532b;
        wVar.getClass();
        wVar.f14151c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        wVar.f14150b.setText(charSequence);
        wVar.e();
    }

    public void setPrefixTextAppearance(int i9) {
        this.f10532b.f14150b.setTextAppearance(i9);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f10532b.f14150b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(k kVar) {
        g gVar = this.f10525S;
        if (gVar == null || gVar.f12493a.f12469a == kVar) {
            return;
        }
        this.f10533b0 = kVar;
        b();
    }

    public void setStartIconCheckable(boolean z8) {
        this.f10532b.f14152d.setCheckable(z8);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f10532b.f14152d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i9) {
        setStartIconDrawable(i9 != 0 ? AbstractC1404c.l(getContext(), i9) : null);
    }

    public void setStartIconMinSize(int i9) {
        w wVar = this.f10532b;
        if (i9 < 0) {
            wVar.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i9 != wVar.f14155t) {
            wVar.f14155t = i9;
            CheckableImageButton checkableImageButton = wVar.f14152d;
            checkableImageButton.setMinimumWidth(i9);
            checkableImageButton.setMinimumHeight(i9);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        w wVar = this.f10532b;
        View.OnLongClickListener onLongClickListener = wVar.f14157v;
        CheckableImageButton checkableImageButton = wVar.f14152d;
        checkableImageButton.setOnClickListener(onClickListener);
        P7.i.v(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        w wVar = this.f10532b;
        wVar.f14157v = onLongClickListener;
        CheckableImageButton checkableImageButton = wVar.f14152d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        P7.i.v(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        w wVar = this.f10532b;
        wVar.f14156u = scaleType;
        wVar.f14152d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        w wVar = this.f10532b;
        if (wVar.f14153e != colorStateList) {
            wVar.f14153e = colorStateList;
            P7.i.c(wVar.f14149a, wVar.f14152d, colorStateList, wVar.f14154f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        w wVar = this.f10532b;
        if (wVar.f14154f != mode) {
            wVar.f14154f = mode;
            P7.i.c(wVar.f14149a, wVar.f14152d, wVar.f14153e, mode);
        }
    }

    public void setStartIconVisible(boolean z8) {
        this.f10532b.c(z8);
    }

    public void setSuffixText(CharSequence charSequence) {
        n nVar = this.f10534c;
        nVar.getClass();
        nVar.f14077C = TextUtils.isEmpty(charSequence) ? null : charSequence;
        nVar.f14078D.setText(charSequence);
        nVar.n();
    }

    public void setSuffixTextAppearance(int i9) {
        this.f10534c.f14078D.setTextAppearance(i9);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f10534c.f14078D.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(y yVar) {
        EditText editText = this.f10536d;
        if (editText != null) {
            L.m(editText, yVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f10549o0) {
            this.f10549o0 = typeface;
            this.f10509H0.m(typeface);
            r rVar = this.f10560w;
            if (typeface != rVar.f14108B) {
                rVar.f14108B = typeface;
                Z z8 = rVar.f14124r;
                if (z8 != null) {
                    z8.setTypeface(typeface);
                }
                Z z9 = rVar.f14131y;
                if (z9 != null) {
                    z9.setTypeface(typeface);
                }
            }
            Z z10 = this.f10496B;
            if (z10 != null) {
                z10.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.f10538e0 != 1) {
            FrameLayout frameLayout = this.f10530a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int c3 = c();
            if (c3 != layoutParams.topMargin) {
                layoutParams.topMargin = c3;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z8, boolean z9) {
        ColorStateList colorStateList;
        Z z10;
        boolean isEnabled = isEnabled();
        EditText editText = this.f10536d;
        boolean z11 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f10536d;
        boolean z12 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f10559v0;
        C0521b c0521b = this.f10509H0;
        if (colorStateList2 != null) {
            c0521b.i(colorStateList2);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.f10559v0;
            c0521b.i(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f10505F0) : this.f10505F0));
        } else if (m()) {
            Z z13 = this.f10560w.f14124r;
            c0521b.i(z13 != null ? z13.getTextColors() : null);
        } else if (this.f10566z && (z10 = this.f10496B) != null) {
            c0521b.i(z10.getTextColors());
        } else if (z12 && (colorStateList = this.f10561w0) != null && c0521b.f9789k != colorStateList) {
            c0521b.f9789k = colorStateList;
            c0521b.h(false);
        }
        n nVar = this.f10534c;
        w wVar = this.f10532b;
        if (z11 || !this.f10511I0 || (isEnabled() && z12)) {
            if (z9 || this.f10507G0) {
                ValueAnimator valueAnimator = this.f10515K0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f10515K0.cancel();
                }
                if (z8 && this.f10513J0) {
                    a(1.0f);
                } else {
                    c0521b.k(1.0f);
                }
                this.f10507G0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.f10536d;
                v(editText3 != null ? editText3.getText() : null);
                wVar.f14158w = false;
                wVar.e();
                nVar.f14079E = false;
                nVar.n();
                return;
            }
            return;
        }
        if (z9 || !this.f10507G0) {
            ValueAnimator valueAnimator2 = this.f10515K0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f10515K0.cancel();
            }
            if (z8 && this.f10513J0) {
                a(0.0f);
            } else {
                c0521b.k(0.0f);
            }
            if (e() && !((l4.g) this.f10525S).f14054K.f14052q.isEmpty() && e()) {
                ((l4.g) this.f10525S).n(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f10507G0 = true;
            Z z14 = this.f10506G;
            if (z14 != null && this.f10504F) {
                z14.setText((CharSequence) null);
                S1.q.a(this.f10530a, this.f10514K);
                this.f10506G.setVisibility(4);
            }
            wVar.f14158w = true;
            wVar.e();
            nVar.f14079E = true;
            nVar.n();
        }
    }

    public final void v(Editable editable) {
        ((f0) this.f10494A).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f10530a;
        if (length != 0 || this.f10507G0) {
            Z z8 = this.f10506G;
            if (z8 == null || !this.f10504F) {
                return;
            }
            z8.setText((CharSequence) null);
            S1.q.a(frameLayout, this.f10514K);
            this.f10506G.setVisibility(4);
            return;
        }
        if (this.f10506G == null || !this.f10504F || TextUtils.isEmpty(this.f10502E)) {
            return;
        }
        this.f10506G.setText(this.f10502E);
        S1.q.a(frameLayout, this.f10512J);
        this.f10506G.setVisibility(0);
        this.f10506G.bringToFront();
        announceForAccessibility(this.f10502E);
    }

    public final void w(boolean z8, boolean z9) {
        int defaultColor = this.f10495A0.getDefaultColor();
        int colorForState = this.f10495A0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f10495A0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z8) {
            this.f10544j0 = colorForState2;
        } else if (z9) {
            this.f10544j0 = colorForState;
        } else {
            this.f10544j0 = defaultColor;
        }
    }

    public final void x() {
        Z z8;
        EditText editText;
        EditText editText2;
        if (this.f10525S == null || this.f10538e0 == 0) {
            return;
        }
        boolean z9 = false;
        boolean z10 = isFocused() || ((editText2 = this.f10536d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f10536d) != null && editText.isHovered())) {
            z9 = true;
        }
        if (!isEnabled()) {
            this.f10544j0 = this.f10505F0;
        } else if (m()) {
            if (this.f10495A0 != null) {
                w(z10, z9);
            } else {
                this.f10544j0 = getErrorCurrentTextColors();
            }
        } else if (!this.f10566z || (z8 = this.f10496B) == null) {
            if (z10) {
                this.f10544j0 = this.f10567z0;
            } else if (z9) {
                this.f10544j0 = this.f10565y0;
            } else {
                this.f10544j0 = this.f10563x0;
            }
        } else if (this.f10495A0 != null) {
            w(z10, z9);
        } else {
            this.f10544j0 = z8.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            p();
        }
        n nVar = this.f10534c;
        nVar.l();
        CheckableImageButton checkableImageButton = nVar.f14086c;
        ColorStateList colorStateList = nVar.f14087d;
        TextInputLayout textInputLayout = nVar.f14084a;
        P7.i.r(textInputLayout, checkableImageButton, colorStateList);
        ColorStateList colorStateList2 = nVar.f14094x;
        CheckableImageButton checkableImageButton2 = nVar.f14090t;
        P7.i.r(textInputLayout, checkableImageButton2, colorStateList2);
        if (nVar.b() instanceof l4.j) {
            if (!textInputLayout.m() || checkableImageButton2.getDrawable() == null) {
                P7.i.c(textInputLayout, checkableImageButton2, nVar.f14094x, nVar.f14095y);
            } else {
                Drawable mutate = checkableImageButton2.getDrawable().mutate();
                mutate.setTint(textInputLayout.getErrorCurrentTextColors());
                checkableImageButton2.setImageDrawable(mutate);
            }
        }
        w wVar = this.f10532b;
        P7.i.r(wVar.f14149a, wVar.f14152d, wVar.f14153e);
        if (this.f10538e0 == 2) {
            int i9 = this.f10541g0;
            if (z10 && isEnabled()) {
                this.f10541g0 = this.f10543i0;
            } else {
                this.f10541g0 = this.f10542h0;
            }
            if (this.f10541g0 != i9 && e() && !this.f10507G0) {
                if (e()) {
                    ((l4.g) this.f10525S).n(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.f10538e0 == 1) {
            if (!isEnabled()) {
                this.f10545k0 = this.f10499C0;
            } else if (z9 && !z10) {
                this.f10545k0 = this.f10503E0;
            } else if (z10) {
                this.f10545k0 = this.f10501D0;
            } else {
                this.f10545k0 = this.f10497B0;
            }
        }
        b();
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f10532b.b(drawable);
    }

    public void setHint(int i9) {
        setHint(i9 != 0 ? getResources().getText(i9) : null);
    }

    public void setStartIconContentDescription(int i9) {
        setStartIconContentDescription(i9 != 0 ? getResources().getText(i9) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f10534c.f14090t.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f10534c.f14090t.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f10534c.i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f10534c.f14090t;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        n nVar = this.f10534c;
        CheckableImageButton checkableImageButton = nVar.f14090t;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = nVar.f14094x;
            PorterDuff.Mode mode = nVar.f14095y;
            TextInputLayout textInputLayout = nVar.f14084a;
            P7.i.c(textInputLayout, checkableImageButton, colorStateList, mode);
            P7.i.r(textInputLayout, checkableImageButton, nVar.f14094x);
        }
    }
}
