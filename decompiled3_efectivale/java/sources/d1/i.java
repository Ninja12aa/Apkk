package d1;

import d1.o;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class i extends o {

    /* renamed from: a, reason: collision with root package name */
    private final o.c f11525a;

    /* renamed from: b, reason: collision with root package name */
    private final o.b f11526b;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    static final class b extends o.a {

        /* renamed from: a, reason: collision with root package name */
        private o.c f11527a;

        /* renamed from: b, reason: collision with root package name */
        private o.b f11528b;

        @Override // d1.o.a
        public o a() {
            return new i(this.f11527a, this.f11528b);
        }

        @Override // d1.o.a
        public o.a b(o.b bVar) {
            this.f11528b = bVar;
            return this;
        }

        @Override // d1.o.a
        public o.a c(o.c cVar) {
            this.f11527a = cVar;
            return this;
        }
    }

    @Override // d1.o
    public o.b b() {
        return this.f11526b;
    }

    @Override // d1.o
    public o.c c() {
        return this.f11525a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            o.c cVar = this.f11525a;
            if (cVar != null ? cVar.equals(oVar.c()) : oVar.c() == null) {
                o.b bVar = this.f11526b;
                if (bVar != null ? bVar.equals(oVar.b()) : oVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        o.c cVar = this.f11525a;
        int i6 = 0;
        if (cVar == null) {
            hashCode = 0;
        } else {
            hashCode = cVar.hashCode();
        }
        int i7 = (hashCode ^ 1000003) * 1000003;
        o.b bVar = this.f11526b;
        if (bVar != null) {
            i6 = bVar.hashCode();
        }
        return i7 ^ i6;
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f11525a + ", mobileSubtype=" + this.f11526b + "}";
    }

    private i(o.c cVar, o.b bVar) {
        this.f11525a = cVar;
        this.f11526b = bVar;
    }
}
