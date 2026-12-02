package d1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class h extends n {

    /* renamed from: a, reason: collision with root package name */
    private final long f11527a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(long j6) {
        this.f11527a = j6;
    }

    @Override // d1.n
    public long c() {
        return this.f11527a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof n) && this.f11527a == ((n) obj).c()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j6 = this.f11527a;
        return ((int) (j6 ^ (j6 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f11527a + "}";
    }
}
