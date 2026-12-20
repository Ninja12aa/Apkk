package ld;

import ld.o;

/* loaded from: classes3.dex */
final class g extends o {

    /* renamed from: e, reason: collision with root package name */
    private final int f30618e;

    /* renamed from: f, reason: collision with root package name */
    private final int f30619f;

    /* renamed from: g, reason: collision with root package name */
    private final int f30620g;

    protected static class b extends o.a {

        /* renamed from: e, reason: collision with root package name */
        private int f30621e;

        /* renamed from: f, reason: collision with root package name */
        private int f30622f;

        protected b() {
            super(2);
            this.f30621e = 0;
            this.f30622f = 0;
        }

        protected o k() {
            return new g(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ld.o.a
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public b e() {
            return this;
        }

        protected b m(int i10) {
            this.f30621e = i10;
            return this;
        }

        protected b n(int i10) {
            this.f30622f = i10;
            return this;
        }
    }

    private g(b bVar) {
        super(bVar);
        this.f30618e = 0;
        this.f30619f = bVar.f30621e;
        this.f30620g = bVar.f30622f;
    }

    @Override // ld.o
    protected byte[] d() {
        byte[] d10 = super.d();
        xd.e.c(this.f30618e, d10, 16);
        xd.e.c(this.f30619f, d10, 20);
        xd.e.c(this.f30620g, d10, 24);
        return d10;
    }

    protected int e() {
        return this.f30619f;
    }

    protected int f() {
        return this.f30620g;
    }
}
