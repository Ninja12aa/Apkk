package H4;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import w0.C1816a;
import w0.C1817b;
import w0.I;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: S, reason: collision with root package name */
    public int f2032S;

    /* renamed from: T, reason: collision with root package name */
    public int f2033T;

    /* renamed from: U, reason: collision with root package name */
    public int f2034U;

    /* renamed from: V, reason: collision with root package name */
    public Object f2035V;

    public f() {
        if (L3.a.f2350T == null) {
            L3.a.f2350T = new L3.a(6);
        }
    }

    public int a(int i5) {
        if (i5 < this.f2034U) {
            return ((ByteBuffer) this.f2035V).getShort(this.f2033T + i5);
        }
        return 0;
    }

    public void b() {
        if (((g) this.f2035V).f2044Z != this.f2034U) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object c(View view);

    public abstract void d(View view, CharSequence charSequence);

    public void e() {
        while (true) {
            int i5 = this.f2032S;
            g gVar = (g) this.f2035V;
            if (i5 >= gVar.f2042X || gVar.f2039U[i5] >= 0) {
                return;
            } else {
                this.f2032S = i5 + 1;
            }
        }
    }

    public void f(View view, CharSequence charSequence) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.f2033T) {
            d(view, charSequence);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f2033T) {
            tag = c(view);
        } else {
            tag = view.getTag(this.f2032S);
            if (!((Class) this.f2035V).isInstance(tag)) {
                tag = null;
            }
        }
        if (g(tag, charSequence)) {
            View.AccessibilityDelegate b2 = I.b(view);
            C1817b c1817b = b2 == null ? null : b2 instanceof C1816a ? ((C1816a) b2).f12325a : new C1817b(b2);
            if (c1817b == null) {
                c1817b = new C1817b();
            }
            I.e(view, c1817b);
            view.setTag(this.f2032S, charSequence);
            I.c(view, this.f2034U);
        }
    }

    public abstract boolean g(Object obj, CharSequence charSequence);

    public boolean hasNext() {
        return this.f2032S < ((g) this.f2035V).f2042X;
    }

    public void remove() {
        b();
        if (this.f2033T == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        g gVar = (g) this.f2035V;
        gVar.c();
        gVar.l(this.f2033T);
        this.f2033T = -1;
        this.f2034U = gVar.f2044Z;
    }
}
