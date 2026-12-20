package ld;

import ld.o;

/* loaded from: classes3.dex */
final class i extends o {

    /* renamed from: e, reason: collision with root package name */
    private final int f30625e;

    /* renamed from: f, reason: collision with root package name */
    private final int f30626f;

    /* renamed from: g, reason: collision with root package name */
    private final int f30627g;

    protected static class b extends o.a {

        /* renamed from: e, reason: collision with root package name */
        private int f30628e;

        /* renamed from: f, reason: collision with root package name */
        private int f30629f;

        /* renamed from: g, reason: collision with root package name */
        private int f30630g;

        protected b() {
            super(1);
            this.f30628e = 0;
            this.f30629f = 0;
            this.f30630g = 0;
        }

        protected o l() {
            return new i(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ld.o.a
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public b e() {
            return this;
        }

        protected b n(int i10) {
            this.f30628e = i10;
            return this;
        }

        protected b o(int i10) {
            this.f30629f = i10;
            return this;
        }

        protected b p(int i10) {
            this.f30630g = i10;
            return this;
        }
    }

    private i(b bVar) {
        super(bVar);
        this.f30625e = bVar.f30628e;
        this.f30626f = bVar.f30629f;
        this.f30627g = bVar.f30630g;
    }

    @Override // ld.o
    protected byte[] d() {
        byte[] d10 = super.d();
        xd.e.c(this.f30625e, d10, 16);
        xd.e.c(this.f30626f, d10, 20);
        xd.e.c(this.f30627g, d10, 24);
        return d10;
    }

    protected int e() {
        return this.f30625e;
    }

    protected int f() {
        return this.f30626f;
    }

    protected int g() {
        return this.f30627g;
    }
}
