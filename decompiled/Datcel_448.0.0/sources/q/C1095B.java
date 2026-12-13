package q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.linn.datcel.R;
import w0.AbstractC1404c;

/* renamed from: q.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1095B extends RadioButton implements X.k {

    /* renamed from: a, reason: collision with root package name */
    public final O1.e f15108a;

    /* renamed from: b, reason: collision with root package name */
    public final D2.n f15109b;

    /* renamed from: c, reason: collision with root package name */
    public final V f15110c;

    /* renamed from: d, reason: collision with root package name */
    public C1143w f15111d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1095B(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        S0.a(context);
        R0.a(this, getContext());
        O1.e eVar = new O1.e(this);
        this.f15108a = eVar;
        eVar.e(attributeSet, R.attr.radioButtonStyle);
        D2.n nVar = new D2.n(this);
        this.f15109b = nVar;
        nVar.f(attributeSet, R.attr.radioButtonStyle);
        V v9 = new V(this);
        this.f15110c = v9;
        v9.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.radioButtonStyle);
    }

    private C1143w getEmojiTextViewHelper() {
        if (this.f15111d == null) {
            this.f15111d = new C1143w(this);
        }
        return this.f15111d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        D2.n nVar = this.f15109b;
        if (nVar != null) {
            nVar.b();
        }
        V v9 = this.f15110c;
        if (v9 != null) {
            v9.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        D2.n nVar = this.f15109b;
        if (nVar != null) {
            return nVar.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        D2.n nVar = this.f15109b;
        if (nVar != null) {
            return nVar.e();
        }
        return null;
    }

    @Override // X.k
    public ColorStateList getSupportButtonTintList() {
        O1.e eVar = this.f15108a;
        if (eVar != null) {
            return (ColorStateList) eVar.f4981e;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        O1.e eVar = this.f15108a;
        if (eVar != null) {
            return (PorterDuff.Mode) eVar.f4982f;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f15110c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f15110c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z8) {
        super.setAllCaps(z8);
        getEmojiTextViewHelper().c(z8);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        D2.n nVar = this.f15109b;
        if (nVar != null) {
            nVar.g();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        D2.n nVar = this.f15109b;
        if (nVar != null) {
            nVar.h(i9);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        O1.e eVar = this.f15108a;
        if (eVar != null) {
            if (eVar.f4979c) {
                eVar.f4979c = false;
            } else {
                eVar.f4979c = true;
                eVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        V v9 = this.f15110c;
        if (v9 != null) {
            v9.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        V v9 = this.f15110c;
        if (v9 != null) {
            v9.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z8) {
        getEmojiTextViewHelper().d(z8);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        D2.n nVar = this.f15109b;
        if (nVar != null) {
            nVar.l(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        D2.n nVar = this.f15109b;
        if (nVar != null) {
            nVar.m(mode);
        }
    }

    @Override // X.k
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        O1.e eVar = this.f15108a;
        if (eVar != null) {
            eVar.f4981e = colorStateList;
            eVar.f4977a = true;
            eVar.a();
        }
    }

    @Override // X.k
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        O1.e eVar = this.f15108a;
        if (eVar != null) {
            eVar.f4982f = mode;
            eVar.f4978b = true;
            eVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        V v9 = this.f15110c;
        v9.l(colorStateList);
        v9.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        V v9 = this.f15110c;
        v9.m(mode);
        v9.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i9) {
        setButtonDrawable(AbstractC1404c.l(getContext(), i9));
    }
}
