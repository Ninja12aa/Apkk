package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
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
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.c0;
import androidx.appcompat.widget.p0;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    private static final int B0 = t2.j.f14869i;
    private static final int[][] C0 = {new int[]{R.attr.state_pressed}, new int[0]};
    private androidx.transition.c A;
    private boolean A0;
    private ColorStateList B;
    private ColorStateList C;
    private boolean D;
    private CharSequence E;
    private boolean F;
    private MaterialShapeDrawable G;
    private MaterialShapeDrawable H;
    private StateListDrawable I;
    private boolean J;
    private MaterialShapeDrawable K;
    private MaterialShapeDrawable L;
    private ShapeAppearanceModel M;
    private boolean N;
    private final int O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private int V;
    private final Rect W;

    /* renamed from: a0, reason: collision with root package name */
    private final Rect f9984a0;

    /* renamed from: b, reason: collision with root package name */
    private final FrameLayout f9985b;

    /* renamed from: b0, reason: collision with root package name */
    private final RectF f9986b0;

    /* renamed from: c0, reason: collision with root package name */
    private Typeface f9987c0;

    /* renamed from: d0, reason: collision with root package name */
    private Drawable f9988d0;

    /* renamed from: e, reason: collision with root package name */
    private final z f9989e;

    /* renamed from: e0, reason: collision with root package name */
    private int f9990e0;

    /* renamed from: f, reason: collision with root package name */
    private final r f9991f;

    /* renamed from: f0, reason: collision with root package name */
    private final LinkedHashSet f9992f0;

    /* renamed from: g, reason: collision with root package name */
    EditText f9993g;

    /* renamed from: g0, reason: collision with root package name */
    private Drawable f9994g0;

    /* renamed from: h, reason: collision with root package name */
    private CharSequence f9995h;

    /* renamed from: h0, reason: collision with root package name */
    private int f9996h0;

    /* renamed from: i, reason: collision with root package name */
    private int f9997i;

    /* renamed from: i0, reason: collision with root package name */
    private Drawable f9998i0;

    /* renamed from: j, reason: collision with root package name */
    private int f9999j;

    /* renamed from: j0, reason: collision with root package name */
    private ColorStateList f10000j0;

    /* renamed from: k, reason: collision with root package name */
    private int f10001k;

    /* renamed from: k0, reason: collision with root package name */
    private ColorStateList f10002k0;

    /* renamed from: l, reason: collision with root package name */
    private int f10003l;

    /* renamed from: l0, reason: collision with root package name */
    private int f10004l0;

    /* renamed from: m, reason: collision with root package name */
    private final u f10005m;

    /* renamed from: m0, reason: collision with root package name */
    private int f10006m0;

    /* renamed from: n, reason: collision with root package name */
    boolean f10007n;

    /* renamed from: n0, reason: collision with root package name */
    private int f10008n0;

    /* renamed from: o, reason: collision with root package name */
    private int f10009o;

    /* renamed from: o0, reason: collision with root package name */
    private ColorStateList f10010o0;

    /* renamed from: p, reason: collision with root package name */
    private boolean f10011p;

    /* renamed from: p0, reason: collision with root package name */
    private int f10012p0;

    /* renamed from: q, reason: collision with root package name */
    private LengthCounter f10013q;

    /* renamed from: q0, reason: collision with root package name */
    private int f10014q0;

    /* renamed from: r, reason: collision with root package name */
    private TextView f10015r;

    /* renamed from: r0, reason: collision with root package name */
    private int f10016r0;

    /* renamed from: s, reason: collision with root package name */
    private int f10017s;

    /* renamed from: s0, reason: collision with root package name */
    private int f10018s0;

    /* renamed from: t, reason: collision with root package name */
    private int f10019t;

    /* renamed from: t0, reason: collision with root package name */
    private int f10020t0;

    /* renamed from: u, reason: collision with root package name */
    private CharSequence f10021u;

    /* renamed from: u0, reason: collision with root package name */
    private boolean f10022u0;

    /* renamed from: v, reason: collision with root package name */
    private boolean f10023v;

    /* renamed from: v0, reason: collision with root package name */
    final com.google.android.material.internal.a f10024v0;

    /* renamed from: w, reason: collision with root package name */
    private TextView f10025w;

    /* renamed from: w0, reason: collision with root package name */
    private boolean f10026w0;

    /* renamed from: x, reason: collision with root package name */
    private ColorStateList f10027x;

    /* renamed from: x0, reason: collision with root package name */
    private boolean f10028x0;

    /* renamed from: y, reason: collision with root package name */
    private int f10029y;

    /* renamed from: y0, reason: collision with root package name */
    private ValueAnimator f10030y0;

    /* renamed from: z, reason: collision with root package name */
    private androidx.transition.c f10031z;

    /* renamed from: z0, reason: collision with root package name */
    private boolean f10032z0;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface BoxBackgroundMode {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface EndIconMode {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface LengthCounter {
        int a(Editable editable);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnEditTextAttachedListener {
        void a(TextInputLayout textInputLayout);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnEndIconChangedListener {
        void a(TextInputLayout textInputLayout, int i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f, reason: collision with root package name */
        CharSequence f10033f;

        /* renamed from: g, reason: collision with root package name */
        boolean f10034g;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f10033f) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            TextUtils.writeToParcel(this.f10033f, parcel, i6);
            parcel.writeInt(this.f10034g ? 1 : 0);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f10033f = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f10034g = parcel.readInt() == 1;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f9991f.h();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f9993g.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f10024v0.c0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e extends androidx.core.view.a {

        /* renamed from: d, reason: collision with root package name */
        private final TextInputLayout f10039d;

        public e(TextInputLayout textInputLayout) {
            this.f10039d = textInputLayout;
        }

        @Override // androidx.core.view.a
        public void g(View view, androidx.core.view.accessibility.p pVar) {
            CharSequence charSequence;
            boolean z6;
            String str;
            super.g(view, pVar);
            EditText editText = this.f10039d.getEditText();
            if (editText != null) {
                charSequence = editText.getText();
            } else {
                charSequence = null;
            }
            CharSequence hint = this.f10039d.getHint();
            CharSequence error = this.f10039d.getError();
            CharSequence placeholderText = this.f10039d.getPlaceholderText();
            int counterMaxLength = this.f10039d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f10039d.getCounterOverflowDescription();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            boolean isEmpty2 = TextUtils.isEmpty(hint);
            boolean O = this.f10039d.O();
            boolean isEmpty3 = TextUtils.isEmpty(error);
            if (isEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (!isEmpty2) {
                str = hint.toString();
            } else {
                str = "";
            }
            this.f10039d.f9989e.z(pVar);
            if (!isEmpty) {
                pVar.z0(charSequence);
            } else if (!TextUtils.isEmpty(str)) {
                pVar.z0(str);
                if (!O && placeholderText != null) {
                    pVar.z0(str + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                pVar.z0(placeholderText);
            }
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    pVar.l0(str);
                } else {
                    if (!isEmpty) {
                        str = ((Object) charSequence) + ", " + str;
                    }
                    pVar.z0(str);
                }
                pVar.v0(isEmpty);
            }
            if (charSequence == null || charSequence.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            pVar.n0(counterMaxLength);
            if (z6) {
                if (isEmpty3) {
                    error = counterOverflowDescription;
                }
                pVar.h0(error);
            }
            View t6 = this.f10039d.f10005m.t();
            if (t6 != null) {
                pVar.m0(t6);
            }
            this.f10039d.f9991f.m().o(view, pVar);
        }

        @Override // androidx.core.view.a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            super.h(view, accessibilityEvent);
            this.f10039d.f9991f.m().p(view, accessibilityEvent);
        }
    }

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, t2.b.X);
    }

    private boolean A() {
        if (this.D && !TextUtils.isEmpty(this.E) && (this.G instanceof h)) {
            return true;
        }
        return false;
    }

    private void B() {
        Iterator it = this.f9992f0.iterator();
        while (it.hasNext()) {
            ((OnEditTextAttachedListener) it.next()).a(this);
        }
    }

    private void C(Canvas canvas) {
        MaterialShapeDrawable materialShapeDrawable;
        if (this.L != null && (materialShapeDrawable = this.K) != null) {
            materialShapeDrawable.draw(canvas);
            if (this.f9993g.isFocused()) {
                Rect bounds = this.L.getBounds();
                Rect bounds2 = this.K.getBounds();
                float x6 = this.f10024v0.x();
                int centerX = bounds2.centerX();
                bounds.left = u2.a.c(centerX, bounds2.left, x6);
                bounds.right = u2.a.c(centerX, bounds2.right, x6);
                this.L.draw(canvas);
            }
        }
    }

    private void D(Canvas canvas) {
        if (this.D) {
            this.f10024v0.l(canvas);
        }
    }

    private void E(boolean z6) {
        ValueAnimator valueAnimator = this.f10030y0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f10030y0.cancel();
        }
        if (z6 && this.f10028x0) {
            k(0.0f);
        } else {
            this.f10024v0.c0(0.0f);
        }
        if (A() && ((h) this.G).f0()) {
            x();
        }
        this.f10022u0 = true;
        K();
        this.f9989e.k(true);
        this.f9991f.G(true);
    }

    private MaterialShapeDrawable F(boolean z6) {
        float f6;
        float dimensionPixelOffset;
        float dimensionPixelOffset2 = getResources().getDimensionPixelOffset(t2.d.Q);
        if (z6) {
            f6 = dimensionPixelOffset2;
        } else {
            f6 = 0.0f;
        }
        EditText editText = this.f9993g;
        if (editText instanceof v) {
            dimensionPixelOffset = ((v) editText).getPopupElevation();
        } else {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(t2.d.f14754j);
        }
        int dimensionPixelOffset3 = getResources().getDimensionPixelOffset(t2.d.N);
        ShapeAppearanceModel m6 = ShapeAppearanceModel.a().A(f6).E(f6).s(dimensionPixelOffset2).w(dimensionPixelOffset2).m();
        MaterialShapeDrawable m7 = MaterialShapeDrawable.m(getContext(), dimensionPixelOffset);
        m7.setShapeAppearanceModel(m6);
        m7.V(0, dimensionPixelOffset3, 0, dimensionPixelOffset3);
        return m7;
    }

    private static Drawable G(MaterialShapeDrawable materialShapeDrawable, int i6, int i7, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{com.google.android.material.color.a.i(i7, i6, 0.1f), i6}), materialShapeDrawable, materialShapeDrawable);
    }

    private int H(int i6, boolean z6) {
        int compoundPaddingLeft = i6 + this.f9993g.getCompoundPaddingLeft();
        if (getPrefixText() != null && !z6) {
            return (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth()) + getPrefixTextView().getPaddingLeft();
        }
        return compoundPaddingLeft;
    }

    private int I(int i6, boolean z6) {
        int compoundPaddingRight = i6 - this.f9993g.getCompoundPaddingRight();
        if (getPrefixText() != null && z6) {
            return compoundPaddingRight + (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight());
        }
        return compoundPaddingRight;
    }

    private static Drawable J(Context context, MaterialShapeDrawable materialShapeDrawable, int i6, int[][] iArr) {
        int c7 = com.google.android.material.color.a.c(context, t2.b.f14720l, "TextInputLayout");
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(materialShapeDrawable.B());
        int i7 = com.google.android.material.color.a.i(i6, c7, 0.1f);
        materialShapeDrawable2.T(new ColorStateList(iArr, new int[]{i7, 0}));
        materialShapeDrawable2.setTint(c7);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{i7, c7});
        MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(materialShapeDrawable.B());
        materialShapeDrawable3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, materialShapeDrawable2, materialShapeDrawable3), materialShapeDrawable});
    }

    private void K() {
        TextView textView = this.f10025w;
        if (textView != null && this.f10023v) {
            textView.setText((CharSequence) null);
            androidx.transition.l.a(this.f9985b, this.A);
            this.f10025w.setVisibility(4);
        }
    }

    private boolean Q() {
        if (this.P == 1 && this.f9993g.getMinLines() <= 1) {
            return true;
        }
        return false;
    }

    private void R() {
        o();
        m0();
        v0();
        d0();
        j();
        if (this.P != 0) {
            o0();
        }
        X();
    }

    private void S() {
        if (A()) {
            RectF rectF = this.f9986b0;
            this.f10024v0.o(rectF, this.f9993g.getWidth(), this.f9993g.getGravity());
            if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                n(rectF);
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.R);
                ((h) this.G).i0(rectF);
            }
        }
    }

    private void T() {
        if (A() && !this.f10022u0) {
            x();
            S();
        }
    }

    private static void U(ViewGroup viewGroup, boolean z6) {
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            childAt.setEnabled(z6);
            if (childAt instanceof ViewGroup) {
                U((ViewGroup) childAt, z6);
            }
        }
    }

    private void W() {
        TextView textView = this.f10025w;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void X() {
        EditText editText = this.f9993g;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i6 = this.P;
                if (i6 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i6 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    public static /* synthetic */ int a(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private boolean a0() {
        if ((this.f9991f.F() || ((this.f9991f.z() && L()) || this.f9991f.w() != null)) && this.f9991f.getMeasuredWidth() > 0) {
            return true;
        }
        return false;
    }

    private boolean b0() {
        if ((getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f9989e.getMeasuredWidth() > 0) {
            return true;
        }
        return false;
    }

    private void c0() {
        if (this.f10025w != null && this.f10023v && !TextUtils.isEmpty(this.f10021u)) {
            this.f10025w.setText(this.f10021u);
            androidx.transition.l.a(this.f9985b, this.f10031z);
            this.f10025w.setVisibility(0);
            this.f10025w.bringToFront();
            announceForAccessibility(this.f10021u);
        }
    }

    private void d0() {
        if (this.P == 1) {
            if (e3.b.h(getContext())) {
                this.Q = getResources().getDimensionPixelSize(t2.d.f14764t);
            } else if (e3.b.g(getContext())) {
                this.Q = getResources().getDimensionPixelSize(t2.d.f14763s);
            }
        }
    }

    private void e0(Rect rect) {
        MaterialShapeDrawable materialShapeDrawable = this.K;
        if (materialShapeDrawable != null) {
            int i6 = rect.bottom;
            materialShapeDrawable.setBounds(rect.left, i6 - this.S, rect.right, i6);
        }
        MaterialShapeDrawable materialShapeDrawable2 = this.L;
        if (materialShapeDrawable2 != null) {
            int i7 = rect.bottom;
            materialShapeDrawable2.setBounds(rect.left, i7 - this.T, rect.right, i7);
        }
    }

    private void f0() {
        Editable text;
        if (this.f10015r != null) {
            EditText editText = this.f9993g;
            if (editText == null) {
                text = null;
            } else {
                text = editText.getText();
            }
            g0(text);
        }
    }

    @Nullable
    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f9993g;
        if ((editText instanceof AutoCompleteTextView) && !q.a(editText)) {
            int d6 = com.google.android.material.color.a.d(this.f9993g, t2.b.f14715g);
            int i6 = this.P;
            if (i6 == 2) {
                return J(getContext(), this.G, d6, C0);
            }
            if (i6 == 1) {
                return G(this.G, this.V, d6, C0);
            }
            return null;
        }
        return this.G;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.I == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.I = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.I.addState(new int[0], F(false));
        }
        return this.I;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.H == null) {
            this.H = F(true);
        }
        return this.H;
    }

    private static void h0(Context context, TextView textView, int i6, int i7, boolean z6) {
        int i8;
        if (z6) {
            i8 = t2.i.f14837c;
        } else {
            i8 = t2.i.f14836b;
        }
        textView.setContentDescription(context.getString(i8, Integer.valueOf(i6), Integer.valueOf(i7)));
    }

    private void i() {
        TextView textView = this.f10025w;
        if (textView != null) {
            this.f9985b.addView(textView);
            this.f10025w.setVisibility(0);
        }
    }

    private void i0() {
        int i6;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f10015r;
        if (textView != null) {
            if (this.f10011p) {
                i6 = this.f10017s;
            } else {
                i6 = this.f10019t;
            }
            Y(textView, i6);
            if (!this.f10011p && (colorStateList2 = this.B) != null) {
                this.f10015r.setTextColor(colorStateList2);
            }
            if (this.f10011p && (colorStateList = this.C) != null) {
                this.f10015r.setTextColor(colorStateList);
            }
        }
    }

    private void j() {
        if (this.f9993g != null && this.P == 1) {
            if (e3.b.h(getContext())) {
                EditText editText = this.f9993g;
                ViewCompat.D0(editText, ViewCompat.G(editText), getResources().getDimensionPixelSize(t2.d.f14762r), ViewCompat.F(this.f9993g), getResources().getDimensionPixelSize(t2.d.f14761q));
            } else if (e3.b.g(getContext())) {
                EditText editText2 = this.f9993g;
                ViewCompat.D0(editText2, ViewCompat.G(editText2), getResources().getDimensionPixelSize(t2.d.f14760p), ViewCompat.F(this.f9993g), getResources().getDimensionPixelSize(t2.d.f14759o));
            }
        }
    }

    private void j0(boolean z6) {
        ColorStateList f6 = com.google.android.material.color.a.f(getContext(), t2.b.f14714f);
        EditText editText = this.f9993g;
        if (editText != null && editText.getTextCursorDrawable() != null && f6 != null) {
            Drawable textCursorDrawable = this.f9993g.getTextCursorDrawable();
            if (z6) {
                ColorStateList colorStateList = this.f10010o0;
                if (colorStateList == null) {
                    colorStateList = ColorStateList.valueOf(this.U);
                }
                f6 = colorStateList;
            }
            androidx.core.graphics.drawable.a.o(textCursorDrawable, f6);
        }
    }

    private void l() {
        MaterialShapeDrawable materialShapeDrawable = this.G;
        if (materialShapeDrawable == null) {
            return;
        }
        ShapeAppearanceModel B = materialShapeDrawable.B();
        ShapeAppearanceModel shapeAppearanceModel = this.M;
        if (B != shapeAppearanceModel) {
            this.G.setShapeAppearanceModel(shapeAppearanceModel);
        }
        if (v()) {
            this.G.X(this.R, this.U);
        }
        int p6 = p();
        this.V = p6;
        this.G.T(ColorStateList.valueOf(p6));
        m();
        m0();
    }

    private void m() {
        ColorStateList valueOf;
        if (this.K != null && this.L != null) {
            if (w()) {
                MaterialShapeDrawable materialShapeDrawable = this.K;
                if (this.f9993g.isFocused()) {
                    valueOf = ColorStateList.valueOf(this.f10004l0);
                } else {
                    valueOf = ColorStateList.valueOf(this.U);
                }
                materialShapeDrawable.T(valueOf);
                this.L.T(ColorStateList.valueOf(this.U));
            }
            invalidate();
        }
    }

    private void n(RectF rectF) {
        float f6 = rectF.left;
        int i6 = this.O;
        rectF.left = f6 - i6;
        rectF.right += i6;
    }

    private boolean n0() {
        int max;
        if (this.f9993g == null || this.f9993g.getMeasuredHeight() >= (max = Math.max(this.f9991f.getMeasuredHeight(), this.f9989e.getMeasuredHeight()))) {
            return false;
        }
        this.f9993g.setMinimumHeight(max);
        return true;
    }

    private void o() {
        int i6 = this.P;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 == 2) {
                    if (this.D && !(this.G instanceof h)) {
                        this.G = h.e0(this.M);
                    } else {
                        this.G = new MaterialShapeDrawable(this.M);
                    }
                    this.K = null;
                    this.L = null;
                    return;
                }
                throw new IllegalArgumentException(this.P + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            this.G = new MaterialShapeDrawable(this.M);
            this.K = new MaterialShapeDrawable();
            this.L = new MaterialShapeDrawable();
            return;
        }
        this.G = null;
        this.K = null;
        this.L = null;
    }

    private void o0() {
        if (this.P != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f9985b.getLayoutParams();
            int u6 = u();
            if (u6 != layoutParams.topMargin) {
                layoutParams.topMargin = u6;
                this.f9985b.requestLayout();
            }
        }
    }

    private int p() {
        int i6 = this.V;
        if (this.P == 1) {
            return com.google.android.material.color.a.h(com.google.android.material.color.a.e(this, t2.b.f14720l, 0), this.V);
        }
        return i6;
    }

    private Rect q(Rect rect) {
        if (this.f9993g != null) {
            Rect rect2 = this.f9984a0;
            boolean h6 = ViewUtils.h(this);
            rect2.bottom = rect.bottom;
            int i6 = this.P;
            if (i6 != 1) {
                if (i6 != 2) {
                    rect2.left = H(rect.left, h6);
                    rect2.top = getPaddingTop();
                    rect2.right = I(rect.right, h6);
                    return rect2;
                }
                rect2.left = rect.left + this.f9993g.getPaddingLeft();
                rect2.top = rect.top - u();
                rect2.right = rect.right - this.f9993g.getPaddingRight();
                return rect2;
            }
            rect2.left = H(rect.left, h6);
            rect2.top = rect.top + this.Q;
            rect2.right = I(rect.right, h6);
            return rect2;
        }
        throw new IllegalStateException();
    }

    private void q0(boolean z6, boolean z7) {
        boolean z8;
        ColorStateList colorStateList;
        TextView textView;
        int i6;
        boolean isEnabled = isEnabled();
        EditText editText = this.f9993g;
        boolean z9 = false;
        if (editText != null && !TextUtils.isEmpty(editText.getText())) {
            z8 = true;
        } else {
            z8 = false;
        }
        EditText editText2 = this.f9993g;
        if (editText2 != null && editText2.hasFocus()) {
            z9 = true;
        }
        ColorStateList colorStateList2 = this.f10000j0;
        if (colorStateList2 != null) {
            this.f10024v0.M(colorStateList2);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.f10000j0;
            if (colorStateList3 != null) {
                i6 = colorStateList3.getColorForState(new int[]{-16842910}, this.f10020t0);
            } else {
                i6 = this.f10020t0;
            }
            this.f10024v0.M(ColorStateList.valueOf(i6));
        } else if (Z()) {
            this.f10024v0.M(this.f10005m.r());
        } else if (this.f10011p && (textView = this.f10015r) != null) {
            this.f10024v0.M(textView.getTextColors());
        } else if (z9 && (colorStateList = this.f10002k0) != null) {
            this.f10024v0.R(colorStateList);
        }
        if (!z8 && this.f10026w0 && (!isEnabled() || !z9)) {
            if (z7 || !this.f10022u0) {
                E(z6);
                return;
            }
            return;
        }
        if (!z7 && !this.f10022u0) {
            return;
        }
        y(z6);
    }

    private int r(Rect rect, Rect rect2, float f6) {
        if (Q()) {
            return (int) (rect2.top + f6);
        }
        return rect.bottom - this.f9993g.getCompoundPaddingBottom();
    }

    private void r0() {
        EditText editText;
        if (this.f10025w != null && (editText = this.f9993g) != null) {
            this.f10025w.setGravity(editText.getGravity());
            this.f10025w.setPadding(this.f9993g.getCompoundPaddingLeft(), this.f9993g.getCompoundPaddingTop(), this.f9993g.getCompoundPaddingRight(), this.f9993g.getCompoundPaddingBottom());
        }
    }

    private int s(Rect rect, float f6) {
        if (Q()) {
            return (int) (rect.centerY() - (f6 / 2.0f));
        }
        return rect.top + this.f9993g.getCompoundPaddingTop();
    }

    private void s0() {
        Editable text;
        EditText editText = this.f9993g;
        if (editText == null) {
            text = null;
        } else {
            text = editText.getText();
        }
        t0(text);
    }

    private void setEditText(EditText editText) {
        if (this.f9993g == null) {
            if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
                Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.f9993g = editText;
            int i6 = this.f9997i;
            if (i6 != -1) {
                setMinEms(i6);
            } else {
                setMinWidth(this.f10001k);
            }
            int i7 = this.f9999j;
            if (i7 != -1) {
                setMaxEms(i7);
            } else {
                setMaxWidth(this.f10003l);
            }
            this.J = false;
            R();
            setTextInputAccessibilityDelegate(new e(this));
            this.f10024v0.i0(this.f9993g.getTypeface());
            this.f10024v0.a0(this.f9993g.getTextSize());
            this.f10024v0.X(this.f9993g.getLetterSpacing());
            int gravity = this.f9993g.getGravity();
            this.f10024v0.S((gravity & (-113)) | 48);
            this.f10024v0.Z(gravity);
            this.f9993g.addTextChangedListener(new a());
            if (this.f10000j0 == null) {
                this.f10000j0 = this.f9993g.getHintTextColors();
            }
            if (this.D) {
                if (TextUtils.isEmpty(this.E)) {
                    CharSequence hint = this.f9993g.getHint();
                    this.f9995h = hint;
                    setHint(hint);
                    this.f9993g.setHint((CharSequence) null);
                }
                this.F = true;
            }
            if (this.f10015r != null) {
                g0(this.f9993g.getText());
            }
            l0();
            this.f10005m.f();
            this.f9989e.bringToFront();
            this.f9991f.bringToFront();
            B();
            this.f9991f.w0();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            q0(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.E)) {
            this.E = charSequence;
            this.f10024v0.g0(charSequence);
            if (!this.f10022u0) {
                S();
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z6) {
        if (this.f10023v == z6) {
            return;
        }
        if (z6) {
            i();
        } else {
            W();
            this.f10025w = null;
        }
        this.f10023v = z6;
    }

    private Rect t(Rect rect) {
        if (this.f9993g != null) {
            Rect rect2 = this.f9984a0;
            float w6 = this.f10024v0.w();
            rect2.left = rect.left + this.f9993g.getCompoundPaddingLeft();
            rect2.top = s(rect, w6);
            rect2.right = rect.right - this.f9993g.getCompoundPaddingRight();
            rect2.bottom = r(rect, rect2, w6);
            return rect2;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0(Editable editable) {
        if (this.f10013q.a(editable) == 0 && !this.f10022u0) {
            c0();
        } else {
            K();
        }
    }

    private int u() {
        float q6;
        if (!this.D) {
            return 0;
        }
        int i6 = this.P;
        if (i6 != 0) {
            if (i6 != 2) {
                return 0;
            }
            q6 = this.f10024v0.q() / 2.0f;
        } else {
            q6 = this.f10024v0.q();
        }
        return (int) q6;
    }

    private void u0(boolean z6, boolean z7) {
        int defaultColor = this.f10010o0.getDefaultColor();
        int colorForState = this.f10010o0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f10010o0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z6) {
            this.U = colorForState2;
        } else if (z7) {
            this.U = colorForState;
        } else {
            this.U = defaultColor;
        }
    }

    private boolean v() {
        if (this.P == 2 && w()) {
            return true;
        }
        return false;
    }

    private boolean w() {
        if (this.R > -1 && this.U != 0) {
            return true;
        }
        return false;
    }

    private void x() {
        if (A()) {
            ((h) this.G).g0();
        }
    }

    private void y(boolean z6) {
        ValueAnimator valueAnimator = this.f10030y0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f10030y0.cancel();
        }
        if (z6 && this.f10028x0) {
            k(1.0f);
        } else {
            this.f10024v0.c0(1.0f);
        }
        this.f10022u0 = false;
        if (A()) {
            S();
        }
        s0();
        this.f9989e.k(false);
        this.f9991f.G(false);
    }

    private androidx.transition.c z() {
        androidx.transition.c cVar = new androidx.transition.c();
        cVar.T(c3.a.f(getContext(), t2.b.E, 87));
        cVar.V(c3.a.g(getContext(), t2.b.K, u2.a.f15237a));
        return cVar;
    }

    public boolean L() {
        return this.f9991f.E();
    }

    public boolean M() {
        return this.f10005m.A();
    }

    public boolean N() {
        return this.f10005m.B();
    }

    final boolean O() {
        return this.f10022u0;
    }

    public boolean P() {
        return this.F;
    }

    public void V() {
        this.f9989e.l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Y(TextView textView, int i6) {
        try {
            TextViewCompat.n(textView, i6);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        TextViewCompat.n(textView, t2.j.f14861a);
        textView.setTextColor(ContextCompat.c(getContext(), t2.c.f14735a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean Z() {
        return this.f10005m.l();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            this.f9985b.addView(view, layoutParams2);
            this.f9985b.setLayoutParams(layoutParams);
            o0();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i6, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i6) {
        EditText editText = this.f9993g;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i6);
            return;
        }
        if (this.f9995h != null) {
            boolean z6 = this.F;
            this.F = false;
            CharSequence hint = editText.getHint();
            this.f9993g.setHint(this.f9995h);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i6);
                return;
            } finally {
                this.f9993g.setHint(hint);
                this.F = z6;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i6);
        onProvideAutofillVirtualStructure(viewStructure, i6);
        viewStructure.setChildCount(this.f9985b.getChildCount());
        for (int i7 = 0; i7 < this.f9985b.getChildCount(); i7++) {
            View childAt = this.f9985b.getChildAt(i7);
            ViewStructure newChild = viewStructure.newChild(i7);
            childAt.dispatchProvideAutofillStructure(newChild, i6);
            if (childAt == this.f9993g) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.A0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.A0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        D(canvas);
        C(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        boolean z6;
        if (this.f10032z0) {
            return;
        }
        boolean z7 = true;
        this.f10032z0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.f10024v0;
        if (aVar != null) {
            z6 = aVar.f0(drawableState);
        } else {
            z6 = false;
        }
        if (this.f9993g != null) {
            if (!ViewCompat.U(this) || !isEnabled()) {
                z7 = false;
            }
            p0(z7);
        }
        l0();
        v0();
        if (z6) {
            invalidate();
        }
        this.f10032z0 = false;
    }

    void g0(Editable editable) {
        boolean z6;
        int a7 = this.f10013q.a(editable);
        boolean z7 = this.f10011p;
        int i6 = this.f10009o;
        if (i6 == -1) {
            this.f10015r.setText(String.valueOf(a7));
            this.f10015r.setContentDescription(null);
            this.f10011p = false;
        } else {
            if (a7 > i6) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f10011p = z6;
            h0(getContext(), this.f10015r, a7, this.f10009o, this.f10011p);
            if (z7 != this.f10011p) {
                i0();
            }
            this.f10015r.setText(androidx.core.text.a.c().j(getContext().getString(t2.i.f14838d, Integer.valueOf(a7), Integer.valueOf(this.f10009o))));
        }
        if (this.f9993g != null && z7 != this.f10011p) {
            p0(false);
            v0();
            l0();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f9993g;
        if (editText != null) {
            return editText.getBaseline() + getPaddingTop() + u();
        }
        return super.getBaseline();
    }

    @NonNull
    MaterialShapeDrawable getBoxBackground() {
        int i6 = this.P;
        if (i6 != 1 && i6 != 2) {
            throw new IllegalStateException();
        }
        return this.G;
    }

    public int getBoxBackgroundColor() {
        return this.V;
    }

    public int getBoxBackgroundMode() {
        return this.P;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.Q;
    }

    public float getBoxCornerRadiusBottomEnd() {
        if (ViewUtils.h(this)) {
            return this.M.j().a(this.f9986b0);
        }
        return this.M.l().a(this.f9986b0);
    }

    public float getBoxCornerRadiusBottomStart() {
        if (ViewUtils.h(this)) {
            return this.M.l().a(this.f9986b0);
        }
        return this.M.j().a(this.f9986b0);
    }

    public float getBoxCornerRadiusTopEnd() {
        if (ViewUtils.h(this)) {
            return this.M.r().a(this.f9986b0);
        }
        return this.M.t().a(this.f9986b0);
    }

    public float getBoxCornerRadiusTopStart() {
        if (ViewUtils.h(this)) {
            return this.M.t().a(this.f9986b0);
        }
        return this.M.r().a(this.f9986b0);
    }

    public int getBoxStrokeColor() {
        return this.f10008n0;
    }

    @Nullable
    public ColorStateList getBoxStrokeErrorColor() {
        return this.f10010o0;
    }

    public int getBoxStrokeWidth() {
        return this.S;
    }

    public int getBoxStrokeWidthFocused() {
        return this.T;
    }

    public int getCounterMaxLength() {
        return this.f10009o;
    }

    @Nullable
    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f10007n && this.f10011p && (textView = this.f10015r) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCounterOverflowTextColor() {
        return this.C;
    }

    @Nullable
    public ColorStateList getCounterTextColor() {
        return this.B;
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.f10000j0;
    }

    @Nullable
    public EditText getEditText() {
        return this.f9993g;
    }

    @Nullable
    public CharSequence getEndIconContentDescription() {
        return this.f9991f.l();
    }

    @Nullable
    public Drawable getEndIconDrawable() {
        return this.f9991f.n();
    }

    public int getEndIconMinSize() {
        return this.f9991f.o();
    }

    public int getEndIconMode() {
        return this.f9991f.p();
    }

    @NonNull
    public ImageView.ScaleType getEndIconScaleType() {
        return this.f9991f.q();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.f9991f.r();
    }

    @Nullable
    public CharSequence getError() {
        if (this.f10005m.A()) {
            return this.f10005m.p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f10005m.n();
    }

    @Nullable
    public CharSequence getErrorContentDescription() {
        return this.f10005m.o();
    }

    @ColorInt
    public int getErrorCurrentTextColors() {
        return this.f10005m.q();
    }

    @Nullable
    public Drawable getErrorIconDrawable() {
        return this.f9991f.s();
    }

    @Nullable
    public CharSequence getHelperText() {
        if (this.f10005m.B()) {
            return this.f10005m.s();
        }
        return null;
    }

    @ColorInt
    public int getHelperTextCurrentTextColor() {
        return this.f10005m.u();
    }

    @Nullable
    public CharSequence getHint() {
        if (this.D) {
            return this.E;
        }
        return null;
    }

    @VisibleForTesting
    final float getHintCollapsedTextHeight() {
        return this.f10024v0.q();
    }

    @VisibleForTesting
    final int getHintCurrentCollapsedTextColor() {
        return this.f10024v0.t();
    }

    @Nullable
    public ColorStateList getHintTextColor() {
        return this.f10002k0;
    }

    @NonNull
    public LengthCounter getLengthCounter() {
        return this.f10013q;
    }

    public int getMaxEms() {
        return this.f9999j;
    }

    @Px
    public int getMaxWidth() {
        return this.f10003l;
    }

    public int getMinEms() {
        return this.f9997i;
    }

    @Px
    public int getMinWidth() {
        return this.f10001k;
    }

    @Nullable
    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f9991f.u();
    }

    @Nullable
    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f9991f.v();
    }

    @Nullable
    public CharSequence getPlaceholderText() {
        if (this.f10023v) {
            return this.f10021u;
        }
        return null;
    }

    @StyleRes
    public int getPlaceholderTextAppearance() {
        return this.f10029y;
    }

    @Nullable
    public ColorStateList getPlaceholderTextColor() {
        return this.f10027x;
    }

    @Nullable
    public CharSequence getPrefixText() {
        return this.f9989e.a();
    }

    @Nullable
    public ColorStateList getPrefixTextColor() {
        return this.f9989e.b();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.f9989e.c();
    }

    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.M;
    }

    @Nullable
    public CharSequence getStartIconContentDescription() {
        return this.f9989e.d();
    }

    @Nullable
    public Drawable getStartIconDrawable() {
        return this.f9989e.e();
    }

    public int getStartIconMinSize() {
        return this.f9989e.f();
    }

    @NonNull
    public ImageView.ScaleType getStartIconScaleType() {
        return this.f9989e.g();
    }

    @Nullable
    public CharSequence getSuffixText() {
        return this.f9991f.w();
    }

    @Nullable
    public ColorStateList getSuffixTextColor() {
        return this.f9991f.x();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.f9991f.y();
    }

    @Nullable
    public Typeface getTypeface() {
        return this.f9987c0;
    }

    public void h(OnEditTextAttachedListener onEditTextAttachedListener) {
        this.f9992f0.add(onEditTextAttachedListener);
        if (this.f9993g != null) {
            onEditTextAttachedListener.a(this);
        }
    }

    void k(float f6) {
        if (this.f10024v0.x() == f6) {
            return;
        }
        if (this.f10030y0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f10030y0 = valueAnimator;
            valueAnimator.setInterpolator(c3.a.g(getContext(), t2.b.J, u2.a.f15238b));
            this.f10030y0.setDuration(c3.a.f(getContext(), t2.b.D, 167));
            this.f10030y0.addUpdateListener(new d());
        }
        this.f10030y0.setFloatValues(this.f10024v0.x(), f6);
        this.f10030y0.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean k0() {
        boolean z6;
        if (this.f9993g == null) {
            return false;
        }
        boolean z7 = true;
        if (b0()) {
            int measuredWidth = this.f9989e.getMeasuredWidth() - this.f9993g.getPaddingLeft();
            if (this.f9988d0 == null || this.f9990e0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f9988d0 = colorDrawable;
                this.f9990e0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] a7 = TextViewCompat.a(this.f9993g);
            Drawable drawable = a7[0];
            Drawable drawable2 = this.f9988d0;
            if (drawable != drawable2) {
                TextViewCompat.i(this.f9993g, drawable2, a7[1], a7[2], a7[3]);
                z6 = true;
            }
            z6 = false;
        } else {
            if (this.f9988d0 != null) {
                Drawable[] a8 = TextViewCompat.a(this.f9993g);
                TextViewCompat.i(this.f9993g, null, a8[1], a8[2], a8[3]);
                this.f9988d0 = null;
                z6 = true;
            }
            z6 = false;
        }
        if (a0()) {
            int measuredWidth2 = this.f9991f.y().getMeasuredWidth() - this.f9993g.getPaddingRight();
            CheckableImageButton k6 = this.f9991f.k();
            if (k6 != null) {
                measuredWidth2 = measuredWidth2 + k6.getMeasuredWidth() + androidx.core.view.g.b((ViewGroup.MarginLayoutParams) k6.getLayoutParams());
            }
            Drawable[] a9 = TextViewCompat.a(this.f9993g);
            Drawable drawable3 = this.f9994g0;
            if (drawable3 != null && this.f9996h0 != measuredWidth2) {
                this.f9996h0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                TextViewCompat.i(this.f9993g, a9[0], a9[1], this.f9994g0, a9[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f9994g0 = colorDrawable2;
                this.f9996h0 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = a9[2];
            Drawable drawable5 = this.f9994g0;
            if (drawable4 != drawable5) {
                this.f9998i0 = drawable4;
                TextViewCompat.i(this.f9993g, a9[0], a9[1], drawable5, a9[3]);
                return true;
            }
        } else if (this.f9994g0 != null) {
            Drawable[] a10 = TextViewCompat.a(this.f9993g);
            if (a10[2] == this.f9994g0) {
                TextViewCompat.i(this.f9993g, a10[0], a10[1], this.f9998i0, a10[3]);
            } else {
                z7 = z6;
            }
            this.f9994g0 = null;
            return z7;
        }
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f9993g;
        if (editText != null && this.P == 0 && (background = editText.getBackground()) != null) {
            if (c0.a(background)) {
                background = background.mutate();
            }
            if (Z()) {
                background.setColorFilter(androidx.appcompat.widget.j.e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
            } else if (this.f10011p && (textView = this.f10015r) != null) {
                background.setColorFilter(androidx.appcompat.widget.j.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            } else {
                androidx.core.graphics.drawable.a.c(background);
                this.f9993g.refreshDrawableState();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m0() {
        EditText editText = this.f9993g;
        if (editText != null && this.G != null) {
            if ((this.J || editText.getBackground() == null) && this.P != 0) {
                ViewCompat.t0(this.f9993g, getEditTextBoxBackground());
                this.J = true;
            }
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f10024v0.H(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        EditText editText = this.f9993g;
        if (editText != null) {
            Rect rect = this.W;
            com.google.android.material.internal.c.a(this, editText, rect);
            e0(rect);
            if (this.D) {
                this.f10024v0.a0(this.f9993g.getTextSize());
                int gravity = this.f9993g.getGravity();
                this.f10024v0.S((gravity & (-113)) | 48);
                this.f10024v0.Z(gravity);
                this.f10024v0.O(q(rect));
                this.f10024v0.W(t(rect));
                this.f10024v0.J();
                if (A() && !this.f10022u0) {
                    S();
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        boolean n02 = n0();
        boolean k02 = k0();
        if (n02 || k02) {
            this.f9993g.post(new c());
        }
        r0();
        this.f9991f.w0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        setError(savedState.f10033f);
        if (savedState.f10034g) {
            post(new b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        boolean z6 = true;
        if (i6 != 1) {
            z6 = false;
        }
        if (z6 != this.N) {
            float a7 = this.M.r().a(this.f9986b0);
            float a8 = this.M.t().a(this.f9986b0);
            float a9 = this.M.j().a(this.f9986b0);
            float a10 = this.M.l().a(this.f9986b0);
            h3.c q6 = this.M.q();
            h3.c s6 = this.M.s();
            ShapeAppearanceModel m6 = ShapeAppearanceModel.a().z(s6).D(q6).r(this.M.k()).v(this.M.i()).A(a8).E(a7).s(a10).w(a9).m();
            this.N = z6;
            setShapeAppearanceModel(m6);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (Z()) {
            savedState.f10033f = getError();
        }
        savedState.f10034g = this.f9991f.D();
        return savedState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p0(boolean z6) {
        q0(z6, false);
    }

    public void setBoxBackgroundColor(@ColorInt int i6) {
        if (this.V != i6) {
            this.V = i6;
            this.f10012p0 = i6;
            this.f10016r0 = i6;
            this.f10018s0 = i6;
            l();
        }
    }

    public void setBoxBackgroundColorResource(@ColorRes int i6) {
        setBoxBackgroundColor(ContextCompat.c(getContext(), i6));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f10012p0 = defaultColor;
        this.V = defaultColor;
        this.f10014q0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f10016r0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f10018s0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        l();
    }

    public void setBoxBackgroundMode(int i6) {
        if (i6 != this.P) {
            this.P = i6;
            if (this.f9993g != null) {
                R();
            }
        }
    }

    public void setBoxCollapsedPaddingTop(int i6) {
        this.Q = i6;
    }

    public void setBoxCornerFamily(int i6) {
        this.M = this.M.v().y(i6, this.M.r()).C(i6, this.M.t()).q(i6, this.M.j()).u(i6, this.M.l()).m();
        l();
    }

    public void setBoxStrokeColor(@ColorInt int i6) {
        if (this.f10008n0 != i6) {
            this.f10008n0 = i6;
            v0();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f10004l0 = colorStateList.getDefaultColor();
            this.f10020t0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f10006m0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f10008n0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f10008n0 != colorStateList.getDefaultColor()) {
            this.f10008n0 = colorStateList.getDefaultColor();
        }
        v0();
    }

    public void setBoxStrokeErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.f10010o0 != colorStateList) {
            this.f10010o0 = colorStateList;
            v0();
        }
    }

    public void setBoxStrokeWidth(int i6) {
        this.S = i6;
        v0();
    }

    public void setBoxStrokeWidthFocused(int i6) {
        this.T = i6;
        v0();
    }

    public void setBoxStrokeWidthFocusedResource(@DimenRes int i6) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i6));
    }

    public void setBoxStrokeWidthResource(@DimenRes int i6) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i6));
    }

    public void setCounterEnabled(boolean z6) {
        if (this.f10007n != z6) {
            if (z6) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f10015r = appCompatTextView;
                appCompatTextView.setId(t2.f.P);
                Typeface typeface = this.f9987c0;
                if (typeface != null) {
                    this.f10015r.setTypeface(typeface);
                }
                this.f10015r.setMaxLines(1);
                this.f10005m.e(this.f10015r, 2);
                androidx.core.view.g.d((ViewGroup.MarginLayoutParams) this.f10015r.getLayoutParams(), getResources().getDimensionPixelOffset(t2.d.V));
                i0();
                f0();
            } else {
                this.f10005m.C(this.f10015r, 2);
                this.f10015r = null;
            }
            this.f10007n = z6;
        }
    }

    public void setCounterMaxLength(int i6) {
        if (this.f10009o != i6) {
            if (i6 > 0) {
                this.f10009o = i6;
            } else {
                this.f10009o = -1;
            }
            if (this.f10007n) {
                f0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i6) {
        if (this.f10017s != i6) {
            this.f10017s = i6;
            i0();
        }
    }

    public void setCounterOverflowTextColor(@Nullable ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            i0();
        }
    }

    public void setCounterTextAppearance(int i6) {
        if (this.f10019t != i6) {
            this.f10019t = i6;
            i0();
        }
    }

    public void setCounterTextColor(@Nullable ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            i0();
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.f10000j0 = colorStateList;
        this.f10002k0 = colorStateList;
        if (this.f9993g != null) {
            p0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z6) {
        U(this, z6);
        super.setEnabled(z6);
    }

    public void setEndIconActivated(boolean z6) {
        this.f9991f.M(z6);
    }

    public void setEndIconCheckable(boolean z6) {
        this.f9991f.N(z6);
    }

    public void setEndIconContentDescription(@StringRes int i6) {
        this.f9991f.O(i6);
    }

    public void setEndIconDrawable(@DrawableRes int i6) {
        this.f9991f.Q(i6);
    }

    public void setEndIconMinSize(@IntRange int i6) {
        this.f9991f.S(i6);
    }

    public void setEndIconMode(int i6) {
        this.f9991f.T(i6);
    }

    public void setEndIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.f9991f.U(onClickListener);
    }

    public void setEndIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f9991f.V(onLongClickListener);
    }

    public void setEndIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f9991f.W(scaleType);
    }

    public void setEndIconTintList(@Nullable ColorStateList colorStateList) {
        this.f9991f.X(colorStateList);
    }

    public void setEndIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.f9991f.Y(mode);
    }

    public void setEndIconVisible(boolean z6) {
        this.f9991f.Z(z6);
    }

    public void setError(@Nullable CharSequence charSequence) {
        if (!this.f10005m.A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.f10005m.Q(charSequence);
        } else {
            this.f10005m.w();
        }
    }

    public void setErrorAccessibilityLiveRegion(int i6) {
        this.f10005m.E(i6);
    }

    public void setErrorContentDescription(@Nullable CharSequence charSequence) {
        this.f10005m.F(charSequence);
    }

    public void setErrorEnabled(boolean z6) {
        this.f10005m.G(z6);
    }

    public void setErrorIconDrawable(@DrawableRes int i6) {
        this.f9991f.a0(i6);
    }

    public void setErrorIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.f9991f.c0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f9991f.d0(onLongClickListener);
    }

    public void setErrorIconTintList(@Nullable ColorStateList colorStateList) {
        this.f9991f.e0(colorStateList);
    }

    public void setErrorIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.f9991f.f0(mode);
    }

    public void setErrorTextAppearance(@StyleRes int i6) {
        this.f10005m.H(i6);
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        this.f10005m.I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z6) {
        if (this.f10026w0 != z6) {
            this.f10026w0 = z6;
            p0(false);
        }
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (N()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!N()) {
                setHelperTextEnabled(true);
            }
            this.f10005m.R(charSequence);
        }
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        this.f10005m.L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z6) {
        this.f10005m.K(z6);
    }

    public void setHelperTextTextAppearance(@StyleRes int i6) {
        this.f10005m.J(i6);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.D) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z6) {
        this.f10028x0 = z6;
    }

    public void setHintEnabled(boolean z6) {
        if (z6 != this.D) {
            this.D = z6;
            if (!z6) {
                this.F = false;
                if (!TextUtils.isEmpty(this.E) && TextUtils.isEmpty(this.f9993g.getHint())) {
                    this.f9993g.setHint(this.E);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.f9993g.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.E)) {
                        setHint(hint);
                    }
                    this.f9993g.setHint((CharSequence) null);
                }
                this.F = true;
            }
            if (this.f9993g != null) {
                o0();
            }
        }
    }

    public void setHintTextAppearance(@StyleRes int i6) {
        this.f10024v0.P(i6);
        this.f10002k0 = this.f10024v0.p();
        if (this.f9993g != null) {
            p0(false);
            o0();
        }
    }

    public void setHintTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f10002k0 != colorStateList) {
            if (this.f10000j0 == null) {
                this.f10024v0.R(colorStateList);
            }
            this.f10002k0 = colorStateList;
            if (this.f9993g != null) {
                p0(false);
            }
        }
    }

    public void setLengthCounter(@NonNull LengthCounter lengthCounter) {
        this.f10013q = lengthCounter;
    }

    public void setMaxEms(int i6) {
        this.f9999j = i6;
        EditText editText = this.f9993g;
        if (editText != null && i6 != -1) {
            editText.setMaxEms(i6);
        }
    }

    public void setMaxWidth(@Px int i6) {
        this.f10003l = i6;
        EditText editText = this.f9993g;
        if (editText != null && i6 != -1) {
            editText.setMaxWidth(i6);
        }
    }

    public void setMaxWidthResource(@DimenRes int i6) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i6));
    }

    public void setMinEms(int i6) {
        this.f9997i = i6;
        EditText editText = this.f9993g;
        if (editText != null && i6 != -1) {
            editText.setMinEms(i6);
        }
    }

    public void setMinWidth(@Px int i6) {
        this.f10001k = i6;
        EditText editText = this.f9993g;
        if (editText != null && i6 != -1) {
            editText.setMinWidth(i6);
        }
    }

    public void setMinWidthResource(@DimenRes int i6) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i6));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@StringRes int i6) {
        this.f9991f.h0(i6);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@DrawableRes int i6) {
        this.f9991f.j0(i6);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z6) {
        this.f9991f.l0(z6);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        this.f9991f.m0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        this.f9991f.n0(mode);
    }

    public void setPlaceholderText(@Nullable CharSequence charSequence) {
        if (this.f10025w == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f10025w = appCompatTextView;
            appCompatTextView.setId(t2.f.S);
            ViewCompat.z0(this.f10025w, 2);
            androidx.transition.c z6 = z();
            this.f10031z = z6;
            z6.Y(67L);
            this.A = z();
            setPlaceholderTextAppearance(this.f10029y);
            setPlaceholderTextColor(this.f10027x);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f10023v) {
                setPlaceholderTextEnabled(true);
            }
            this.f10021u = charSequence;
        }
        s0();
    }

    public void setPlaceholderTextAppearance(@StyleRes int i6) {
        this.f10029y = i6;
        TextView textView = this.f10025w;
        if (textView != null) {
            TextViewCompat.n(textView, i6);
        }
    }

    public void setPlaceholderTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f10027x != colorStateList) {
            this.f10027x = colorStateList;
            TextView textView = this.f10025w;
            if (textView != null && colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
        }
    }

    public void setPrefixText(@Nullable CharSequence charSequence) {
        this.f9989e.m(charSequence);
    }

    public void setPrefixTextAppearance(@StyleRes int i6) {
        this.f9989e.n(i6);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.f9989e.o(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        MaterialShapeDrawable materialShapeDrawable = this.G;
        if (materialShapeDrawable != null && materialShapeDrawable.B() != shapeAppearanceModel) {
            this.M = shapeAppearanceModel;
            l();
        }
    }

    public void setStartIconCheckable(boolean z6) {
        this.f9989e.p(z6);
    }

    public void setStartIconContentDescription(@StringRes int i6) {
        setStartIconContentDescription(i6 != 0 ? getResources().getText(i6) : null);
    }

    public void setStartIconDrawable(@DrawableRes int i6) {
        setStartIconDrawable(i6 != 0 ? d.a.b(getContext(), i6) : null);
    }

    public void setStartIconMinSize(@IntRange int i6) {
        this.f9989e.s(i6);
    }

    public void setStartIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.f9989e.t(onClickListener);
    }

    public void setStartIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f9989e.u(onLongClickListener);
    }

    public void setStartIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f9989e.v(scaleType);
    }

    public void setStartIconTintList(@Nullable ColorStateList colorStateList) {
        this.f9989e.w(colorStateList);
    }

    public void setStartIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.f9989e.x(mode);
    }

    public void setStartIconVisible(boolean z6) {
        this.f9989e.y(z6);
    }

    public void setSuffixText(@Nullable CharSequence charSequence) {
        this.f9991f.o0(charSequence);
    }

    public void setSuffixTextAppearance(@StyleRes int i6) {
        this.f9991f.p0(i6);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.f9991f.q0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(@Nullable e eVar) {
        EditText editText = this.f9993g;
        if (editText != null) {
            ViewCompat.p0(editText, eVar);
        }
    }

    public void setTypeface(@Nullable Typeface typeface) {
        if (typeface != this.f9987c0) {
            this.f9987c0 = typeface;
            this.f10024v0.i0(typeface);
            this.f10005m.N(typeface);
            TextView textView = this.f10015r;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v0() {
        boolean z6;
        boolean z7;
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.G != null && this.P != 0) {
            boolean z8 = false;
            if (!isFocused() && ((editText2 = this.f9993g) == null || !editText2.hasFocus())) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (!isHovered() && ((editText = this.f9993g) == null || !editText.isHovered())) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (Z() || (this.f10015r != null && this.f10011p)) {
                z8 = true;
            }
            if (!isEnabled()) {
                this.U = this.f10020t0;
            } else if (Z()) {
                if (this.f10010o0 != null) {
                    u0(z6, z7);
                } else {
                    this.U = getErrorCurrentTextColors();
                }
            } else if (this.f10011p && (textView = this.f10015r) != null) {
                if (this.f10010o0 != null) {
                    u0(z6, z7);
                } else {
                    this.U = textView.getCurrentTextColor();
                }
            } else if (z6) {
                this.U = this.f10008n0;
            } else if (z7) {
                this.U = this.f10006m0;
            } else {
                this.U = this.f10004l0;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                j0(z8);
            }
            this.f9991f.H();
            V();
            if (this.P == 2) {
                int i6 = this.R;
                if (z6 && isEnabled()) {
                    this.R = this.T;
                } else {
                    this.R = this.S;
                }
                if (this.R != i6) {
                    T();
                }
            }
            if (this.P == 1) {
                if (!isEnabled()) {
                    this.V = this.f10014q0;
                } else if (z7 && !z6) {
                    this.V = this.f10018s0;
                } else if (z6) {
                    this.V = this.f10016r0;
                } else {
                    this.V = this.f10012p0;
                }
            }
            l();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i6) {
        super(j3.a.c(context, attributeSet, i6, r5), attributeSet, i6);
        int i7 = B0;
        this.f9997i = -1;
        this.f9999j = -1;
        this.f10001k = -1;
        this.f10003l = -1;
        this.f10005m = new u(this);
        this.f10013q = new LengthCounter() { // from class: com.google.android.material.textfield.a0
            @Override // com.google.android.material.textfield.TextInputLayout.LengthCounter
            public final int a(Editable editable) {
                return TextInputLayout.a(editable);
            }
        };
        this.W = new Rect();
        this.f9984a0 = new Rect();
        this.f9986b0 = new RectF();
        this.f9992f0 = new LinkedHashSet();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.f10024v0 = aVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f9985b = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = u2.a.f15237a;
        aVar.h0(timeInterpolator);
        aVar.e0(timeInterpolator);
        aVar.S(8388659);
        int[] iArr = t2.k.q6;
        int i8 = t2.k.N6;
        int i9 = t2.k.L6;
        int i10 = t2.k.d7;
        int i11 = t2.k.i7;
        int i12 = t2.k.m7;
        p0 j6 = com.google.android.material.internal.m.j(context2, attributeSet, iArr, i6, i7, i8, i9, i10, i11, i12);
        z zVar = new z(this, j6);
        this.f9989e = zVar;
        this.D = j6.a(t2.k.l7, true);
        setHint(j6.p(t2.k.v6));
        this.f10028x0 = j6.a(t2.k.k7, true);
        this.f10026w0 = j6.a(t2.k.f7, true);
        int i13 = t2.k.x6;
        if (j6.s(i13)) {
            setMinEms(j6.k(i13, -1));
        } else {
            int i14 = t2.k.u6;
            if (j6.s(i14)) {
                setMinWidth(j6.f(i14, -1));
            }
        }
        int i15 = t2.k.w6;
        if (j6.s(i15)) {
            setMaxEms(j6.k(i15, -1));
        } else {
            int i16 = t2.k.t6;
            if (j6.s(i16)) {
                setMaxWidth(j6.f(i16, -1));
            }
        }
        this.M = ShapeAppearanceModel.e(context2, attributeSet, i6, i7).m();
        this.O = context2.getResources().getDimensionPixelOffset(t2.d.S);
        this.Q = j6.e(t2.k.A6, 0);
        this.S = j6.f(t2.k.H6, context2.getResources().getDimensionPixelSize(t2.d.T));
        this.T = j6.f(t2.k.I6, context2.getResources().getDimensionPixelSize(t2.d.U));
        this.R = this.S;
        float d6 = j6.d(t2.k.E6, -1.0f);
        float d7 = j6.d(t2.k.D6, -1.0f);
        float d8 = j6.d(t2.k.B6, -1.0f);
        float d9 = j6.d(t2.k.C6, -1.0f);
        ShapeAppearanceModel.b v6 = this.M.v();
        if (d6 >= 0.0f) {
            v6.A(d6);
        }
        if (d7 >= 0.0f) {
            v6.E(d7);
        }
        if (d8 >= 0.0f) {
            v6.w(d8);
        }
        if (d9 >= 0.0f) {
            v6.s(d9);
        }
        this.M = v6.m();
        ColorStateList b7 = e3.b.b(context2, j6, t2.k.y6);
        if (b7 != null) {
            int defaultColor = b7.getDefaultColor();
            this.f10012p0 = defaultColor;
            this.V = defaultColor;
            if (b7.isStateful()) {
                this.f10014q0 = b7.getColorForState(new int[]{-16842910}, -1);
                this.f10016r0 = b7.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f10018s0 = b7.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f10016r0 = this.f10012p0;
                ColorStateList a7 = d.a.a(context2, t2.c.f14741g);
                this.f10014q0 = a7.getColorForState(new int[]{-16842910}, -1);
                this.f10018s0 = a7.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.V = 0;
            this.f10012p0 = 0;
            this.f10014q0 = 0;
            this.f10016r0 = 0;
            this.f10018s0 = 0;
        }
        int i17 = t2.k.s6;
        if (j6.s(i17)) {
            ColorStateList c7 = j6.c(i17);
            this.f10002k0 = c7;
            this.f10000j0 = c7;
        }
        int i18 = t2.k.F6;
        ColorStateList b8 = e3.b.b(context2, j6, i18);
        this.f10008n0 = j6.b(i18, 0);
        this.f10004l0 = ContextCompat.c(context2, t2.c.f14742h);
        this.f10020t0 = ContextCompat.c(context2, t2.c.f14743i);
        this.f10006m0 = ContextCompat.c(context2, t2.c.f14744j);
        if (b8 != null) {
            setBoxStrokeColorStateList(b8);
        }
        int i19 = t2.k.G6;
        if (j6.s(i19)) {
            setBoxStrokeErrorColor(e3.b.b(context2, j6, i19));
        }
        if (j6.n(i12, -1) != -1) {
            setHintTextAppearance(j6.n(i12, 0));
        }
        int n6 = j6.n(i10, 0);
        CharSequence p6 = j6.p(t2.k.Y6);
        int k6 = j6.k(t2.k.X6, 1);
        boolean a8 = j6.a(t2.k.Z6, false);
        int n7 = j6.n(i11, 0);
        boolean a9 = j6.a(t2.k.h7, false);
        CharSequence p7 = j6.p(t2.k.g7);
        int n8 = j6.n(t2.k.u7, 0);
        CharSequence p8 = j6.p(t2.k.t7);
        boolean a10 = j6.a(t2.k.J6, false);
        setCounterMaxLength(j6.k(t2.k.K6, -1));
        this.f10019t = j6.n(i8, 0);
        this.f10017s = j6.n(i9, 0);
        setBoxBackgroundMode(j6.k(t2.k.z6, 0));
        setErrorContentDescription(p6);
        setErrorAccessibilityLiveRegion(k6);
        setCounterOverflowTextAppearance(this.f10017s);
        setHelperTextTextAppearance(n7);
        setErrorTextAppearance(n6);
        setCounterTextAppearance(this.f10019t);
        setPlaceholderText(p8);
        setPlaceholderTextAppearance(n8);
        int i20 = t2.k.e7;
        if (j6.s(i20)) {
            setErrorTextColor(j6.c(i20));
        }
        int i21 = t2.k.j7;
        if (j6.s(i21)) {
            setHelperTextColor(j6.c(i21));
        }
        int i22 = t2.k.n7;
        if (j6.s(i22)) {
            setHintTextColor(j6.c(i22));
        }
        int i23 = t2.k.O6;
        if (j6.s(i23)) {
            setCounterTextColor(j6.c(i23));
        }
        int i24 = t2.k.M6;
        if (j6.s(i24)) {
            setCounterOverflowTextColor(j6.c(i24));
        }
        int i25 = t2.k.v7;
        if (j6.s(i25)) {
            setPlaceholderTextColor(j6.c(i25));
        }
        r rVar = new r(this, j6);
        this.f9991f = rVar;
        boolean a11 = j6.a(t2.k.r6, true);
        j6.w();
        ViewCompat.z0(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            ViewCompat.A0(this, 1);
        }
        frameLayout.addView(zVar);
        frameLayout.addView(rVar);
        addView(frameLayout);
        setEnabled(a11);
        setHelperTextEnabled(a9);
        setErrorEnabled(a8);
        setCounterEnabled(a10);
        setHelperText(p7);
    }

    public void setEndIconContentDescription(@Nullable CharSequence charSequence) {
        this.f9991f.P(charSequence);
    }

    public void setEndIconDrawable(@Nullable Drawable drawable) {
        this.f9991f.R(drawable);
    }

    public void setErrorIconDrawable(@Nullable Drawable drawable) {
        this.f9991f.b0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.f9991f.i0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.f9991f.k0(drawable);
    }

    public void setStartIconContentDescription(@Nullable CharSequence charSequence) {
        this.f9989e.q(charSequence);
    }

    public void setStartIconDrawable(@Nullable Drawable drawable) {
        this.f9989e.r(drawable);
    }

    public void setHint(@StringRes int i6) {
        setHint(i6 != 0 ? getResources().getText(i6) : null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout.this.p0(!r0.A0);
            TextInputLayout textInputLayout = TextInputLayout.this;
            if (textInputLayout.f10007n) {
                textInputLayout.g0(editable);
            }
            if (TextInputLayout.this.f10023v) {
                TextInputLayout.this.t0(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }
    }
}
