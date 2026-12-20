package com.google.android.material.textfield;

import B6.j;
import B6.l;
import E.z;
import E0.C0580a;
import E0.L;
import E0.V;
import F6.m;
import F6.o;
import F6.p;
import F6.r;
import F6.s;
import F6.t;
import F6.u;
import F6.x;
import android.R;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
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
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.internal.CheckableImageButton;
import com.medallia.digital.mobilesdk.C2606t1;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p253q.C3165j;
import p253q.D;
import p253q.J;
import p253q.d0;
import p308t6.v;
import p340v6.i;
import p382y1.C3357d;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final int[][] f20312B0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ColorStateList f20313A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f20314A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public ColorStateList f20315B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f20316C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public CharSequence f20317D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f20318E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public B6.g f20319F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public B6.g f20320G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public StateListDrawable f20321H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f20322I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public B6.g f20323J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public B6.g f20324K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    @NonNull
    public l f20325L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f20326M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final int f20327N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f20328O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f20329P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f20330Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f20331R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f20332S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f20333T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f20334U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Rect f20335V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Rect f20336W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f20337a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final RectF f20338a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final x f20339b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Typeface f20340b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final com.google.android.material.textfield.a f20341c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ColorDrawable f20342c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EditText f20343d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f20344d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f20345e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final LinkedHashSet<f> f20346e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20347f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ColorDrawable f20348f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20349g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f20350g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f20351h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Drawable f20352h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f20353i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ColorStateList f20354i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s f20355j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public ColorStateList f20356j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f20357k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f20358k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20359l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f20360l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f20361m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f20362m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    public e f20363n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ColorStateList f20364n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public D f20365o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f20366o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f20367p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f20368p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f20369q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f20370q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f20371r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f20372r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f20373s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f20374s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public D f20375t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f20376t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f20377u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final p308t6.d f20378u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f20379v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f20380v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C3357d f20381w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f20382w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C3357d f20383x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public ValueAnimator f20384x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f20385y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f20386y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f20387z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f20388z0;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@NonNull Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.u(!textInputLayout.f20388z0, false);
            if (textInputLayout.f20357k) {
                textInputLayout.n(editable);
            }
            if (textInputLayout.f20373s) {
                textInputLayout.v(editable);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            CheckableImageButton checkableImageButton = TextInputLayout.this.f20341c.f20402g;
            checkableImageButton.performClick();
            checkableImageButton.jumpDrawablesToCurrentState();
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            TextInputLayout.this.f20378u0.k(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class d extends C0580a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final TextInputLayout f20392d;

        public d(@NonNull TextInputLayout textInputLayout) {
            this.f20392d = textInputLayout;
        }

        @Override // E0.C0580a
        public final void d(@NonNull View view, @NonNull F0.h hVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f1524a;
            AccessibilityNodeInfo accessibilityNodeInfo = hVar.f1943a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            TextInputLayout textInputLayout = this.f20392d;
            EditText editText = textInputLayout.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = textInputLayout.getHint();
            CharSequence error = textInputLayout.getError();
            CharSequence placeholderText = textInputLayout.getPlaceholderText();
            int counterMaxLength = textInputLayout.getCounterMaxLength();
            CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean z10 = textInputLayout.f20376t0;
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z11 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            x xVar = textInputLayout.f20339b;
            D d10 = xVar.f2100b;
            if (d10.getVisibility() == 0) {
                accessibilityNodeInfo.setLabelFor(d10);
                accessibilityNodeInfo.setTraversalAfter(d10);
            } else {
                accessibilityNodeInfo.setTraversalAfter(xVar.f2102d);
            }
            if (!zIsEmpty) {
                accessibilityNodeInfo.setText(text);
            } else if (!TextUtils.isEmpty(string)) {
                accessibilityNodeInfo.setText(string);
                if (!z10 && placeholderText != null) {
                    accessibilityNodeInfo.setText(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                accessibilityNodeInfo.setText(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                accessibilityNodeInfo.setHintText(string);
                accessibilityNodeInfo.setShowingHintText(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
            if (z11) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                accessibilityNodeInfo.setError(error);
            }
            D d11 = textInputLayout.f20355j.f2076y;
            if (d11 != null) {
                accessibilityNodeInfo.setLabelFor(d11);
            }
            textInputLayout.f20341c.b().n(hVar);
        }

        @Override // E0.C0580a
        public final void e(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            super.e(view, accessibilityEvent);
            this.f20392d.f20341c.b().o(accessibilityEvent);
        }
    }

    public interface e {
    }

    public interface f {
        void a(@NonNull TextInputLayout textInputLayout);
    }

    public interface g {
        void a();
    }

    public static class h extends M0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f20393c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f20394d;

        public class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(@NonNull Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final h createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i10) {
                return new h[i10];
            }
        }

        public h(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f20393c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f20394d = parcel.readInt() == 1;
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f20393c) + "}";
        }

        @Override // M0.a, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f20393c, parcel, i10);
            parcel.writeInt(this.f20394d ? 1 : 0);
        }
    }

    public TextInputLayout(@NonNull Context context) {
        this(context, null);
    }

    public TextInputLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.citymarket.nuevaapp.R.attr.textInputStyle);
    }

    public TextInputLayout(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(H6.a.a(context, attributeSet, i10, com.citymarket.nuevaapp.R.style.Widget_Design_TextInputLayout), attributeSet, i10);
        this.f20347f = -1;
        this.f20349g = -1;
        this.f20351h = -1;
        this.f20353i = -1;
        this.f20355j = new s(this);
        this.f20363n = new z(3);
        this.f20335V = new Rect();
        this.f20336W = new Rect();
        this.f20338a0 = new RectF();
        this.f20346e0 = new LinkedHashSet<>();
        p308t6.d dVar = new p308t6.d(this);
        this.f20378u0 = dVar;
        this.f20314A0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f20337a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = p022b6.b.f16263a;
        dVar.f36079Q = linearInterpolator;
        dVar.h(false);
        dVar.f36078P = linearInterpolator;
        dVar.h(false);
        if (dVar.f36101g != 8388659) {
            dVar.f36101g = 8388659;
            dVar.h(false);
        }
        int[] iArr = p006a6.a.f10549M;
        p308t6.s.a(context2, attributeSet, i10, com.citymarket.nuevaapp.R.style.Widget_Design_TextInputLayout);
        p308t6.s.b(context2, attributeSet, iArr, i10, com.citymarket.nuevaapp.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        d0 d0VarG = d0.g(context2, attributeSet, iArr, i10, com.citymarket.nuevaapp.R.style.Widget_Design_TextInputLayout);
        x xVar = new x(this, d0VarG);
        this.f20339b = xVar;
        TypedArray typedArray = d0VarG.f34760b;
        this.f20316C = typedArray.getBoolean(48, true);
        setHint(typedArray.getText(4));
        this.f20382w0 = typedArray.getBoolean(47, true);
        this.f20380v0 = typedArray.getBoolean(42, true);
        if (typedArray.hasValue(6)) {
            setMinEms(typedArray.getInt(6, -1));
        } else if (typedArray.hasValue(3)) {
            setMinWidth(typedArray.getDimensionPixelSize(3, -1));
        }
        if (typedArray.hasValue(5)) {
            setMaxEms(typedArray.getInt(5, -1));
        } else if (typedArray.hasValue(2)) {
            setMaxWidth(typedArray.getDimensionPixelSize(2, -1));
        }
        this.f20325L = l.b(context2, attributeSet, i10, com.citymarket.nuevaapp.R.style.Widget_Design_TextInputLayout).a();
        this.f20327N = context2.getResources().getDimensionPixelOffset(com.citymarket.nuevaapp.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f20329P = typedArray.getDimensionPixelOffset(9, 0);
        this.f20331R = typedArray.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.citymarket.nuevaapp.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f20332S = typedArray.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.citymarket.nuevaapp.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f20330Q = this.f20331R;
        float dimension = typedArray.getDimension(13, -1.0f);
        float dimension2 = typedArray.getDimension(12, -1.0f);
        float dimension3 = typedArray.getDimension(10, -1.0f);
        float dimension4 = typedArray.getDimension(11, -1.0f);
        l lVar = this.f20325L;
        lVar.getClass();
        l.b bVar = new l.b(lVar);
        if (dimension >= 0.0f) {
            bVar.e(dimension);
        }
        if (dimension2 >= 0.0f) {
            bVar.f(dimension2);
        }
        if (dimension3 >= 0.0f) {
            bVar.d(dimension3);
        }
        if (dimension4 >= 0.0f) {
            bVar.c(dimension4);
        }
        this.f20325L = bVar.a();
        ColorStateList colorStateListB = p371x6.c.b(context2, d0VarG, 7);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.f20366o0 = defaultColor;
            this.f20334U = defaultColor;
            if (colorStateListB.isStateful()) {
                this.f20368p0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.f20370q0 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f20372r0 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f20370q0 = this.f20366o0;
                ColorStateList colorStateListB2 = p270r0.a.b(context2, com.citymarket.nuevaapp.R.color.mtrl_filled_background_color);
                this.f20368p0 = colorStateListB2.getColorForState(new int[]{-16842910}, -1);
                this.f20372r0 = colorStateListB2.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f20334U = 0;
            this.f20366o0 = 0;
            this.f20368p0 = 0;
            this.f20370q0 = 0;
            this.f20372r0 = 0;
        }
        if (typedArray.hasValue(1)) {
            ColorStateList colorStateListA = d0VarG.a(1);
            this.f20356j0 = colorStateListA;
            this.f20354i0 = colorStateListA;
        }
        ColorStateList colorStateListB3 = p371x6.c.b(context2, d0VarG, 14);
        this.f20362m0 = typedArray.getColor(14, 0);
        this.f20358k0 = r0.a.b.a(context2, com.citymarket.nuevaapp.R.color.mtrl_textinput_default_box_stroke_color);
        this.f20374s0 = r0.a.b.a(context2, com.citymarket.nuevaapp.R.color.mtrl_textinput_disabled_color);
        this.f20360l0 = r0.a.b.a(context2, com.citymarket.nuevaapp.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListB3 != null) {
            setBoxStrokeColorStateList(colorStateListB3);
        }
        if (typedArray.hasValue(15)) {
            setBoxStrokeErrorColor(p371x6.c.b(context2, d0VarG, 15));
        }
        if (typedArray.getResourceId(49, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(49, 0));
        }
        this.f20313A = d0VarG.a(24);
        this.f20315B = d0VarG.a(25);
        int resourceId = typedArray.getResourceId(40, 0);
        CharSequence text = typedArray.getText(35);
        int i11 = typedArray.getInt(34, 1);
        boolean z10 = typedArray.getBoolean(36, false);
        int resourceId2 = typedArray.getResourceId(45, 0);
        boolean z11 = typedArray.getBoolean(44, false);
        CharSequence text2 = typedArray.getText(43);
        int resourceId3 = typedArray.getResourceId(57, 0);
        CharSequence text3 = typedArray.getText(56);
        boolean z12 = typedArray.getBoolean(18, false);
        setCounterMaxLength(typedArray.getInt(19, -1));
        this.f20369q = typedArray.getResourceId(22, 0);
        this.f20367p = typedArray.getResourceId(20, 0);
        setBoxBackgroundMode(typedArray.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i11);
        setCounterOverflowTextAppearance(this.f20367p);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f20369q);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArray.hasValue(41)) {
            setErrorTextColor(d0VarG.a(41));
        }
        if (typedArray.hasValue(46)) {
            setHelperTextColor(d0VarG.a(46));
        }
        if (typedArray.hasValue(50)) {
            setHintTextColor(d0VarG.a(50));
        }
        if (typedArray.hasValue(23)) {
            setCounterTextColor(d0VarG.a(23));
        }
        if (typedArray.hasValue(21)) {
            setCounterOverflowTextColor(d0VarG.a(21));
        }
        if (typedArray.hasValue(58)) {
            setPlaceholderTextColor(d0VarG.a(58));
        }
        com.google.android.material.textfield.a aVar = new com.google.android.material.textfield.a(this, d0VarG);
        this.f20341c = aVar;
        boolean z13 = typedArray.getBoolean(0, true);
        d0VarG.h();
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        setImportantForAccessibility(2);
        L.f.m(this, 1);
        frameLayout.addView(xVar);
        frameLayout.addView(aVar);
        addView(frameLayout);
        setEnabled(z13);
        setHelperTextEnabled(z11);
        setErrorEnabled(z10);
        setCounterEnabled(z12);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f20343d;
        if (!(editText instanceof AutoCompleteTextView) || p.a(editText)) {
            return this.f20319F;
        }
        int iA = p212n6.a.a(com.citymarket.nuevaapp.R.attr.colorControlHighlight, this.f20343d);
        int i10 = this.f20328O;
        int[][] iArr = f20312B0;
        if (i10 != 2) {
            if (i10 != 1) {
                return null;
            }
            B6.g gVar = this.f20319F;
            int i11 = this.f20334U;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{p212n6.a.d(iA, i11, 0.1f), i11}), gVar, gVar);
        }
        Context context = getContext();
        B6.g gVar2 = this.f20319F;
        TypedValue typedValueC = p371x6.b.c(context, com.citymarket.nuevaapp.R.attr.colorSurface, "TextInputLayout");
        int i12 = typedValueC.resourceId;
        int iA2 = i12 != 0 ? r0.a.b.a(context, i12) : typedValueC.data;
        B6.g gVar3 = new B6.g(gVar2.f370a.f394a);
        int iD = p212n6.a.d(iA, iA2, 0.1f);
        gVar3.n(new ColorStateList(iArr, new int[]{iD, 0}));
        gVar3.setTint(iA2);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iD, iA2});
        B6.g gVar4 = new B6.g(gVar2.f370a.f394a);
        gVar4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar3, gVar4), gVar2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f20321H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f20321H = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f20321H.addState(new int[0], f(false));
        }
        return this.f20321H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f20320G == null) {
            this.f20320G = f(true);
        }
        return this.f20320G;
    }

    public static void k(@NonNull ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z10);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f20343d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f20343d = editText;
        int i10 = this.f20347f;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.f20351h);
        }
        int i11 = this.f20349g;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.f20353i);
        }
        this.f20322I = false;
        i();
        setTextInputAccessibilityDelegate(new d(this));
        Typeface typeface = this.f20343d.getTypeface();
        p308t6.d dVar = this.f20378u0;
        dVar.m(typeface);
        float textSize = this.f20343d.getTextSize();
        if (dVar.f36102h != textSize) {
            dVar.f36102h = textSize;
            dVar.h(false);
        }
        int i12 = Build.VERSION.SDK_INT;
        float letterSpacing = this.f20343d.getLetterSpacing();
        if (dVar.f36085W != letterSpacing) {
            dVar.f36085W = letterSpacing;
            dVar.h(false);
        }
        int gravity = this.f20343d.getGravity();
        int i13 = (gravity & (-113)) | 48;
        if (dVar.f36101g != i13) {
            dVar.f36101g = i13;
            dVar.h(false);
        }
        if (dVar.f36099f != gravity) {
            dVar.f36099f = gravity;
            dVar.h(false);
        }
        this.f20343d.addTextChangedListener(new a());
        if (this.f20354i0 == null) {
            this.f20354i0 = this.f20343d.getHintTextColors();
        }
        if (this.f20316C) {
            if (TextUtils.isEmpty(this.f20317D)) {
                CharSequence hint = this.f20343d.getHint();
                this.f20345e = hint;
                setHint(hint);
                this.f20343d.setHint((CharSequence) null);
            }
            this.f20318E = true;
        }
        if (i12 >= 29) {
            p();
        }
        if (this.f20365o != null) {
            n(this.f20343d.getText());
        }
        r();
        this.f20355j.b();
        this.f20339b.bringToFront();
        com.google.android.material.textfield.a aVar = this.f20341c;
        aVar.bringToFront();
        Iterator<f> it = this.f20346e0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        aVar.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f20317D)) {
            return;
        }
        this.f20317D = charSequence;
        p308t6.d dVar = this.f20378u0;
        if (charSequence == null || !TextUtils.equals(dVar.f36063A, charSequence)) {
            dVar.f36063A = charSequence;
            dVar.f36064B = null;
            Bitmap bitmap = dVar.f36067E;
            if (bitmap != null) {
                bitmap.recycle();
                dVar.f36067E = null;
            }
            dVar.h(false);
        }
        if (this.f20376t0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f20373s == z10) {
            return;
        }
        if (z10) {
            D d10 = this.f20375t;
            if (d10 != null) {
                this.f20337a.addView(d10);
                this.f20375t.setVisibility(0);
            }
        } else {
            D d11 = this.f20375t;
            if (d11 != null) {
                d11.setVisibility(8);
            }
            this.f20375t = null;
        }
        this.f20373s = z10;
    }

    public final void a(float f10) {
        p308t6.d dVar = this.f20378u0;
        if (dVar.f36091b == f10) {
            return;
        }
        if (this.f20384x0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f20384x0 = valueAnimator;
            valueAnimator.setInterpolator(i.d(getContext(), com.citymarket.nuevaapp.R.attr.motionEasingEmphasizedInterpolator, p022b6.b.f16264b));
            this.f20384x0.setDuration(i.c(getContext(), com.citymarket.nuevaapp.R.attr.motionDurationMedium4, 167));
            this.f20384x0.addUpdateListener(new c());
        }
        this.f20384x0.setFloatValues(dVar.f36091b, f10);
        this.f20384x0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(@NonNull View view, int i10, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f20337a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        t();
        setEditText((EditText) view);
    }

    public final void b() {
        int i10;
        int i11;
        B6.g gVar = this.f20319F;
        if (gVar == null) {
            return;
        }
        l lVar = gVar.f370a.f394a;
        l lVar2 = this.f20325L;
        if (lVar != lVar2) {
            gVar.setShapeAppearanceModel(lVar2);
        }
        if (this.f20328O == 2 && (i10 = this.f20330Q) > -1 && (i11 = this.f20333T) != 0) {
            B6.g gVar2 = this.f20319F;
            gVar2.f370a.f403j = i10;
            gVar2.invalidateSelf();
            gVar2.t(ColorStateList.valueOf(i11));
        }
        int iB = this.f20334U;
        if (this.f20328O == 1) {
            iB = p318u0.a.b(this.f20334U, p212n6.a.b(getContext(), com.citymarket.nuevaapp.R.attr.colorSurface, 0));
        }
        this.f20334U = iB;
        this.f20319F.n(ColorStateList.valueOf(iB));
        B6.g gVar3 = this.f20323J;
        if (gVar3 != null && this.f20324K != null) {
            if (this.f20330Q > -1 && this.f20333T != 0) {
                gVar3.n(this.f20343d.isFocused() ? ColorStateList.valueOf(this.f20358k0) : ColorStateList.valueOf(this.f20333T));
                this.f20324K.n(ColorStateList.valueOf(this.f20333T));
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float fD;
        if (!this.f20316C) {
            return 0;
        }
        int i10 = this.f20328O;
        p308t6.d dVar = this.f20378u0;
        if (i10 == 0) {
            fD = dVar.d();
        } else {
            if (i10 != 2) {
                return 0;
            }
            fD = dVar.d() / 2.0f;
        }
        return (int) fD;
    }

    public final C3357d d() {
        C3357d c3357d = new C3357d();
        c3357d.f37739c = i.c(getContext(), com.citymarket.nuevaapp.R.attr.motionDurationShort2, 87);
        c3357d.f37740d = i.d(getContext(), com.citymarket.nuevaapp.R.attr.motionEasingLinearInterpolator, p022b6.b.f16263a);
        return c3357d;
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public final void dispatchProvideAutofillStructure(@NonNull ViewStructure viewStructure, int i10) {
        EditText editText = this.f20343d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f20345e != null) {
            boolean z10 = this.f20318E;
            this.f20318E = false;
            CharSequence hint = editText.getHint();
            this.f20343d.setHint(this.f20345e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f20343d.setHint(hint);
                this.f20318E = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        FrameLayout frameLayout = this.f20337a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i11 = 0; i11 < frameLayout.getChildCount(); i11++) {
            View childAt = frameLayout.getChildAt(i11);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i10);
            if (childAt == this.f20343d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        this.f20388z0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f20388z0 = false;
    }

    @Override // android.view.View
    public final void draw(@NonNull Canvas canvas) {
        B6.g gVar;
        int i10;
        super.draw(canvas);
        boolean z10 = this.f20316C;
        p308t6.d dVar = this.f20378u0;
        if (z10) {
            dVar.getClass();
            int iSave = canvas.save();
            if (dVar.f36064B != null) {
                RectF rectF = dVar.f36097e;
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    TextPaint textPaint = dVar.f36076N;
                    textPaint.setTextSize(dVar.f36069G);
                    float f10 = dVar.f36110p;
                    float f11 = dVar.f36111q;
                    float f12 = dVar.f36068F;
                    if (f12 != 1.0f) {
                        canvas.scale(f12, f12, f10, f11);
                    }
                    if (dVar.f36096d0 <= 1 || dVar.f36065C) {
                        canvas.translate(f10, f11);
                        dVar.f36087Y.draw(canvas);
                    } else {
                        float lineStart = dVar.f36110p - dVar.f36087Y.getLineStart(0);
                        int alpha = textPaint.getAlpha();
                        canvas.translate(lineStart, f11);
                        float f13 = alpha;
                        textPaint.setAlpha((int) (dVar.f36092b0 * f13));
                        int i11 = Build.VERSION.SDK_INT;
                        if (i11 >= 31) {
                            float f14 = dVar.f36070H;
                            float f15 = dVar.f36071I;
                            float f16 = dVar.f36072J;
                            int i12 = dVar.f36073K;
                            textPaint.setShadowLayer(f14, f15, f16, p318u0.a.d(i12, (textPaint.getAlpha() * Color.alpha(i12)) / C2606t1.f25309c));
                        }
                        dVar.f36087Y.draw(canvas);
                        textPaint.setAlpha((int) (dVar.f36090a0 * f13));
                        if (i11 >= 31) {
                            float f17 = dVar.f36070H;
                            float f18 = dVar.f36071I;
                            float f19 = dVar.f36072J;
                            int i13 = dVar.f36073K;
                            textPaint.setShadowLayer(f17, f18, f19, p318u0.a.d(i13, (Color.alpha(i13) * textPaint.getAlpha()) / C2606t1.f25309c));
                        }
                        int lineBaseline = dVar.f36087Y.getLineBaseline(0);
                        CharSequence charSequence = dVar.f36094c0;
                        float f20 = lineBaseline;
                        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f20, textPaint);
                        if (i11 >= 31) {
                            textPaint.setShadowLayer(dVar.f36070H, dVar.f36071I, dVar.f36072J, dVar.f36073K);
                        }
                        String strTrim = dVar.f36094c0.toString().trim();
                        if (strTrim.endsWith("…")) {
                            i10 = 0;
                            strTrim = strTrim.substring(0, strTrim.length() - 1);
                        } else {
                            i10 = 0;
                        }
                        String str = strTrim;
                        textPaint.setAlpha(alpha);
                        canvas.drawText(str, 0, Math.min(dVar.f36087Y.getLineEnd(i10), str.length()), 0.0f, f20, (Paint) textPaint);
                    }
                    canvas.restoreToCount(iSave);
                }
            }
        }
        if (this.f20324K == null || (gVar = this.f20323J) == null) {
            return;
        }
        gVar.draw(canvas);
        if (this.f20343d.isFocused()) {
            Rect bounds = this.f20324K.getBounds();
            Rect bounds2 = this.f20323J.getBounds();
            float f21 = dVar.f36091b;
            int iCenterX = bounds2.centerX();
            bounds.left = p022b6.b.c(iCenterX, bounds2.left, f21);
            bounds.right = p022b6.b.c(iCenterX, bounds2.right, f21);
            this.f20324K.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z10;
        ColorStateList colorStateList;
        if (this.f20386y0) {
            return;
        }
        this.f20386y0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        p308t6.d dVar = this.f20378u0;
        if (dVar != null) {
            dVar.f36074L = drawableState;
            ColorStateList colorStateList2 = dVar.f36105k;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = dVar.f36104j) == null || !colorStateList.isStateful())) {
                z10 = false;
            } else {
                dVar.h(false);
                z10 = true;
            }
        } else {
            z10 = false;
        }
        if (this.f20343d != null) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            u(isLaidOut() && isEnabled(), false);
        }
        r();
        x();
        if (z10) {
            invalidate();
        }
        this.f20386y0 = false;
    }

    public final boolean e() {
        return this.f20316C && !TextUtils.isEmpty(this.f20317D) && (this.f20319F instanceof F6.h);
    }

    public final B6.g f(boolean z10) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.citymarket.nuevaapp.R.dimen.mtrl_shape_corner_size_small_component);
        float f10 = z10 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f20343d;
        float popupElevation = editText instanceof u ? ((u) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.citymarket.nuevaapp.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.citymarket.nuevaapp.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        j jVar = l.f415m;
        l.b bVar = new l.b();
        bVar.e(f10);
        bVar.f(f10);
        bVar.c(dimensionPixelOffset);
        bVar.d(dimensionPixelOffset);
        l lVarA = bVar.a();
        EditText editText2 = this.f20343d;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof u ? ((u) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = B6.g.f369x;
            TypedValue typedValueC = p371x6.b.c(context, com.citymarket.nuevaapp.R.attr.colorSurface, B6.g.class.getSimpleName());
            int i10 = typedValueC.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i10 != 0 ? r0.a.b.a(context, i10) : typedValueC.data);
        }
        B6.g gVar = new B6.g();
        gVar.k(context);
        gVar.n(dropDownBackgroundTintList);
        gVar.m(popupElevation);
        gVar.setShapeAppearanceModel(lVarA);
        B6.g.b bVar2 = gVar.f370a;
        if (bVar2.f400g == null) {
            bVar2.f400g = new Rect();
        }
        gVar.f370a.f400g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        gVar.invalidateSelf();
        return gVar;
    }

    public final int g(int i10, boolean z10) {
        int compoundPaddingLeft;
        if (z10 || getPrefixText() == null) {
            compoundPaddingLeft = (!z10 || getSuffixText() == null) ? this.f20343d.getCompoundPaddingLeft() : this.f20341c.c();
        } else {
            compoundPaddingLeft = this.f20339b.a();
        }
        return compoundPaddingLeft + i10;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f20343d;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    @NonNull
    public B6.g getBoxBackground() {
        int i10 = this.f20328O;
        if (i10 == 1 || i10 == 2) {
            return this.f20319F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f20334U;
    }

    public int getBoxBackgroundMode() {
        return this.f20328O;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f20329P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zC = v.c(this);
        RectF rectF = this.f20338a0;
        return zC ? this.f20325L.f423h.a(rectF) : this.f20325L.f422g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zC = v.c(this);
        RectF rectF = this.f20338a0;
        return zC ? this.f20325L.f422g.a(rectF) : this.f20325L.f423h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zC = v.c(this);
        RectF rectF = this.f20338a0;
        return zC ? this.f20325L.f420e.a(rectF) : this.f20325L.f421f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zC = v.c(this);
        RectF rectF = this.f20338a0;
        return zC ? this.f20325L.f421f.a(rectF) : this.f20325L.f420e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f20362m0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f20364n0;
    }

    public int getBoxStrokeWidth() {
        return this.f20331R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f20332S;
    }

    public int getCounterMaxLength() {
        return this.f20359l;
    }

    public CharSequence getCounterOverflowDescription() {
        D d10;
        if (this.f20357k && this.f20361m && (d10 = this.f20365o) != null) {
            return d10.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f20387z;
    }

    public ColorStateList getCounterTextColor() {
        return this.f20385y;
    }

    public ColorStateList getCursorColor() {
        return this.f20313A;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f20315B;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f20354i0;
    }

    public EditText getEditText() {
        return this.f20343d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f20341c.f20402g.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f20341c.f20402g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f20341c.f20408m;
    }

    public int getEndIconMode() {
        return this.f20341c.f20404i;
    }

    @NonNull
    public ImageView.ScaleType getEndIconScaleType() {
        return this.f20341c.f20409n;
    }

    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.f20341c.f20402g;
    }

    public CharSequence getError() {
        s sVar = this.f20355j;
        if (sVar.f2068q) {
            return sVar.f2067p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f20355j.f2071t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f20355j.f2070s;
    }

    public int getErrorCurrentTextColors() {
        D d10 = this.f20355j.f2069r;
        if (d10 != null) {
            return d10.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f20341c.f20398c.getDrawable();
    }

    public CharSequence getHelperText() {
        s sVar = this.f20355j;
        if (sVar.f2075x) {
            return sVar.f2074w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        D d10 = this.f20355j.f2076y;
        if (d10 != null) {
            return d10.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f20316C) {
            return this.f20317D;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f20378u0.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        p308t6.d dVar = this.f20378u0;
        return dVar.e(dVar.f36105k);
    }

    public ColorStateList getHintTextColor() {
        return this.f20356j0;
    }

    @NonNull
    public e getLengthCounter() {
        return this.f20363n;
    }

    public int getMaxEms() {
        return this.f20349g;
    }

    public int getMaxWidth() {
        return this.f20353i;
    }

    public int getMinEms() {
        return this.f20347f;
    }

    public int getMinWidth() {
        return this.f20351h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f20341c.f20402g.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f20341c.f20402g.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f20373s) {
            return this.f20371r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f20379v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f20377u;
    }

    public CharSequence getPrefixText() {
        return this.f20339b.f2101c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f20339b.f2100b.getTextColors();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.f20339b.f2100b;
    }

    @NonNull
    public l getShapeAppearanceModel() {
        return this.f20325L;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f20339b.f2102d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f20339b.f2102d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f20339b.f2105g;
    }

    @NonNull
    public ImageView.ScaleType getStartIconScaleType() {
        return this.f20339b.f2106h;
    }

    public CharSequence getSuffixText() {
        return this.f20341c.f20411p;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f20341c.f20412q.getTextColors();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.f20341c.f20412q;
    }

    public Typeface getTypeface() {
        return this.f20340b0;
    }

    public final int h(int i10, boolean z10) {
        int compoundPaddingRight;
        if (z10 || getSuffixText() == null) {
            compoundPaddingRight = (!z10 || getPrefixText() == null) ? this.f20343d.getCompoundPaddingRight() : this.f20339b.a();
        } else {
            compoundPaddingRight = this.f20341c.c();
        }
        return i10 - compoundPaddingRight;
    }

    public final void i() {
        int i10 = this.f20328O;
        F6.h.a aVar = null;
        if (i10 == 0) {
            this.f20319F = null;
            this.f20323J = null;
            this.f20324K = null;
        } else if (i10 == 1) {
            this.f20319F = new B6.g(this.f20325L);
            this.f20323J = new B6.g();
            this.f20324K = new B6.g();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(p183l7.h.g(new StringBuilder(), this.f20328O, " is illegal; only @BoxBackgroundMode constants are supported."));
            }
            if (!this.f20316C || (this.f20319F instanceof F6.h)) {
                this.f20319F = new B6.g(this.f20325L);
            } else {
                l lVar = this.f20325L;
                int i11 = F6.h.f2021z;
                if (lVar == null) {
                    lVar = new l();
                }
                this.f20319F = new F6.h.c(new F6.h.b(lVar, new RectF()));
            }
            this.f20323J = null;
            this.f20324K = null;
        }
        s();
        x();
        if (this.f20328O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f20329P = getResources().getDimensionPixelSize(com.citymarket.nuevaapp.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (p371x6.c.d(getContext())) {
                this.f20329P = getResources().getDimensionPixelSize(com.citymarket.nuevaapp.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f20343d != null && this.f20328O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.f20343d;
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(com.citymarket.nuevaapp.R.dimen.material_filled_edittext_font_2_0_padding_top), this.f20343d.getPaddingEnd(), getResources().getDimensionPixelSize(com.citymarket.nuevaapp.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (p371x6.c.d(getContext())) {
                EditText editText2 = this.f20343d;
                WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(com.citymarket.nuevaapp.R.dimen.material_filled_edittext_font_1_3_padding_top), this.f20343d.getPaddingEnd(), getResources().getDimensionPixelSize(com.citymarket.nuevaapp.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f20328O != 0) {
            t();
        }
        EditText editText3 = this.f20343d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i12 = this.f20328O;
                if (i12 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i12 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    public final void j() {
        float f10;
        float f11;
        float f12;
        float f13;
        int i10;
        int i11;
        if (e()) {
            RectF rectF = this.f20338a0;
            int width = this.f20343d.getWidth();
            int gravity = this.f20343d.getGravity();
            p308t6.d dVar = this.f20378u0;
            boolean zB = dVar.b(dVar.f36063A);
            dVar.f36065C = zB;
            Rect rect = dVar.f36095d;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zB) {
                        i11 = rect.left;
                        f12 = i11;
                    } else {
                        f10 = rect.right;
                        f11 = dVar.f36088Z;
                    }
                } else if (zB) {
                    f10 = rect.right;
                    f11 = dVar.f36088Z;
                } else {
                    i11 = rect.left;
                    f12 = i11;
                }
                float fMax = Math.max(f12, rect.left);
                rectF.left = fMax;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f13 = (width / 2.0f) + (dVar.f36088Z / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (dVar.f36065C) {
                        f13 = fMax + dVar.f36088Z;
                    } else {
                        i10 = rect.right;
                        f13 = i10;
                    }
                } else if (dVar.f36065C) {
                    i10 = rect.right;
                    f13 = i10;
                } else {
                    f13 = dVar.f36088Z + fMax;
                }
                rectF.right = Math.min(f13, rect.right);
                rectF.bottom = dVar.d() + rect.top;
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f14 = rectF.left;
                float f15 = this.f20327N;
                rectF.left = f14 - f15;
                rectF.right += f15;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f20330Q);
                F6.h hVar = (F6.h) this.f20319F;
                hVar.getClass();
                hVar.x(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f10 = width / 2.0f;
            f11 = dVar.f36088Z / 2.0f;
            f12 = f10 - f11;
            float fMax2 = Math.max(f12, rect.left);
            rectF.left = fMax2;
            rectF.top = rect.top;
            if (gravity != 17) {
                f13 = (width / 2.0f) + (dVar.f36088Z / 2.0f);
            } else {
                f13 = (width / 2.0f) + (dVar.f36088Z / 2.0f);
            }
            rectF.right = Math.min(f13, rect.right);
            rectF.bottom = dVar.d() + rect.top;
            if (rectF.width() > 0.0f) {
            }
        }
    }

    public final void l(@NonNull D d10, int i10) {
        try {
            d10.setTextAppearance(i10);
            if (d10.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        d10.setTextAppearance(com.citymarket.nuevaapp.R.style.TextAppearance_AppCompat_Caption);
        d10.setTextColor(r0.a.b.a(getContext(), com.citymarket.nuevaapp.R.color.design_error));
    }

    public final boolean m() {
        s sVar = this.f20355j;
        return (sVar.f2066o != 1 || sVar.f2069r == null || TextUtils.isEmpty(sVar.f2067p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((z) this.f20363n).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z10 = this.f20361m;
        int i10 = this.f20359l;
        String string = null;
        if (i10 == -1) {
            this.f20365o.setText(String.valueOf(length));
            this.f20365o.setContentDescription(null);
            this.f20361m = false;
        } else {
            this.f20361m = length > i10;
            Context context = getContext();
            this.f20365o.setContentDescription(context.getString(this.f20361m ? com.citymarket.nuevaapp.R.string.character_counter_overflowed_content_description : com.citymarket.nuevaapp.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f20359l)));
            if (z10 != this.f20361m) {
                o();
            }
            C0.a aVarC = C0.a.c();
            D d10 = this.f20365o;
            String string2 = getContext().getString(com.citymarket.nuevaapp.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f20359l));
            if (string2 == null) {
                aVarC.getClass();
            } else {
                string = aVarC.d(string2, aVarC.f917c).toString();
            }
            d10.setText(string);
        }
        if (this.f20343d == null || z10 == this.f20361m) {
            return;
        }
        u(false, false);
        x();
        r();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        D d10 = this.f20365o;
        if (d10 != null) {
            l(d10, this.f20361m ? this.f20367p : this.f20369q);
            if (!this.f20361m && (colorStateList2 = this.f20385y) != null) {
                this.f20365o.setTextColor(colorStateList2);
            }
            if (!this.f20361m || (colorStateList = this.f20387z) == null) {
                return;
            }
            this.f20365o.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f20378u0.g(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        com.google.android.material.textfield.a aVar = this.f20341c;
        aVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z10 = false;
        this.f20314A0 = false;
        if (this.f20343d != null && this.f20343d.getMeasuredHeight() < (iMax = Math.max(aVar.getMeasuredHeight(), this.f20339b.getMeasuredHeight()))) {
            this.f20343d.setMinimumHeight(iMax);
            z10 = true;
        }
        boolean zQ = q();
        if (z10 || zQ) {
            this.f20343d.post(new m(this, 1));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f20343d;
        if (editText != null) {
            Rect rect = this.f20335V;
            p308t6.e.a(this, editText, rect);
            B6.g gVar = this.f20323J;
            if (gVar != null) {
                int i14 = rect.bottom;
                gVar.setBounds(rect.left, i14 - this.f20331R, rect.right, i14);
            }
            B6.g gVar2 = this.f20324K;
            if (gVar2 != null) {
                int i15 = rect.bottom;
                gVar2.setBounds(rect.left, i15 - this.f20332S, rect.right, i15);
            }
            if (this.f20316C) {
                float textSize = this.f20343d.getTextSize();
                p308t6.d dVar = this.f20378u0;
                if (dVar.f36102h != textSize) {
                    dVar.f36102h = textSize;
                    dVar.h(false);
                }
                int gravity = this.f20343d.getGravity();
                int i16 = (gravity & (-113)) | 48;
                if (dVar.f36101g != i16) {
                    dVar.f36101g = i16;
                    dVar.h(false);
                }
                if (dVar.f36099f != gravity) {
                    dVar.f36099f = gravity;
                    dVar.h(false);
                }
                if (this.f20343d == null) {
                    throw new IllegalStateException();
                }
                boolean zC = v.c(this);
                int i17 = rect.bottom;
                Rect rect2 = this.f20336W;
                rect2.bottom = i17;
                int i18 = this.f20328O;
                if (i18 == 1) {
                    rect2.left = g(rect.left, zC);
                    rect2.top = rect.top + this.f20329P;
                    rect2.right = h(rect.right, zC);
                } else if (i18 != 2) {
                    rect2.left = g(rect.left, zC);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, zC);
                } else {
                    rect2.left = this.f20343d.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.f20343d.getPaddingRight();
                }
                int i19 = rect2.left;
                int i20 = rect2.top;
                int i21 = rect2.right;
                int i22 = rect2.bottom;
                Rect rect3 = dVar.f36095d;
                if (rect3.left != i19 || rect3.top != i20 || rect3.right != i21 || rect3.bottom != i22) {
                    rect3.set(i19, i20, i21, i22);
                    dVar.f36075M = true;
                }
                if (this.f20343d == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = dVar.f36077O;
                textPaint.setTextSize(dVar.f36102h);
                textPaint.setTypeface(dVar.f36115u);
                textPaint.setLetterSpacing(dVar.f36085W);
                float f10 = -textPaint.ascent();
                rect2.left = this.f20343d.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.f20328O != 1 || this.f20343d.getMinLines() > 1) ? rect.top + this.f20343d.getCompoundPaddingTop() : (int) (rect.centerY() - (f10 / 2.0f));
                rect2.right = rect.right - this.f20343d.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.f20328O != 1 || this.f20343d.getMinLines() > 1) ? rect.bottom - this.f20343d.getCompoundPaddingBottom() : (int) (rect2.top + f10);
                rect2.bottom = compoundPaddingBottom;
                int i23 = rect2.left;
                int i24 = rect2.top;
                int i25 = rect2.right;
                Rect rect4 = dVar.f36093c;
                if (rect4.left != i23 || rect4.top != i24 || rect4.right != i25 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i23, i24, i25, compoundPaddingBottom);
                    dVar.f36075M = true;
                }
                dVar.h(false);
                if (!e() || this.f20376t0) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        EditText editText;
        super.onMeasure(i10, i11);
        boolean z10 = this.f20314A0;
        com.google.android.material.textfield.a aVar = this.f20341c;
        if (!z10) {
            aVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f20314A0 = true;
        }
        if (this.f20375t != null && (editText = this.f20343d) != null) {
            this.f20375t.setGravity(editText.getGravity());
            this.f20375t.setPadding(this.f20343d.getCompoundPaddingLeft(), this.f20343d.getCompoundPaddingTop(), this.f20343d.getCompoundPaddingRight(), this.f20343d.getCompoundPaddingBottom());
        }
        aVar.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f4648a);
        setError(hVar.f20393c);
        if (hVar.f20394d) {
            post(new b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = i10 == 1;
        if (z10 != this.f20326M) {
            B6.c cVar = this.f20325L.f420e;
            RectF rectF = this.f20338a0;
            float fA = cVar.a(rectF);
            float fA2 = this.f20325L.f421f.a(rectF);
            float fA3 = this.f20325L.f423h.a(rectF);
            float fA4 = this.f20325L.f422g.a(rectF);
            l lVar = this.f20325L;
            B6.d dVar = lVar.f416a;
            B6.d dVar2 = lVar.f417b;
            B6.d dVar3 = lVar.f419d;
            B6.d dVar4 = lVar.f418c;
            l.b bVar = new l.b();
            bVar.f428a = dVar2;
            float fB = l.b.b(dVar2);
            if (fB != -1.0f) {
                bVar.e(fB);
            }
            bVar.f429b = dVar;
            float fB2 = l.b.b(dVar);
            if (fB2 != -1.0f) {
                bVar.f(fB2);
            }
            bVar.f431d = dVar4;
            float fB3 = l.b.b(dVar4);
            if (fB3 != -1.0f) {
                bVar.c(fB3);
            }
            bVar.f430c = dVar3;
            float fB4 = l.b.b(dVar3);
            if (fB4 != -1.0f) {
                bVar.d(fB4);
            }
            bVar.e(fA2);
            bVar.f(fA);
            bVar.c(fA4);
            bVar.d(fA3);
            l lVarA = bVar.a();
            this.f20326M = z10;
            setShapeAppearanceModel(lVarA);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (m()) {
            hVar.f20393c = getError();
        }
        com.google.android.material.textfield.a aVar = this.f20341c;
        hVar.f20394d = aVar.f20404i != 0 && aVar.f20402g.f20130d;
        return hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void p() {
        ColorStateList colorStateList;
        ColorStateList colorStateListValueOf = this.f20313A;
        if (colorStateListValueOf == null) {
            Context context = getContext();
            TypedValue typedValueA = p371x6.b.a(context, com.citymarket.nuevaapp.R.attr.colorControlActivated);
            if (typedValueA != null) {
                int i10 = typedValueA.resourceId;
                if (i10 != 0) {
                    colorStateListValueOf = p270r0.a.b(context, i10);
                } else {
                    int i11 = typedValueA.data;
                    if (i11 != 0) {
                        colorStateListValueOf = ColorStateList.valueOf(i11);
                    } else {
                        colorStateListValueOf = null;
                    }
                }
            } else {
                colorStateListValueOf = null;
            }
        }
        EditText editText = this.f20343d;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = this.f20343d.getTextCursorDrawable().mutate();
        if ((m() || (this.f20365o != null && this.f20361m)) && (colorStateList = this.f20315B) != null) {
            colorStateListValueOf = colorStateList;
        }
        p334v0.a.C0478a.h(drawableMutate, colorStateListValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public final boolean q() {
        boolean z10;
        if (this.f20343d == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z11 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            x xVar = this.f20339b;
            if (xVar.getMeasuredWidth() > 0) {
                int measuredWidth = xVar.getMeasuredWidth() - this.f20343d.getPaddingLeft();
                if (this.f20342c0 == null || this.f20344d0 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.f20342c0 = colorDrawable;
                    this.f20344d0 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] compoundDrawablesRelative = this.f20343d.getCompoundDrawablesRelative();
                Drawable drawable = compoundDrawablesRelative[0];
                ColorDrawable colorDrawable2 = this.f20342c0;
                if (drawable != colorDrawable2) {
                    this.f20343d.setCompoundDrawablesRelative(colorDrawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else if (this.f20342c0 != null) {
                Drawable[] compoundDrawablesRelative2 = this.f20343d.getCompoundDrawablesRelative();
                this.f20343d.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.f20342c0 = null;
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.f20342c0 != null) {
            Drawable[] compoundDrawablesRelative3 = this.f20343d.getCompoundDrawablesRelative();
            this.f20343d.setCompoundDrawablesRelative(null, compoundDrawablesRelative3[1], compoundDrawablesRelative3[2], compoundDrawablesRelative3[3]);
            this.f20342c0 = null;
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.android.material.textfield.a aVar = this.f20341c;
        if ((aVar.e() || ((aVar.f20404i != 0 && aVar.d()) || aVar.f20411p != null)) && aVar.getMeasuredWidth() > 0) {
            int measuredWidth2 = aVar.f20412q.getMeasuredWidth() - this.f20343d.getPaddingRight();
            if (aVar.e()) {
                checkableImageButton = aVar.f20398c;
            } else if (aVar.f20404i != 0 && aVar.d()) {
                checkableImageButton = aVar.f20402g;
            }
            if (checkableImageButton != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative4 = this.f20343d.getCompoundDrawablesRelative();
            ColorDrawable colorDrawable3 = this.f20348f0;
            if (colorDrawable3 == null || this.f20350g0 == measuredWidth2) {
                if (colorDrawable3 == null) {
                    ColorDrawable colorDrawable4 = new ColorDrawable();
                    this.f20348f0 = colorDrawable4;
                    this.f20350g0 = measuredWidth2;
                    colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable2 = compoundDrawablesRelative4[2];
                ColorDrawable colorDrawable5 = this.f20348f0;
                if (drawable2 != colorDrawable5) {
                    this.f20352h0 = drawable2;
                    this.f20343d.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], colorDrawable5, compoundDrawablesRelative4[3]);
                } else {
                    z11 = z10;
                }
            } else {
                this.f20350g0 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                this.f20343d.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f20348f0, compoundDrawablesRelative4[3]);
            }
        } else {
            if (this.f20348f0 == null) {
                return z10;
            }
            Drawable[] compoundDrawablesRelative5 = this.f20343d.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative5[2] == this.f20348f0) {
                this.f20343d.setCompoundDrawablesRelative(compoundDrawablesRelative5[0], compoundDrawablesRelative5[1], this.f20352h0, compoundDrawablesRelative5[3]);
            } else {
                z11 = z10;
            }
            this.f20348f0 = null;
        }
        return z11;
    }

    public final void r() {
        Drawable background;
        D d10;
        EditText editText = this.f20343d;
        if (editText == null || this.f20328O != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = J.f34605a;
        Drawable drawableMutate = background.mutate();
        if (m()) {
            drawableMutate.setColorFilter(C3165j.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f20361m && (d10 = this.f20365o) != null) {
            drawableMutate.setColorFilter(C3165j.c(d10.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.f20343d.refreshDrawableState();
        }
    }

    public final void s() {
        EditText editText = this.f20343d;
        if (editText == null || this.f20319F == null) {
            return;
        }
        if ((this.f20322I || editText.getBackground() == null) && this.f20328O != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.f20343d;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            editText2.setBackground(editTextBoxBackground);
            this.f20322I = true;
        }
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.f20334U != i10) {
            this.f20334U = i10;
            this.f20366o0 = i10;
            this.f20370q0 = i10;
            this.f20372r0 = i10;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(r0.a.b.a(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f20366o0 = defaultColor;
        this.f20334U = defaultColor;
        this.f20368p0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f20370q0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f20372r0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.f20328O) {
            return;
        }
        this.f20328O = i10;
        if (this.f20343d != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.f20329P = i10;
    }

    public void setBoxCornerFamily(int i10) {
        l lVar = this.f20325L;
        lVar.getClass();
        l.b bVar = new l.b(lVar);
        B6.c cVar = this.f20325L.f420e;
        B6.d dVarA = B6.i.a(i10);
        bVar.f428a = dVarA;
        float fB = l.b.b(dVarA);
        if (fB != -1.0f) {
            bVar.e(fB);
        }
        bVar.f432e = cVar;
        B6.c cVar2 = this.f20325L.f421f;
        B6.d dVarA2 = B6.i.a(i10);
        bVar.f429b = dVarA2;
        float fB2 = l.b.b(dVarA2);
        if (fB2 != -1.0f) {
            bVar.f(fB2);
        }
        bVar.f433f = cVar2;
        B6.c cVar3 = this.f20325L.f423h;
        B6.d dVarA3 = B6.i.a(i10);
        bVar.f431d = dVarA3;
        float fB3 = l.b.b(dVarA3);
        if (fB3 != -1.0f) {
            bVar.c(fB3);
        }
        bVar.f435h = cVar3;
        B6.c cVar4 = this.f20325L.f422g;
        B6.d dVarA4 = B6.i.a(i10);
        bVar.f430c = dVarA4;
        float fB4 = l.b.b(dVarA4);
        if (fB4 != -1.0f) {
            bVar.d(fB4);
        }
        bVar.f434g = cVar4;
        this.f20325L = bVar.a();
        b();
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f20362m0 != i10) {
            this.f20362m0 = i10;
            x();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f20358k0 = colorStateList.getDefaultColor();
            this.f20374s0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f20360l0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f20362m0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f20362m0 != colorStateList.getDefaultColor()) {
            this.f20362m0 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f20364n0 != colorStateList) {
            this.f20364n0 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.f20331R = i10;
        x();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.f20332S = i10;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f20357k != z10) {
            s sVar = this.f20355j;
            if (z10) {
                D d10 = new D(getContext());
                this.f20365o = d10;
                d10.setId(com.citymarket.nuevaapp.R.id.textinput_counter);
                Typeface typeface = this.f20340b0;
                if (typeface != null) {
                    this.f20365o.setTypeface(typeface);
                }
                this.f20365o.setMaxLines(1);
                sVar.a(this.f20365o, 2);
                ((ViewGroup.MarginLayoutParams) this.f20365o.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.citymarket.nuevaapp.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.f20365o != null) {
                    EditText editText = this.f20343d;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                sVar.g(this.f20365o, 2);
                this.f20365o = null;
            }
            this.f20357k = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f20359l != i10) {
            if (i10 > 0) {
                this.f20359l = i10;
            } else {
                this.f20359l = -1;
            }
            if (!this.f20357k || this.f20365o == null) {
                return;
            }
            EditText editText = this.f20343d;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f20367p != i10) {
            this.f20367p = i10;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f20387z != colorStateList) {
            this.f20387z = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f20369q != i10) {
            this.f20369q = i10;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f20385y != colorStateList) {
            this.f20385y = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f20313A != colorStateList) {
            this.f20313A = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f20315B != colorStateList) {
            this.f20315B = colorStateList;
            if (m() || (this.f20365o != null && this.f20361m)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f20354i0 = colorStateList;
        this.f20356j0 = colorStateList;
        if (this.f20343d != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        k(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f20341c.f20402g.setActivated(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f20341c.f20402g.setCheckable(z10);
    }

    public void setEndIconContentDescription(int i10) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        CharSequence text = i10 != 0 ? aVar.getResources().getText(i10) : null;
        CheckableImageButton checkableImageButton = aVar.f20402g;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f20341c.f20402g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i10) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        Drawable drawableA = i10 != 0 ? p175l.a.a(aVar.getContext(), i10) : null;
        CheckableImageButton checkableImageButton = aVar.f20402g;
        checkableImageButton.setImageDrawable(drawableA);
        if (drawableA != null) {
            ColorStateList colorStateList = aVar.f20406k;
            PorterDuff.Mode mode = aVar.f20407l;
            TextInputLayout textInputLayout = aVar.f20396a;
            r.a(textInputLayout, checkableImageButton, colorStateList, mode);
            r.c(textInputLayout, checkableImageButton, aVar.f20406k);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        CheckableImageButton checkableImageButton = aVar.f20402g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = aVar.f20406k;
            PorterDuff.Mode mode = aVar.f20407l;
            TextInputLayout textInputLayout = aVar.f20396a;
            r.a(textInputLayout, checkableImageButton, colorStateList, mode);
            r.c(textInputLayout, checkableImageButton, aVar.f20406k);
        }
    }

    public void setEndIconMinSize(int i10) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        if (i10 < 0) {
            aVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != aVar.f20408m) {
            aVar.f20408m = i10;
            CheckableImageButton checkableImageButton = aVar.f20402g;
            checkableImageButton.setMinimumWidth(i10);
            checkableImageButton.setMinimumHeight(i10);
            CheckableImageButton checkableImageButton2 = aVar.f20398c;
            checkableImageButton2.setMinimumWidth(i10);
            checkableImageButton2.setMinimumHeight(i10);
        }
    }

    public void setEndIconMode(int i10) {
        this.f20341c.g(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        View.OnLongClickListener onLongClickListener = aVar.f20410o;
        CheckableImageButton checkableImageButton = aVar.f20402g;
        checkableImageButton.setOnClickListener(onClickListener);
        r.d(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        aVar.f20410o = onLongClickListener;
        CheckableImageButton checkableImageButton = aVar.f20402g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        r.d(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        aVar.f20409n = scaleType;
        aVar.f20402g.setScaleType(scaleType);
        aVar.f20398c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        if (aVar.f20406k != colorStateList) {
            aVar.f20406k = colorStateList;
            r.a(aVar.f20396a, aVar.f20402g, colorStateList, aVar.f20407l);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        if (aVar.f20407l != mode) {
            aVar.f20407l = mode;
            r.a(aVar.f20396a, aVar.f20402g, aVar.f20406k, mode);
        }
    }

    public void setEndIconVisible(boolean z10) {
        this.f20341c.h(z10);
    }

    public void setError(CharSequence charSequence) {
        s sVar = this.f20355j;
        if (!sVar.f2068q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            sVar.f();
            return;
        }
        sVar.c();
        sVar.f2067p = charSequence;
        sVar.f2069r.setText(charSequence);
        int i10 = sVar.f2065n;
        if (i10 != 1) {
            sVar.f2066o = 1;
        }
        sVar.i(i10, sVar.f2066o, sVar.h(sVar.f2069r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        s sVar = this.f20355j;
        sVar.f2071t = i10;
        D d10 = sVar.f2069r;
        if (d10 != null) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            d10.setAccessibilityLiveRegion(i10);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        s sVar = this.f20355j;
        sVar.f2070s = charSequence;
        D d10 = sVar.f2069r;
        if (d10 != null) {
            d10.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z10) {
        s sVar = this.f20355j;
        if (sVar.f2068q == z10) {
            return;
        }
        sVar.c();
        TextInputLayout textInputLayout = sVar.f2059h;
        if (z10) {
            D d10 = new D(sVar.f2058g);
            sVar.f2069r = d10;
            d10.setId(com.citymarket.nuevaapp.R.id.textinput_error);
            sVar.f2069r.setTextAlignment(5);
            Typeface typeface = sVar.f2051B;
            if (typeface != null) {
                sVar.f2069r.setTypeface(typeface);
            }
            int i10 = sVar.f2072u;
            sVar.f2072u = i10;
            D d11 = sVar.f2069r;
            if (d11 != null) {
                textInputLayout.l(d11, i10);
            }
            ColorStateList colorStateList = sVar.f2073v;
            sVar.f2073v = colorStateList;
            D d12 = sVar.f2069r;
            if (d12 != null && colorStateList != null) {
                d12.setTextColor(colorStateList);
            }
            CharSequence charSequence = sVar.f2070s;
            sVar.f2070s = charSequence;
            D d13 = sVar.f2069r;
            if (d13 != null) {
                d13.setContentDescription(charSequence);
            }
            int i11 = sVar.f2071t;
            sVar.f2071t = i11;
            D d14 = sVar.f2069r;
            if (d14 != null) {
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                d14.setAccessibilityLiveRegion(i11);
            }
            sVar.f2069r.setVisibility(4);
            sVar.a(sVar.f2069r, 0);
        } else {
            sVar.f();
            sVar.g(sVar.f2069r, 0);
            sVar.f2069r = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        sVar.f2068q = z10;
    }

    public void setErrorIconDrawable(int i10) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        aVar.i(i10 != 0 ? p175l.a.a(aVar.getContext(), i10) : null);
        r.c(aVar.f20396a, aVar.f20398c, aVar.f20399d);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f20341c.i(drawable);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        CheckableImageButton checkableImageButton = aVar.f20398c;
        View.OnLongClickListener onLongClickListener = aVar.f20401f;
        checkableImageButton.setOnClickListener(onClickListener);
        r.d(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        aVar.f20401f = onLongClickListener;
        CheckableImageButton checkableImageButton = aVar.f20398c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        r.d(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        if (aVar.f20399d != colorStateList) {
            aVar.f20399d = colorStateList;
            r.a(aVar.f20396a, aVar.f20398c, colorStateList, aVar.f20400e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        if (aVar.f20400e != mode) {
            aVar.f20400e = mode;
            r.a(aVar.f20396a, aVar.f20398c, aVar.f20399d, mode);
        }
    }

    public void setErrorTextAppearance(int i10) {
        s sVar = this.f20355j;
        sVar.f2072u = i10;
        D d10 = sVar.f2069r;
        if (d10 != null) {
            sVar.f2059h.l(d10, i10);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        s sVar = this.f20355j;
        sVar.f2073v = colorStateList;
        D d10 = sVar.f2069r;
        if (d10 == null || colorStateList == null) {
            return;
        }
        d10.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.f20380v0 != z10) {
            this.f20380v0 = z10;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        s sVar = this.f20355j;
        if (zIsEmpty) {
            if (sVar.f2075x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!sVar.f2075x) {
            setHelperTextEnabled(true);
        }
        sVar.c();
        sVar.f2074w = charSequence;
        sVar.f2076y.setText(charSequence);
        int i10 = sVar.f2065n;
        if (i10 != 2) {
            sVar.f2066o = 2;
        }
        sVar.i(i10, sVar.f2066o, sVar.h(sVar.f2076y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        s sVar = this.f20355j;
        sVar.f2050A = colorStateList;
        D d10 = sVar.f2076y;
        if (d10 == null || colorStateList == null) {
            return;
        }
        d10.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        s sVar = this.f20355j;
        if (sVar.f2075x == z10) {
            return;
        }
        sVar.c();
        if (z10) {
            D d10 = new D(sVar.f2058g);
            sVar.f2076y = d10;
            d10.setId(com.citymarket.nuevaapp.R.id.textinput_helper_text);
            sVar.f2076y.setTextAlignment(5);
            Typeface typeface = sVar.f2051B;
            if (typeface != null) {
                sVar.f2076y.setTypeface(typeface);
            }
            sVar.f2076y.setVisibility(4);
            D d11 = sVar.f2076y;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            d11.setAccessibilityLiveRegion(1);
            int i10 = sVar.f2077z;
            sVar.f2077z = i10;
            D d12 = sVar.f2076y;
            if (d12 != null) {
                d12.setTextAppearance(i10);
            }
            ColorStateList colorStateList = sVar.f2050A;
            sVar.f2050A = colorStateList;
            D d13 = sVar.f2076y;
            if (d13 != null && colorStateList != null) {
                d13.setTextColor(colorStateList);
            }
            sVar.a(sVar.f2076y, 1);
            sVar.f2076y.setAccessibilityDelegate(new t(sVar));
        } else {
            sVar.c();
            int i11 = sVar.f2065n;
            if (i11 == 2) {
                sVar.f2066o = 0;
            }
            sVar.i(i11, sVar.f2066o, sVar.h(sVar.f2076y, ""));
            sVar.g(sVar.f2076y, 1);
            sVar.f2076y = null;
            TextInputLayout textInputLayout = sVar.f2059h;
            textInputLayout.r();
            textInputLayout.x();
        }
        sVar.f2075x = z10;
    }

    public void setHelperTextTextAppearance(int i10) {
        s sVar = this.f20355j;
        sVar.f2077z = i10;
        D d10 = sVar.f2076y;
        if (d10 != null) {
            d10.setTextAppearance(i10);
        }
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f20316C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.f20382w0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f20316C) {
            this.f20316C = z10;
            if (z10) {
                CharSequence hint = this.f20343d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f20317D)) {
                        setHint(hint);
                    }
                    this.f20343d.setHint((CharSequence) null);
                }
                this.f20318E = true;
            } else {
                this.f20318E = false;
                if (!TextUtils.isEmpty(this.f20317D) && TextUtils.isEmpty(this.f20343d.getHint())) {
                    this.f20343d.setHint(this.f20317D);
                }
                setHintInternal(null);
            }
            if (this.f20343d != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        p308t6.d dVar = this.f20378u0;
        View view = dVar.f36089a;
        p371x6.d dVar2 = new p371x6.d(view.getContext(), i10);
        ColorStateList colorStateList = dVar2.f37369j;
        if (colorStateList != null) {
            dVar.f36105k = colorStateList;
        }
        float f10 = dVar2.f37370k;
        if (f10 != 0.0f) {
            dVar.f36103i = f10;
        }
        ColorStateList colorStateList2 = dVar2.f37360a;
        if (colorStateList2 != null) {
            dVar.f36083U = colorStateList2;
        }
        dVar.f36081S = dVar2.f37364e;
        dVar.f36082T = dVar2.f37365f;
        dVar.f36080R = dVar2.f37366g;
        dVar.f36084V = dVar2.f37368i;
        p371x6.a aVar = dVar.f36119y;
        if (aVar != null) {
            aVar.f37359c = true;
        }
        p308t6.c cVar = new p308t6.c(dVar);
        dVar2.a();
        dVar.f36119y = new p371x6.a(cVar, dVar2.f37373n);
        dVar2.c(view.getContext(), dVar.f36119y);
        dVar.h(false);
        this.f20356j0 = dVar.f36105k;
        if (this.f20343d != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f20356j0 != colorStateList) {
            if (this.f20354i0 == null) {
                p308t6.d dVar = this.f20378u0;
                if (dVar.f36105k != colorStateList) {
                    dVar.f36105k = colorStateList;
                    dVar.h(false);
                }
            }
            this.f20356j0 = colorStateList;
            if (this.f20343d != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(@NonNull e eVar) {
        this.f20363n = eVar;
    }

    public void setMaxEms(int i10) {
        this.f20349g = i10;
        EditText editText = this.f20343d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(int i10) {
        this.f20353i = i10;
        EditText editText = this.f20343d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f20347f = i10;
        EditText editText = this.f20343d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(int i10) {
        this.f20351h = i10;
        EditText editText = this.f20343d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        aVar.f20402g.setContentDescription(i10 != 0 ? aVar.getResources().getText(i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f20341c.f20402g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        aVar.f20402g.setImageDrawable(i10 != 0 ? p175l.a.a(aVar.getContext(), i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f20341c.f20402g.setImageDrawable(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        if (z10 && aVar.f20404i != 1) {
            aVar.g(1);
        } else if (z10) {
            aVar.getClass();
        } else {
            aVar.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        aVar.f20406k = colorStateList;
        r.a(aVar.f20396a, aVar.f20402g, colorStateList, aVar.f20407l);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        aVar.f20407l = mode;
        r.a(aVar.f20396a, aVar.f20402g, aVar.f20406k, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f20375t == null) {
            D d10 = new D(getContext());
            this.f20375t = d10;
            d10.setId(com.citymarket.nuevaapp.R.id.textinput_placeholder);
            D d11 = this.f20375t;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            d11.setImportantForAccessibility(2);
            C3357d c3357dD = d();
            this.f20381w = c3357dD;
            c3357dD.f37738b = 67L;
            this.f20383x = d();
            setPlaceholderTextAppearance(this.f20379v);
            setPlaceholderTextColor(this.f20377u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f20373s) {
                setPlaceholderTextEnabled(true);
            }
            this.f20371r = charSequence;
        }
        EditText editText = this.f20343d;
        v(editText == null ? null : editText.getText());
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.f20379v = i10;
        D d10 = this.f20375t;
        if (d10 != null) {
            d10.setTextAppearance(i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f20377u != colorStateList) {
            this.f20377u = colorStateList;
            D d10 = this.f20375t;
            if (d10 == null || colorStateList == null) {
                return;
            }
            d10.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        x xVar = this.f20339b;
        xVar.getClass();
        xVar.f2101c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        xVar.f2100b.setText(charSequence);
        xVar.e();
    }

    public void setPrefixTextAppearance(int i10) {
        this.f20339b.f2100b.setTextAppearance(i10);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.f20339b.f2100b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull l lVar) {
        B6.g gVar = this.f20319F;
        if (gVar == null || gVar.f370a.f394a == lVar) {
            return;
        }
        this.f20325L = lVar;
        b();
    }

    public void setStartIconCheckable(boolean z10) {
        this.f20339b.f2102d.setCheckable(z10);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f20339b.f2102d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? p175l.a.a(getContext(), i10) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f20339b.b(drawable);
    }

    public void setStartIconMinSize(int i10) {
        x xVar = this.f20339b;
        if (i10 < 0) {
            xVar.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != xVar.f2105g) {
            xVar.f2105g = i10;
            CheckableImageButton checkableImageButton = xVar.f2102d;
            checkableImageButton.setMinimumWidth(i10);
            checkableImageButton.setMinimumHeight(i10);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        x xVar = this.f20339b;
        View.OnLongClickListener onLongClickListener = xVar.f2107i;
        CheckableImageButton checkableImageButton = xVar.f2102d;
        checkableImageButton.setOnClickListener(onClickListener);
        r.d(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        x xVar = this.f20339b;
        xVar.f2107i = onLongClickListener;
        CheckableImageButton checkableImageButton = xVar.f2102d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        r.d(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        x xVar = this.f20339b;
        xVar.f2106h = scaleType;
        xVar.f2102d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        x xVar = this.f20339b;
        if (xVar.f2103e != colorStateList) {
            xVar.f2103e = colorStateList;
            r.a(xVar.f2099a, xVar.f2102d, colorStateList, xVar.f2104f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        x xVar = this.f20339b;
        if (xVar.f2104f != mode) {
            xVar.f2104f = mode;
            r.a(xVar.f2099a, xVar.f2102d, xVar.f2103e, mode);
        }
    }

    public void setStartIconVisible(boolean z10) {
        this.f20339b.c(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        com.google.android.material.textfield.a aVar = this.f20341c;
        aVar.getClass();
        aVar.f20411p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        aVar.f20412q.setText(charSequence);
        aVar.n();
    }

    public void setSuffixTextAppearance(int i10) {
        this.f20341c.f20412q.setTextAppearance(i10);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.f20341c.f20412q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(d dVar) {
        EditText editText = this.f20343d;
        if (editText != null) {
            L.n(editText, dVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f20340b0) {
            this.f20340b0 = typeface;
            this.f20378u0.m(typeface);
            s sVar = this.f20355j;
            if (typeface != sVar.f2051B) {
                sVar.f2051B = typeface;
                D d10 = sVar.f2069r;
                if (d10 != null) {
                    d10.setTypeface(typeface);
                }
                D d11 = sVar.f2076y;
                if (d11 != null) {
                    d11.setTypeface(typeface);
                }
            }
            D d12 = this.f20365o;
            if (d12 != null) {
                d12.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.f20328O != 1) {
            FrameLayout frameLayout = this.f20337a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        D d10;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f20343d;
        boolean z12 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f20343d;
        boolean z13 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f20354i0;
        p308t6.d dVar = this.f20378u0;
        if (colorStateList2 != null) {
            dVar.i(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f20354i0;
            dVar.i(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f20374s0) : this.f20374s0));
        } else if (m()) {
            D d11 = this.f20355j.f2069r;
            dVar.i(d11 != null ? d11.getTextColors() : null);
        } else if (this.f20361m && (d10 = this.f20365o) != null) {
            dVar.i(d10.getTextColors());
        } else if (z13 && (colorStateList = this.f20356j0) != null && dVar.f36105k != colorStateList) {
            dVar.f36105k = colorStateList;
            dVar.h(false);
        }
        com.google.android.material.textfield.a aVar = this.f20341c;
        x xVar = this.f20339b;
        if (z12 || !this.f20380v0 || (isEnabled() && z13)) {
            if (z11 || this.f20376t0) {
                ValueAnimator valueAnimator = this.f20384x0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f20384x0.cancel();
                }
                if (z10 && this.f20382w0) {
                    a(1.0f);
                } else {
                    dVar.k(1.0f);
                }
                this.f20376t0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.f20343d;
                v(editText3 != null ? editText3.getText() : null);
                xVar.f2108j = false;
                xVar.e();
                aVar.f20413r = false;
                aVar.n();
                return;
            }
            return;
        }
        if (z11 || !this.f20376t0) {
            ValueAnimator valueAnimator2 = this.f20384x0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f20384x0.cancel();
            }
            if (z10 && this.f20382w0) {
                a(0.0f);
            } else {
                dVar.k(0.0f);
            }
            if (e() && !((F6.h) this.f20319F).f2022y.f2023s.isEmpty() && e()) {
                ((F6.h) this.f20319F).x(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f20376t0 = true;
            D d12 = this.f20375t;
            if (d12 != null && this.f20373s) {
                d12.setText((CharSequence) null);
                p382y1.r.a(this.f20383x, this.f20337a);
                this.f20375t.setVisibility(4);
            }
            xVar.f2108j = true;
            xVar.e();
            aVar.f20413r = true;
            aVar.n();
        }
    }

    public final void v(Editable editable) {
        ((z) this.f20363n).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f20337a;
        if (length != 0 || this.f20376t0) {
            D d10 = this.f20375t;
            if (d10 == null || !this.f20373s) {
                return;
            }
            d10.setText((CharSequence) null);
            p382y1.r.a(this.f20383x, frameLayout);
            this.f20375t.setVisibility(4);
            return;
        }
        if (this.f20375t == null || !this.f20373s || TextUtils.isEmpty(this.f20371r)) {
            return;
        }
        this.f20375t.setText(this.f20371r);
        p382y1.r.a(this.f20381w, frameLayout);
        this.f20375t.setVisibility(0);
        this.f20375t.bringToFront();
        announceForAccessibility(this.f20371r);
    }

    public final void w(boolean z10, boolean z11) {
        int defaultColor = this.f20364n0.getDefaultColor();
        int colorForState = this.f20364n0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f20364n0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.f20333T = colorForState2;
        } else if (z11) {
            this.f20333T = colorForState;
        } else {
            this.f20333T = defaultColor;
        }
    }

    public final void x() {
        D d10;
        EditText editText;
        EditText editText2;
        if (this.f20319F == null || this.f20328O == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f20343d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f20343d) != null && editText.isHovered())) {
            z10 = true;
        }
        if (!isEnabled()) {
            this.f20333T = this.f20374s0;
        } else if (m()) {
            if (this.f20364n0 != null) {
                w(z11, z10);
            } else {
                this.f20333T = getErrorCurrentTextColors();
            }
        } else if (!this.f20361m || (d10 = this.f20365o) == null) {
            if (z11) {
                this.f20333T = this.f20362m0;
            } else if (z10) {
                this.f20333T = this.f20360l0;
            } else {
                this.f20333T = this.f20358k0;
            }
        } else if (this.f20364n0 != null) {
            w(z11, z10);
        } else {
            this.f20333T = d10.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            p();
        }
        com.google.android.material.textfield.a aVar = this.f20341c;
        aVar.l();
        CheckableImageButton checkableImageButton = aVar.f20398c;
        ColorStateList colorStateList = aVar.f20399d;
        TextInputLayout textInputLayout = aVar.f20396a;
        r.c(textInputLayout, checkableImageButton, colorStateList);
        ColorStateList colorStateList2 = aVar.f20406k;
        CheckableImageButton checkableImageButton2 = aVar.f20402g;
        r.c(textInputLayout, checkableImageButton2, colorStateList2);
        if (aVar.b() instanceof o) {
            if (!textInputLayout.m() || checkableImageButton2.getDrawable() == null) {
                r.a(textInputLayout, checkableImageButton2, aVar.f20406k, aVar.f20407l);
            } else {
                Drawable drawableMutate = checkableImageButton2.getDrawable().mutate();
                p334v0.a.C0478a.g(drawableMutate, textInputLayout.getErrorCurrentTextColors());
                checkableImageButton2.setImageDrawable(drawableMutate);
            }
        }
        x xVar = this.f20339b;
        r.c(xVar.f2099a, xVar.f2102d, xVar.f2103e);
        if (this.f20328O == 2) {
            int i10 = this.f20330Q;
            if (z11 && isEnabled()) {
                this.f20330Q = this.f20332S;
            } else {
                this.f20330Q = this.f20331R;
            }
            if (this.f20330Q != i10 && e() && !this.f20376t0) {
                if (e()) {
                    ((F6.h) this.f20319F).x(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.f20328O == 1) {
            if (!isEnabled()) {
                this.f20334U = this.f20368p0;
            } else if (z10 && !z11) {
                this.f20334U = this.f20372r0;
            } else if (z11) {
                this.f20334U = this.f20370q0;
            } else {
                this.f20334U = this.f20366o0;
            }
        }
        b();
    }
}
