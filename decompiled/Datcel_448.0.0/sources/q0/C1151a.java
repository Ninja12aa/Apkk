package q0;

import D2.p;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC0408t;
import s3.d;

/* renamed from: q0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1151a extends B {
    public final d l;
    public InterfaceC0408t m;

    /* renamed from: n, reason: collision with root package name */
    public p f15421n;

    public C1151a(d dVar) {
        this.l = dVar;
        if (dVar.f16001a != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        dVar.f16001a = this;
    }

    @Override // androidx.lifecycle.A
    public final void f() {
        d dVar = this.l;
        dVar.f16002b = true;
        dVar.f16004d = false;
        dVar.f16003c = false;
        dVar.f16009i.drainPermits();
        dVar.c();
    }

    @Override // androidx.lifecycle.A
    public final void g() {
        this.l.f16002b = false;
    }

    @Override // androidx.lifecycle.A
    public final void i(C c3) {
        super.i(c3);
        this.m = null;
        this.f15421n = null;
    }

    public final void k() {
        InterfaceC0408t interfaceC0408t = this.m;
        p pVar = this.f15421n;
        if (interfaceC0408t == null || pVar == null) {
            return;
        }
        super.i(pVar);
        d(interfaceC0408t, pVar);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.l.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
