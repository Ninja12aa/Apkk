package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class l extends CrashlyticsReport.e.d.a {

    /* renamed from: a, reason: collision with root package name */
    private final CrashlyticsReport.e.d.a.b f10789a;

    /* renamed from: b, reason: collision with root package name */
    private final q3.e f10790b;

    /* renamed from: c, reason: collision with root package name */
    private final q3.e f10791c;

    /* renamed from: d, reason: collision with root package name */
    private final Boolean f10792d;

    /* renamed from: e, reason: collision with root package name */
    private final int f10793e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.e.d.a.AbstractC0105a {

        /* renamed from: a, reason: collision with root package name */
        private CrashlyticsReport.e.d.a.b f10794a;

        /* renamed from: b, reason: collision with root package name */
        private q3.e f10795b;

        /* renamed from: c, reason: collision with root package name */
        private q3.e f10796c;

        /* renamed from: d, reason: collision with root package name */
        private Boolean f10797d;

        /* renamed from: e, reason: collision with root package name */
        private Integer f10798e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0105a
        public CrashlyticsReport.e.d.a a() {
            String str = "";
            if (this.f10794a == null) {
                str = " execution";
            }
            if (this.f10798e == null) {
                str = str + " uiOrientation";
            }
            if (str.isEmpty()) {
                return new l(this.f10794a, this.f10795b, this.f10796c, this.f10797d, this.f10798e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0105a
        public CrashlyticsReport.e.d.a.AbstractC0105a b(Boolean bool) {
            this.f10797d = bool;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0105a
        public CrashlyticsReport.e.d.a.AbstractC0105a c(q3.e eVar) {
            this.f10795b = eVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0105a
        public CrashlyticsReport.e.d.a.AbstractC0105a d(CrashlyticsReport.e.d.a.b bVar) {
            if (bVar != null) {
                this.f10794a = bVar;
                return this;
            }
            throw new NullPointerException("Null execution");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0105a
        public CrashlyticsReport.e.d.a.AbstractC0105a e(q3.e eVar) {
            this.f10796c = eVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0105a
        public CrashlyticsReport.e.d.a.AbstractC0105a f(int i6) {
            this.f10798e = Integer.valueOf(i6);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b() {
        }

        private b(CrashlyticsReport.e.d.a aVar) {
            this.f10794a = aVar.d();
            this.f10795b = aVar.c();
            this.f10796c = aVar.e();
            this.f10797d = aVar.b();
            this.f10798e = Integer.valueOf(aVar.f());
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public Boolean b() {
        return this.f10792d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public q3.e c() {
        return this.f10790b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public CrashlyticsReport.e.d.a.b d() {
        return this.f10789a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public q3.e e() {
        return this.f10791c;
    }

    public boolean equals(Object obj) {
        q3.e eVar;
        q3.e eVar2;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d.a) {
            CrashlyticsReport.e.d.a aVar = (CrashlyticsReport.e.d.a) obj;
            if (this.f10789a.equals(aVar.d()) && ((eVar = this.f10790b) != null ? eVar.equals(aVar.c()) : aVar.c() == null) && ((eVar2 = this.f10791c) != null ? eVar2.equals(aVar.e()) : aVar.e() == null) && ((bool = this.f10792d) != null ? bool.equals(aVar.b()) : aVar.b() == null) && this.f10793e == aVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public int f() {
        return this.f10793e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public CrashlyticsReport.e.d.a.AbstractC0105a g() {
        return new b(this);
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (this.f10789a.hashCode() ^ 1000003) * 1000003;
        q3.e eVar = this.f10790b;
        int i6 = 0;
        if (eVar == null) {
            hashCode = 0;
        } else {
            hashCode = eVar.hashCode();
        }
        int i7 = (hashCode3 ^ hashCode) * 1000003;
        q3.e eVar2 = this.f10791c;
        if (eVar2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = eVar2.hashCode();
        }
        int i8 = (i7 ^ hashCode2) * 1000003;
        Boolean bool = this.f10792d;
        if (bool != null) {
            i6 = bool.hashCode();
        }
        return ((i8 ^ i6) * 1000003) ^ this.f10793e;
    }

    public String toString() {
        return "Application{execution=" + this.f10789a + ", customAttributes=" + this.f10790b + ", internalKeys=" + this.f10791c + ", background=" + this.f10792d + ", uiOrientation=" + this.f10793e + "}";
    }

    private l(CrashlyticsReport.e.d.a.b bVar, q3.e eVar, q3.e eVar2, Boolean bool, int i6) {
        this.f10789a = bVar;
        this.f10790b = eVar;
        this.f10791c = eVar2;
        this.f10792d = bool;
        this.f10793e = i6;
    }
}
