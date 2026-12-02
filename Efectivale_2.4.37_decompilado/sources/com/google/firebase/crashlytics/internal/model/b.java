package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class b extends CrashlyticsReport {

    /* renamed from: b, reason: collision with root package name */
    private final String f10683b;

    /* renamed from: c, reason: collision with root package name */
    private final String f10684c;

    /* renamed from: d, reason: collision with root package name */
    private final int f10685d;

    /* renamed from: e, reason: collision with root package name */
    private final String f10686e;

    /* renamed from: f, reason: collision with root package name */
    private final String f10687f;

    /* renamed from: g, reason: collision with root package name */
    private final String f10688g;

    /* renamed from: h, reason: collision with root package name */
    private final CrashlyticsReport.e f10689h;

    /* renamed from: i, reason: collision with root package name */
    private final CrashlyticsReport.d f10690i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.google.firebase.crashlytics.internal.model.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0119b extends CrashlyticsReport.b {

        /* renamed from: a, reason: collision with root package name */
        private String f10691a;

        /* renamed from: b, reason: collision with root package name */
        private String f10692b;

        /* renamed from: c, reason: collision with root package name */
        private Integer f10693c;

        /* renamed from: d, reason: collision with root package name */
        private String f10694d;

        /* renamed from: e, reason: collision with root package name */
        private String f10695e;

        /* renamed from: f, reason: collision with root package name */
        private String f10696f;

        /* renamed from: g, reason: collision with root package name */
        private CrashlyticsReport.e f10697g;

        /* renamed from: h, reason: collision with root package name */
        private CrashlyticsReport.d f10698h;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.b
        public CrashlyticsReport a() {
            String str = "";
            if (this.f10691a == null) {
                str = " sdkVersion";
            }
            if (this.f10692b == null) {
                str = str + " gmpAppId";
            }
            if (this.f10693c == null) {
                str = str + " platform";
            }
            if (this.f10694d == null) {
                str = str + " installationUuid";
            }
            if (this.f10695e == null) {
                str = str + " buildVersion";
            }
            if (this.f10696f == null) {
                str = str + " displayVersion";
            }
            if (str.isEmpty()) {
                return new b(this.f10691a, this.f10692b, this.f10693c.intValue(), this.f10694d, this.f10695e, this.f10696f, this.f10697g, this.f10698h);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.b
        public CrashlyticsReport.b b(String str) {
            if (str != null) {
                this.f10695e = str;
                return this;
            }
            throw new NullPointerException("Null buildVersion");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.b
        public CrashlyticsReport.b c(String str) {
            if (str != null) {
                this.f10696f = str;
                return this;
            }
            throw new NullPointerException("Null displayVersion");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.b
        public CrashlyticsReport.b d(String str) {
            if (str != null) {
                this.f10692b = str;
                return this;
            }
            throw new NullPointerException("Null gmpAppId");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.b
        public CrashlyticsReport.b e(String str) {
            if (str != null) {
                this.f10694d = str;
                return this;
            }
            throw new NullPointerException("Null installationUuid");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.b
        public CrashlyticsReport.b f(CrashlyticsReport.d dVar) {
            this.f10698h = dVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.b
        public CrashlyticsReport.b g(int i6) {
            this.f10693c = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.b
        public CrashlyticsReport.b h(String str) {
            if (str != null) {
                this.f10691a = str;
                return this;
            }
            throw new NullPointerException("Null sdkVersion");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.b
        public CrashlyticsReport.b i(CrashlyticsReport.e eVar) {
            this.f10697g = eVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0119b() {
        }

        private C0119b(CrashlyticsReport crashlyticsReport) {
            this.f10691a = crashlyticsReport.i();
            this.f10692b = crashlyticsReport.e();
            this.f10693c = Integer.valueOf(crashlyticsReport.h());
            this.f10694d = crashlyticsReport.f();
            this.f10695e = crashlyticsReport.c();
            this.f10696f = crashlyticsReport.d();
            this.f10697g = crashlyticsReport.j();
            this.f10698h = crashlyticsReport.g();
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String c() {
        return this.f10687f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String d() {
        return this.f10688g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String e() {
        return this.f10684c;
    }

    public boolean equals(Object obj) {
        CrashlyticsReport.e eVar;
        CrashlyticsReport.d dVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport) {
            CrashlyticsReport crashlyticsReport = (CrashlyticsReport) obj;
            if (this.f10683b.equals(crashlyticsReport.i()) && this.f10684c.equals(crashlyticsReport.e()) && this.f10685d == crashlyticsReport.h() && this.f10686e.equals(crashlyticsReport.f()) && this.f10687f.equals(crashlyticsReport.c()) && this.f10688g.equals(crashlyticsReport.d()) && ((eVar = this.f10689h) != null ? eVar.equals(crashlyticsReport.j()) : crashlyticsReport.j() == null) && ((dVar = this.f10690i) != null ? dVar.equals(crashlyticsReport.g()) : crashlyticsReport.g() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String f() {
        return this.f10686e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public CrashlyticsReport.d g() {
        return this.f10690i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public int h() {
        return this.f10685d;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (((((((((((this.f10683b.hashCode() ^ 1000003) * 1000003) ^ this.f10684c.hashCode()) * 1000003) ^ this.f10685d) * 1000003) ^ this.f10686e.hashCode()) * 1000003) ^ this.f10687f.hashCode()) * 1000003) ^ this.f10688g.hashCode()) * 1000003;
        CrashlyticsReport.e eVar = this.f10689h;
        int i6 = 0;
        if (eVar == null) {
            hashCode = 0;
        } else {
            hashCode = eVar.hashCode();
        }
        int i7 = (hashCode2 ^ hashCode) * 1000003;
        CrashlyticsReport.d dVar = this.f10690i;
        if (dVar != null) {
            i6 = dVar.hashCode();
        }
        return i7 ^ i6;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String i() {
        return this.f10683b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public CrashlyticsReport.e j() {
        return this.f10689h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    protected CrashlyticsReport.b k() {
        return new C0119b(this);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f10683b + ", gmpAppId=" + this.f10684c + ", platform=" + this.f10685d + ", installationUuid=" + this.f10686e + ", buildVersion=" + this.f10687f + ", displayVersion=" + this.f10688g + ", session=" + this.f10689h + ", ndkPayload=" + this.f10690i + "}";
    }

    private b(String str, String str2, int i6, String str3, String str4, String str5, CrashlyticsReport.e eVar, CrashlyticsReport.d dVar) {
        this.f10683b = str;
        this.f10684c = str2;
        this.f10685d = i6;
        this.f10686e = str3;
        this.f10687f = str4;
        this.f10688g = str5;
        this.f10689h = eVar;
        this.f10690i = dVar;
    }
}
