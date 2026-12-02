package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class h extends CrashlyticsReport.e.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f10749a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10750b;

    /* renamed from: c, reason: collision with root package name */
    private final String f10751c;

    /* renamed from: d, reason: collision with root package name */
    private final String f10752d;

    /* renamed from: e, reason: collision with root package name */
    private final String f10753e;

    /* renamed from: f, reason: collision with root package name */
    private final String f10754f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.e.a.AbstractC0104a {

        /* renamed from: a, reason: collision with root package name */
        private String f10755a;

        /* renamed from: b, reason: collision with root package name */
        private String f10756b;

        /* renamed from: c, reason: collision with root package name */
        private String f10757c;

        /* renamed from: d, reason: collision with root package name */
        private String f10758d;

        /* renamed from: e, reason: collision with root package name */
        private String f10759e;

        /* renamed from: f, reason: collision with root package name */
        private String f10760f;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.a.AbstractC0104a
        public CrashlyticsReport.e.a a() {
            String str = "";
            if (this.f10755a == null) {
                str = " identifier";
            }
            if (this.f10756b == null) {
                str = str + " version";
            }
            if (str.isEmpty()) {
                return new h(this.f10755a, this.f10756b, this.f10757c, null, this.f10758d, this.f10759e, this.f10760f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.a.AbstractC0104a
        public CrashlyticsReport.e.a.AbstractC0104a b(String str) {
            this.f10759e = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.a.AbstractC0104a
        public CrashlyticsReport.e.a.AbstractC0104a c(String str) {
            this.f10760f = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.a.AbstractC0104a
        public CrashlyticsReport.e.a.AbstractC0104a d(String str) {
            this.f10757c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.a.AbstractC0104a
        public CrashlyticsReport.e.a.AbstractC0104a e(String str) {
            if (str != null) {
                this.f10755a = str;
                return this;
            }
            throw new NullPointerException("Null identifier");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.a.AbstractC0104a
        public CrashlyticsReport.e.a.AbstractC0104a f(String str) {
            this.f10758d = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.a.AbstractC0104a
        public CrashlyticsReport.e.a.AbstractC0104a g(String str) {
            if (str != null) {
                this.f10756b = str;
                return this;
            }
            throw new NullPointerException("Null version");
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.a
    public String b() {
        return this.f10753e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.a
    public String c() {
        return this.f10754f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.a
    public String d() {
        return this.f10751c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.a
    public String e() {
        return this.f10749a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.a) {
            CrashlyticsReport.e.a aVar = (CrashlyticsReport.e.a) obj;
            if (this.f10749a.equals(aVar.e()) && this.f10750b.equals(aVar.h()) && ((str = this.f10751c) != null ? str.equals(aVar.d()) : aVar.d() == null)) {
                aVar.g();
                String str2 = this.f10752d;
                if (str2 != null ? str2.equals(aVar.f()) : aVar.f() == null) {
                    String str3 = this.f10753e;
                    if (str3 != null ? str3.equals(aVar.b()) : aVar.b() == null) {
                        String str4 = this.f10754f;
                        if (str4 != null ? str4.equals(aVar.c()) : aVar.c() == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.a
    public String f() {
        return this.f10752d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.a
    public CrashlyticsReport.e.a.b g() {
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.a
    public String h() {
        return this.f10750b;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = (((this.f10749a.hashCode() ^ 1000003) * 1000003) ^ this.f10750b.hashCode()) * 1000003;
        String str = this.f10751c;
        int i6 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i7 = (hashCode4 ^ hashCode) * (-721379959);
        String str2 = this.f10752d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i8 = (i7 ^ hashCode2) * 1000003;
        String str3 = this.f10753e;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i9 = (i8 ^ hashCode3) * 1000003;
        String str4 = this.f10754f;
        if (str4 != null) {
            i6 = str4.hashCode();
        }
        return i9 ^ i6;
    }

    public String toString() {
        return "Application{identifier=" + this.f10749a + ", version=" + this.f10750b + ", displayVersion=" + this.f10751c + ", organization=" + ((Object) null) + ", installationUuid=" + this.f10752d + ", developmentPlatform=" + this.f10753e + ", developmentPlatformVersion=" + this.f10754f + "}";
    }

    private h(String str, String str2, String str3, CrashlyticsReport.e.a.b bVar, String str4, String str5, String str6) {
        this.f10749a = str;
        this.f10750b = str2;
        this.f10751c = str3;
        this.f10752d = str4;
        this.f10753e = str5;
        this.f10754f = str6;
    }
}
