package com.medallia.digital.mobilesdk;

/* loaded from: classes3.dex */
final class i1 {

    /* renamed from: d, reason: collision with root package name */
    protected static final int f23608d = -1;

    /* renamed from: e, reason: collision with root package name */
    private static final long f23609e = 5000;

    /* renamed from: f, reason: collision with root package name */
    protected static final i1 f23610f = new b().a(Long.valueOf(f23609e)).a();

    /* renamed from: a, reason: collision with root package name */
    final long f23611a;

    /* renamed from: b, reason: collision with root package name */
    final c f23612b;

    /* renamed from: c, reason: collision with root package name */
    final boolean f23613c;

    protected static class b {

        /* renamed from: a, reason: collision with root package name */
        private long f23614a = i1.f23609e;

        /* renamed from: b, reason: collision with root package name */
        private c f23615b = c.TOP;

        /* renamed from: c, reason: collision with root package name */
        private boolean f23616c = false;

        protected b() {
        }

        protected b a(c cVar) {
            this.f23615b = cVar;
            return this;
        }

        protected b a(Long l10) {
            if (l10 != null) {
                this.f23614a = l10.longValue();
            }
            return this;
        }

        protected b a(boolean z10) {
            this.f23616c = z10;
            return this;
        }

        protected i1 a() {
            return new i1(this);
        }
    }

    enum c {
        TOP,
        BOTTOM;

        static c getPosition(String str) {
            if (str != null) {
                c cVar = BOTTOM;
                if (str.equalsIgnoreCase(cVar.toString())) {
                    return cVar;
                }
            }
            return TOP;
        }
    }

    private i1(b bVar) {
        this.f23611a = bVar.f23614a;
        this.f23612b = bVar.f23615b;
        this.f23613c = bVar.f23616c;
    }

    public String toString() {
        return "DefaultBannerConfigurations{durationInMilliseconds=" + this.f23611a + '}';
    }
}
