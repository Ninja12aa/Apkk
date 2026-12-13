package z0;

import v0.InterfaceC1339B;

/* loaded from: classes.dex */
public final class f implements InterfaceC1339B {

    /* renamed from: a, reason: collision with root package name */
    public final long f17911a;

    /* renamed from: b, reason: collision with root package name */
    public final long f17912b;

    /* renamed from: c, reason: collision with root package name */
    public final long f17913c;

    public f(long j9, long j10, long j11) {
        this.f17911a = j9;
        this.f17912b = j10;
        this.f17913c = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f17911a == fVar.f17911a && this.f17912b == fVar.f17912b && this.f17913c == fVar.f17913c;
    }

    public final int hashCode() {
        return E2.e.q(this.f17913c) + ((E2.e.q(this.f17912b) + ((E2.e.q(this.f17911a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.f17911a + ", modification time=" + this.f17912b + ", timescale=" + this.f17913c;
    }
}
