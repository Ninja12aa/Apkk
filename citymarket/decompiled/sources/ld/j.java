package ld;

import ld.o;

/* loaded from: classes3.dex */
final class j extends o {

    /* renamed from: e, reason: collision with root package name */
    private final int f30631e;

    /* renamed from: f, reason: collision with root package name */
    private final int f30632f;

    /* renamed from: g, reason: collision with root package name */
    private final int f30633g;

    protected static class b extends o.a {

        /* renamed from: e, reason: collision with root package name */
        private int f30634e;

        /* renamed from: f, reason: collision with root package name */
        private int f30635f;

        /* renamed from: g, reason: collision with root package name */
        private int f30636g;

        protected b() {
            super(0);
            this.f30634e = 0;
            this.f30635f = 0;
            this.f30636g = 0;
        }

        protected o l() {
            return new j(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ld.o.a
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public b e() {
            return this;
        }

        protected b n(int i10) {
            this.f30635f = i10;
            return this;
        }

        protected b o(int i10) {
            this.f30636g = i10;
            return this;
        }

        protected b p(int i10) {
            this.f30634e = i10;
            return this;
        }
    }

    private j(b bVar) {
        super(bVar);
        this.f30631e = bVar.f30634e;
        this.f30632f = bVar.f30635f;
        this.f30633g = bVar.f30636g;
    }

    @Override // ld.o
    protected byte[] d() {
        byte[] d10 = super.d();
        xd.e.c(this.f30631e, d10, 16);
        xd.e.c(this.f30632f, d10, 20);
        xd.e.c(this.f30633g, d10, 24);
        return d10;
    }

    protected int e() {
        return this.f30632f;
    }

    protected int f() {
        return this.f30633g;
    }

    protected int g() {
        return this.f30631e;
    }
}
