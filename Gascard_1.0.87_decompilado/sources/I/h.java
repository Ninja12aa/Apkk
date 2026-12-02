package I;

import B.RunnableC0004c;
import O2.M0;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.D;
import java.util.Iterator;
import java.util.Map;
import p.C1530b;
import p.C1534f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends D {

    /* renamed from: l, reason: collision with root package name */
    public C1534f f1443l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f1444m;

    /* renamed from: n, reason: collision with root package name */
    public final B1.a f1445n;

    /* renamed from: o, reason: collision with root package name */
    public B f1446o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f1447p;

    public h(Object obj) {
        B1.a aVar = new B1.a(3);
        this.f1443l = new C1534f();
        this.f1444m = obj;
        this.f1445n = aVar;
        this.f1447p = obj;
    }

    @Override // androidx.lifecycle.B
    public final Object d() {
        B b6 = this.f1446o;
        if (b6 == null) {
            return this.f1444m;
        }
        Object d6 = b6.d();
        this.f1445n.getClass();
        return d6;
    }

    @Override // androidx.lifecycle.B
    public final void g() {
        Iterator it = this.f1443l.iterator();
        while (true) {
            C1530b c1530b = (C1530b) it;
            if (c1530b.hasNext()) {
                C c6 = (C) ((Map.Entry) c1530b.next()).getValue();
                c6.f5989a.f(c6);
            } else {
                return;
            }
        }
    }

    @Override // androidx.lifecycle.B
    public final void h() {
        Iterator it = this.f1443l.iterator();
        while (true) {
            C1530b c1530b = (C1530b) it;
            if (c1530b.hasNext()) {
                C c6 = (C) ((Map.Entry) c1530b.next()).getValue();
                c6.f5989a.j(c6);
            } else {
                return;
            }
        }
    }

    public final void m(D d6) {
        C c6;
        G5.i.f("liveDataSource", d6);
        B b6 = this.f1446o;
        if (b6 != null && (c6 = (C) this.f1443l.e(b6)) != null) {
            c6.f5989a.j(c6);
        }
        this.f1446o = d6;
        M0.c(new RunnableC0004c(this, 9, d6));
    }
}
