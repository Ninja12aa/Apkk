package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.b;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    public static class C0010a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f1029a;

        public C0010a(int i10, int i11) {
            super(i10, i11);
            this.f1029a = 8388627;
        }

        public C0010a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1029a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.j.f27697t);
            this.f1029a = obtainStyledAttributes.getInt(f.j.f27702u, 0);
            obtainStyledAttributes.recycle();
        }

        public C0010a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1029a = 0;
        }

        public C0010a(C0010a c0010a) {
            super((ViewGroup.MarginLayoutParams) c0010a);
            this.f1029a = 0;
            this.f1029a = c0010a.f1029a;
        }
    }

    public abstract void A(boolean z10);

    public abstract void B(float f10);

    public abstract void C(int i10);

    public abstract void D(CharSequence charSequence);

    public abstract void E(Drawable drawable);

    public abstract void F(boolean z10);

    public abstract void G(Drawable drawable);

    public abstract void H(boolean z10);

    public abstract void I(CharSequence charSequence);

    public abstract void J();

    public androidx.appcompat.view.b K(b.a aVar) {
        return null;
    }

    public boolean g() {
        return false;
    }

    public abstract boolean h();

    public abstract void i(boolean z10);

    public abstract int j();

    public abstract float k();

    public abstract Context l();

    public abstract void m();

    public boolean n() {
        return false;
    }

    public abstract boolean o();

    public void p(Configuration configuration) {
    }

    void q() {
    }

    public abstract boolean r(int i10, KeyEvent keyEvent);

    public boolean s(KeyEvent keyEvent) {
        return false;
    }

    public boolean t() {
        return false;
    }

    public abstract void u(Drawable drawable);

    public abstract void v(View view, C0010a c0010a);

    public abstract void w(boolean z10);

    public abstract void x(boolean z10);

    public abstract void y(int i10, int i11);

    public abstract void z(boolean z10);
}
