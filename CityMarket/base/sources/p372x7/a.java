package p372x7;

/* JADX INFO: compiled from: AutoValue_StaticSessionData.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e.a f37380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e.c f37381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e.b f37382c;

    public a(e.a aVar, e.c cVar, e.b bVar) {
        if (aVar == null) {
            throw new NullPointerException("Null appData");
        }
        this.f37380a = aVar;
        if (cVar == null) {
            throw new NullPointerException("Null osData");
        }
        this.f37381b = cVar;
        if (bVar == null) {
            throw new NullPointerException("Null deviceData");
        }
        this.f37382c = bVar;
    }

    @Override // p372x7.e
    public final e.a a() {
        return this.f37380a;
    }

    @Override // p372x7.e
    public final e.b b() {
        return this.f37382c;
    }

    @Override // p372x7.e
    public final e.c c() {
        return this.f37381b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f37380a.equals(eVar.a()) && this.f37381b.equals(eVar.c()) && this.f37382c.equals(eVar.b());
    }

    public final int hashCode() {
        return ((((this.f37380a.hashCode() ^ 1000003) * 1000003) ^ this.f37381b.hashCode()) * 1000003) ^ this.f37382c.hashCode();
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.f37380a + ", osData=" + this.f37381b + ", deviceData=" + this.f37382c + "}";
    }
}
