package X;

/* JADX INFO: compiled from: AutoValue_DualOutConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y.e f9206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y.e f9207b;

    public a(Y.e eVar, Y.e eVar2) {
        if (eVar == null) {
            throw new NullPointerException("Null primaryOutConfig");
        }
        this.f9206a = eVar;
        if (eVar2 == null) {
            throw new NullPointerException("Null secondaryOutConfig");
        }
        this.f9207b = eVar2;
    }

    @Override // X.d
    public final Y.e a() {
        return this.f9206a;
    }

    @Override // X.d
    public final Y.e b() {
        return this.f9207b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f9206a.equals(dVar.a()) && this.f9207b.equals(dVar.b());
    }

    public final int hashCode() {
        return ((this.f9206a.hashCode() ^ 1000003) * 1000003) ^ this.f9207b.hashCode();
    }

    public final String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f9206a + ", secondaryOutConfig=" + this.f9207b + "}";
    }
}
