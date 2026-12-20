package N;

import java.util.List;

/* JADX INFO: renamed from: N.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ProcessingNode_In.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0901g extends H.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.i<H.b> f4793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W.i<H.b> f4794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Integer> f4796d;

    public C0901g(W.i<H.b> iVar, W.i<H.b> iVar2, int i10, List<Integer> list) {
        if (iVar == null) {
            throw new NullPointerException("Null edge");
        }
        this.f4793a = iVar;
        if (iVar2 == null) {
            throw new NullPointerException("Null postviewEdge");
        }
        this.f4794b = iVar2;
        this.f4795c = i10;
        if (list == null) {
            throw new NullPointerException("Null outputFormats");
        }
        this.f4796d = list;
    }

    @Override // N.H.a
    public final W.i<H.b> a() {
        return this.f4793a;
    }

    @Override // N.H.a
    public final int b() {
        return this.f4795c;
    }

    @Override // N.H.a
    public final List<Integer> c() {
        return this.f4796d;
    }

    @Override // N.H.a
    public final W.i<H.b> d() {
        return this.f4794b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof H.a)) {
            return false;
        }
        H.a aVar = (H.a) obj;
        return this.f4793a.equals(aVar.a()) && this.f4794b.equals(aVar.d()) && this.f4795c == aVar.b() && this.f4796d.equals(aVar.c());
    }

    public final int hashCode() {
        return ((((((this.f4793a.hashCode() ^ 1000003) * 1000003) ^ this.f4794b.hashCode()) * 1000003) ^ this.f4795c) * 1000003) ^ this.f4796d.hashCode();
    }

    public final String toString() {
        return "In{edge=" + this.f4793a + ", postviewEdge=" + this.f4794b + ", inputFormat=" + this.f4795c + ", outputFormats=" + this.f4796d + "}";
    }
}
