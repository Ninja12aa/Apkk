package D;

import X2.AbstractC0329u;
import android.graphics.Rect;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class J0 implements C {

    /* renamed from: b, reason: collision with root package name */
    public final C f919b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f920c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f921d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public J0(C c6) {
        this(c6, (byte) 0);
        this.f920c = 0;
        this.f921d = c6;
    }

    @Override // D.C
    public final ListenableFuture a(int i5, int i6) {
        return this.f919b.a(i5, i6);
    }

    @Override // D.C
    public final S b() {
        return this.f919b.b();
    }

    @Override // D.C
    public final void c() {
        this.f919b.c();
    }

    @Override // D.C
    public ListenableFuture d(float f6) {
        switch (this.f920c) {
            case 0:
                return ((C) this.f921d).d(f6);
            default:
                return this.f919b.d(f6);
        }
    }

    @Override // D.C
    public ListenableFuture e(int i5) {
        switch (this.f920c) {
            case 0:
                return ((C) this.f921d).e(i5);
            default:
                return this.f919b.e(i5);
        }
    }

    @Override // D.C
    public final void f(S s6) {
        this.f919b.f(s6);
    }

    @Override // D.C
    public final void g() {
        this.f919b.g();
    }

    @Override // D.C
    public ListenableFuture h(B.G g2) {
        switch (this.f920c) {
            case 0:
                return ((C) this.f921d).h(g2);
            default:
                return this.f919b.h(g2);
        }
    }

    @Override // D.C
    public final void i(M0 m0) {
        this.f919b.i(m0);
    }

    @Override // D.C
    public final Rect j() {
        return this.f919b.j();
    }

    @Override // D.C
    public final void k(int i5) {
        this.f919b.k(i5);
    }

    @Override // D.C
    public final void l(I.j jVar) {
        this.f919b.l(jVar);
    }

    @Override // D.C
    public final void m() {
        this.f919b.m();
    }

    @Override // D.C
    public ListenableFuture n(ArrayList arrayList, int i5, int i6) {
        switch (this.f920c) {
            case 1:
                v0.e.b(arrayList.size() == 1, "Only support one capture config.");
                ListenableFuture a3 = this.f919b.a(i5, i6);
                H.d a6 = H.d.a(a3);
                H.h hVar = new H.h(a3, 2);
                G.b a7 = AbstractC0329u.a();
                a6.getClass();
                return H.l.b(Collections.singletonList(H.l.j(H.l.j(H.l.j(a6, hVar, a7), new A.f(9, this, arrayList), AbstractC0329u.a()), new H.h(a3, 3), AbstractC0329u.a())));
            default:
                return this.f919b.n(arrayList, i5, i6);
        }
    }

    @Override // D.C
    public ListenableFuture o(boolean z2) {
        switch (this.f920c) {
            case 0:
                return ((C) this.f921d).o(z2);
            default:
                return this.f919b.o(z2);
        }
    }

    public J0(C c6, byte b2) {
        this.f919b = c6;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public J0(C c6, B.J j) {
        this(c6, (byte) 0);
        this.f920c = 1;
        this.f921d = j;
    }
}
