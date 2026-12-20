package c9;

import c9.d;

/* loaded from: classes3.dex */
public abstract class k extends f {

    public static abstract class a {
        a() {
        }

        public abstract k a();

        public abstract a b(long j10);

        abstract a c(long j10);

        public abstract a d(long j10);
    }

    public enum b {
        SENT,
        RECEIVED
    }

    k() {
    }

    public static a a(b bVar, long j10) {
        return new d.b().e((b) b9.b.b(bVar, "type")).c(j10).d(0L).b(0L);
    }

    public abstract long b();

    public abstract long c();

    public abstract b d();

    public abstract long e();
}
