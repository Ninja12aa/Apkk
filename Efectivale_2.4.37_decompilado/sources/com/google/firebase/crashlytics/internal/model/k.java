package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class k extends CrashlyticsReport.e.d {

    /* renamed from: a, reason: collision with root package name */
    private final long f10779a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10780b;

    /* renamed from: c, reason: collision with root package name */
    private final CrashlyticsReport.e.d.a f10781c;

    /* renamed from: d, reason: collision with root package name */
    private final CrashlyticsReport.e.d.c f10782d;

    /* renamed from: e, reason: collision with root package name */
    private final CrashlyticsReport.e.d.AbstractC0116d f10783e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.e.d.b {

        /* renamed from: a, reason: collision with root package name */
        private Long f10784a;

        /* renamed from: b, reason: collision with root package name */
        private String f10785b;

        /* renamed from: c, reason: collision with root package name */
        private CrashlyticsReport.e.d.a f10786c;

        /* renamed from: d, reason: collision with root package name */
        private CrashlyticsReport.e.d.c f10787d;

        /* renamed from: e, reason: collision with root package name */
        private CrashlyticsReport.e.d.AbstractC0116d f10788e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.b
        public CrashlyticsReport.e.d a() {
            String str = "";
            if (this.f10784a == null) {
                str = " timestamp";
            }
            if (this.f10785b == null) {
                str = str + " type";
            }
            if (this.f10786c == null) {
                str = str + " app";
            }
            if (this.f10787d == null) {
                str = str + " device";
            }
            if (str.isEmpty()) {
                return new k(this.f10784a.longValue(), this.f10785b, this.f10786c, this.f10787d, this.f10788e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.b
        public CrashlyticsReport.e.d.b b(CrashlyticsReport.e.d.a aVar) {
            if (aVar != null) {
                this.f10786c = aVar;
                return this;
            }
            throw new NullPointerException("Null app");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.b
        public CrashlyticsReport.e.d.b c(CrashlyticsReport.e.d.c cVar) {
            if (cVar != null) {
                this.f10787d = cVar;
                return this;
            }
            throw new NullPointerException("Null device");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.b
        public CrashlyticsReport.e.d.b d(CrashlyticsReport.e.d.AbstractC0116d abstractC0116d) {
            this.f10788e = abstractC0116d;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.b
        public CrashlyticsReport.e.d.b e(long j6) {
            this.f10784a = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.b
        public CrashlyticsReport.e.d.b f(String str) {
            if (str != null) {
                this.f10785b = str;
                return this;
            }
            throw new NullPointerException("Null type");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b() {
        }

        private b(CrashlyticsReport.e.d dVar) {
            this.f10784a = Long.valueOf(dVar.e());
            this.f10785b = dVar.f();
            this.f10786c = dVar.b();
            this.f10787d = dVar.c();
            this.f10788e = dVar.d();
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d
    public CrashlyticsReport.e.d.a b() {
        return this.f10781c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d
    public CrashlyticsReport.e.d.c c() {
        return this.f10782d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d
    public CrashlyticsReport.e.d.AbstractC0116d d() {
        return this.f10783e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d
    public long e() {
        return this.f10779a;
    }

    public boolean equals(Object obj) {
        CrashlyticsReport.e.d.AbstractC0116d abstractC0116d;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d) {
            CrashlyticsReport.e.d dVar = (CrashlyticsReport.e.d) obj;
            if (this.f10779a == dVar.e() && this.f10780b.equals(dVar.f()) && this.f10781c.equals(dVar.b()) && this.f10782d.equals(dVar.c()) && ((abstractC0116d = this.f10783e) != null ? abstractC0116d.equals(dVar.d()) : dVar.d() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d
    public String f() {
        return this.f10780b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d
    public CrashlyticsReport.e.d.b g() {
        return new b(this);
    }

    public int hashCode() {
        int hashCode;
        long j6 = this.f10779a;
        int hashCode2 = (((((((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ this.f10780b.hashCode()) * 1000003) ^ this.f10781c.hashCode()) * 1000003) ^ this.f10782d.hashCode()) * 1000003;
        CrashlyticsReport.e.d.AbstractC0116d abstractC0116d = this.f10783e;
        if (abstractC0116d == null) {
            hashCode = 0;
        } else {
            hashCode = abstractC0116d.hashCode();
        }
        return hashCode2 ^ hashCode;
    }

    public String toString() {
        return "Event{timestamp=" + this.f10779a + ", type=" + this.f10780b + ", app=" + this.f10781c + ", device=" + this.f10782d + ", log=" + this.f10783e + "}";
    }

    private k(long j6, String str, CrashlyticsReport.e.d.a aVar, CrashlyticsReport.e.d.c cVar, CrashlyticsReport.e.d.AbstractC0116d abstractC0116d) {
        this.f10779a = j6;
        this.f10780b = str;
        this.f10781c = aVar;
        this.f10782d = cVar;
        this.f10783e = abstractC0116d;
    }
}
