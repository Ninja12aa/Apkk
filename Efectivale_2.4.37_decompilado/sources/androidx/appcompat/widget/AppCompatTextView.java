package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.core.text.d;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.AutoSizeableTextView;
import androidx.core.widget.TextViewCompat;
import androidx.core.widget.TintableCompoundDrawablesView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AppCompatTextView extends TextView implements TintableBackgroundView, TintableCompoundDrawablesView, AutoSizeableTextView, EmojiCompatConfigurationView {

    /* renamed from: b, reason: collision with root package name */
    private final d f1250b;

    /* renamed from: e, reason: collision with root package name */
    private final z f1251e;

    /* renamed from: f, reason: collision with root package name */
    private final y f1252f;

    /* renamed from: g, reason: collision with root package name */
    private m f1253g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1254h;

    /* renamed from: i, reason: collision with root package name */
    private SuperCaller f1255i;

    /* renamed from: j, reason: collision with root package name */
    private Future f1256j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface SuperCaller {
        void a(int[] iArr, int i6);

        int[] b();

        TextClassifier c();

        int d();

        void e(TextClassifier textClassifier);

        void f(int i6);

        void g(int i6, int i7, int i8, int i9);

        int h();

        int i();

        void j(int i6);

        int k();

        void l(int i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends a {
        b() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a, androidx.appcompat.widget.AppCompatTextView.SuperCaller
        public void f(int i6) {
            AppCompatTextView.super.setLastBaselineToBottomHeight(i6);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a, androidx.appcompat.widget.AppCompatTextView.SuperCaller
        public void j(int i6) {
            AppCompatTextView.super.setFirstBaselineToTopHeight(i6);
        }
    }

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    @NonNull
    private m getEmojiTextViewHelper() {
        if (this.f1253g == null) {
            this.f1253g = new m(this);
        }
        return this.f1253g;
    }

    private void q() {
        Future future = this.f1256j;
        if (future != null) {
            try {
                this.f1256j = null;
                android.support.v4.media.session.a.a(future.get());
                TextViewCompat.m(this, null);
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        d dVar = this.f1250b;
        if (dVar != null) {
            dVar.b();
        }
        z zVar = this.f1251e;
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeMaxTextSize() {
        if (a1.f1414b) {
            return getSuperCaller().d();
        }
        z zVar = this.f1251e;
        if (zVar != null) {
            return zVar.e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeMinTextSize() {
        if (a1.f1414b) {
            return getSuperCaller().i();
        }
        z zVar = this.f1251e;
        if (zVar != null) {
            return zVar.f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeStepGranularity() {
        if (a1.f1414b) {
            return getSuperCaller().k();
        }
        z zVar = this.f1251e;
        if (zVar != null) {
            return zVar.g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int[] getAutoSizeTextAvailableSizes() {
        if (a1.f1414b) {
            return getSuperCaller().b();
        }
        z zVar = this.f1251e;
        if (zVar != null) {
            return zVar.h();
        }
        return new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    @RestrictTo
    public int getAutoSizeTextType() {
        if (a1.f1414b) {
            if (getSuperCaller().h() != 1) {
                return 0;
            }
            return 1;
        }
        z zVar = this.f1251e;
        if (zVar == null) {
            return 0;
        }
        return zVar.i();
    }

    @Override // android.widget.TextView
    @Nullable
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.p(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return TextViewCompat.b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return TextViewCompat.c(this);
    }

    @RequiresApi
    @UiThread
    SuperCaller getSuperCaller() {
        if (this.f1255i == null) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 28) {
                this.f1255i = new b();
            } else if (i6 >= 26) {
                this.f1255i = new a();
            }
        }
        return this.f1255i;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        d dVar = this.f1250b;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d dVar = this.f1250b;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1251e.j();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1251e.k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        q();
        return super.getText();
    }

    @Override // android.widget.TextView
    @NonNull
    @RequiresApi
    public TextClassifier getTextClassifier() {
        y yVar;
        if (Build.VERSION.SDK_INT < 28 && (yVar = this.f1252f) != null) {
            return yVar.a();
        }
        return getSuperCaller().c();
    }

    @NonNull
    public d.a getTextMetricsParamsCompat() {
        return TextViewCompat.f(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f1251e.r(this, onCreateInputConnection, editorInfo);
        return n.a(onCreateInputConnection, editorInfo, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        z zVar = this.f1251e;
        if (zVar != null) {
            zVar.o(z6, i6, i7, i8, i9);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i6, int i7) {
        q();
        super.onMeasure(i6, i7);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        super.onTextChanged(charSequence, i6, i7, i8);
        z zVar = this.f1251e;
        if (zVar != null && !a1.f1414b && zVar.l()) {
            this.f1251e.c();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z6) {
        super.setAllCaps(z6);
        getEmojiTextViewHelper().c(z6);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i6, int i7, int i8, int i9) {
        if (a1.f1414b) {
            getSuperCaller().g(i6, i7, i8, i9);
            return;
        }
        z zVar = this.f1251e;
        if (zVar != null) {
            zVar.t(i6, i7, i8, i9);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i6) {
        if (a1.f1414b) {
            getSuperCaller().a(iArr, i6);
            return;
        }
        z zVar = this.f1251e;
        if (zVar != null) {
            zVar.u(iArr, i6);
        }
    }

    @Override // android.widget.TextView
    @RestrictTo
    public void setAutoSizeTextTypeWithDefaults(int i6) {
        if (a1.f1414b) {
            getSuperCaller().l(i6);
            return;
        }
        z zVar = this.f1251e;
        if (zVar != null) {
            zVar.v(i6);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        d dVar = this.f1250b;
        if (dVar != null) {
            dVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i6) {
        super.setBackgroundResource(i6);
        d dVar = this.f1250b;
        if (dVar != null) {
            dVar.g(i6);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        z zVar = this.f1251e;
        if (zVar != null) {
            zVar.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        z zVar = this.f1251e;
        if (zVar != null) {
            zVar.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        z zVar = this.f1251e;
        if (zVar != null) {
            zVar.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        z zVar = this.f1251e;
        if (zVar != null) {
            zVar.p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.q(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z6) {
        getEmojiTextViewHelper().d(z6);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(@IntRange @Px int i6) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().j(i6);
        } else {
            TextViewCompat.j(this, i6);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(@IntRange @Px int i6) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().f(i6);
        } else {
            TextViewCompat.k(this, i6);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(@IntRange @Px int i6) {
        TextViewCompat.l(this, i6);
    }

    public void setPrecomputedText(@NonNull androidx.core.text.d dVar) {
        TextViewCompat.m(this, dVar);
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        d dVar = this.f1250b;
        if (dVar != null) {
            dVar.i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        d dVar = this.f1250b;
        if (dVar != null) {
            dVar.j(mode);
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @RestrictTo
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.f1251e.w(colorStateList);
        this.f1251e.b();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @RestrictTo
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1251e.x(mode);
        this.f1251e.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        z zVar = this.f1251e;
        if (zVar != null) {
            zVar.q(context, i6);
        }
    }

    @Override // android.widget.TextView
    @RequiresApi
    public void setTextClassifier(@Nullable TextClassifier textClassifier) {
        y yVar;
        if (Build.VERSION.SDK_INT < 28 && (yVar = this.f1252f) != null) {
            yVar.b(textClassifier);
        } else {
            getSuperCaller().e(textClassifier);
        }
    }

    public void setTextFuture(@Nullable Future<androidx.core.text.d> future) {
        this.f1256j = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(@NonNull d.a aVar) {
        TextViewCompat.o(this, aVar);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i6, float f6) {
        if (a1.f1414b) {
            super.setTextSize(i6, f6);
            return;
        }
        z zVar = this.f1251e;
        if (zVar != null) {
            zVar.A(i6, f6);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i6) {
        Typeface typeface2;
        if (this.f1254h) {
            return;
        }
        if (typeface != null && i6 > 0) {
            typeface2 = androidx.core.graphics.i.a(getContext(), typeface, i6);
        } else {
            typeface2 = null;
        }
        this.f1254h = true;
        if (typeface2 != null) {
            typeface = typeface2;
        }
        try {
            super.setTypeface(typeface, i6);
        } finally {
            this.f1254h = false;
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet, int i6) {
        super(m0.b(context), attributeSet, i6);
        this.f1254h = false;
        this.f1255i = null;
        l0.a(this, getContext());
        d dVar = new d(this);
        this.f1250b = dVar;
        dVar.e(attributeSet, i6);
        z zVar = new z(this);
        this.f1251e = zVar;
        zVar.m(attributeSet, i6);
        zVar.b();
        this.f1252f = new y(this);
        getEmojiTextViewHelper().b(attributeSet, i6);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i6 != 0 ? d.a.b(context, i6) : null, i7 != 0 ? d.a.b(context, i7) : null, i8 != 0 ? d.a.b(context, i8) : null, i9 != 0 ? d.a.b(context, i9) : null);
        z zVar = this.f1251e;
        if (zVar != null) {
            zVar.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i6 != 0 ? d.a.b(context, i6) : null, i7 != 0 ? d.a.b(context, i7) : null, i8 != 0 ? d.a.b(context, i8) : null, i9 != 0 ? d.a.b(context, i9) : null);
        z zVar = this.f1251e;
        if (zVar != null) {
            zVar.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements SuperCaller {
        a() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        public void a(int[] iArr, int i6) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        public int[] b() {
            return AppCompatTextView.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        public TextClassifier c() {
            return AppCompatTextView.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        public int d() {
            return AppCompatTextView.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        public void e(TextClassifier textClassifier) {
            AppCompatTextView.super.setTextClassifier(textClassifier);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        public void g(int i6, int i7, int i8, int i9) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        public int h() {
            return AppCompatTextView.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        public int i() {
            return AppCompatTextView.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        public int k() {
            return AppCompatTextView.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        public void l(int i6) {
            AppCompatTextView.super.setAutoSizeTextTypeWithDefaults(i6);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        public void f(int i6) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        public void j(int i6) {
        }
    }
}
