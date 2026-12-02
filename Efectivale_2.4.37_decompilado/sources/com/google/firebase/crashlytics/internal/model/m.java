package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class m extends CrashlyticsReport.e.d.a.b {

    /* renamed from: a, reason: collision with root package name */
    private final q3.e f10799a;

    /* renamed from: b, reason: collision with root package name */
    private final CrashlyticsReport.e.d.a.b.c f10800b;

    /* renamed from: c, reason: collision with root package name */
    private final CrashlyticsReport.a f10801c;

    /* renamed from: d, reason: collision with root package name */
    private final CrashlyticsReport.e.d.a.b.AbstractC0110d f10802d;

    /* renamed from: e, reason: collision with root package name */
    private final q3.e f10803e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0108b {

        /* renamed from: a, reason: collision with root package name */
        private q3.e f10804a;

        /* renamed from: b, reason: collision with root package name */
        private CrashlyticsReport.e.d.a.b.c f10805b;

        /* renamed from: c, reason: collision with root package name */
        private CrashlyticsReport.a f10806c;

        /* renamed from: d, reason: collision with root package name */
        private CrashlyticsReport.e.d.a.b.AbstractC0110d f10807d;

        /* renamed from: e, reason: collision with root package name */
        private q3.e f10808e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0108b
        public CrashlyticsReport.e.d.a.b a() {
            String str = "";
            if (this.f10807d == null) {
                str = " signal";
            }
            if (this.f10808e == null) {
                str = str + " binaries";
            }
            if (str.isEmpty()) {
                return new m(this.f10804a, this.f10805b, this.f10806c, this.f10807d, this.f10808e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0108b
        public CrashlyticsReport.e.d.a.b.AbstractC0108b b(CrashlyticsReport.a aVar) {
            this.f10806c = aVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0108b
        public CrashlyticsReport.e.d.a.b.AbstractC0108b c(q3.e eVar) {
            if (eVar != null) {
                this.f10808e = eVar;
                return this;
            }
            throw new NullPointerException("Null binaries");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0108b
        public CrashlyticsReport.e.d.a.b.AbstractC0108b d(CrashlyticsReport.e.d.a.b.c cVar) {
            this.f10805b = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0108b
        public CrashlyticsReport.e.d.a.b.AbstractC0108b e(CrashlyticsReport.e.d.a.b.AbstractC0110d abstractC0110d) {
            if (abstractC0110d != null) {
                this.f10807d = abstractC0110d;
                return this;
            }
            throw new NullPointerException("Null signal");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0108b
        public CrashlyticsReport.e.d.a.b.AbstractC0108b f(q3.e eVar) {
            this.f10804a = eVar;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public CrashlyticsReport.a b() {
        return this.f10801c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public q3.e c() {
        return this.f10803e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public CrashlyticsReport.e.d.a.b.c d() {
        return this.f10800b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public CrashlyticsReport.e.d.a.b.AbstractC0110d e() {
        return this.f10802d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d.a.b) {
            CrashlyticsReport.e.d.a.b bVar = (CrashlyticsReport.e.d.a.b) obj;
            q3.e eVar = this.f10799a;
            if (eVar != null ? eVar.equals(bVar.f()) : bVar.f() == null) {
                CrashlyticsReport.e.d.a.b.c cVar = this.f10800b;
                if (cVar != null ? cVar.equals(bVar.d()) : bVar.d() == null) {
                    CrashlyticsReport.a aVar = this.f10801c;
                    if (aVar != null ? aVar.equals(bVar.b()) : bVar.b() == null) {
                        if (this.f10802d.equals(bVar.e()) && this.f10803e.equals(bVar.c())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public q3.e f() {
        return this.f10799a;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        q3.e eVar = this.f10799a;
        int i6 = 0;
        if (eVar == null) {
            hashCode = 0;
        } else {
            hashCode = eVar.hashCode();
        }
        int i7 = (hashCode ^ 1000003) * 1000003;
        CrashlyticsReport.e.d.a.b.c cVar = this.f10800b;
        if (cVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = cVar.hashCode();
        }
        int i8 = (i7 ^ hashCode2) * 1000003;
        CrashlyticsReport.a aVar = this.f10801c;
        if (aVar != null) {
            i6 = aVar.hashCode();
        }
        return ((((i8 ^ i6) * 1000003) ^ this.f10802d.hashCode()) * 1000003) ^ this.f10803e.hashCode();
    }

    public String toString() {
        return "Execution{threads=" + this.f10799a + ", exception=" + this.f10800b + ", appExitInfo=" + this.f10801c + ", signal=" + this.f10802d + ", binaries=" + this.f10803e + "}";
    }

    private m(q3.e eVar, CrashlyticsReport.e.d.a.b.c cVar, CrashlyticsReport.a aVar, CrashlyticsReport.e.d.a.b.AbstractC0110d abstractC0110d, q3.e eVar2) {
        this.f10799a = eVar;
        this.f10800b = cVar;
        this.f10801c = aVar;
        this.f10802d = abstractC0110d;
        this.f10803e = eVar2;
    }
}
