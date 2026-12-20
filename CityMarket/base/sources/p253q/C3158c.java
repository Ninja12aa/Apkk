package p253q;

import K0.h;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import androidx.annotation.NonNull;
import p175l.a;

/* JADX INFO: renamed from: q.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatAutoCompleteTextView.java */
/* JADX INFO: loaded from: classes.dex */
public class C3158c extends AutoCompleteTextView {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f34748d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3159d f34749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f34750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final C3167l f34751c;

    public C3158c(@NonNull Context context) {
        this(context, null);
    }

    public C3158c(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.citymarket.nuevaapp.R.attr.autoCompleteTextViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3158c(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a0.a(context);
        Y.a(this, getContext());
        d0 d0VarG = d0.g(getContext(), attributeSet, f34748d, i10, 0);
        if (d0VarG.f34760b.hasValue(0)) {
            setDropDownBackgroundDrawable(d0VarG.b(0));
        }
        d0VarG.h();
        C3159d c3159d = new C3159d(this);
        this.f34749a = c3159d;
        c3159d.d(attributeSet, i10);
        B b10 = new B(this);
        this.f34750b = b10;
        b10.f(attributeSet, i10);
        b10.b();
        C3167l c3167l = new C3167l(this);
        this.f34751c = c3167l;
        c3167l.b(attributeSet, i10);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerA = c3167l.a(keyListener);
        if (keyListenerA == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerA);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C3159d c3159d = this.f34749a;
        if (c3159d != null) {
            c3159d.a();
        }
        B b10 = this.f34750b;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return h.f(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3159d c3159d = this.f34749a;
        if (c3159d != null) {
            return c3159d.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3159d c3159d = this.f34749a;
        if (c3159d != null) {
            return c3159d.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f34750b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f34750b.e();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C3169n.a(this, inputConnectionOnCreateInputConnection, editorInfo);
        return this.f34751c.c(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3159d c3159d = this.f34749a;
        if (c3159d != null) {
            c3159d.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3159d c3159d = this.f34749a;
        if (c3159d != null) {
            c3159d.f(i10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f34750b;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f34750b;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(h.g(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i10) {
        setDropDownBackgroundDrawable(a.a(getContext(), i10));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        this.f34751c.d(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f34751c.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3159d c3159d = this.f34749a;
        if (c3159d != null) {
            c3159d.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3159d c3159d = this.f34749a;
        if (c3159d != null) {
            c3159d.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        B b10 = this.f34750b;
        b10.l(colorStateList);
        b10.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        B b10 = this.f34750b;
        b10.m(mode);
        b10.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        B b10 = this.f34750b;
        if (b10 != null) {
            b10.g(context, i10);
        }
    }
}
