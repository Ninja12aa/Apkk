package androidx.appcompat.widget;

import G1.n;
import M4.j;
import O2.AbstractC0192d7;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import n.K;
import n.r0;
import n.s0;
import n.t0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class AppCompatImageView extends ImageView {

    /* renamed from: H, reason: collision with root package name */
    public final n f5640H;

    /* renamed from: L, reason: collision with root package name */
    public final j f5641L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f5642M;

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        n nVar = this.f5640H;
        if (nVar != null) {
            nVar.a();
        }
        j jVar = this.f5641L;
        if (jVar != null) {
            jVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        t0 t0Var;
        n nVar = this.f5640H;
        if (nVar == null || (t0Var = (t0) nVar.f1083e) == null) {
            return null;
        }
        return (ColorStateList) t0Var.f12009c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        t0 t0Var;
        n nVar = this.f5640H;
        if (nVar == null || (t0Var = (t0) nVar.f1083e) == null) {
            return null;
        }
        return (PorterDuff.Mode) t0Var.f12010d;
    }

    public ColorStateList getSupportImageTintList() {
        t0 t0Var;
        j jVar = this.f5641L;
        if (jVar == null || (t0Var = (t0) jVar.f2153c) == null) {
            return null;
        }
        return (ColorStateList) t0Var.f12009c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        t0 t0Var;
        j jVar = this.f5641L;
        if (jVar == null || (t0Var = (t0) jVar.f2153c) == null) {
            return null;
        }
        return (PorterDuff.Mode) t0Var.f12010d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        if (!(((ImageView) this.f5641L.f2152b).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        n nVar = this.f5640H;
        if (nVar != null) {
            nVar.f1079a = -1;
            nVar.d(null);
            nVar.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        n nVar = this.f5640H;
        if (nVar != null) {
            nVar.c(i6);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        j jVar = this.f5641L;
        if (jVar != null) {
            jVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        j jVar = this.f5641L;
        if (jVar != null && drawable != null && !this.f5642M) {
            jVar.f2151a = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (jVar != null) {
            jVar.d();
            if (!this.f5642M) {
                ImageView imageView = (ImageView) jVar.f2152b;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(jVar.f2151a);
                }
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i6) {
        super.setImageLevel(i6);
        this.f5642M = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i6) {
        j jVar = this.f5641L;
        if (jVar != null) {
            ImageView imageView = (ImageView) jVar.f2152b;
            if (i6 != 0) {
                Drawable b6 = AbstractC0192d7.b(imageView.getContext(), i6);
                if (b6 != null) {
                    K.a(b6);
                }
                imageView.setImageDrawable(b6);
            } else {
                imageView.setImageDrawable(null);
            }
            jVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        j jVar = this.f5641L;
        if (jVar != null) {
            jVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        n nVar = this.f5640H;
        if (nVar != null) {
            nVar.e(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        n nVar = this.f5640H;
        if (nVar != null) {
            nVar.f(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        j jVar = this.f5641L;
        if (jVar != null) {
            if (((t0) jVar.f2153c) == null) {
                jVar.f2153c = new Object();
            }
            t0 t0Var = (t0) jVar.f2153c;
            t0Var.f12009c = colorStateList;
            t0Var.f12008b = true;
            jVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        j jVar = this.f5641L;
        if (jVar != null) {
            if (((t0) jVar.f2153c) == null) {
                jVar.f2153c = new Object();
            }
            t0 t0Var = (t0) jVar.f2153c;
            t0Var.f12010d = mode;
            t0Var.f12007a = true;
            jVar.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        s0.a(context);
        this.f5642M = false;
        r0.a(this, getContext());
        n nVar = new n(this);
        this.f5640H = nVar;
        nVar.b(attributeSet, i6);
        j jVar = new j(this);
        this.f5641L = jVar;
        jVar.e(attributeSet, i6);
    }
}
