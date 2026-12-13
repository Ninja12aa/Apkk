package y0;

import java.math.RoundingMode;

/* renamed from: y0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1526u {

    /* renamed from: a, reason: collision with root package name */
    public long f17727a;

    /* renamed from: b, reason: collision with root package name */
    public long f17728b;

    /* renamed from: c, reason: collision with root package name */
    public long f17729c;

    /* renamed from: d, reason: collision with root package name */
    public final ThreadLocal f17730d = new ThreadLocal();

    public C1526u(long j9) {
        f(j9);
    }

    public final synchronized long a(long j9) {
        if (j9 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!e()) {
                long j10 = this.f17727a;
                if (j10 == 9223372036854775806L) {
                    Long l = (Long) this.f17730d.get();
                    l.getClass();
                    j10 = l.longValue();
                }
                this.f17728b = j10 - j9;
                notifyAll();
            }
            this.f17729c = j9;
            return j9 + this.f17728b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long b(long j9) {
        if (j9 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j10 = this.f17729c;
            if (j10 != -9223372036854775807L) {
                String str = AbstractC1527v.f17731a;
                long U8 = AbstractC1527v.U(j10, 90000L, 1000000L, RoundingMode.DOWN);
                long j11 = (4294967296L + U8) / 8589934592L;
                long j12 = ((j11 - 1) * 8589934592L) + j9;
                long j13 = (j11 * 8589934592L) + j9;
                j9 = Math.abs(j12 - U8) < Math.abs(j13 - U8) ? j12 : j13;
            }
            long j14 = j9;
            String str2 = AbstractC1527v.f17731a;
            return a(AbstractC1527v.U(j14, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long c(long j9) {
        if (j9 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j10 = this.f17729c;
            if (j10 != -9223372036854775807L) {
                String str = AbstractC1527v.f17731a;
                long U8 = AbstractC1527v.U(j10, 90000L, 1000000L, RoundingMode.DOWN);
                long j11 = U8 / 8589934592L;
                long j12 = (j11 * 8589934592L) + j9;
                j9 = j12 >= U8 ? j12 : ((j11 + 1) * 8589934592L) + j9;
            }
            long j13 = j9;
            String str2 = AbstractC1527v.f17731a;
            return a(AbstractC1527v.U(j13, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long d() {
        long j9;
        j9 = this.f17727a;
        if (j9 == Long.MAX_VALUE || j9 == 9223372036854775806L) {
            j9 = -9223372036854775807L;
        }
        return j9;
    }

    public final synchronized boolean e() {
        return this.f17728b != -9223372036854775807L;
    }

    public final synchronized void f(long j9) {
        this.f17727a = j9;
        this.f17728b = j9 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f17729c = -9223372036854775807L;
    }

    public final synchronized void g(long j9, boolean z8) {
        try {
            AbstractC1506a.i(this.f17727a == 9223372036854775806L);
            if (e()) {
                return;
            }
            if (z8) {
                this.f17730d.set(Long.valueOf(j9));
            } else {
                while (!e()) {
                    wait();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
