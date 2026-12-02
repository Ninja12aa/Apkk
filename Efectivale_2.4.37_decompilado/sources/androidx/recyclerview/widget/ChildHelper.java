package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ChildHelper {

    /* renamed from: a, reason: collision with root package name */
    final Callback f3941a;

    /* renamed from: b, reason: collision with root package name */
    final a f3942b = new a();

    /* renamed from: c, reason: collision with root package name */
    final List f3943c = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Callback {
        View a(int i6);

        void b(View view);

        int c();

        void d();

        int e(View view);

        RecyclerView.u f(View view);

        void g(int i6);

        void h(View view);

        void i(View view, int i6);

        void j(int i6);

        void k(View view, int i6, ViewGroup.LayoutParams layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        long f3944a = 0;

        /* renamed from: b, reason: collision with root package name */
        a f3945b;

        a() {
        }

        private void c() {
            if (this.f3945b == null) {
                this.f3945b = new a();
            }
        }

        void a(int i6) {
            if (i6 >= 64) {
                a aVar = this.f3945b;
                if (aVar != null) {
                    aVar.a(i6 - 64);
                    return;
                }
                return;
            }
            this.f3944a &= ~(1 << i6);
        }

        int b(int i6) {
            a aVar = this.f3945b;
            if (aVar == null) {
                if (i6 >= 64) {
                    return Long.bitCount(this.f3944a);
                }
                return Long.bitCount(this.f3944a & ((1 << i6) - 1));
            }
            if (i6 < 64) {
                return Long.bitCount(this.f3944a & ((1 << i6) - 1));
            }
            return aVar.b(i6 - 64) + Long.bitCount(this.f3944a);
        }

        boolean d(int i6) {
            if (i6 >= 64) {
                c();
                return this.f3945b.d(i6 - 64);
            }
            if ((this.f3944a & (1 << i6)) != 0) {
                return true;
            }
            return false;
        }

        void e(int i6, boolean z6) {
            boolean z7;
            if (i6 >= 64) {
                c();
                this.f3945b.e(i6 - 64, z6);
                return;
            }
            long j6 = this.f3944a;
            if ((Long.MIN_VALUE & j6) != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            long j7 = (1 << i6) - 1;
            this.f3944a = ((j6 & (~j7)) << 1) | (j6 & j7);
            if (z6) {
                h(i6);
            } else {
                a(i6);
            }
            if (!z7 && this.f3945b == null) {
                return;
            }
            c();
            this.f3945b.e(0, z7);
        }

        boolean f(int i6) {
            boolean z6;
            if (i6 >= 64) {
                c();
                return this.f3945b.f(i6 - 64);
            }
            long j6 = 1 << i6;
            long j7 = this.f3944a;
            if ((j7 & j6) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            long j8 = j7 & (~j6);
            this.f3944a = j8;
            long j9 = j6 - 1;
            this.f3944a = (j8 & j9) | Long.rotateRight((~j9) & j8, 1);
            a aVar = this.f3945b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f3945b.f(0);
            }
            return z6;
        }

        void g() {
            this.f3944a = 0L;
            a aVar = this.f3945b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i6) {
            if (i6 >= 64) {
                c();
                this.f3945b.h(i6 - 64);
            } else {
                this.f3944a |= 1 << i6;
            }
        }

        public String toString() {
            if (this.f3945b == null) {
                return Long.toBinaryString(this.f3944a);
            }
            return this.f3945b.toString() + "xx" + Long.toBinaryString(this.f3944a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ChildHelper(Callback callback) {
        this.f3941a = callback;
    }

    private int h(int i6) {
        if (i6 < 0) {
            return -1;
        }
        int c7 = this.f3941a.c();
        int i7 = i6;
        while (i7 < c7) {
            int b7 = i6 - (i7 - this.f3942b.b(i7));
            if (b7 == 0) {
                while (this.f3942b.d(i7)) {
                    i7++;
                }
                return i7;
            }
            i7 += b7;
        }
        return -1;
    }

    private void l(View view) {
        this.f3943c.add(view);
        this.f3941a.b(view);
    }

    private boolean t(View view) {
        if (this.f3943c.remove(view)) {
            this.f3941a.h(view);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(View view, int i6, boolean z6) {
        int h6;
        if (i6 < 0) {
            h6 = this.f3941a.c();
        } else {
            h6 = h(i6);
        }
        this.f3942b.e(h6, z6);
        if (z6) {
            l(view);
        }
        this.f3941a.i(view, h6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(View view, boolean z6) {
        a(view, -1, z6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(View view, int i6, ViewGroup.LayoutParams layoutParams, boolean z6) {
        int h6;
        if (i6 < 0) {
            h6 = this.f3941a.c();
        } else {
            h6 = h(i6);
        }
        this.f3942b.e(h6, z6);
        if (z6) {
            l(view);
        }
        this.f3941a.k(view, h6, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(int i6) {
        int h6 = h(i6);
        this.f3942b.f(h6);
        this.f3941a.g(h6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View e(int i6) {
        int size = this.f3943c.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) this.f3943c.get(i7);
            RecyclerView.u f6 = this.f3941a.f(view);
            if (f6.getLayoutPosition() == i6 && !f6.isInvalid() && !f6.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View f(int i6) {
        return this.f3941a.a(h(i6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.f3941a.c() - this.f3943c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View i(int i6) {
        return this.f3941a.a(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j() {
        return this.f3941a.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(View view) {
        int e6 = this.f3941a.e(view);
        if (e6 >= 0) {
            this.f3942b.h(e6);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int m(View view) {
        int e6 = this.f3941a.e(view);
        if (e6 == -1 || this.f3942b.d(e6)) {
            return -1;
        }
        return e6 - this.f3942b.b(e6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n(View view) {
        return this.f3943c.contains(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o() {
        this.f3942b.g();
        for (int size = this.f3943c.size() - 1; size >= 0; size--) {
            this.f3941a.h((View) this.f3943c.get(size));
            this.f3943c.remove(size);
        }
        this.f3941a.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(View view) {
        int e6 = this.f3941a.e(view);
        if (e6 < 0) {
            return;
        }
        if (this.f3942b.f(e6)) {
            t(view);
        }
        this.f3941a.j(e6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(int i6) {
        int h6 = h(i6);
        View a7 = this.f3941a.a(h6);
        if (a7 == null) {
            return;
        }
        if (this.f3942b.f(h6)) {
            t(a7);
        }
        this.f3941a.j(h6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r(View view) {
        int e6 = this.f3941a.e(view);
        if (e6 == -1) {
            t(view);
            return true;
        }
        if (this.f3942b.d(e6)) {
            this.f3942b.f(e6);
            t(view);
            this.f3941a.j(e6);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(View view) {
        int e6 = this.f3941a.e(view);
        if (e6 >= 0) {
            if (this.f3942b.d(e6)) {
                this.f3942b.a(e6);
                t(view);
                return;
            } else {
                throw new RuntimeException("trying to unhide a view that was not hidden" + view);
            }
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
    }

    public String toString() {
        return this.f3942b.toString() + ", hidden list:" + this.f3943c.size();
    }
}
