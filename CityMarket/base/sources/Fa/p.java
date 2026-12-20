package Fa;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LogExportRetry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LFa/p;", "", "", "maxAttempts", "", "initialBackoffMillis", "maxBackoffMillis", "", "backoffMultiplier", "jitterFactor", "maxTotalBackoffMillis", "<init>", "(IJJDDJ)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f2283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f2284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2285f;

    public p() {
        this(0, 0L, 0L, 0.0d, 0.0d, 0L, 63, null);
    }

    public p(int i10, long j10, long j11, double d10, double d11, long j12) {
        this.f2280a = i10;
        this.f2281b = j10;
        this.f2282c = j11;
        this.f2283d = d10;
        this.f2284e = d11;
        this.f2285f = j12;
    }

    public /* synthetic */ p(int i10, long j10, long j11, double d10, double d11, long j12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 5 : i10, (i11 & 2) != 0 ? 1000L : j10, (i11 & 4) != 0 ? 5000L : j11, (i11 & 8) != 0 ? 1.6d : d10, (i11 & 16) != 0 ? 0.2d : d11, (i11 & 32) != 0 ? 15000L : j12);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f2280a == pVar.f2280a && this.f2281b == pVar.f2281b && this.f2282c == pVar.f2282c && Double.compare(this.f2283d, pVar.f2283d) == 0 && Double.compare(this.f2284e, pVar.f2284e) == 0 && this.f2285f == pVar.f2285f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2285f) + ((Double.hashCode(this.f2284e) + ((Double.hashCode(this.f2283d) + B.l.h(this.f2282c, B.l.h(this.f2281b, Integer.hashCode(this.f2280a) * 31, 31), 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "RetryPolicy(maxAttempts=" + this.f2280a + ", initialBackoffMillis=" + this.f2281b + ", maxBackoffMillis=" + this.f2282c + ", backoffMultiplier=" + this.f2283d + ", jitterFactor=" + this.f2284e + ", maxTotalBackoffMillis=" + this.f2285f + ')';
    }
}
