package p253q;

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
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: renamed from: q.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatImageButton.java */
/* JADX INFO: loaded from: classes.dex */
public class C3170o extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3159d f34808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3171p f34809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34810c;

    public C3170o(@NonNull Context context) {
        this(context, null);
    }

    public C3170o(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.imageButtonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3170o(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a0.a(context);
        this.f34810c = false;
        Y.a(this, getContext());
        C3159d c3159d = new C3159d(this);
        this.f34808a = c3159d;
        c3159d.d(attributeSet, i10);
        C3171p c3171p = new C3171p(this);
        this.f34809b = c3171p;
        c3171p.b(attributeSet, i10);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C3159d c3159d = this.f34808a;
        if (c3159d != null) {
            c3159d.a();
        }
        C3171p c3171p = this.f34809b;
        if (c3171p != null) {
            c3171p.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3159d c3159d = this.f34808a;
        if (c3159d != null) {
            return c3159d.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3159d c3159d = this.f34808a;
        if (c3159d != null) {
            return c3159d.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        b0 b0Var;
        C3171p c3171p = this.f34809b;
        if (c3171p == null || (b0Var = c3171p.f34812b) == null) {
            return null;
        }
        return b0Var.f34744a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        b0 b0Var;
        C3171p c3171p = this.f34809b;
        if (c3171p == null || (b0Var = c3171p.f34812b) == null) {
            return null;
        }
        return b0Var.f34745b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(this.f34809b.f34811a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3159d c3159d = this.f34808a;
        if (c3159d != null) {
            c3159d.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3159d c3159d = this.f34808a;
        if (c3159d != null) {
            c3159d.f(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C3171p c3171p = this.f34809b;
        if (c3171p != null) {
            c3171p.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C3171p c3171p = this.f34809b;
        if (c3171p != null && drawable != null && !this.f34810c) {
            c3171p.f34813c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c3171p != null) {
            c3171p.a();
            if (this.f34810c) {
                return;
            }
            ImageView imageView = c3171p.f34811a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c3171p.f34813c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.f34810c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        this.f34809b.c(i10);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C3171p c3171p = this.f34809b;
        if (c3171p != null) {
            c3171p.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3159d c3159d = this.f34808a;
        if (c3159d != null) {
            c3159d.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3159d c3159d = this.f34808a;
        if (c3159d != null) {
            c3159d.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C3171p c3171p = this.f34809b;
        if (c3171p != null) {
            if (c3171p.f34812b == null) {
                c3171p.f34812b = new b0();
            }
            b0 b0Var = c3171p.f34812b;
            b0Var.f34744a = colorStateList;
            b0Var.f34747d = true;
            c3171p.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C3171p c3171p = this.f34809b;
        if (c3171p != null) {
            if (c3171p.f34812b == null) {
                c3171p.f34812b = new b0();
            }
            b0 b0Var = c3171p.f34812b;
            b0Var.f34745b = mode;
            b0Var.f34746c = true;
            c3171p.a();
        }
    }
}
