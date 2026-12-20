package be;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
class q2 implements x2 {

    /* renamed from: a, reason: collision with root package name */
    private final a3 f5614a = new a(this);

    /* renamed from: b, reason: collision with root package name */
    private final d0 f5615b;

    private static class a implements a3 {

        /* renamed from: a, reason: collision with root package name */
        private final List f5616a = new LinkedList();

        /* renamed from: b, reason: collision with root package name */
        private final x2 f5617b;

        public a(x2 x2Var) {
            this.f5617b = x2Var;
        }

        @Override // be.a3
        public a3 G(String str) {
            return null;
        }

        @Override // be.a3
        public String b(String str) {
            return null;
        }

        @Override // be.a3
        public String d0(String str) {
            return null;
        }

        @Override // be.a3
        public m1 e() {
            return new m1(this.f5617b);
        }

        @Override // be.a3
        public i1 f() {
            return null;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f5616a.iterator();
        }

        @Override // be.a3
        public m1 n() {
            return new m1(this.f5617b);
        }
    }

    public q2(d0 d0Var) {
        this.f5615b = d0Var;
    }

    @Override // be.x2
    public e3 a() {
        return null;
    }

    @Override // be.x2, be.n2
    public boolean b() {
        return true;
    }

    @Override // be.x2
    public h2 c() {
        return new h2();
    }

    @Override // be.x2
    public i1 e() {
        return null;
    }

    @Override // be.x2
    public i1 f() {
        return null;
    }

    @Override // be.x2
    public boolean g() {
        return true;
    }

    @Override // be.x2
    public String getName() {
        return null;
    }

    @Override // be.x2
    public ae.m getOrder() {
        return null;
    }

    @Override // be.x2
    public Class getType() {
        return this.f5615b.getType();
    }

    @Override // be.x2
    public g1 h() {
        return null;
    }

    @Override // be.x2
    public a3 i() {
        return this.f5614a;
    }

    @Override // be.x2
    public boolean isEmpty() {
        return true;
    }

    @Override // be.x2
    public b1 j() {
        return null;
    }

    @Override // be.x2
    public b1 k() {
        return null;
    }

    @Override // be.x2
    public a0 l() {
        return null;
    }

    @Override // be.x2
    public h m(w wVar) {
        return new h(this, wVar);
    }

    @Override // be.x2
    public ae.r n() {
        return null;
    }

    @Override // be.x2
    public b1 o() {
        return null;
    }

    @Override // be.x2
    public b1 p() {
        return null;
    }

    @Override // be.x2
    public List q() {
        return new LinkedList();
    }

    @Override // be.x2
    public b1 r() {
        return null;
    }

    @Override // be.x2
    public b1 s() {
        return null;
    }
}
