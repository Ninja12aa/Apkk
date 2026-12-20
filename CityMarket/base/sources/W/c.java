package W;

import java.util.List;

/* JADX INFO: compiled from: AutoValue_SurfaceProcessorNode_In.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends v.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f8624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Y.e> f8625b;

    public c(s sVar, List<Y.e> list) {
        if (sVar == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.f8624a = sVar;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f8625b = list;
    }

    @Override // W.v.b
    public final List<Y.e> a() {
        return this.f8625b;
    }

    @Override // W.v.b
    public final s b() {
        return this.f8624a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.b)) {
            return false;
        }
        v.b bVar = (v.b) obj;
        return this.f8624a.equals(bVar.b()) && this.f8625b.equals(bVar.a());
    }

    public final int hashCode() {
        return ((this.f8624a.hashCode() ^ 1000003) * 1000003) ^ this.f8625b.hashCode();
    }

    public final String toString() {
        return "In{surfaceEdge=" + this.f8624a + ", outConfigs=" + this.f8625b + "}";
    }
}
