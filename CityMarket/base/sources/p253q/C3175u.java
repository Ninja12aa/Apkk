package p253q;

import K0.j;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import p175l.a;

/* JADX INFO: renamed from: q.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatRadioButton.java */
/* JADX INFO: loaded from: classes.dex */
public class C3175u extends RadioButton implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3164i f34824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3159d f34825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f34826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C3168m f34827d;

    public C3175u(Context context) {
        this(context, null);
    }

    public C3175u(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.radioButtonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3175u(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a0.a(context);
        Y.a(this, getContext());
        C3164i c3164i = new C3164i(this);
        this.f34824a = c3164i;
        c3164i.b(attributeSet, i10);
        C3159d c3159d = new C3159d(this);
        this.f34825b = c3159d;
        c3159d.d(attributeSet, i10);
        B b10 = new B(this);
        this.f34826c = b10;
        b10.f(attributeSet, i10);
        getEmojiTextViewHelper().b(attributeSet, i10);
    }

    @NonNull
    private C3168m getEmojiTextViewHelper() {
        if (this.f34827d == null) {
            this.f34827d = new C3168m(this);
        }
        return this.f34827d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C3159d c3159d = this.f34825b;
        if (c3159d != null) {
            c3159d.a();
        }
        B b10 = this.f34826c;
        if (b10 != null) {
            b10.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3159d c3159d = this.f34825b;
        if (c3159d != null) {
            return c3159d.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3159d c3159d = this.f34825b;
        if (c3159d != null) {
            return c3159d.c();
        }
        return null;
    }

    @Override // K0.j
    public ColorStateList getSupportButtonTintList() {
        C3164i c3164i = this.f34824a;
        if (c3164i != null) {
            return c3164i.f34783b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C3164i c3164i = this.f34824a;
        if (c3164i != null) {
            return c3164i.f34784c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f34826c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f34826c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3159d c3159d = this.f34825b;
        if (c3159d != null) {
            c3159d.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3159d c3159d = this.f34825b;
        if (c3159d != null) {
            c3159d.f(i10);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(a.a(getContext(), i10));
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C3164i c3164i = this.f34824a;
        if (c3164i != null) {
            if (c3164i.f34787f) {
                c3164i.f34787f = false;
            } else {
                c3164i.f34787f = true;
                c3164i.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f34826c;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f34826c;
        if (b10 != null) {
            b10.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3159d c3159d = this.f34825b;
        if (c3159d != null) {
            c3159d.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3159d c3159d = this.f34825b;
        if (c3159d != null) {
            c3159d.i(mode);
        }
    }

    @Override // K0.j
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C3164i c3164i = this.f34824a;
        if (c3164i != null) {
            c3164i.f34783b = colorStateList;
            c3164i.f34785d = true;
            c3164i.a();
        }
    }

    @Override // K0.j
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C3164i c3164i = this.f34824a;
        if (c3164i != null) {
            c3164i.f34784c = mode;
            c3164i.f34786e = true;
            c3164i.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        B b10 = this.f34826c;
        b10.l(colorStateList);
        b10.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        B b10 = this.f34826c;
        b10.m(mode);
        b10.b();
    }
}
