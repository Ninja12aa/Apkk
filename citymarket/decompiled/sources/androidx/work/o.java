package androidx.work;

/* loaded from: classes.dex */
public interface o {

    /* renamed from: a, reason: collision with root package name */
    public static final b.c f5194a;

    /* renamed from: b, reason: collision with root package name */
    public static final b.C0090b f5195b;

    public static abstract class b {

        public static final class a extends b {

            /* renamed from: a, reason: collision with root package name */
            private final Throwable f5196a;

            public a(Throwable th) {
                this.f5196a = th;
            }

            public Throwable a() {
                return this.f5196a;
            }

            public String toString() {
                return String.format("FAILURE (%s)", this.f5196a.getMessage());
            }
        }

        /* renamed from: androidx.work.o$b$b, reason: collision with other inner class name */
        public static final class C0090b extends b {
            private C0090b() {
            }

            public String toString() {
                return "IN_PROGRESS";
            }
        }

        public static final class c extends b {
            private c() {
            }

            public String toString() {
                return "SUCCESS";
            }
        }

        b() {
        }
    }

    static {
        f5194a = new b.c();
        f5195b = new b.C0090b();
    }
}
