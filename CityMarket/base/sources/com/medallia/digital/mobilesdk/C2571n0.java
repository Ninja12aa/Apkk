package com.medallia.digital.mobilesdk;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2571n0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final int f25119d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f25120e = 5000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final C2571n0 f25121f = new a().a(Long.valueOf(f25120e)).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f25122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f25123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f25124c;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n0$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f25125a = C2571n0.f25120e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f25126b = b.TOP;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f25127c = false;

        public a a(b bVar) {
            this.f25126b = bVar;
            return this;
        }

        public a a(Long l9) {
            if (l9 != null) {
                this.f25125a = l9.longValue();
            }
            return this;
        }

        public a a(boolean z10) {
            this.f25127c = z10;
            return this;
        }

        public C2571n0 a() {
            return new C2571n0(this, 0);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n0$b */
    public enum b {
        TOP,
        BOTTOM;

        public static b getPosition(String str) {
            if (str != null) {
                b bVar = BOTTOM;
                if (str.equalsIgnoreCase(bVar.toString())) {
                    return bVar;
                }
            }
            return TOP;
        }
    }

    private C2571n0(a aVar) {
        this.f25122a = aVar.f25125a;
        this.f25123b = aVar.f25126b;
        this.f25124c = aVar.f25127c;
    }

    public /* synthetic */ C2571n0(a aVar, int i10) {
        this(aVar);
    }

    public String toString() {
        return "DefaultBannerConfigurations{durationInMilliseconds=" + this.f25122a + '}';
    }
}
