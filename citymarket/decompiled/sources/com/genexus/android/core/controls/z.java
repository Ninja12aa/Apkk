package com.genexus.android.core.controls;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class z extends FrameLayout implements g4.k, g4.j {

    /* renamed from: a, reason: collision with root package name */
    private f1 f7098a;

    /* renamed from: b, reason: collision with root package name */
    private String f7099b;

    /* renamed from: c, reason: collision with root package name */
    private final f0 f7100c;

    /* renamed from: d, reason: collision with root package name */
    private p3.j f7101d;

    /* renamed from: e, reason: collision with root package name */
    private f3.f f7102e;

    /* renamed from: f, reason: collision with root package name */
    private k3.d0 f7103f;

    public z(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7100c = new f0(context, null, null);
    }

    private void J(int i10, File file) {
        try {
            setImageView(file == null ? this.f7100c.e(i10) : this.f7100c.f(file));
        } catch (IOException e10) {
            u3.g0.f34465j.a("Can't load gif file", e10);
            s();
        }
    }

    private void s() {
        f1 f1Var = this.f7098a;
        if (f1Var == null || this.f7100c.a(f1Var)) {
            return;
        }
        K();
    }

    private void setImageView(f1 f1Var) {
        Object obj = this.f7098a;
        if (obj == f1Var) {
            return;
        }
        if (obj != null) {
            removeView((View) obj);
        }
        this.f7098a = f1Var;
        addView((View) this.f7098a, new FrameLayout.LayoutParams(-1, -1, 17));
        p3.j jVar = this.f7101d;
        if (jVar != null) {
            this.f7098a.setImagePropertiesFromThemeClass(jVar);
        }
        f3.f fVar = this.f7102e;
        if (fVar != null) {
            this.f7098a.setImageScaleType(fVar);
        }
        k3.d0 d0Var = this.f7103f;
        if (d0Var != null) {
            this.f7098a.f(d0Var.c(), this.f7103f.a());
        }
    }

    protected boolean G() {
        f1 f1Var = this.f7098a;
        if (f1Var != null) {
            return f1Var.h();
        }
        return false;
    }

    protected void K() {
        Object obj = this.f7098a;
        if (obj != null) {
            removeView((View) obj);
            this.f7098a = null;
        }
    }

    public void L(Integer num, Integer num2) {
        this.f7103f = new k3.d0(num.intValue(), num2.intValue());
        f1 f1Var = this.f7098a;
        if (f1Var != null) {
            f1Var.f(num.intValue(), num2.intValue());
        }
    }

    @Override // g4.k
    public String getImageTag() {
        return this.f7099b;
    }

    public abstract /* synthetic */ p3.j getThemeClass();

    @Override // g4.j
    public void setGifImageFile(File file) {
        J(0, file);
    }

    @Override // g4.j
    public void setGifImageResource(int i10) {
        J(i10, null);
    }

    @Override // g4.k
    public void setImageBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            setImageDrawable(new BitmapDrawable(getContext().getResources(), bitmap));
        } else {
            s();
        }
    }

    @Override // g4.k
    public void setImageDrawable(Drawable drawable) {
        if (drawable != null) {
            setImageView(this.f7100c.g(this.f7098a, drawable));
        } else {
            s();
        }
    }

    protected void setImagePropertiesFromThemeClass(p3.j jVar) {
        this.f7101d = jVar;
        f1 f1Var = this.f7098a;
        if (f1Var != null) {
            f1Var.setImagePropertiesFromThemeClass(jVar);
        }
    }

    @Override // g4.k
    public void setImageResource(int i10) {
        setImageDrawable(androidx.core.content.a.getDrawable(getContext(), i10));
    }

    public void setImageScaleType(f3.f fVar) {
        this.f7102e = fVar;
        f1 f1Var = this.f7098a;
        if (f1Var != null) {
            f1Var.setImageScaleType(fVar);
        }
    }

    @Override // g4.k
    public void setImageTag(String str) {
        this.f7099b = str;
    }

    protected void setImageViewVisibility(int i10) {
        Object obj = this.f7098a;
        if (obj != null) {
            ((View) obj).setVisibility(i10);
        }
    }

    public z(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        f0 f0Var = new f0(context, new WeakReference(cVar), wVar);
        this.f7100c = f0Var;
        setImageView(f0Var.d());
    }
}
