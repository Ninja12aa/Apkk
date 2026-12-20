package X;

import W.s;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_DualSurfaceProcessorNode_In.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f9208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f9209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<d> f9210c;

    public b(s sVar, s sVar2, List<d> list) {
        if (sVar == null) {
            throw new NullPointerException("Null primarySurfaceEdge");
        }
        this.f9208a = sVar;
        if (sVar2 == null) {
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        this.f9209b = sVar2;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f9210c = list;
    }

    @Override // X.j.b
    public final List<d> a() {
        return this.f9210c;
    }

    @Override // X.j.b
    public final s b() {
        return this.f9208a;
    }

    @Override // X.j.b
    public final s c() {
        return this.f9209b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j.b)) {
            return false;
        }
        j.b bVar = (j.b) obj;
        return this.f9208a.equals(bVar.b()) && this.f9209b.equals(bVar.c()) && this.f9210c.equals(bVar.a());
    }

    public final int hashCode() {
        return ((((this.f9208a.hashCode() ^ 1000003) * 1000003) ^ this.f9209b.hashCode()) * 1000003) ^ this.f9210c.hashCode();
    }

    public final String toString() {
        return "In{primarySurfaceEdge=" + this.f9208a + ", secondarySurfaceEdge=" + this.f9209b + ", outConfigs=" + this.f9210c + "}";
    }
}
