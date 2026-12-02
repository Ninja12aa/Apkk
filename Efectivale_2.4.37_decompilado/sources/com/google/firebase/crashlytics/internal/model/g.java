package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class g extends CrashlyticsReport.e {

    /* renamed from: a, reason: collision with root package name */
    private final String f10727a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10728b;

    /* renamed from: c, reason: collision with root package name */
    private final long f10729c;

    /* renamed from: d, reason: collision with root package name */
    private final Long f10730d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f10731e;

    /* renamed from: f, reason: collision with root package name */
    private final CrashlyticsReport.e.a f10732f;

    /* renamed from: g, reason: collision with root package name */
    private final CrashlyticsReport.e.f f10733g;

    /* renamed from: h, reason: collision with root package name */
    private final CrashlyticsReport.e.AbstractC0117e f10734h;

    /* renamed from: i, reason: collision with root package name */
    private final CrashlyticsReport.e.c f10735i;

    /* renamed from: j, reason: collision with root package name */
    private final q3.e f10736j;

    /* renamed from: k, reason: collision with root package name */
    private final int f10737k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.e.b {

        /* renamed from: a, reason: collision with root package name */
        private String f10738a;

        /* renamed from: b, reason: collision with root package name */
        private String f10739b;

        /* renamed from: c, reason: collision with root package name */
        private Long f10740c;

        /* renamed from: d, reason: collision with root package name */
        private Long f10741d;

        /* renamed from: e, reason: collision with root package name */
        private Boolean f10742e;

        /* renamed from: f, reason: collision with root package name */
        private CrashlyticsReport.e.a f10743f;

        /* renamed from: g, reason: collision with root package name */
        private CrashlyticsReport.e.f f10744g;

        /* renamed from: h, reason: collision with root package name */
        private CrashlyticsReport.e.AbstractC0117e f10745h;

        /* renamed from: i, reason: collision with root package name */
        private CrashlyticsReport.e.c f10746i;

        /* renamed from: j, reason: collision with root package name */
        private q3.e f10747j;

        /* renamed from: k, reason: collision with root package name */
        private Integer f10748k;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
        public CrashlyticsReport.e a() {
            String str = "";
            if (this.f10738a == null) {
                str = " generator";
            }
            if (this.f10739b == null) {
                str = str + " identifier";
            }
            if (this.f10740c == null) {
                str = str + " startedAt";
            }
            if (this.f10742e == null) {
                str = str + " crashed";
            }
            if (this.f10743f == null) {
                str = str + " app";
            }
            if (this.f10748k == null) {
                str = str + " generatorType";
            }
            if (str.isEmpty()) {
                return new g(this.f10738a, this.f10739b, this.f10740c.longValue(), this.f10741d, this.f10742e.booleanValue(), this.f10743f, this.f10744g, this.f10745h, this.f10746i, this.f10747j, this.f10748k.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
        public CrashlyticsReport.e.b b(CrashlyticsReport.e.a aVar) {
            if (aVar != null) {
                this.f10743f = aVar;
                return this;
            }
            throw new NullPointerException("Null app");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
        public CrashlyticsReport.e.b c(boolean z6) {
            this.f10742e = Boolean.valueOf(z6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
        public CrashlyticsReport.e.b d(CrashlyticsReport.e.c cVar) {
            this.f10746i = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
        public CrashlyticsReport.e.b e(Long l6) {
            this.f10741d = l6;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
        public CrashlyticsReport.e.b f(q3.e eVar) {
            this.f10747j = eVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
        public CrashlyticsReport.e.b g(String str) {
            if (str != null) {
                this.f10738a = str;
                return this;
            }
            throw new NullPointerException("Null generator");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
        public CrashlyticsReport.e.b h(int i6) {
            this.f10748k = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
        public CrashlyticsReport.e.b i(String str) {
            if (str != null) {
                this.f10739b = str;
                return this;
            }
            throw new NullPointerException("Null identifier");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
        public CrashlyticsReport.e.b k(CrashlyticsReport.e.AbstractC0117e abstractC0117e) {
            this.f10745h = abstractC0117e;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
        public CrashlyticsReport.e.b l(long j6) {
            this.f10740c = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
        public CrashlyticsReport.e.b m(CrashlyticsReport.e.f fVar) {
            this.f10744g = fVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b() {
        }

        private b(CrashlyticsReport.e eVar) {
            this.f10738a = eVar.f();
            this.f10739b = eVar.h();
            this.f10740c = Long.valueOf(eVar.k());
            this.f10741d = eVar.d();
            this.f10742e = Boolean.valueOf(eVar.m());
            this.f10743f = eVar.b();
            this.f10744g = eVar.l();
            this.f10745h = eVar.j();
            this.f10746i = eVar.c();
            this.f10747j = eVar.e();
            this.f10748k = Integer.valueOf(eVar.g());
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e
    public CrashlyticsReport.e.a b() {
        return this.f10732f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e
    public CrashlyticsReport.e.c c() {
        return this.f10735i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e
    public Long d() {
        return this.f10730d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e
    public q3.e e() {
        return this.f10736j;
    }

    public boolean equals(Object obj) {
        Long l6;
        CrashlyticsReport.e.f fVar;
        CrashlyticsReport.e.AbstractC0117e abstractC0117e;
        CrashlyticsReport.e.c cVar;
        q3.e eVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e) {
            CrashlyticsReport.e eVar2 = (CrashlyticsReport.e) obj;
            if (this.f10727a.equals(eVar2.f()) && this.f10728b.equals(eVar2.h()) && this.f10729c == eVar2.k() && ((l6 = this.f10730d) != null ? l6.equals(eVar2.d()) : eVar2.d() == null) && this.f10731e == eVar2.m() && this.f10732f.equals(eVar2.b()) && ((fVar = this.f10733g) != null ? fVar.equals(eVar2.l()) : eVar2.l() == null) && ((abstractC0117e = this.f10734h) != null ? abstractC0117e.equals(eVar2.j()) : eVar2.j() == null) && ((cVar = this.f10735i) != null ? cVar.equals(eVar2.c()) : eVar2.c() == null) && ((eVar = this.f10736j) != null ? eVar.equals(eVar2.e()) : eVar2.e() == null) && this.f10737k == eVar2.g()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e
    public String f() {
        return this.f10727a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e
    public int g() {
        return this.f10737k;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e
    public String h() {
        return this.f10728b;
    }

    public int hashCode() {
        int hashCode;
        int i6;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5 = (((this.f10727a.hashCode() ^ 1000003) * 1000003) ^ this.f10728b.hashCode()) * 1000003;
        long j6 = this.f10729c;
        int i7 = (hashCode5 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        Long l6 = this.f10730d;
        int i8 = 0;
        if (l6 == null) {
            hashCode = 0;
        } else {
            hashCode = l6.hashCode();
        }
        int i9 = (i7 ^ hashCode) * 1000003;
        if (this.f10731e) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int hashCode6 = (((i9 ^ i6) * 1000003) ^ this.f10732f.hashCode()) * 1000003;
        CrashlyticsReport.e.f fVar = this.f10733g;
        if (fVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = fVar.hashCode();
        }
        int i10 = (hashCode6 ^ hashCode2) * 1000003;
        CrashlyticsReport.e.AbstractC0117e abstractC0117e = this.f10734h;
        if (abstractC0117e == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = abstractC0117e.hashCode();
        }
        int i11 = (i10 ^ hashCode3) * 1000003;
        CrashlyticsReport.e.c cVar = this.f10735i;
        if (cVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = cVar.hashCode();
        }
        int i12 = (i11 ^ hashCode4) * 1000003;
        q3.e eVar = this.f10736j;
        if (eVar != null) {
            i8 = eVar.hashCode();
        }
        return ((i12 ^ i8) * 1000003) ^ this.f10737k;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e
    public CrashlyticsReport.e.AbstractC0117e j() {
        return this.f10734h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e
    public long k() {
        return this.f10729c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e
    public CrashlyticsReport.e.f l() {
        return this.f10733g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e
    public boolean m() {
        return this.f10731e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e
    public CrashlyticsReport.e.b n() {
        return new b(this);
    }

    public String toString() {
        return "Session{generator=" + this.f10727a + ", identifier=" + this.f10728b + ", startedAt=" + this.f10729c + ", endedAt=" + this.f10730d + ", crashed=" + this.f10731e + ", app=" + this.f10732f + ", user=" + this.f10733g + ", os=" + this.f10734h + ", device=" + this.f10735i + ", events=" + this.f10736j + ", generatorType=" + this.f10737k + "}";
    }

    private g(String str, String str2, long j6, Long l6, boolean z6, CrashlyticsReport.e.a aVar, CrashlyticsReport.e.f fVar, CrashlyticsReport.e.AbstractC0117e abstractC0117e, CrashlyticsReport.e.c cVar, q3.e eVar, int i6) {
        this.f10727a = str;
        this.f10728b = str2;
        this.f10729c = j6;
        this.f10730d = l6;
        this.f10731e = z6;
        this.f10732f = aVar;
        this.f10733g = fVar;
        this.f10734h = abstractC0117e;
        this.f10735i = cVar;
        this.f10736j = eVar;
        this.f10737k = i6;
    }
}
