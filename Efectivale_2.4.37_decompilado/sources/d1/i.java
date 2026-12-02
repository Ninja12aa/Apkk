package d1;

import d1.o;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class i extends o {

    /* renamed from: a, reason: collision with root package name */
    private final o.c f11528a;

    /* renamed from: b, reason: collision with root package name */
    private final o.b f11529b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class b extends o.a {

        /* renamed from: a, reason: collision with root package name */
        private o.c f11530a;

        /* renamed from: b, reason: collision with root package name */
        private o.b f11531b;

        @Override // d1.o.a
        public o a() {
            return new i(this.f11530a, this.f11531b);
        }

        @Override // d1.o.a
        public o.a b(o.b bVar) {
            this.f11531b = bVar;
            return this;
        }

        @Override // d1.o.a
        public o.a c(o.c cVar) {
            this.f11530a = cVar;
            return this;
        }
    }

    @Override // d1.o
    public o.b b() {
        return this.f11529b;
    }

    @Override // d1.o
    public o.c c() {
        return this.f11528a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            o.c cVar = this.f11528a;
            if (cVar != null ? cVar.equals(oVar.c()) : oVar.c() == null) {
                o.b bVar = this.f11529b;
                if (bVar != null ? bVar.equals(oVar.b()) : oVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        o.c cVar = this.f11528a;
        int i6 = 0;
        if (cVar == null) {
            hashCode = 0;
        } else {
            hashCode = cVar.hashCode();
        }
        int i7 = (hashCode ^ 1000003) * 1000003;
        o.b bVar = this.f11529b;
        if (bVar != null) {
            i6 = bVar.hashCode();
        }
        return i7 ^ i6;
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f11528a + ", mobileSubtype=" + this.f11529b + "}";
    }

    private i(o.c cVar, o.b bVar) {
        this.f11528a = cVar;
        this.f11529b = bVar;
    }
}
