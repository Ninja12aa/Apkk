package d1;

import d1.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class e extends k {

    /* renamed from: a, reason: collision with root package name */
    private final k.b f11495a;

    /* renamed from: b, reason: collision with root package name */
    private final d1.a f11496b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class b extends k.a {

        /* renamed from: a, reason: collision with root package name */
        private k.b f11497a;

        /* renamed from: b, reason: collision with root package name */
        private d1.a f11498b;

        @Override // d1.k.a
        public k a() {
            return new e(this.f11497a, this.f11498b);
        }

        @Override // d1.k.a
        public k.a b(d1.a aVar) {
            this.f11498b = aVar;
            return this;
        }

        @Override // d1.k.a
        public k.a c(k.b bVar) {
            this.f11497a = bVar;
            return this;
        }
    }

    @Override // d1.k
    public d1.a b() {
        return this.f11496b;
    }

    @Override // d1.k
    public k.b c() {
        return this.f11495a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            k.b bVar = this.f11495a;
            if (bVar != null ? bVar.equals(kVar.c()) : kVar.c() == null) {
                d1.a aVar = this.f11496b;
                if (aVar != null ? aVar.equals(kVar.b()) : kVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        k.b bVar = this.f11495a;
        int i6 = 0;
        if (bVar == null) {
            hashCode = 0;
        } else {
            hashCode = bVar.hashCode();
        }
        int i7 = (hashCode ^ 1000003) * 1000003;
        d1.a aVar = this.f11496b;
        if (aVar != null) {
            i6 = aVar.hashCode();
        }
        return i7 ^ i6;
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f11495a + ", androidClientInfo=" + this.f11496b + "}";
    }

    private e(k.b bVar, d1.a aVar) {
        this.f11495a = bVar;
        this.f11496b = aVar;
    }
}
