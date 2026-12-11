package androidx.appcompat.widget;

import B4.a;
import H1.E;
import X2.AbstractC0322s4;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import n.C1610n;
import n.K;
import n.p0;
import n.q0;

/* loaded from: classes.dex */
public class AppCompatImageView extends ImageView {

    /* renamed from: S, reason: collision with root package name */
    public final C1610n f5408S;

    /* renamed from: T, reason: collision with root package name */
    public final a f5409T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f5410U;

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1610n c1610n = this.f5408S;
        if (c1610n != null) {
            c1610n.i();
        }
        a aVar = this.f5409T;
        if (aVar != null) {
            aVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        E e6;
        C1610n c1610n = this.f5408S;
        if (c1610n == null || (e6 = (E) c1610n.f11193e) == null) {
            return null;
        }
        return (ColorStateList) e6.f1833c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        E e6;
        C1610n c1610n = this.f5408S;
        if (c1610n == null || (e6 = (E) c1610n.f11193e) == null) {
            return null;
        }
        return (PorterDuff.Mode) e6.f1834d;
    }

    public ColorStateList getSupportImageTintList() {
        E e6;
        a aVar = this.f5409T;
        if (aVar == null || (e6 = (E) aVar.f390d) == null) {
            return null;
        }
        return (ColorStateList) e6.f1833c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        E e6;
        a aVar = this.f5409T;
        if (aVar == null || (e6 = (E) aVar.f390d) == null) {
            return null;
        }
        return (PorterDuff.Mode) e6.f1834d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f5409T.f389c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1610n c1610n = this.f5408S;
        if (c1610n != null) {
            c1610n.f11189a = -1;
            c1610n.u(null);
            c1610n.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        C1610n c1610n = this.f5408S;
        if (c1610n != null) {
            c1610n.t(i5);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        a aVar = this.f5409T;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        a aVar = this.f5409T;
        if (aVar != null && drawable != null && !this.f5410U) {
            aVar.f388b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (aVar != null) {
            aVar.d();
            if (this.f5410U) {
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
        this.f5410U = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i5) {
        a aVar = this.f5409T;
        if (aVar != null) {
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
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        a aVar = this.f5409T;
        if (aVar != null) {
            aVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1610n c1610n = this.f5408S;
        if (c1610n != null) {
            c1610n.v(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1610n c1610n = this.f5408S;
        if (c1610n != null) {
            c1610n.w(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        a aVar = this.f5409T;
        if (aVar != null) {
            if (((E) aVar.f390d) == null) {
                aVar.f390d = new E();
            }
            E e6 = (E) aVar.f390d;
            e6.f1833c = colorStateList;
            e6.f1832b = true;
            aVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        a aVar = this.f5409T;
        if (aVar != null) {
            if (((E) aVar.f390d) == null) {
                aVar.f390d = new E();
            }
            E e6 = (E) aVar.f390d;
            e6.f1834d = mode;
            e6.f1831a = true;
            aVar.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        q0.a(context);
        this.f5410U = false;
        p0.a(this, getContext());
        C1610n c1610n = new C1610n(this);
        this.f5408S = c1610n;
        c1610n.s(attributeSet, i5);
        a aVar = new a(this);
        this.f5409T = aVar;
        aVar.h(attributeSet, i5);
    }
}
