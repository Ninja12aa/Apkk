package p069e5;

import X4.i;
import X4.n;

/* JADX INFO: compiled from: AutoValue_PersistedEvent.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f26699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f26700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f26701c;

    public b(long j10, n nVar, i iVar) {
        this.f26699a = j10;
        if (nVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f26700b = nVar;
        if (iVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f26701c = iVar;
    }

    @Override // p069e5.j
    public final i a() {
        return this.f26701c;
    }

    @Override // p069e5.j
    public final long b() {
        return this.f26699a;
    }

    @Override // p069e5.j
    public final n c() {
        return this.f26700b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f26699a == jVar.b() && this.f26700b.equals(jVar.c()) && this.f26701c.equals(jVar.a());
    }

    public final int hashCode() {
        long j10 = this.f26699a;
        return ((((((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * 1000003) ^ this.f26700b.hashCode()) * 1000003) ^ this.f26701c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f26699a + ", transportContext=" + this.f26700b + ", event=" + this.f26701c + "}";
    }
}
