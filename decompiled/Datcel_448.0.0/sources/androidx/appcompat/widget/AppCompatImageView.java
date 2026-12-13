package androidx.appcompat.widget;

import D0.k;
import D2.n;
import Y4.C0327e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import q.AbstractC1125m0;
import q.R0;
import q.S0;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public class AppCompatImageView extends ImageView {

    /* renamed from: a, reason: collision with root package name */
    public final n f8653a;

    /* renamed from: b, reason: collision with root package name */
    public final k f8654b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f8655c;

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        n nVar = this.f8653a;
        if (nVar != null) {
            nVar.b();
        }
        k kVar = this.f8654b;
        if (kVar != null) {
            kVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        n nVar = this.f8653a;
        if (nVar != null) {
            return nVar.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        n nVar = this.f8653a;
        if (nVar != null) {
            return nVar.e();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C0327e c0327e;
        k kVar = this.f8654b;
        if (kVar == null || (c0327e = (C0327e) kVar.f1286c) == null) {
            return null;
        }
        return (ColorStateList) c0327e.f7963c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0327e c0327e;
        k kVar = this.f8654b;
        if (kVar == null || (c0327e = (C0327e) kVar.f1286c) == null) {
            return null;
        }
        return (PorterDuff.Mode) c0327e.f7964d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f8654b.f1285b).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        n nVar = this.f8653a;
        if (nVar != null) {
            nVar.g();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        n nVar = this.f8653a;
        if (nVar != null) {
            nVar.h(i9);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        k kVar = this.f8654b;
        if (kVar != null) {
            kVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        k kVar = this.f8654b;
        if (kVar != null && drawable != null && !this.f8655c) {
            kVar.f1284a = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (kVar != null) {
            kVar.d();
            if (this.f8655c) {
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
        this.f8655c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i9) {
        k kVar = this.f8654b;
        if (kVar != null) {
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
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        k kVar = this.f8654b;
        if (kVar != null) {
            kVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        n nVar = this.f8653a;
        if (nVar != null) {
            nVar.l(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        n nVar = this.f8653a;
        if (nVar != null) {
            nVar.m(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        k kVar = this.f8654b;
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
        k kVar = this.f8654b;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        S0.a(context);
        this.f8655c = false;
        R0.a(this, getContext());
        n nVar = new n(this);
        this.f8653a = nVar;
        nVar.f(attributeSet, i9);
        k kVar = new k(this);
        this.f8654b = kVar;
        kVar.m(attributeSet, i9);
    }
}
