package Wc;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Timed.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f9175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f9177c;

    public b(T t10, long j10, TimeUnit timeUnit) {
        this.f9175a = t10;
        this.f9176b = j10;
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        this.f9177c = timeUnit;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return io.reactivex.internal.functions.a.a(this.f9175a, bVar.f9175a) && this.f9176b == bVar.f9176b && io.reactivex.internal.functions.a.a(this.f9177c, bVar.f9177c);
    }

    public final int hashCode() {
        T t10 = this.f9175a;
        int iHashCode = t10 != null ? t10.hashCode() : 0;
        long j10 = this.f9176b;
        return this.f9177c.hashCode() + (((iHashCode * 31) + ((int) (j10 ^ (j10 >>> 31)))) * 31);
    }

    public final String toString() {
        return "Timed[time=" + this.f9176b + ", unit=" + this.f9177c + ", value=" + this.f9175a + "]";
    }
}
