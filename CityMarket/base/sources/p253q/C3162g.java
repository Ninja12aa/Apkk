package p253q;

import E0.L;
import K0.h;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import p142j.a;

/* JADX INFO: renamed from: q.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatCheckedTextView.java */
/* JADX INFO: loaded from: classes.dex */
public class C3162g extends CheckedTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3163h f34767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3159d f34768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f34769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public C3168m f34770d;

    public C3162g(@NonNull Context context) {
        this(context, null);
    }

    public C3162g(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkedTextViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3162g(@NonNull Context context, AttributeSet attributeSet, int i10) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, i10);
        a0.a(context);
        Y.a(this, getContext());
        B b10 = new B(this);
        this.f34769c = b10;
        b10.f(attributeSet, i10);
        b10.b();
        C3159d c3159d = new C3159d(this);
        this.f34768b = c3159d;
        c3159d.d(attributeSet, i10);
        C3163h c3163h = new C3163h(this);
        this.f34767a = c3163h;
        CheckedTextView checkedTextView = c3163h.f34773a;
        Context context2 = checkedTextView.getContext();
        int[] iArr = a.f30498l;
        d0 d0VarG = d0.g(context2, attributeSet, iArr, i10, 0);
        TypedArray typedArray = d0VarG.f34760b;
        L.m(checkedTextView, checkedTextView.getContext(), iArr, attributeSet, d0VarG.f34760b, i10);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    checkedTextView.setCheckMarkDrawable(p175l.a.a(checkedTextView.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        checkedTextView.setCheckMarkDrawable(p175l.a.a(checkedTextView.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                checkedTextView.setCheckMarkDrawable(p175l.a.a(checkedTextView.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                checkedTextView.setCheckMarkTintList(d0VarG.a(2));
            }
            if (typedArray.hasValue(3)) {
                checkedTextView.setCheckMarkTintMode(J.c(typedArray.getInt(3, -1), null));
            }
            d0VarG.h();
            getEmojiTextViewHelper().b(attributeSet, i10);
        } catch (Throwable th) {
            d0VarG.h();
            throw th;
        }
    }

    @NonNull
    private C3168m getEmojiTextViewHelper() {
        if (this.f34770d == null) {
            this.f34770d = new C3168m(this);
        }
        return this.f34770d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        B b10 = this.f34769c;
        if (b10 != null) {
            b10.b();
        }
        C3159d c3159d = this.f34768b;
        if (c3159d != null) {
            c3159d.a();
        }
        C3163h c3163h = this.f34767a;
        if (c3163h != null) {
            c3163h.a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return h.f(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3159d c3159d = this.f34768b;
        if (c3159d != null) {
            return c3159d.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3159d c3159d = this.f34768b;
        if (c3159d != null) {
            return c3159d.c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C3163h c3163h = this.f34767a;
        if (c3163h != null) {
            return c3163h.f34774b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C3163h c3163h = this.f34767a;
        if (c3163h != null) {
            return c3163h.f34775c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f34769c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f34769c.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(@NonNull EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C3169n.a(this, inputConnectionOnCreateInputConnection, editorInfo);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3159d c3159d = this.f34768b;
        if (c3159d != null) {
            c3159d.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3159d c3159d = this.f34768b;
        if (c3159d != null) {
            c3159d.f(i10);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i10) {
        setCheckMarkDrawable(p175l.a.a(getContext(), i10));
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C3163h c3163h = this.f34767a;
        if (c3163h != null) {
            if (c3163h.f34778f) {
                c3163h.f34778f = false;
            } else {
                c3163h.f34778f = true;
                c3163h.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f34769c;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f34769c;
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

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3159d c3159d = this.f34768b;
        if (c3159d != null) {
            c3159d.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3159d c3159d = this.f34768b;
        if (c3159d != null) {
            c3159d.i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C3163h c3163h = this.f34767a;
        if (c3163h != null) {
            c3163h.f34774b = colorStateList;
            c3163h.f34776d = true;
            c3163h.a();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C3163h c3163h = this.f34767a;
        if (c3163h != null) {
            c3163h.f34775c = mode;
            c3163h.f34777e = true;
            c3163h.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        B b10 = this.f34769c;
        b10.l(colorStateList);
        b10.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        B b10 = this.f34769c;
        b10.m(mode);
        b10.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(@NonNull Context context, int i10) {
        super.setTextAppearance(context, i10);
        B b10 = this.f34769c;
        if (b10 != null) {
            b10.g(context, i10);
        }
    }
}
