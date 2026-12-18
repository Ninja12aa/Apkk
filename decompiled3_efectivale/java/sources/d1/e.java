package d1;

import d1.k;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class e extends k {

    /* renamed from: a, reason: collision with root package name */
    private final k.b f11492a;

    /* renamed from: b, reason: collision with root package name */
    private final d1.a f11493b;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    static final class b extends k.a {

        /* renamed from: a, reason: collision with root package name */
        private k.b f11494a;

        /* renamed from: b, reason: collision with root package name */
        private d1.a f11495b;

        @Override // d1.k.a
        public k a() {
            return new e(this.f11494a, this.f11495b);
        }

        @Override // d1.k.a
        public k.a b(d1.a aVar) {
            this.f11495b = aVar;
            return this;
        }

        @Override // d1.k.a
        public k.a c(k.b bVar) {
            this.f11494a = bVar;
            return this;
        }
    }

    @Override // d1.k
    public d1.a b() {
        return this.f11493b;
    }

    @Override // d1.k
    public k.b c() {
        return this.f11492a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            k.b bVar = this.f11492a;
            if (bVar != null ? bVar.equals(kVar.c()) : kVar.c() == null) {
                d1.a aVar = this.f11493b;
                if (aVar != null ? aVar.equals(kVar.b()) : kVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        k.b bVar = this.f11492a;
        int i6 = 0;
        if (bVar == null) {
            hashCode = 0;
        } else {
            hashCode = bVar.hashCode();
        }
        int i7 = (hashCode ^ 1000003) * 1000003;
        d1.a aVar = this.f11493b;
        if (aVar != null) {
            i6 = aVar.hashCode();
        }
        return i7 ^ i6;
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f11492a + ", androidClientInfo=" + this.f11493b + "}";
    }

    private e(k.b bVar, d1.a aVar) {
        this.f11492a = bVar;
        this.f11493b = aVar;
    }
}
