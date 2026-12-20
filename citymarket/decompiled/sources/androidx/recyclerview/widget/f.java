package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
class f {

    /* renamed from: a, reason: collision with root package name */
    final b f4296a;

    /* renamed from: b, reason: collision with root package name */
    final a f4297b = new a();

    /* renamed from: c, reason: collision with root package name */
    final List f4298c = new ArrayList();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        long f4299a = 0;

        /* renamed from: b, reason: collision with root package name */
        a f4300b;

        a() {
        }

        private void c() {
            if (this.f4300b == null) {
                this.f4300b = new a();
            }
        }

        void a(int i10) {
            if (i10 < 64) {
                this.f4299a &= ~(1 << i10);
                return;
            }
            a aVar = this.f4300b;
            if (aVar != null) {
                aVar.a(i10 - 64);
            }
        }

        int b(int i10) {
            a aVar = this.f4300b;
            return aVar == null ? i10 >= 64 ? Long.bitCount(this.f4299a) : Long.bitCount(this.f4299a & ((1 << i10) - 1)) : i10 < 64 ? Long.bitCount(this.f4299a & ((1 << i10) - 1)) : aVar.b(i10 - 64) + Long.bitCount(this.f4299a);
        }

        boolean d(int i10) {
            if (i10 < 64) {
                return (this.f4299a & (1 << i10)) != 0;
            }
            c();
            return this.f4300b.d(i10 - 64);
        }

        void e(int i10, boolean z10) {
            if (i10 >= 64) {
                c();
                this.f4300b.e(i10 - 64, z10);
                return;
            }
            long j10 = this.f4299a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f4299a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                h(i10);
            } else {
                a(i10);
            }
            if (z11 || this.f4300b != null) {
                c();
                this.f4300b.e(0, z11);
            }
        }

        boolean f(int i10) {
            if (i10 >= 64) {
                c();
                return this.f4300b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f4299a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f4299a = j12;
            long j13 = j10 - 1;
            this.f4299a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f4300b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f4300b.f(0);
            }
            return z10;
        }

        void g() {
            this.f4299a = 0L;
            a aVar = this.f4300b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i10) {
            if (i10 < 64) {
                this.f4299a |= 1 << i10;
            } else {
                c();
                this.f4300b.h(i10 - 64);
            }
        }

        public String toString() {
            if (this.f4300b == null) {
                return Long.toBinaryString(this.f4299a);
            }
            return this.f4300b.toString() + "xx" + Long.toBinaryString(this.f4299a);
        }
    }

    interface b {
        View a(int i10);

        void b(View view);

        int c();

        void d();

        int e(View view);

        RecyclerView.d0 f(View view);

        void g(int i10);

        void h(View view);

        void i(View view, int i10);

        void j(int i10);

        void k(View view, int i10, ViewGroup.LayoutParams layoutParams);
    }

    f(b bVar) {
        this.f4296a = bVar;
    }

    private int h(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int c10 = this.f4296a.c();
        int i11 = i10;
        while (i11 < c10) {
            int b10 = i10 - (i11 - this.f4297b.b(i11));
            if (b10 == 0) {
                while (this.f4297b.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += b10;
        }
        return -1;
    }

    private void l(View view) {
        this.f4298c.add(view);
        this.f4296a.b(view);
    }

    private boolean t(View view) {
        if (!this.f4298c.remove(view)) {
            return false;
        }
        this.f4296a.h(view);
        return true;
    }

    void a(View view, int i10, boolean z10) {
        int c10 = i10 < 0 ? this.f4296a.c() : h(i10);
        this.f4297b.e(c10, z10);
        if (z10) {
            l(view);
        }
        this.f4296a.i(view, c10);
    }

    void b(View view, boolean z10) {
        a(view, -1, z10);
    }

    void c(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int c10 = i10 < 0 ? this.f4296a.c() : h(i10);
        this.f4297b.e(c10, z10);
        if (z10) {
            l(view);
        }
        this.f4296a.k(view, c10, layoutParams);
    }

    void d(int i10) {
        int h10 = h(i10);
        this.f4297b.f(h10);
        this.f4296a.g(h10);
    }

    View e(int i10) {
        int size = this.f4298c.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) this.f4298c.get(i11);
            RecyclerView.d0 f10 = this.f4296a.f(view);
            if (f10.getLayoutPosition() == i10 && !f10.isInvalid() && !f10.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    View f(int i10) {
        return this.f4296a.a(h(i10));
    }

    int g() {
        return this.f4296a.c() - this.f4298c.size();
    }

    View i(int i10) {
        return this.f4296a.a(i10);
    }

    int j() {
        return this.f4296a.c();
    }

    void k(View view) {
        int e10 = this.f4296a.e(view);
        if (e10 >= 0) {
            this.f4297b.h(e10);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int e10 = this.f4296a.e(view);
        if (e10 == -1 || this.f4297b.d(e10)) {
            return -1;
        }
        return e10 - this.f4297b.b(e10);
    }

    boolean n(View view) {
        return this.f4298c.contains(view);
    }

    void o() {
        this.f4297b.g();
        for (int size = this.f4298c.size() - 1; size >= 0; size--) {
            this.f4296a.h((View) this.f4298c.get(size));
            this.f4298c.remove(size);
        }
        this.f4296a.d();
    }

    void p(View view) {
        int e10 = this.f4296a.e(view);
        if (e10 < 0) {
            return;
        }
        if (this.f4297b.f(e10)) {
            t(view);
        }
        this.f4296a.j(e10);
    }

    void q(int i10) {
        int h10 = h(i10);
        View a10 = this.f4296a.a(h10);
        if (a10 == null) {
            return;
        }
        if (this.f4297b.f(h10)) {
            t(a10);
        }
        this.f4296a.j(h10);
    }

    boolean r(View view) {
        int e10 = this.f4296a.e(view);
        if (e10 == -1) {
            t(view);
            return true;
        }
        if (!this.f4297b.d(e10)) {
            return false;
        }
        this.f4297b.f(e10);
        t(view);
        this.f4296a.j(e10);
        return true;
    }

    void s(View view) {
        int e10 = this.f4296a.e(view);
        if (e10 < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f4297b.d(e10)) {
            this.f4297b.a(e10);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f4297b.toString() + ", hidden list:" + this.f4298c.size();
    }
}
