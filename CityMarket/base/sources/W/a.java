package W;

/* JADX INFO: compiled from: AutoValue_DefaultSurfaceProcessor_PendingSnapshot.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h0.b.a<Void> f8615c;

    public a(int i10, int i11, h0.b.a<Void> aVar) {
        this.f8613a = i10;
        this.f8614b = i11;
        if (aVar == null) {
            throw new NullPointerException("Null completer");
        }
        this.f8615c = aVar;
    }

    @Override // W.h.a
    public final h0.b.a<Void> a() {
        return this.f8615c;
    }

    @Override // W.h.a
    public final int b() {
        return this.f8613a;
    }

    @Override // W.h.a
    public final int c() {
        return this.f8614b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h.a)) {
            return false;
        }
        h.a aVar = (h.a) obj;
        return this.f8613a == aVar.b() && this.f8614b == aVar.c() && this.f8615c.equals(aVar.a());
    }

    public final int hashCode() {
        return ((((this.f8613a ^ 1000003) * 1000003) ^ this.f8614b) * 1000003) ^ this.f8615c.hashCode();
    }

    public final String toString() {
        return "PendingSnapshot{jpegQuality=" + this.f8613a + ", rotationDegrees=" + this.f8614b + ", completer=" + this.f8615c + "}";
    }
}
