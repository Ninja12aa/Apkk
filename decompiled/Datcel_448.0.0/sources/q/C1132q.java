package q;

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

/* renamed from: q.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1132q extends Button {

    /* renamed from: a, reason: collision with root package name */
    public final D2.n f15349a;

    /* renamed from: b, reason: collision with root package name */
    public final V f15350b;

    /* renamed from: c, reason: collision with root package name */
    public C1143w f15351c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1132q(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        S0.a(context);
        R0.a(this, getContext());
        D2.n nVar = new D2.n(this);
        this.f15349a = nVar;
        nVar.f(attributeSet, i9);
        V v9 = new V(this);
        this.f15350b = v9;
        v9.f(attributeSet, i9);
        v9.b();
        getEmojiTextViewHelper().b(attributeSet, i9);
    }

    private C1143w getEmojiTextViewHelper() {
        if (this.f15351c == null) {
            this.f15351c = new C1143w(this);
        }
        return this.f15351c;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        D2.n nVar = this.f15349a;
        if (nVar != null) {
            nVar.b();
        }
        V v9 = this.f15350b;
        if (v9 != null) {
            v9.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (j1.f15302c) {
            return super.getAutoSizeMaxTextSize();
        }
        V v9 = this.f15350b;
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
        V v9 = this.f15350b;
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
        V v9 = this.f15350b;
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
        V v9 = this.f15350b;
        return v9 != null ? v9.f15220i.f15267f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (j1.f15302c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        V v9 = this.f15350b;
        if (v9 != null) {
            return v9.f15220i.f15262a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return D2.e.I(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        D2.n nVar = this.f15349a;
        if (nVar != null) {
            return nVar.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        D2.n nVar = this.f15349a;
        if (nVar != null) {
            return nVar.e();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f15350b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f15350b.e();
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
    public void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        super.onLayout(z8, i9, i10, i11, i12);
        V v9 = this.f15350b;
        if (v9 == null || j1.f15302c) {
            return;
        }
        v9.f15220i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        super.onTextChanged(charSequence, i9, i10, i11);
        V v9 = this.f15350b;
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
        V v9 = this.f15350b;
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
        V v9 = this.f15350b;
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
        V v9 = this.f15350b;
        if (v9 != null) {
            v9.k(i9);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        D2.n nVar = this.f15349a;
        if (nVar != null) {
            nVar.g();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        D2.n nVar = this.f15349a;
        if (nVar != null) {
            nVar.h(i9);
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

    public void setSupportAllCaps(boolean z8) {
        V v9 = this.f15350b;
        if (v9 != null) {
            v9.f15212a.setAllCaps(z8);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        D2.n nVar = this.f15349a;
        if (nVar != null) {
            nVar.l(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        D2.n nVar = this.f15349a;
        if (nVar != null) {
            nVar.m(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        V v9 = this.f15350b;
        v9.l(colorStateList);
        v9.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        V v9 = this.f15350b;
        v9.m(mode);
        v9.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i9) {
        super.setTextAppearance(context, i9);
        V v9 = this.f15350b;
        if (v9 != null) {
            v9.g(context, i9);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i9, float f9) {
        boolean z8 = j1.f15302c;
        if (z8) {
            super.setTextSize(i9, f9);
            return;
        }
        V v9 = this.f15350b;
        if (v9 == null || z8) {
            return;
        }
        C1109e0 c1109e0 = v9.f15220i;
        if (c1109e0.f()) {
            return;
        }
        c1109e0.g(f9, i9);
    }
}
