package n;

import O2.AbstractC0192d7;
import O2.AbstractC0371v7;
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
import i.AbstractC1040a;
import y0.C1914b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1433n extends AutoCompleteTextView {

    /* renamed from: Q, reason: collision with root package name */
    public static final int[] f11985Q = {R.attr.popupBackground};

    /* renamed from: H, reason: collision with root package name */
    public final G1.n f11986H;

    /* renamed from: L, reason: collision with root package name */
    public final C1441w f11987L;

    /* renamed from: M, reason: collision with root package name */
    public final io.flutter.plugins.googlemaps.r f11988M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1433n(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.github.dart_lang.jni.R.attr.autoCompleteTextViewStyle);
        s0.a(context);
        r0.a(this, getContext());
        e3.m O6 = e3.m.O(getContext(), attributeSet, f11985Q, com.github.dart_lang.jni.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) O6.f7338Q).hasValue(0)) {
            setDropDownBackgroundDrawable(O6.J(0));
        }
        O6.R();
        G1.n nVar = new G1.n(this);
        this.f11986H = nVar;
        nVar.b(attributeSet, com.github.dart_lang.jni.R.attr.autoCompleteTextViewStyle);
        C1441w c1441w = new C1441w(this);
        this.f11987L = c1441w;
        c1441w.d(attributeSet, com.github.dart_lang.jni.R.attr.autoCompleteTextViewStyle);
        c1441w.b();
        io.flutter.plugins.googlemaps.r rVar = new io.flutter.plugins.googlemaps.r(this, 8);
        this.f11988M = rVar;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC1040a.f7688g, com.github.dart_lang.jni.R.attr.autoCompleteTextViewStyle, 0);
        try {
            boolean z3 = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            rVar.P(z3);
            KeyListener keyListener = getKeyListener();
            if (!(keyListener instanceof NumberKeyListener)) {
                boolean isFocusable = super.isFocusable();
                boolean isClickable = super.isClickable();
                boolean isLongClickable = super.isLongClickable();
                int inputType = super.getInputType();
                KeyListener A6 = rVar.A(keyListener);
                if (A6 != keyListener) {
                    super.setKeyListener(A6);
                    super.setRawInputType(inputType);
                    super.setFocusable(isFocusable);
                    super.setClickable(isClickable);
                    super.setLongClickable(isLongClickable);
                }
            }
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        G1.n nVar = this.f11986H;
        if (nVar != null) {
            nVar.a();
        }
        C1441w c1441w = this.f11987L;
        if (c1441w != null) {
            c1441w.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC0371v7.e(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        t0 t0Var;
        G1.n nVar = this.f11986H;
        if (nVar == null || (t0Var = (t0) nVar.f1083e) == null) {
            return null;
        }
        return (ColorStateList) t0Var.f12009c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        t0 t0Var;
        G1.n nVar = this.f11986H;
        if (nVar == null || (t0Var = (t0) nVar.f1083e) == null) {
            return null;
        }
        return (PorterDuff.Mode) t0Var.f12010d;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        t0 t0Var = this.f11987L.f12020h;
        if (t0Var != null) {
            return (ColorStateList) t0Var.f12009c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        t0 t0Var = this.f11987L.f12020h;
        if (t0Var != null) {
            return (PorterDuff.Mode) t0Var.f12010d;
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
        io.flutter.plugins.googlemaps.r rVar = (io.flutter.plugins.googlemaps.r) this.f11988M.f8262H;
        if (onCreateInputConnection == null) {
            rVar.getClass();
            return null;
        }
        io.sentry.util.q qVar = (io.sentry.util.q) rVar.f8262H;
        qVar.getClass();
        if (onCreateInputConnection instanceof C1914b) {
            return onCreateInputConnection;
        }
        return new C1914b((AbstractC1433n) qVar.f10417L, onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        G1.n nVar = this.f11986H;
        if (nVar != null) {
            nVar.f1079a = -1;
            nVar.d(null);
            nVar.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        G1.n nVar = this.f11986H;
        if (nVar != null) {
            nVar.c(i6);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1441w c1441w = this.f11987L;
        if (c1441w != null) {
            c1441w.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1441w c1441w = this.f11987L;
        if (c1441w != null) {
            c1441w.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0371v7.f(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i6) {
        setDropDownBackgroundDrawable(AbstractC0192d7.b(getContext(), i6));
    }

    public void setEmojiCompatEnabled(boolean z3) {
        this.f11988M.P(z3);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f11988M.A(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        G1.n nVar = this.f11986H;
        if (nVar != null) {
            nVar.e(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        G1.n nVar = this.f11986H;
        if (nVar != null) {
            nVar.f(mode);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, n.t0] */
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        boolean z3;
        C1441w c1441w = this.f11987L;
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
        C1441w c1441w = this.f11987L;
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
        C1441w c1441w = this.f11987L;
        if (c1441w != null) {
            c1441w.e(context, i6);
        }
    }
}
