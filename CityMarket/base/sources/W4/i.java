package W4;

/* JADX INFO: compiled from: AutoValue_LogResponse.java */
/* JADX INFO: loaded from: classes.dex */
public final class i extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8892a;

    public i(long j10) {
        this.f8892a = j10;
    }

    @Override // W4.p
    public final long b() {
        return this.f8892a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof p) && this.f8892a == ((p) obj).b();
    }

    public final int hashCode() {
        long j10 = this.f8892a;
        return ((int) ((j10 >>> 32) ^ j10)) ^ 1000003;
    }

    public final String toString() {
        return android.support.v4.media.session.c.l(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.f8892a, "}");
    }
}
