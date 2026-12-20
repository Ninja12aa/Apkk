package p158k;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ActionBar.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: k.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionBar.java */
    public static class C0380a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30813a;

        public C0380a(int i10) {
            this(-2, -1, i10);
        }

        public C0380a(int i10, int i11) {
            super(i10, i11);
            this.f30813a = 8388627;
        }

        public C0380a(int i10, int i11, int i12) {
            super(i10, i11);
            this.f30813a = i12;
        }

        public C0380a(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f30813a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p142j.a.f30488b);
            this.f30813a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0380a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f30813a = 0;
        }

        public C0380a(C0380a c0380a) {
            super((ViewGroup.MarginLayoutParams) c0380a);
            this.f30813a = 0;
            this.f30813a = c0380a.f30813a;
        }
    }

    /* JADX INFO: compiled from: ActionBar.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: ActionBar.java */
    @Deprecated
    public static abstract class c {
        public abstract CharSequence a();

        public abstract View b();

        public abstract Drawable c();

        public abstract CharSequence d();

        public abstract void e();
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public void c(boolean z10) {
    }

    public abstract int d();

    public Context e() {
        return null;
    }

    public boolean f() {
        return false;
    }

    public void g() {
    }

    public void h() {
    }

    public boolean i(int i10, KeyEvent keyEvent) {
        return false;
    }

    public boolean j(KeyEvent keyEvent) {
        return false;
    }

    public boolean k() {
        return false;
    }

    public abstract void l(ColorDrawable colorDrawable);

    public void m(boolean z10) {
    }

    public abstract void n(boolean z10);

    public abstract void o();

    public void p(String str) {
    }

    public void q(boolean z10) {
    }

    public abstract void r();

    public void s(CharSequence charSequence) {
    }

    public p221o.b t(g.d dVar) {
        return null;
    }
}
