package n0;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import p4.C1546a;
import u5.C1817c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1470q {

    /* renamed from: H, reason: collision with root package name */
    public int f12097H;

    /* renamed from: L, reason: collision with root package name */
    public int f12098L;

    /* renamed from: M, reason: collision with root package name */
    public int f12099M;

    /* renamed from: Q, reason: collision with root package name */
    public Object f12100Q;

    public AbstractC1470q() {
        if (C1546a.f12364L == null) {
            C1546a.f12364L = new C1546a(18);
        }
    }

    public int a(int i6) {
        if (i6 < this.f12099M) {
            return ((ByteBuffer) this.f12100Q).getShort(this.f12098L + i6);
        }
        return 0;
    }

    public void b() {
        if (((C1817c) this.f12100Q).f13632a0 == this.f12099M) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    public void e() {
        while (true) {
            int i6 = this.f12097H;
            C1817c c1817c = (C1817c) this.f12100Q;
            if (i6 < c1817c.f13630Y && c1817c.f13627M[i6] < 0) {
                this.f12097H = i6 + 1;
            } else {
                return;
            }
        }
    }

    public void f(View view, CharSequence charSequence) {
        Object tag;
        C1455b c1455b;
        if (Build.VERSION.SDK_INT >= this.f12098L) {
            d(view, charSequence);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f12098L) {
            tag = c(view);
        } else {
            tag = view.getTag(this.f12097H);
            if (!((Class) this.f12100Q).isInstance(tag)) {
                tag = null;
            }
        }
        if (g(tag, charSequence)) {
            View.AccessibilityDelegate b6 = z.b(view);
            if (b6 == null) {
                c1455b = null;
            } else if (b6 instanceof C1454a) {
                c1455b = ((C1454a) b6).f12066a;
            } else {
                c1455b = new C1455b(b6);
            }
            if (c1455b == null) {
                c1455b = new C1455b();
            }
            z.e(view, c1455b);
            view.setTag(this.f12097H, charSequence);
            z.c(view, this.f12099M);
        }
    }

    public abstract boolean g(Object obj, Object obj2);

    public boolean hasNext() {
        if (this.f12097H < ((C1817c) this.f12100Q).f13630Y) {
            return true;
        }
        return false;
    }

    public void remove() {
        C1817c c1817c = (C1817c) this.f12100Q;
        b();
        if (this.f12098L != -1) {
            c1817c.b();
            c1817c.k(this.f12098L);
            this.f12098L = -1;
            this.f12099M = c1817c.f13632a0;
            return;
        }
        throw new IllegalStateException("Call next() before removing element from the iterator.");
    }
}
