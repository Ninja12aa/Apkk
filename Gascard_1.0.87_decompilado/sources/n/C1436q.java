package n;

import O2.AbstractC0192d7;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.github.dart_lang.jni.R;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1436q extends ImageButton {

    /* renamed from: H, reason: collision with root package name */
    public final G1.n f11994H;

    /* renamed from: L, reason: collision with root package name */
    public final M4.j f11995L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f11996M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1436q(Context context) {
        super(context, null, R.attr.toolbarNavigationButtonStyle);
        s0.a(context);
        this.f11996M = false;
        r0.a(this, getContext());
        G1.n nVar = new G1.n(this);
        this.f11994H = nVar;
        nVar.b(null, R.attr.toolbarNavigationButtonStyle);
        M4.j jVar = new M4.j(this);
        this.f11995L = jVar;
        jVar.e(null, R.attr.toolbarNavigationButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        G1.n nVar = this.f11994H;
        if (nVar != null) {
            nVar.a();
        }
        M4.j jVar = this.f11995L;
        if (jVar != null) {
            jVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        t0 t0Var;
        G1.n nVar = this.f11994H;
        if (nVar == null || (t0Var = (t0) nVar.f1083e) == null) {
            return null;
        }
        return (ColorStateList) t0Var.f12009c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        t0 t0Var;
        G1.n nVar = this.f11994H;
        if (nVar == null || (t0Var = (t0) nVar.f1083e) == null) {
            return null;
        }
        return (PorterDuff.Mode) t0Var.f12010d;
    }

    public ColorStateList getSupportImageTintList() {
        t0 t0Var;
        M4.j jVar = this.f11995L;
        if (jVar == null || (t0Var = (t0) jVar.f2153c) == null) {
            return null;
        }
        return (ColorStateList) t0Var.f12009c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        t0 t0Var;
        M4.j jVar = this.f11995L;
        if (jVar == null || (t0Var = (t0) jVar.f2153c) == null) {
            return null;
        }
        return (PorterDuff.Mode) t0Var.f12010d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        if (!(((ImageView) this.f11995L.f2152b).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        G1.n nVar = this.f11994H;
        if (nVar != null) {
            nVar.f1079a = -1;
            nVar.d(null);
            nVar.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        G1.n nVar = this.f11994H;
        if (nVar != null) {
            nVar.c(i6);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        M4.j jVar = this.f11995L;
        if (jVar != null) {
            jVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        M4.j jVar = this.f11995L;
        if (jVar != null && drawable != null && !this.f11996M) {
            jVar.f2151a = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (jVar != null) {
            jVar.d();
            if (!this.f11996M) {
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
        this.f11996M = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i6) {
        M4.j jVar = this.f11995L;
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

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        M4.j jVar = this.f11995L;
        if (jVar != null) {
            jVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        G1.n nVar = this.f11994H;
        if (nVar != null) {
            nVar.e(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        G1.n nVar = this.f11994H;
        if (nVar != null) {
            nVar.f(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        M4.j jVar = this.f11995L;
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
        M4.j jVar = this.f11995L;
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
}
