package n;

import B.AbstractC0025m0;
import O2.AbstractC0192d7;
import O2.AbstractC0371v7;
import O2.D6;
import P2.AbstractC0510o;
import android.R;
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
import f0.AbstractC0932e;
import io.sentry.C1174q;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import l0.AbstractC1379b;
import l0.C1378a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1407A extends TextView {

    /* renamed from: H, reason: collision with root package name */
    public final G1.n f11798H;

    /* renamed from: L, reason: collision with root package name */
    public final C1441w f11799L;

    /* renamed from: M, reason: collision with root package name */
    public final io.sentry.util.q f11800M;

    /* renamed from: Q, reason: collision with root package name */
    public C1435p f11801Q;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f11802a0;

    /* renamed from: b0, reason: collision with root package name */
    public C1174q f11803b0;

    /* renamed from: c0, reason: collision with root package name */
    public Future f11804c0;

    public C1407A(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private C1435p getEmojiTextViewHelper() {
        if (this.f11801Q == null) {
            this.f11801Q = new C1435p(this);
        }
        return this.f11801Q;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        G1.n nVar = this.f11798H;
        if (nVar != null) {
            nVar.a();
        }
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            c1441w.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (K0.f11864a) {
            return super.getAutoSizeMaxTextSize();
        }
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            return Math.round(c1441w.f12021i.f11827e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (K0.f11864a) {
            return super.getAutoSizeMinTextSize();
        }
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            return Math.round(c1441w.f12021i.f11826d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (K0.f11864a) {
            return super.getAutoSizeStepGranularity();
        }
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            return Math.round(c1441w.f12021i.f11825c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (K0.f11864a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            return c1441w.f12021i.f11828f;
        }
        return new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (K0.f11864a) {
            if (super.getAutoSizeTextType() == 1) {
                return 1;
            }
            return 0;
        }
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            return c1441w.f12021i.f11823a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC0371v7.e(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public InterfaceC1442x getSuperCaller() {
        if (this.f11803b0 == null) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 34) {
                this.f11803b0 = new C1444z(this);
            } else if (i6 >= 28) {
                this.f11803b0 = new C1443y(this);
            } else if (i6 >= 26) {
                this.f11803b0 = new C1174q((Object) this);
            }
        }
        return this.f11803b0;
    }

    public ColorStateList getSupportBackgroundTintList() {
        t0 t0Var;
        G1.n nVar = this.f11798H;
        if (nVar == null || (t0Var = (t0) nVar.f1083e) == null) {
            return null;
        }
        return (ColorStateList) t0Var.f12009c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        t0 t0Var;
        G1.n nVar = this.f11798H;
        if (nVar == null || (t0Var = (t0) nVar.f1083e) == null) {
            return null;
        }
        return (PorterDuff.Mode) t0Var.f12010d;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        t0 t0Var = this.f11799L.f12020h;
        if (t0Var != null) {
            return (ColorStateList) t0Var.f12009c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        t0 t0Var = this.f11799L.f12020h;
        if (t0Var != null) {
            return (PorterDuff.Mode) t0Var.f12010d;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.f11804c0;
        if (future != null) {
            try {
                this.f11804c0 = null;
                if (future.get() == null) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        throw null;
                    }
                    AbstractC0371v7.a(this);
                    throw null;
                }
                throw new ClassCastException();
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        io.sentry.util.q qVar;
        if (Build.VERSION.SDK_INT < 28 && (qVar = this.f11800M) != null) {
            TextClassifier textClassifier = (TextClassifier) qVar.f10418M;
            if (textClassifier == null) {
                return AbstractC1437s.a((C1407A) qVar.f10417L);
            }
            return textClassifier;
        }
        return super.getTextClassifier();
    }

    public C1378a getTextMetricsParamsCompat() {
        return AbstractC0371v7.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i6;
        int i7;
        CharSequence subSequence;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f11799L.getClass();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 30 && onCreateInputConnection != null) {
            CharSequence text = getText();
            if (i8 >= 30) {
                I.d.i(editorInfo, text);
            } else {
                text.getClass();
                if (i8 >= 30) {
                    I.d.i(editorInfo, text);
                } else {
                    int i9 = editorInfo.initialSelStart;
                    int i10 = editorInfo.initialSelEnd;
                    if (i9 > i10) {
                        i6 = i10;
                    } else {
                        i6 = i9;
                    }
                    if (i9 <= i10) {
                        i9 = i10;
                    }
                    int length = text.length();
                    if (i6 >= 0 && i9 <= length) {
                        int i11 = editorInfo.inputType & 4095;
                        if (i11 != 129 && i11 != 225 && i11 != 18) {
                            if (length <= 2048) {
                                p0.b.b(editorInfo, text, i6, i9);
                            } else {
                                int i12 = i9 - i6;
                                if (i12 > 1024) {
                                    i7 = 0;
                                } else {
                                    i7 = i12;
                                }
                                int i13 = 2048 - i7;
                                int min = Math.min(text.length() - i9, i13 - Math.min(i6, (int) (i13 * 0.8d)));
                                int min2 = Math.min(i6, i13 - min);
                                int i14 = i6 - min2;
                                if (Character.isLowSurrogate(text.charAt(i14))) {
                                    i14++;
                                    min2--;
                                }
                                if (Character.isHighSurrogate(text.charAt((i9 + min) - 1))) {
                                    min--;
                                }
                                int i15 = min2 + i7;
                                int i16 = i15 + min;
                                if (i7 != i12) {
                                    subSequence = TextUtils.concat(text.subSequence(i14, i14 + min2), text.subSequence(i9, min + i9));
                                } else {
                                    subSequence = text.subSequence(i14, i16 + i14);
                                }
                                p0.b.b(editorInfo, subSequence, min2, i15);
                            }
                        } else {
                            p0.b.b(editorInfo, null, 0, 0);
                        }
                    } else {
                        p0.b.b(editorInfo, null, 0, 0);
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
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30 && i6 < 33 && onCheckIsTextEditor()) {
            ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        super.onLayout(z3, i6, i7, i8, i9);
        C1441w c1441w = this.f11799L;
        if (c1441w != null && !K0.f11864a) {
            c1441w.f12021i.a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i6, int i7) {
        Future future = this.f11804c0;
        if (future != null) {
            try {
                this.f11804c0 = null;
                if (future.get() == null) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        throw null;
                    }
                    AbstractC0371v7.a(this);
                    throw null;
                }
                throw new ClassCastException();
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i6, i7);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        super.onTextChanged(charSequence, i6, i7, i8);
        C1441w c1441w = this.f11799L;
        if (c1441w != null && !K0.f11864a) {
            F f2 = c1441w.f12021i;
            if (f2.f11823a != 0) {
                f2.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z3) {
        super.setAllCaps(z3);
        ((AbstractC0510o) getEmojiTextViewHelper().f11993b.f10241H).c(z3);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i6, int i7, int i8, int i9) {
        if (K0.f11864a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
            return;
        }
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            F f2 = c1441w.f12021i;
            DisplayMetrics displayMetrics = f2.j.getResources().getDisplayMetrics();
            f2.i(TypedValue.applyDimension(i9, i6, displayMetrics), TypedValue.applyDimension(i9, i7, displayMetrics), TypedValue.applyDimension(i9, i8, displayMetrics));
            if (f2.g()) {
                f2.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i6) {
        if (K0.f11864a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
            return;
        }
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            F f2 = c1441w.f12021i;
            f2.getClass();
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i6 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = f2.j.getResources().getDisplayMetrics();
                    for (int i7 = 0; i7 < length; i7++) {
                        iArr2[i7] = Math.round(TypedValue.applyDimension(i6, iArr[i7], displayMetrics));
                    }
                }
                f2.f11828f = F.b(iArr2);
                if (!f2.h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                f2.f11829g = false;
            }
            if (f2.g()) {
                f2.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i6) {
        if (K0.f11864a) {
            super.setAutoSizeTextTypeWithDefaults(i6);
            return;
        }
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            F f2 = c1441w.f12021i;
            if (i6 != 0) {
                if (i6 == 1) {
                    DisplayMetrics displayMetrics = f2.j.getResources().getDisplayMetrics();
                    f2.i(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
                    if (f2.g()) {
                        f2.a();
                        return;
                    }
                    return;
                }
                f2.getClass();
                throw new IllegalArgumentException(AbstractC0025m0.i(i6, "Unknown auto-size text type: "));
            }
            f2.f11823a = 0;
            f2.f11826d = -1.0f;
            f2.f11827e = -1.0f;
            f2.f11825c = -1.0f;
            f2.f11828f = new int[0];
            f2.f11824b = false;
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        G1.n nVar = this.f11798H;
        if (nVar != null) {
            nVar.f1079a = -1;
            nVar.d(null);
            nVar.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        G1.n nVar = this.f11798H;
        if (nVar != null) {
            nVar.c(i6);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            c1441w.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            c1441w.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            c1441w.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            c1441w.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0371v7.f(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z3) {
        ((AbstractC0510o) getEmojiTextViewHelper().f11993b.f10241H).d(z3);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((AbstractC0510o) getEmojiTextViewHelper().f11993b.f10241H).a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i6) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().F(i6);
        } else {
            AbstractC0371v7.b(this, i6);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i6) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().j(i6);
        } else {
            AbstractC0371v7.c(this, i6);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i6) {
        AbstractC0371v7.d(this, i6);
    }

    public void setPrecomputedText(AbstractC1379b abstractC1379b) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        AbstractC0371v7.a(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        G1.n nVar = this.f11798H;
        if (nVar != null) {
            nVar.e(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        G1.n nVar = this.f11798H;
        if (nVar != null) {
            nVar.f(mode);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, n.t0] */
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        boolean z3;
        C1441w c1441w = this.f11799L;
        if (c1441w.f12020h == null) {
            c1441w.f12020h = new Object();
        }
        t0 t0Var = c1441w.f12020h;
        t0Var.f12009c = colorStateList;
        if (colorStateList != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        t0Var.f12008b = z3;
        c1441w.f12014b = t0Var;
        c1441w.f12015c = t0Var;
        c1441w.f12016d = t0Var;
        c1441w.f12017e = t0Var;
        c1441w.f12018f = t0Var;
        c1441w.f12019g = t0Var;
        c1441w.b();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, n.t0] */
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        boolean z3;
        C1441w c1441w = this.f11799L;
        if (c1441w.f12020h == null) {
            c1441w.f12020h = new Object();
        }
        t0 t0Var = c1441w.f12020h;
        t0Var.f12010d = mode;
        if (mode != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        t0Var.f12007a = z3;
        c1441w.f12014b = t0Var;
        c1441w.f12015c = t0Var;
        c1441w.f12016d = t0Var;
        c1441w.f12017e = t0Var;
        c1441w.f12018f = t0Var;
        c1441w.f12019g = t0Var;
        c1441w.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            c1441w.e(context, i6);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        io.sentry.util.q qVar;
        if (Build.VERSION.SDK_INT < 28 && (qVar = this.f11800M) != null) {
            qVar.f10418M = textClassifier;
        } else {
            super.setTextClassifier(textClassifier);
        }
    }

    public void setTextFuture(Future<AbstractC1379b> future) {
        this.f11804c0 = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C1378a c1378a) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = c1378a.f11468b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i6 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i6 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i6 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i6 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i6 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i6 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i6 = 7;
            }
        }
        setTextDirection(i6);
        getPaint().set(c1378a.f11467a);
        setBreakStrategy(c1378a.f11469c);
        setHyphenationFrequency(c1378a.f11470d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i6, float f2) {
        boolean z3 = K0.f11864a;
        if (z3) {
            super.setTextSize(i6, f2);
            return;
        }
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            F f6 = c1441w.f12021i;
            if (z3 || f6.f11823a != 0) {
                return;
            }
            f6.f(f2, i6);
        }
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i6) {
        Typeface typeface2;
        if (this.f11802a0) {
            return;
        }
        if (typeface != null && i6 > 0) {
            Context context = getContext();
            D6 d6 = AbstractC0932e.f7372a;
            if (context != null) {
                typeface2 = Typeface.create(typeface, i6);
            } else {
                throw new IllegalArgumentException("Context cannot be null");
            }
        } else {
            typeface2 = null;
        }
        this.f11802a0 = true;
        if (typeface2 != null) {
            typeface = typeface2;
        }
        try {
            super.setTypeface(typeface, i6);
        } finally {
            this.f11802a0 = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1407A(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        s0.a(context);
        this.f11802a0 = false;
        this.f11803b0 = null;
        r0.a(this, getContext());
        G1.n nVar = new G1.n(this);
        this.f11798H = nVar;
        nVar.b(attributeSet, i6);
        C1441w c1441w = new C1441w(this);
        this.f11799L = c1441w;
        c1441w.d(attributeSet, i6);
        c1441w.b();
        io.sentry.util.q qVar = new io.sentry.util.q(2, false);
        qVar.f10417L = this;
        this.f11800M = qVar;
        getEmojiTextViewHelper().a(attributeSet, i6);
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i6, float f2) {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 34) {
            getSuperCaller().L(i6, f2);
        } else if (i7 >= 34) {
            H.O.k(this, i6, f2);
        } else {
            AbstractC0371v7.d(this, Math.round(TypedValue.applyDimension(i6, f2, getResources().getDisplayMetrics())));
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i6 != 0 ? AbstractC0192d7.b(context, i6) : null, i7 != 0 ? AbstractC0192d7.b(context, i7) : null, i8 != 0 ? AbstractC0192d7.b(context, i8) : null, i9 != 0 ? AbstractC0192d7.b(context, i9) : null);
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            c1441w.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i6 != 0 ? AbstractC0192d7.b(context, i6) : null, i7 != 0 ? AbstractC0192d7.b(context, i7) : null, i8 != 0 ? AbstractC0192d7.b(context, i8) : null, i9 != 0 ? AbstractC0192d7.b(context, i9) : null);
        C1441w c1441w = this.f11799L;
        if (c1441w != null) {
            c1441w.b();
        }
    }
}
