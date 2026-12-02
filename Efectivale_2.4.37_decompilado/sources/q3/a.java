package q3;

import q3.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a extends f {

    /* renamed from: a, reason: collision with root package name */
    private final f.a f14386a;

    /* renamed from: b, reason: collision with root package name */
    private final f.c f14387b;

    /* renamed from: c, reason: collision with root package name */
    private final f.b f14388c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(f.a aVar, f.c cVar, f.b bVar) {
        if (aVar != null) {
            this.f14386a = aVar;
            if (cVar != null) {
                this.f14387b = cVar;
                if (bVar != null) {
                    this.f14388c = bVar;
                    return;
                }
                throw new NullPointerException("Null deviceData");
            }
            throw new NullPointerException("Null osData");
        }
        throw new NullPointerException("Null appData");
    }

    @Override // q3.f
    public f.a a() {
        return this.f14386a;
    }

    @Override // q3.f
    public f.b c() {
        return this.f14388c;
    }

    @Override // q3.f
    public f.c d() {
        return this.f14387b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f14386a.equals(fVar.a()) && this.f14387b.equals(fVar.d()) && this.f14388c.equals(fVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f14386a.hashCode() ^ 1000003) * 1000003) ^ this.f14387b.hashCode()) * 1000003) ^ this.f14388c.hashCode();
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.f14386a + ", osData=" + this.f14387b + ", deviceData=" + this.f14388c + "}";
    }
}
