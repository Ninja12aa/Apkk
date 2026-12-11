package n;

import B.C0009c0;
import X2.AbstractC0322s4;
import Y2.AbstractC0371a5;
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
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import g3.J1;
import i.AbstractC1449a;

/* renamed from: n.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1609m extends AutoCompleteTextView {

    /* renamed from: V, reason: collision with root package name */
    public static final int[] f11177V = {R.attr.popupBackground};

    /* renamed from: S, reason: collision with root package name */
    public final C1610n f11178S;

    /* renamed from: T, reason: collision with root package name */
    public final C1618w f11179T;

    /* renamed from: U, reason: collision with root package name */
    public final i1.n f11180U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1609m(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, mx.kelder.R.attr.autoCompleteTextViewStyle);
        q0.a(context);
        p0.a(this, getContext());
        J1 h6 = J1.h(getContext(), attributeSet, f11177V, mx.kelder.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) h6.f9191V).hasValue(0)) {
            setDropDownBackgroundDrawable(h6.e(0));
        }
        h6.j();
        C1610n c1610n = new C1610n(this);
        this.f11178S = c1610n;
        c1610n.s(attributeSet, mx.kelder.R.attr.autoCompleteTextViewStyle);
        C1618w c1618w = new C1618w(this);
        this.f11179T = c1618w;
        c1618w.d(attributeSet, mx.kelder.R.attr.autoCompleteTextViewStyle);
        c1618w.b();
        i1.n nVar = new i1.n(this);
        this.f11180U = nVar;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC1449a.f9964g, mx.kelder.R.attr.autoCompleteTextViewStyle, 0);
        try {
            boolean z2 = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            nVar.l(z2);
            KeyListener keyListener = getKeyListener();
            if (keyListener instanceof NumberKeyListener) {
                return;
            }
            boolean isFocusable = super.isFocusable();
            boolean isClickable = super.isClickable();
            boolean isLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener j = nVar.j(keyListener);
            if (j == keyListener) {
                return;
            }
            super.setKeyListener(j);
            super.setRawInputType(inputType);
            super.setFocusable(isFocusable);
            super.setClickable(isClickable);
            super.setLongClickable(isLongClickable);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1610n c1610n = this.f11178S;
        if (c1610n != null) {
            c1610n.i();
        }
        C1618w c1618w = this.f11179T;
        if (c1618w != null) {
            c1618w.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC0371a5.e(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        H1.E e6;
        C1610n c1610n = this.f11178S;
        if (c1610n == null || (e6 = (H1.E) c1610n.f11193e) == null) {
            return null;
        }
        return (ColorStateList) e6.f1833c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        H1.E e6;
        C1610n c1610n = this.f11178S;
        if (c1610n == null || (e6 = (H1.E) c1610n.f11193e) == null) {
            return null;
        }
        return (PorterDuff.Mode) e6.f1834d;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        H1.E e6 = this.f11179T.f11223h;
        if (e6 != null) {
            return (ColorStateList) e6.f1833c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        H1.E e6 = this.f11179T.f11223h;
        if (e6 != null) {
            return (PorterDuff.Mode) e6.f1834d;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        J3.c cVar = (J3.c) this.f11180U.f9994T;
        if (onCreateInputConnection == null) {
            cVar.getClass();
            return null;
        }
        C0009c0 c0009c0 = (C0009c0) cVar.f2167T;
        c0009c0.getClass();
        return onCreateInputConnection instanceof J0.b ? onCreateInputConnection : new J0.b((AbstractC1609m) c0009c0.f192T, onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1610n c1610n = this.f11178S;
        if (c1610n != null) {
            c1610n.f11189a = -1;
            c1610n.u(null);
            c1610n.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        C1610n c1610n = this.f11178S;
        if (c1610n != null) {
            c1610n.t(i5);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1618w c1618w = this.f11179T;
        if (c1618w != null) {
            c1618w.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1618w c1618w = this.f11179T;
        if (c1618w != null) {
            c1618w.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0371a5.f(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i5) {
        setDropDownBackgroundDrawable(AbstractC0322s4.b(getContext(), i5));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        this.f11180U.l(z2);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f11180U.j(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1610n c1610n = this.f11178S;
        if (c1610n != null) {
            c1610n.v(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1610n c1610n = this.f11178S;
        if (c1610n != null) {
            c1610n.w(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1618w c1618w = this.f11179T;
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
        C1618w c1618w = this.f11179T;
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
        C1618w c1618w = this.f11179T;
        if (c1618w != null) {
            c1618w.e(context, i5);
        }
    }
}
