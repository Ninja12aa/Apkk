package p253q;

import C0.f;
import K0.h;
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
import androidx.annotation.NonNull;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p318u0.e;
import p318u0.l;

/* JADX INFO: compiled from: AppCompatTextView.java */
/* JADX INFO: loaded from: classes.dex */
public class D extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3159d f34579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f34580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f34581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public C3168m f34582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f34584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Future<f> f34585g;

    /* JADX INFO: compiled from: AppCompatTextView.java */
    public interface a {
        void a(int i10);

        void b(int i10);

        void c(int i10, float f10);
    }

    /* JADX INFO: compiled from: AppCompatTextView.java */
    public class b implements a {
        public b() {
        }

        @Override // q.D.a
        public void a(int i10) {
        }

        @Override // q.D.a
        public void b(int i10) {
        }

        @Override // q.D.a
        public void c(int i10, float f10) {
        }
    }

    /* JADX INFO: compiled from: AppCompatTextView.java */
    public class c extends b {
        public c() {
            super();
        }

        @Override // q.D.b, q.D.a
        public final void a(int i10) {
            D.super.setLastBaselineToBottomHeight(i10);
        }

        @Override // q.D.b, q.D.a
        public final void b(int i10) {
            D.super.setFirstBaselineToTopHeight(i10);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextView.java */
    public class d extends c {
        public d() {
            super();
        }

        @Override // q.D.b, q.D.a
        public final void c(int i10, float f10) {
            D.super.setLineHeight(i10, f10);
        }
    }

    public D(@NonNull Context context) {
        this(context, null);
    }

    public D(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a0.a(context);
        this.f34583e = false;
        this.f34584f = null;
        Y.a(this, getContext());
        C3159d c3159d = new C3159d(this);
        this.f34579a = c3159d;
        c3159d.d(attributeSet, i10);
        B b10 = new B(this);
        this.f34580b = b10;
        b10.f(attributeSet, i10);
        b10.b();
        this.f34581c = new A(this);
        getEmojiTextViewHelper().b(attributeSet, i10);
    }

    @NonNull
    private C3168m getEmojiTextViewHelper() {
        if (this.f34582d == null) {
            this.f34582d = new C3168m(this);
        }
        return this.f34582d;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C3159d c3159d = this.f34579a;
        if (c3159d != null) {
            c3159d.a();
        }
        B b10 = this.f34580b;
        if (b10 != null) {
            b10.b();
        }
    }

    public final void g() {
        Future<f> future = this.f34585g;
        if (future != null) {
            try {
                this.f34585g = null;
                h.e(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (h0.f34781c) {
            return super.getAutoSizeMaxTextSize();
        }
        B b10 = this.f34580b;
        if (b10 != null) {
            return Math.round(b10.f34567i.f34595e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (h0.f34781c) {
            return super.getAutoSizeMinTextSize();
        }
        B b10 = this.f34580b;
        if (b10 != null) {
            return Math.round(b10.f34567i.f34594d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (h0.f34781c) {
            return super.getAutoSizeStepGranularity();
        }
        B b10 = this.f34580b;
        if (b10 != null) {
            return Math.round(b10.f34567i.f34593c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (h0.f34781c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        B b10 = this.f34580b;
        return b10 != null ? b10.f34567i.f34596f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (h0.f34781c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        B b10 = this.f34580b;
        if (b10 != null) {
            return b10.f34567i.f34591a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return h.f(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public a getSuperCaller() {
        if (this.f34584f == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.f34584f = new d();
            } else if (i10 >= 28) {
                this.f34584f = new c();
            } else {
                this.f34584f = new b();
            }
        }
        return this.f34584f;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3159d c3159d = this.f34579a;
        if (c3159d != null) {
            return c3159d.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3159d c3159d = this.f34579a;
        if (c3159d != null) {
            return c3159d.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f34580b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f34580b.e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        g();
        return super.getText();
    }

    @Override // android.widget.TextView
    @NonNull
    public TextClassifier getTextClassifier() {
        A a10;
        if (Build.VERSION.SDK_INT >= 28 || (a10 = this.f34581c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = a10.f34558b;
        return textClassifier == null ? A.a.a(a10.f34557a) : textClassifier;
    }

    @NonNull
    public f.b getTextMetricsParamsCompat() {
        return h.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f34580b.getClass();
        B.h(this, inputConnectionOnCreateInputConnection, editorInfo);
        C3169n.a(this, inputConnectionOnCreateInputConnection, editorInfo);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        B b10 = this.f34580b;
        if (b10 == null || h0.f34781c) {
            return;
        }
        b10.f34567i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        g();
        super.onMeasure(i10, i11);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        B b10 = this.f34580b;
        if (b10 == null || h0.f34781c) {
            return;
        }
        E e10 = b10.f34567i;
        if (e10.f()) {
            e10.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
        if (h0.f34781c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
            return;
        }
        B b10 = this.f34580b;
        if (b10 != null) {
            b10.i(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(@NonNull int[] iArr, int i10) {
        if (h0.f34781c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
            return;
        }
        B b10 = this.f34580b;
        if (b10 != null) {
            b10.j(iArr, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (h0.f34781c) {
            super.setAutoSizeTextTypeWithDefaults(i10);
            return;
        }
        B b10 = this.f34580b;
        if (b10 != null) {
            b10.k(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3159d c3159d = this.f34579a;
        if (c3159d != null) {
            c3159d.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3159d c3159d = this.f34579a;
        if (c3159d != null) {
            c3159d.f(i10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f34580b;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f34580b;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i10 != 0 ? p175l.a.a(context, i10) : null, i11 != 0 ? p175l.a.a(context, i11) : null, i12 != 0 ? p175l.a.a(context, i12) : null, i13 != 0 ? p175l.a.a(context, i13) : null);
        B b10 = this.f34580b;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f34580b;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i10 != 0 ? p175l.a.a(context, i10) : null, i11 != 0 ? p175l.a.a(context, i11) : null, i12 != 0 ? p175l.a.a(context, i12) : null, i13 != 0 ? p175l.a.a(context, i13) : null);
        B b10 = this.f34580b;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f34580b;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(h.g(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().b(i10);
        } else {
            h.b(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().a(i10);
        } else {
            h.c(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10) {
        h.d(this, i10);
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i10, float f10) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 34) {
            getSuperCaller().c(i10, f10);
        } else if (i11 >= 34) {
            h.d.a(this, i10, f10);
        } else {
            h.d(this, Math.round(TypedValue.applyDimension(i10, f10, getResources().getDisplayMetrics())));
        }
    }

    public void setPrecomputedText(@NonNull f fVar) {
        h.e(this, fVar);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3159d c3159d = this.f34579a;
        if (c3159d != null) {
            c3159d.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3159d c3159d = this.f34579a;
        if (c3159d != null) {
            c3159d.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        B b10 = this.f34580b;
        b10.l(colorStateList);
        b10.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        B b10 = this.f34580b;
        b10.m(mode);
        b10.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        B b10 = this.f34580b;
        if (b10 != null) {
            b10.g(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        A a10;
        if (Build.VERSION.SDK_INT >= 28 || (a10 = this.f34581c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            a10.f34558b = textClassifier;
        }
    }

    public void setTextFuture(Future<f> future) {
        this.f34585g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(@NonNull f.b bVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = bVar.f931b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i10 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i10 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i10 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i10 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i10 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i10 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i10 = 7;
            }
        }
        setTextDirection(i10);
        getPaint().set(bVar.f930a);
        h.a.e(this, bVar.f932c);
        h.a.h(this, bVar.f933d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i10, float f10) {
        boolean z10 = h0.f34781c;
        if (z10) {
            super.setTextSize(i10, f10);
            return;
        }
        B b10 = this.f34580b;
        if (b10 == null || z10) {
            return;
        }
        E e10 = b10.f34567i;
        if (e10.f()) {
            return;
        }
        e10.g(i10, f10);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i10) {
        Typeface typefaceCreate;
        if (this.f34583e) {
            return;
        }
        if (typeface == null || i10 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            l lVar = e.f36484a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i10);
        }
        this.f34583e = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i10);
        } finally {
            this.f34583e = false;
        }
    }
}
