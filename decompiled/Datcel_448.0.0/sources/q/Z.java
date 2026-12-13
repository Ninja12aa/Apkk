package q;

import U.AbstractC0295u;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public class Z extends TextView {

    /* renamed from: a, reason: collision with root package name */
    public final D2.n f15230a;

    /* renamed from: b, reason: collision with root package name */
    public final V f15231b;

    /* renamed from: c, reason: collision with root package name */
    public final C1094A f15232c;

    /* renamed from: d, reason: collision with root package name */
    public C1143w f15233d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f15234e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.lifecycle.G f15235f;

    /* renamed from: t, reason: collision with root package name */
    public Future f15236t;

    public Z(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private C1143w getEmojiTextViewHelper() {
        if (this.f15233d == null) {
            this.f15233d = new C1143w(this);
        }
        return this.f15233d;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        D2.n nVar = this.f15230a;
        if (nVar != null) {
            nVar.b();
        }
        V v9 = this.f15231b;
        if (v9 != null) {
            v9.b();
        }
    }

    public final void g() {
        Future future = this.f15236t;
        if (future == null) {
            return;
        }
        try {
            this.f15236t = null;
            if (future.get() != null) {
                throw new ClassCastException();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                throw null;
            }
            D2.e.o(this);
            throw null;
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (j1.f15302c) {
            return super.getAutoSizeMaxTextSize();
        }
        V v9 = this.f15231b;
        if (v9 != null) {
            return Math.round(v9.f15220i.f15266e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (j1.f15302c) {
            return super.getAutoSizeMinTextSize();
        }
        V v9 = this.f15231b;
        if (v9 != null) {
            return Math.round(v9.f15220i.f15265d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (j1.f15302c) {
            return super.getAutoSizeStepGranularity();
        }
        V v9 = this.f15231b;
        if (v9 != null) {
            return Math.round(v9.f15220i.f15264c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (j1.f15302c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        V v9 = this.f15231b;
        return v9 != null ? v9.f15220i.f15267f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (j1.f15302c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        V v9 = this.f15231b;
        if (v9 != null) {
            return v9.f15220i.f15262a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return D2.e.I(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public W getSuperCaller() {
        if (this.f15235f == null) {
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 34) {
                this.f15235f = new Y(this);
            } else if (i9 >= 28) {
                this.f15235f = new X(this);
            } else if (i9 >= 26) {
                this.f15235f = new androidx.lifecycle.G(this, 25);
            }
        }
        return this.f15235f;
    }

    public ColorStateList getSupportBackgroundTintList() {
        D2.n nVar = this.f15230a;
        if (nVar != null) {
            return nVar.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        D2.n nVar = this.f15230a;
        if (nVar != null) {
            return nVar.e();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f15231b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f15231b.e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        g();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C1094A c1094a;
        if (Build.VERSION.SDK_INT >= 28 || (c1094a = this.f15232c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) c1094a.f15107c;
        return textClassifier == null ? P.a((TextView) c1094a.f15106b) : textClassifier;
    }

    public S.d getTextMetricsParamsCompat() {
        return D2.e.o(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f15231b.getClass();
        V.h(editorInfo, onCreateInputConnection, this);
        D2.e.t(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 30 || i9 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        super.onLayout(z8, i9, i10, i11, i12);
        V v9 = this.f15231b;
        if (v9 == null || j1.f15302c) {
            return;
        }
        v9.f15220i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i9, int i10) {
        g();
        super.onMeasure(i9, i10);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        super.onTextChanged(charSequence, i9, i10, i11);
        V v9 = this.f15231b;
        if (v9 == null || j1.f15302c) {
            return;
        }
        C1109e0 c1109e0 = v9.f15220i;
        if (c1109e0.f()) {
            c1109e0.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z8) {
        super.setAllCaps(z8);
        getEmojiTextViewHelper().c(z8);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i9, int i10, int i11, int i12) {
        if (j1.f15302c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i9, i10, i11, i12);
            return;
        }
        V v9 = this.f15231b;
        if (v9 != null) {
            v9.i(i9, i10, i11, i12);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i9) {
        if (j1.f15302c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i9);
            return;
        }
        V v9 = this.f15231b;
        if (v9 != null) {
            v9.j(iArr, i9);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i9) {
        if (j1.f15302c) {
            super.setAutoSizeTextTypeWithDefaults(i9);
            return;
        }
        V v9 = this.f15231b;
        if (v9 != null) {
            v9.k(i9);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        D2.n nVar = this.f15230a;
        if (nVar != null) {
            nVar.g();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        D2.n nVar = this.f15230a;
        if (nVar != null) {
            nVar.h(i9);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        V v9 = this.f15231b;
        if (v9 != null) {
            v9.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        V v9 = this.f15231b;
        if (v9 != null) {
            v9.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        V v9 = this.f15231b;
        if (v9 != null) {
            v9.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        V v9 = this.f15231b;
        if (v9 != null) {
            v9.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(D2.e.K(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z8) {
        getEmojiTextViewHelper().d(z8);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i9) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().g(i9);
        } else {
            D2.e.C(this, i9);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i9) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().a(i9);
        } else {
            D2.e.D(this, i9);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i9) {
        D2.e.E(this, i9);
    }

    public void setPrecomputedText(S.e eVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        D2.e.o(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        D2.n nVar = this.f15230a;
        if (nVar != null) {
            nVar.l(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        D2.n nVar = this.f15230a;
        if (nVar != null) {
            nVar.m(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        V v9 = this.f15231b;
        v9.l(colorStateList);
        v9.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        V v9 = this.f15231b;
        v9.m(mode);
        v9.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i9) {
        super.setTextAppearance(context, i9);
        V v9 = this.f15231b;
        if (v9 != null) {
            v9.g(context, i9);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C1094A c1094a;
        if (Build.VERSION.SDK_INT >= 28 || (c1094a = this.f15232c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c1094a.f15107c = textClassifier;
        }
    }

    public void setTextFuture(Future<S.e> future) {
        this.f15236t = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(S.d dVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = dVar.f5864b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i9 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i9 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i9 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i9 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i9 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i9 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i9 = 7;
            }
        }
        setTextDirection(i9);
        getPaint().set(dVar.f5863a);
        setBreakStrategy(dVar.f5865c);
        setHyphenationFrequency(dVar.f5866d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i9, float f9) {
        boolean z8 = j1.f15302c;
        if (z8) {
            super.setTextSize(i9, f9);
            return;
        }
        V v9 = this.f15231b;
        if (v9 == null || z8) {
            return;
        }
        C1109e0 c1109e0 = v9.f15220i;
        if (c1109e0.f()) {
            return;
        }
        c1109e0.g(f9, i9);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i9) {
        Typeface typeface2;
        if (this.f15234e) {
            return;
        }
        if (typeface == null || i9 <= 0) {
            typeface2 = null;
        } else {
            Context context = getContext();
            t2.c cVar = L.f.f4127a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typeface2 = Typeface.create(typeface, i9);
        }
        this.f15234e = true;
        if (typeface2 != null) {
            typeface = typeface2;
        }
        try {
            super.setTypeface(typeface, i9);
        } finally {
            this.f15234e = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        S0.a(context);
        this.f15234e = false;
        this.f15235f = null;
        R0.a(this, getContext());
        D2.n nVar = new D2.n(this);
        this.f15230a = nVar;
        nVar.f(attributeSet, i9);
        V v9 = new V(this);
        this.f15231b = v9;
        v9.f(attributeSet, i9);
        v9.b();
        C1094A c1094a = new C1094A();
        c1094a.f15106b = this;
        this.f15232c = c1094a;
        getEmojiTextViewHelper().b(attributeSet, i9);
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i9, float f9) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            getSuperCaller().m(i9, f9);
        } else if (i10 >= 34) {
            AbstractC0295u.i(this, i9, f9);
        } else {
            D2.e.E(this, Math.round(TypedValue.applyDimension(i9, f9, getResources().getDisplayMetrics())));
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i9, int i10, int i11, int i12) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i9 != 0 ? AbstractC1404c.l(context, i9) : null, i10 != 0 ? AbstractC1404c.l(context, i10) : null, i11 != 0 ? AbstractC1404c.l(context, i11) : null, i12 != 0 ? AbstractC1404c.l(context, i12) : null);
        V v9 = this.f15231b;
        if (v9 != null) {
            v9.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i9, int i10, int i11, int i12) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i9 != 0 ? AbstractC1404c.l(context, i9) : null, i10 != 0 ? AbstractC1404c.l(context, i10) : null, i11 != 0 ? AbstractC1404c.l(context, i11) : null, i12 != 0 ? AbstractC1404c.l(context, i12) : null);
        V v9 = this.f15231b;
        if (v9 != null) {
            v9.b();
        }
    }
}
