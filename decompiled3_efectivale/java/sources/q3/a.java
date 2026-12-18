package q3;

import q3.f;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class a extends f {

    /* renamed from: a, reason: collision with root package name */
    private final f.a f14383a;

    /* renamed from: b, reason: collision with root package name */
    private final f.c f14384b;

    /* renamed from: c, reason: collision with root package name */
    private final f.b f14385c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(f.a aVar, f.c cVar, f.b bVar) {
        if (aVar != null) {
            this.f14383a = aVar;
            if (cVar != null) {
                this.f14384b = cVar;
                if (bVar != null) {
                    this.f14385c = bVar;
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
        return this.f14383a;
    }

    @Override // q3.f
    public f.b c() {
        return this.f14385c;
    }

    @Override // q3.f
    public f.c d() {
        return this.f14384b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f14383a.equals(fVar.a()) && this.f14384b.equals(fVar.d()) && this.f14385c.equals(fVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f14383a.hashCode() ^ 1000003) * 1000003) ^ this.f14384b.hashCode()) * 1000003) ^ this.f14385c.hashCode();
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.f14383a + ", osData=" + this.f14384b + ", deviceData=" + this.f14385c + "}";
    }
}
