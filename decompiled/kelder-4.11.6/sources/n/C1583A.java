package n;

import X2.A2;
import X2.AbstractC0322s4;
import Y2.AbstractC0371a5;
import Y2.AbstractC0375b0;
import Y2.Y4;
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
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import u0.C1787b;

/* renamed from: n.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1583A extends TextView {

    /* renamed from: S, reason: collision with root package name */
    public final C1610n f11002S;

    /* renamed from: T, reason: collision with root package name */
    public final C1618w f11003T;

    /* renamed from: U, reason: collision with root package name */
    public final U.g f11004U;

    /* renamed from: V, reason: collision with root package name */
    public C1612p f11005V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f11006W;

    /* renamed from: a0, reason: collision with root package name */
    public i1.n f11007a0;

    /* renamed from: b0, reason: collision with root package name */
    public Future f11008b0;

    public C1583A(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private C1612p getEmojiTextViewHelper() {
        if (this.f11005V == null) {
            this.f11005V = new C1612p(this);
        }
        return this.f11005V;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1610n c1610n = this.f11002S;
        if (c1610n != null) {
            c1610n.i();
        }
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            c1618w.b();
        }
    }

    public final void g() {
        Future future = this.f11008b0;
        if (future == null) {
            return;
        }
        try {
            this.f11008b0 = null;
            if (future.get() != null) {
                throw new ClassCastException();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                throw null;
            }
            AbstractC0371a5.a(this);
            throw null;
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (H0.f11056a) {
            return super.getAutoSizeMaxTextSize();
        }
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            return Math.round(c1618w.f11224i.f11049e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (H0.f11056a) {
            return super.getAutoSizeMinTextSize();
        }
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            return Math.round(c1618w.f11224i.f11048d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (H0.f11056a) {
            return super.getAutoSizeStepGranularity();
        }
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            return Math.round(c1618w.f11224i.f11047c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (H0.f11056a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C1618w c1618w = this.f11003T;
        return c1618w != null ? c1618w.f11224i.f11050f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (H0.f11056a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            return c1618w.f11224i.f11045a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC0371a5.e(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public InterfaceC1619x getSuperCaller() {
        if (this.f11007a0 == null) {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 34) {
                this.f11007a0 = new C1621z(this);
            } else if (i5 >= 28) {
                this.f11007a0 = new C1620y(this);
            } else if (i5 >= 26) {
                this.f11007a0 = new i1.n(11, this);
            }
        }
        return this.f11007a0;
    }

    public ColorStateList getSupportBackgroundTintList() {
        H1.E e6;
        C1610n c1610n = this.f11002S;
        if (c1610n == null || (e6 = (H1.E) c1610n.f11193e) == null) {
            return null;
        }
        return (ColorStateList) e6.f1833c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        H1.E e6;
        C1610n c1610n = this.f11002S;
        if (c1610n == null || (e6 = (H1.E) c1610n.f11193e) == null) {
            return null;
        }
        return (PorterDuff.Mode) e6.f1834d;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        H1.E e6 = this.f11003T.f11223h;
        if (e6 != null) {
            return (ColorStateList) e6.f1833c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        H1.E e6 = this.f11003T.f11223h;
        if (e6 != null) {
            return (PorterDuff.Mode) e6.f1834d;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        g();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        U.g gVar;
        if (Build.VERSION.SDK_INT >= 28 || (gVar = this.f11004U) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) gVar.f3122U;
        return textClassifier == null ? AbstractC1614s.a((C1583A) gVar.f3121T) : textClassifier;
    }

    public C1787b getTextMetricsParamsCompat() {
        return AbstractC0371a5.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f11003T.getClass();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 30 && onCreateInputConnection != null) {
            CharSequence text = getText();
            if (i5 >= 30) {
                F.g.i(editorInfo, text);
            } else {
                text.getClass();
                if (i5 >= 30) {
                    F.g.i(editorInfo, text);
                } else {
                    int i6 = editorInfo.initialSelStart;
                    int i7 = editorInfo.initialSelEnd;
                    int i8 = i6 > i7 ? i7 : i6;
                    if (i6 <= i7) {
                        i6 = i7;
                    }
                    int length = text.length();
                    if (i8 < 0 || i6 > length) {
                        Y4.a(editorInfo, null, 0, 0);
                    } else {
                        int i9 = editorInfo.inputType & 4095;
                        if (i9 == 129 || i9 == 225 || i9 == 18) {
                            Y4.a(editorInfo, null, 0, 0);
                        } else if (length <= 2048) {
                            Y4.a(editorInfo, text, i8, i6);
                        } else {
                            int i10 = i6 - i8;
                            int i11 = i10 > 1024 ? 0 : i10;
                            int i12 = 2048 - i11;
                            int min = Math.min(text.length() - i6, i12 - Math.min(i8, (int) (i12 * 0.8d)));
                            int min2 = Math.min(i8, i12 - min);
                            int i13 = i8 - min2;
                            if (Character.isLowSurrogate(text.charAt(i13))) {
                                i13++;
                                min2--;
                            }
                            if (Character.isHighSurrogate(text.charAt((i6 + min) - 1))) {
                                min--;
                            }
                            int i14 = min2 + i11;
                            Y4.a(editorInfo, i11 != i10 ? TextUtils.concat(text.subSequence(i13, i13 + min2), text.subSequence(i6, min + i6)) : text.subSequence(i13, i14 + min + i13), min2, i14);
                        }
                    }
                }
            }
        }
        if (onCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        return onCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 30 || i5 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z2, int i5, int i6, int i7, int i8) {
        super.onLayout(z2, i5, i6, i7, i8);
        C1618w c1618w = this.f11003T;
        if (c1618w == null || H0.f11056a) {
            return;
        }
        c1618w.f11224i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i5, int i6) {
        g();
        super.onMeasure(i5, i6);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        super.onTextChanged(charSequence, i5, i6, i7);
        C1618w c1618w = this.f11003T;
        if (c1618w == null || H0.f11056a) {
            return;
        }
        C1588F c1588f = c1618w.f11224i;
        if (c1588f.f11045a != 0) {
            c1588f.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        ((A2) getEmojiTextViewHelper().f11199b.f2167T).c(z2);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i5, int i6, int i7, int i8) {
        if (H0.f11056a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i5, i6, i7, i8);
            return;
        }
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            C1588F c1588f = c1618w.f11224i;
            DisplayMetrics displayMetrics = c1588f.j.getResources().getDisplayMetrics();
            c1588f.i(TypedValue.applyDimension(i8, i5, displayMetrics), TypedValue.applyDimension(i8, i6, displayMetrics), TypedValue.applyDimension(i8, i7, displayMetrics));
            if (c1588f.g()) {
                c1588f.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i5) {
        if (H0.f11056a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i5);
            return;
        }
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            C1588F c1588f = c1618w.f11224i;
            c1588f.getClass();
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i5 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c1588f.j.getResources().getDisplayMetrics();
                    for (int i6 = 0; i6 < length; i6++) {
                        iArr2[i6] = Math.round(TypedValue.applyDimension(i5, iArr[i6], displayMetrics));
                    }
                }
                c1588f.f11050f = C1588F.b(iArr2);
                if (!c1588f.h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c1588f.f11051g = false;
            }
            if (c1588f.g()) {
                c1588f.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i5) {
        if (H0.f11056a) {
            super.setAutoSizeTextTypeWithDefaults(i5);
            return;
        }
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            C1588F c1588f = c1618w.f11224i;
            if (i5 == 0) {
                c1588f.f11045a = 0;
                c1588f.f11048d = -1.0f;
                c1588f.f11049e = -1.0f;
                c1588f.f11047c = -1.0f;
                c1588f.f11050f = new int[0];
                c1588f.f11046b = false;
                return;
            }
            if (i5 != 1) {
                c1588f.getClass();
                throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = c1588f.j.getResources().getDisplayMetrics();
            c1588f.i(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c1588f.g()) {
                c1588f.a();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1610n c1610n = this.f11002S;
        if (c1610n != null) {
            c1610n.f11189a = -1;
            c1610n.u(null);
            c1610n.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        C1610n c1610n = this.f11002S;
        if (c1610n != null) {
            c1610n.t(i5);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            c1618w.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            c1618w.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            c1618w.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            c1618w.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0371a5.f(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        ((A2) getEmojiTextViewHelper().f11199b.f2167T).d(z2);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((A2) getEmojiTextViewHelper().f11199b.f2167T).a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i5) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().f(i5);
        } else {
            AbstractC0371a5.b(this, i5);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i5) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().c(i5);
        } else {
            AbstractC0371a5.c(this, i5);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i5) {
        AbstractC0371a5.d(this, i5);
    }

    public void setPrecomputedText(u0.c cVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        AbstractC0371a5.a(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1610n c1610n = this.f11002S;
        if (c1610n != null) {
            c1610n.v(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1610n c1610n = this.f11002S;
        if (c1610n != null) {
            c1610n.w(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1618w c1618w = this.f11003T;
        if (c1618w.f11223h == null) {
            c1618w.f11223h = new H1.E();
        }
        H1.E e6 = c1618w.f11223h;
        e6.f1833c = colorStateList;
        e6.f1832b = colorStateList != null;
        c1618w.f11217b = e6;
        c1618w.f11218c = e6;
        c1618w.f11219d = e6;
        c1618w.f11220e = e6;
        c1618w.f11221f = e6;
        c1618w.f11222g = e6;
        c1618w.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1618w c1618w = this.f11003T;
        if (c1618w.f11223h == null) {
            c1618w.f11223h = new H1.E();
        }
        H1.E e6 = c1618w.f11223h;
        e6.f1834d = mode;
        e6.f1831a = mode != null;
        c1618w.f11217b = e6;
        c1618w.f11218c = e6;
        c1618w.f11219d = e6;
        c1618w.f11220e = e6;
        c1618w.f11221f = e6;
        c1618w.f11222g = e6;
        c1618w.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i5) {
        super.setTextAppearance(context, i5);
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            c1618w.e(context, i5);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        U.g gVar;
        if (Build.VERSION.SDK_INT >= 28 || (gVar = this.f11004U) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            gVar.f3122U = textClassifier;
        }
    }

    public void setTextFuture(Future<u0.c> future) {
        this.f11008b0 = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C1787b c1787b) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = c1787b.f12198b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i5 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i5 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i5 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i5 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i5 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i5 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i5 = 7;
            }
        }
        setTextDirection(i5);
        getPaint().set(c1787b.f12197a);
        setBreakStrategy(c1787b.f12199c);
        setHyphenationFrequency(c1787b.f12200d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i5, float f6) {
        boolean z2 = H0.f11056a;
        if (z2) {
            super.setTextSize(i5, f6);
            return;
        }
        C1618w c1618w = this.f11003T;
        if (c1618w == null || z2) {
            return;
        }
        C1588F c1588f = c1618w.f11224i;
        if (c1588f.f11045a != 0) {
            return;
        }
        c1588f.f(f6, i5);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i5) {
        Typeface typeface2;
        if (this.f11006W) {
            return;
        }
        if (typeface == null || i5 <= 0) {
            typeface2 = null;
        } else {
            Context context = getContext();
            AbstractC0375b0 abstractC0375b0 = o0.c.f11400a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typeface2 = Typeface.create(typeface, i5);
        }
        this.f11006W = true;
        if (typeface2 != null) {
            typeface = typeface2;
        }
        try {
            super.setTypeface(typeface, i5);
        } finally {
            this.f11006W = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1583A(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        q0.a(context);
        this.f11006W = false;
        this.f11007a0 = null;
        p0.a(this, getContext());
        C1610n c1610n = new C1610n(this);
        this.f11002S = c1610n;
        c1610n.s(attributeSet, i5);
        C1618w c1618w = new C1618w(this);
        this.f11003T = c1618w;
        c1618w.d(attributeSet, i5);
        c1618w.b();
        U.g gVar = new U.g(28);
        gVar.f3121T = this;
        this.f11004U = gVar;
        getEmojiTextViewHelper().a(attributeSet, i5);
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i5, float f6) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            getSuperCaller().h(i5, f6);
        } else if (i6 >= 34) {
            C.g.l(this, i5, f6);
        } else {
            AbstractC0371a5.d(this, Math.round(TypedValue.applyDimension(i5, f6, getResources().getDisplayMetrics())));
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i5, int i6, int i7, int i8) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i5 != 0 ? AbstractC0322s4.b(context, i5) : null, i6 != 0 ? AbstractC0322s4.b(context, i6) : null, i7 != 0 ? AbstractC0322s4.b(context, i7) : null, i8 != 0 ? AbstractC0322s4.b(context, i8) : null);
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            c1618w.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i5, int i6, int i7, int i8) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i5 != 0 ? AbstractC0322s4.b(context, i5) : null, i6 != 0 ? AbstractC0322s4.b(context, i6) : null, i7 != 0 ? AbstractC0322s4.b(context, i7) : null, i8 != 0 ? AbstractC0322s4.b(context, i8) : null);
        C1618w c1618w = this.f11003T;
        if (c1618w != null) {
            c1618w.b();
        }
    }
}
