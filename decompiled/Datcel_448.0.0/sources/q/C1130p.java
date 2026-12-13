package q;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import o4.C1035e;
import w0.AbstractC1404c;

/* renamed from: q.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1130p extends AutoCompleteTextView {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f15345d = {R.attr.popupBackground};

    /* renamed from: a, reason: collision with root package name */
    public final D2.n f15346a;

    /* renamed from: b, reason: collision with root package name */
    public final V f15347b;

    /* renamed from: c, reason: collision with root package name */
    public final C1094A f15348c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1130p(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.linn.datcel.R.attr.autoCompleteTextViewStyle);
        S0.a(context);
        R0.a(this, getContext());
        C1035e z8 = C1035e.z(getContext(), attributeSet, f15345d, com.linn.datcel.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) z8.f14638b).hasValue(0)) {
            setDropDownBackgroundDrawable(z8.u(0));
        }
        z8.A();
        D2.n nVar = new D2.n(this);
        this.f15346a = nVar;
        nVar.f(attributeSet, com.linn.datcel.R.attr.autoCompleteTextViewStyle);
        V v9 = new V(this);
        this.f15347b = v9;
        v9.f(attributeSet, com.linn.datcel.R.attr.autoCompleteTextViewStyle);
        v9.b();
        C1094A c1094a = new C1094A(this);
        this.f15348c = c1094a;
        c1094a.b(attributeSet, com.linn.datcel.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = super.isFocusable();
        boolean isClickable = super.isClickable();
        boolean isLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener a2 = c1094a.a(keyListener);
        if (a2 == keyListener) {
            return;
        }
        super.setKeyListener(a2);
        super.setRawInputType(inputType);
        super.setFocusable(isFocusable);
        super.setClickable(isClickable);
        super.setLongClickable(isLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        D2.n nVar = this.f15346a;
        if (nVar != null) {
            nVar.b();
        }
        V v9 = this.f15347b;
        if (v9 != null) {
            v9.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return D2.e.I(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        D2.n nVar = this.f15346a;
        if (nVar != null) {
            return nVar.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        D2.n nVar = this.f15346a;
        if (nVar != null) {
            return nVar.e();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f15347b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f15347b.e();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        D2.e.t(editorInfo, onCreateInputConnection, this);
        return this.f15348c.c(onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        D2.n nVar = this.f15346a;
        if (nVar != null) {
            nVar.g();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        D2.n nVar = this.f15346a;
        if (nVar != null) {
            nVar.h(i9);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        V v9 = this.f15347b;
        if (v9 != null) {
            v9.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        V v9 = this.f15347b;
        if (v9 != null) {
            v9.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(D2.e.K(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i9) {
        setDropDownBackgroundDrawable(AbstractC1404c.l(getContext(), i9));
    }

    public void setEmojiCompatEnabled(boolean z8) {
        this.f15348c.d(z8);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f15348c.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        D2.n nVar = this.f15346a;
        if (nVar != null) {
            nVar.l(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        D2.n nVar = this.f15346a;
        if (nVar != null) {
            nVar.m(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        V v9 = this.f15347b;
        v9.l(colorStateList);
        v9.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        V v9 = this.f15347b;
        v9.m(mode);
        v9.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i9) {
        super.setTextAppearance(context, i9);
        V v9 = this.f15347b;
        if (v9 != null) {
            v9.g(context, i9);
        }
    }
}
