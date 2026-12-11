package n;

import X2.AbstractC0322s4;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.widget.ImageButton;
import android.widget.ImageView;
import mx.kelder.R;

/* renamed from: n.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1613q extends ImageButton {

    /* renamed from: S, reason: collision with root package name */
    public final C1610n f11207S;

    /* renamed from: T, reason: collision with root package name */
    public final B4.a f11208T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f11209U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1613q(Context context) {
        super(context, null, R.attr.toolbarNavigationButtonStyle);
        q0.a(context);
        this.f11209U = false;
        p0.a(this, getContext());
        C1610n c1610n = new C1610n(this);
        this.f11207S = c1610n;
        c1610n.s(null, R.attr.toolbarNavigationButtonStyle);
        B4.a aVar = new B4.a(this);
        this.f11208T = aVar;
        aVar.h(null, R.attr.toolbarNavigationButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1610n c1610n = this.f11207S;
        if (c1610n != null) {
            c1610n.i();
        }
        B4.a aVar = this.f11208T;
        if (aVar != null) {
            aVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        H1.E e6;
        C1610n c1610n = this.f11207S;
        if (c1610n == null || (e6 = (H1.E) c1610n.f11193e) == null) {
            return null;
        }
        return (ColorStateList) e6.f1833c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        H1.E e6;
        C1610n c1610n = this.f11207S;
        if (c1610n == null || (e6 = (H1.E) c1610n.f11193e) == null) {
            return null;
        }
        return (PorterDuff.Mode) e6.f1834d;
    }

    public ColorStateList getSupportImageTintList() {
        H1.E e6;
        B4.a aVar = this.f11208T;
        if (aVar == null || (e6 = (H1.E) aVar.f390d) == null) {
            return null;
        }
        return (ColorStateList) e6.f1833c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        H1.E e6;
        B4.a aVar = this.f11208T;
        if (aVar == null || (e6 = (H1.E) aVar.f390d) == null) {
            return null;
        }
        return (PorterDuff.Mode) e6.f1834d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f11208T.f389c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1610n c1610n = this.f11207S;
        if (c1610n != null) {
            c1610n.f11189a = -1;
            c1610n.u(null);
            c1610n.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        C1610n c1610n = this.f11207S;
        if (c1610n != null) {
            c1610n.t(i5);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        B4.a aVar = this.f11208T;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        B4.a aVar = this.f11208T;
        if (aVar != null && drawable != null && !this.f11209U) {
            aVar.f388b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (aVar != null) {
            aVar.d();
            if (this.f11209U) {
                return;
            }
            ImageView imageView = (ImageView) aVar.f389c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(aVar.f388b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i5) {
        super.setImageLevel(i5);
        this.f11209U = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i5) {
        B4.a aVar = this.f11208T;
        ImageView imageView = (ImageView) aVar.f389c;
        if (i5 != 0) {
            Drawable b2 = AbstractC0322s4.b(imageView.getContext(), i5);
            if (b2 != null) {
                K.a(b2);
            }
            imageView.setImageDrawable(b2);
        } else {
            imageView.setImageDrawable(null);
        }
        aVar.d();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        B4.a aVar = this.f11208T;
        if (aVar != null) {
            aVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1610n c1610n = this.f11207S;
        if (c1610n != null) {
            c1610n.v(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1610n c1610n = this.f11207S;
        if (c1610n != null) {
            c1610n.w(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        B4.a aVar = this.f11208T;
        if (aVar != null) {
            if (((H1.E) aVar.f390d) == null) {
                aVar.f390d = new H1.E();
            }
            H1.E e6 = (H1.E) aVar.f390d;
            e6.f1833c = colorStateList;
            e6.f1832b = true;
            aVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        B4.a aVar = this.f11208T;
        if (aVar != null) {
            if (((H1.E) aVar.f390d) == null) {
                aVar.f390d = new H1.E();
            }
            H1.E e6 = (H1.E) aVar.f390d;
            e6.f1834d = mode;
            e6.f1831a = true;
            aVar.d();
        }
    }
}
