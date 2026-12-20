package p253q;

import K0.h;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: renamed from: q.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatButton.java */
/* JADX INFO: loaded from: classes.dex */
public class C3160e extends Button {

    @NonNull
    private C3168m mAppCompatEmojiTextHelper;
    private final C3159d mBackgroundTintHelper;
    private final B mTextHelper;

    public C3160e(@NonNull Context context) {
        this(context, null);
    }

    public C3160e(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3160e(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a0.a(context);
        Y.a(this, getContext());
        C3159d c3159d = new C3159d(this);
        this.mBackgroundTintHelper = c3159d;
        c3159d.d(attributeSet, i10);
        B b10 = new B(this);
        this.mTextHelper = b10;
        b10.f(attributeSet, i10);
        b10.b();
        getEmojiTextViewHelper().b(attributeSet, i10);
    }

    @NonNull
    private C3168m getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new C3168m(this);
        }
        return this.mAppCompatEmojiTextHelper;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3159d c3159d = this.mBackgroundTintHelper;
        if (c3159d != null) {
            c3159d.a();
        }
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (h0.f34781c) {
            return super.getAutoSizeMaxTextSize();
        }
        B b10 = this.mTextHelper;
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
        B b10 = this.mTextHelper;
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
        B b10 = this.mTextHelper;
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
        B b10 = this.mTextHelper;
        return b10 != null ? b10.f34567i.f34596f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (h0.f34781c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        B b10 = this.mTextHelper;
        if (b10 != null) {
            return b10.f34567i.f34591a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return h.f(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3159d c3159d = this.mBackgroundTintHelper;
        if (c3159d != null) {
            return c3159d.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3159d c3159d = this.mBackgroundTintHelper;
        if (c3159d != null) {
            return c3159d.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.e();
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().f34807b.f8734a.b();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        B b10 = this.mTextHelper;
        if (b10 == null || h0.f34781c) {
            return;
        }
        b10.f34567i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        B b10 = this.mTextHelper;
        if (b10 == null || h0.f34781c || !b10.f34567i.f()) {
            return;
        }
        this.mTextHelper.f34567i.a();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
        if (h0.f34781c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
            return;
        }
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.i(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(@NonNull int[] iArr, int i10) {
        if (h0.f34781c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
            return;
        }
        B b10 = this.mTextHelper;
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
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.k(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3159d c3159d = this.mBackgroundTintHelper;
        if (c3159d != null) {
            c3159d.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3159d c3159d = this.mBackgroundTintHelper;
        if (c3159d != null) {
            c3159d.f(i10);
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

    public void setSupportAllCaps(boolean z10) {
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.f34559a.setAllCaps(z10);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3159d c3159d = this.mBackgroundTintHelper;
        if (c3159d != null) {
            c3159d.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3159d c3159d = this.mBackgroundTintHelper;
        if (c3159d != null) {
            c3159d.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.l(colorStateList);
        this.mTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.m(mode);
        this.mTextHelper.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.g(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        boolean z10 = h0.f34781c;
        if (z10) {
            super.setTextSize(i10, f10);
            return;
        }
        B b10 = this.mTextHelper;
        if (b10 == null || z10) {
            return;
        }
        E e10 = b10.f34567i;
        if (e10.f()) {
            return;
        }
        e10.g(i10, f10);
    }
}
