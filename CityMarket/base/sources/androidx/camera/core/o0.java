package androidx.camera.core;

/* JADX INFO: compiled from: RetryPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public interface o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O.C.b f13899a = new O.C.b(6000);

    /* JADX INFO: compiled from: RetryPolicy.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o0 f13900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f13901b;

        public b(o0 o0Var) {
            this.f13900a = o0Var;
            this.f13901b = o0Var.a();
        }
    }

    /* JADX INFO: compiled from: RetryPolicy.java */
    public static final class c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f13902d = new c(false, 0);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f13903e = new c(true);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f13904f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f13905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f13906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f13907c;

        static {
            new c(true, 100L);
            f13904f = new c(false, 0L, true);
        }

        private c(boolean z10) {
            this(z10, 500L);
        }

        private c(boolean z10, long j10) {
            this(z10, j10, false);
        }

        private c(boolean z10, long j10, boolean z11) {
            this.f13906b = z10;
            this.f13905a = j10;
            if (z11) {
                D0.f.a("shouldRetry must be false when completeWithoutFailure is set to true", !z10);
            }
            this.f13907c = z11;
        }
    }

    static {
        new O.C(6000L);
    }

    default long a() {
        return 0L;
    }

    c b(O.B b10);
}
