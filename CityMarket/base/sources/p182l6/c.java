package p182l6;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import p324u6.a;

/* JADX INFO: compiled from: CircularRevealFrameLayout.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends FrameLayout implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final d f33045a;

    public c(@NonNull Context context) {
        this(context, null);
    }

    public c(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f33045a = new d(this);
    }

    @Override // p182l6.e
    public final void a() {
        this.f33045a.getClass();
    }

    @Override // p182l6.e
    public final void b() {
        this.f33045a.getClass();
    }

    @Override // l6.d.a
    public final void c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // l6.d.a
    public final boolean d() {
        return super.isOpaque();
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(@NonNull Canvas canvas) {
        d dVar = this.f33045a;
        if (dVar != null) {
            dVar.a(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f33045a.f33050e;
    }

    @Override // p182l6.e
    public int getCircularRevealScrimColor() {
        return this.f33045a.f33048c.getColor();
    }

    @Override // p182l6.e
    public e.C0415e getRevealInfo() {
        d dVar = this.f33045a;
        e.C0415e c0415e = dVar.f33049d;
        if (c0415e == null) {
            return null;
        }
        e.C0415e c0415e2 = new e.C0415e(c0415e);
        if (c0415e2.f33057c == Float.MAX_VALUE) {
            float f10 = c0415e2.f33055a;
            float f11 = c0415e2.f33056b;
            View view = dVar.f33047b;
            c0415e2.f33057c = a.b(f10, f11, view.getWidth(), view.getHeight());
        }
        return c0415e2;
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        e.C0415e c0415e;
        d dVar = this.f33045a;
        if (dVar != null) {
            return dVar.f33046a.d() && ((c0415e = dVar.f33049d) == null || c0415e.f33057c == Float.MAX_VALUE);
        }
        return super.isOpaque();
    }

    @Override // p182l6.e
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        d dVar = this.f33045a;
        dVar.f33050e = drawable;
        dVar.f33047b.invalidate();
    }

    @Override // p182l6.e
    public void setCircularRevealScrimColor(int i10) {
        d dVar = this.f33045a;
        dVar.f33048c.setColor(i10);
        dVar.f33047b.invalidate();
    }

    @Override // p182l6.e
    public void setRevealInfo(e.C0415e c0415e) {
        this.f33045a.b(c0415e);
    }
}
