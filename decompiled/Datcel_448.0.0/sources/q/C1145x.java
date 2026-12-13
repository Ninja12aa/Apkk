package q;

import Y4.C0327e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;
import w0.AbstractC1404c;

/* renamed from: q.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1145x extends ImageButton {

    /* renamed from: a, reason: collision with root package name */
    public final D2.n f15398a;

    /* renamed from: b, reason: collision with root package name */
    public final D0.k f15399b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f15400c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1145x(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        S0.a(context);
        this.f15400c = false;
        R0.a(this, getContext());
        D2.n nVar = new D2.n(this);
        this.f15398a = nVar;
        nVar.f(attributeSet, i9);
        D0.k kVar = new D0.k(this);
        this.f15399b = kVar;
        kVar.m(attributeSet, i9);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        D2.n nVar = this.f15398a;
        if (nVar != null) {
            nVar.b();
        }
        D0.k kVar = this.f15399b;
        if (kVar != null) {
            kVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        D2.n nVar = this.f15398a;
        if (nVar != null) {
            return nVar.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        D2.n nVar = this.f15398a;
        if (nVar != null) {
            return nVar.e();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C0327e c0327e;
        D0.k kVar = this.f15399b;
        if (kVar == null || (c0327e = (C0327e) kVar.f1286c) == null) {
            return null;
        }
        return (ColorStateList) c0327e.f7963c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0327e c0327e;
        D0.k kVar = this.f15399b;
        if (kVar == null || (c0327e = (C0327e) kVar.f1286c) == null) {
            return null;
        }
        return (PorterDuff.Mode) c0327e.f7964d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f15399b.f1285b).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        D2.n nVar = this.f15398a;
        if (nVar != null) {
            nVar.g();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        D2.n nVar = this.f15398a;
        if (nVar != null) {
            nVar.h(i9);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        D0.k kVar = this.f15399b;
        if (kVar != null) {
            kVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        D0.k kVar = this.f15399b;
        if (kVar != null && drawable != null && !this.f15400c) {
            kVar.f1284a = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (kVar != null) {
            kVar.d();
            if (this.f15400c) {
                return;
            }
            ImageView imageView = (ImageView) kVar.f1285b;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(kVar.f1284a);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i9) {
        super.setImageLevel(i9);
        this.f15400c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i9) {
        D0.k kVar = this.f15399b;
        ImageView imageView = (ImageView) kVar.f1285b;
        if (i9 != 0) {
            Drawable l = AbstractC1404c.l(imageView.getContext(), i9);
            if (l != null) {
                AbstractC1125m0.a(l);
            }
            imageView.setImageDrawable(l);
        } else {
            imageView.setImageDrawable(null);
        }
        kVar.d();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        D0.k kVar = this.f15399b;
        if (kVar != null) {
            kVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        D2.n nVar = this.f15398a;
        if (nVar != null) {
            nVar.l(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        D2.n nVar = this.f15398a;
        if (nVar != null) {
            nVar.m(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        D0.k kVar = this.f15399b;
        if (kVar != null) {
            if (((C0327e) kVar.f1286c) == null) {
                kVar.f1286c = new C0327e();
            }
            C0327e c0327e = (C0327e) kVar.f1286c;
            c0327e.f7963c = colorStateList;
            c0327e.f7962b = true;
            kVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        D0.k kVar = this.f15399b;
        if (kVar != null) {
            if (((C0327e) kVar.f1286c) == null) {
                kVar.f1286c = new C0327e();
            }
            C0327e c0327e = (C0327e) kVar.f1286c;
            c0327e.f7964d = mode;
            c0327e.f7961a = true;
            kVar.d();
        }
    }
}
