package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class c extends CrashlyticsReport.a {

    /* renamed from: a, reason: collision with root package name */
    private final int f10699a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10700b;

    /* renamed from: c, reason: collision with root package name */
    private final int f10701c;

    /* renamed from: d, reason: collision with root package name */
    private final int f10702d;

    /* renamed from: e, reason: collision with root package name */
    private final long f10703e;

    /* renamed from: f, reason: collision with root package name */
    private final long f10704f;

    /* renamed from: g, reason: collision with root package name */
    private final long f10705g;

    /* renamed from: h, reason: collision with root package name */
    private final String f10706h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.a.AbstractC0103a {

        /* renamed from: a, reason: collision with root package name */
        private Integer f10707a;

        /* renamed from: b, reason: collision with root package name */
        private String f10708b;

        /* renamed from: c, reason: collision with root package name */
        private Integer f10709c;

        /* renamed from: d, reason: collision with root package name */
        private Integer f10710d;

        /* renamed from: e, reason: collision with root package name */
        private Long f10711e;

        /* renamed from: f, reason: collision with root package name */
        private Long f10712f;

        /* renamed from: g, reason: collision with root package name */
        private Long f10713g;

        /* renamed from: h, reason: collision with root package name */
        private String f10714h;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a.AbstractC0103a
        public CrashlyticsReport.a a() {
            String str = "";
            if (this.f10707a == null) {
                str = " pid";
            }
            if (this.f10708b == null) {
                str = str + " processName";
            }
            if (this.f10709c == null) {
                str = str + " reasonCode";
            }
            if (this.f10710d == null) {
                str = str + " importance";
            }
            if (this.f10711e == null) {
                str = str + " pss";
            }
            if (this.f10712f == null) {
                str = str + " rss";
            }
            if (this.f10713g == null) {
                str = str + " timestamp";
            }
            if (str.isEmpty()) {
                return new c(this.f10707a.intValue(), this.f10708b, this.f10709c.intValue(), this.f10710d.intValue(), this.f10711e.longValue(), this.f10712f.longValue(), this.f10713g.longValue(), this.f10714h);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a.AbstractC0103a
        public CrashlyticsReport.a.AbstractC0103a b(int i6) {
            this.f10710d = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a.AbstractC0103a
        public CrashlyticsReport.a.AbstractC0103a c(int i6) {
            this.f10707a = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a.AbstractC0103a
        public CrashlyticsReport.a.AbstractC0103a d(String str) {
            if (str != null) {
                this.f10708b = str;
                return this;
            }
            throw new NullPointerException("Null processName");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a.AbstractC0103a
        public CrashlyticsReport.a.AbstractC0103a e(long j6) {
            this.f10711e = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a.AbstractC0103a
        public CrashlyticsReport.a.AbstractC0103a f(int i6) {
            this.f10709c = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a.AbstractC0103a
        public CrashlyticsReport.a.AbstractC0103a g(long j6) {
            this.f10712f = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a.AbstractC0103a
        public CrashlyticsReport.a.AbstractC0103a h(long j6) {
            this.f10713g = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a.AbstractC0103a
        public CrashlyticsReport.a.AbstractC0103a i(String str) {
            this.f10714h = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    public int b() {
        return this.f10702d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    public int c() {
        return this.f10699a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    public String d() {
        return this.f10700b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    public long e() {
        return this.f10703e;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.a) {
            CrashlyticsReport.a aVar = (CrashlyticsReport.a) obj;
            if (this.f10699a == aVar.c() && this.f10700b.equals(aVar.d()) && this.f10701c == aVar.f() && this.f10702d == aVar.b() && this.f10703e == aVar.e() && this.f10704f == aVar.g() && this.f10705g == aVar.h() && ((str = this.f10706h) != null ? str.equals(aVar.i()) : aVar.i() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    public int f() {
        return this.f10701c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    public long g() {
        return this.f10704f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    public long h() {
        return this.f10705g;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (((((((this.f10699a ^ 1000003) * 1000003) ^ this.f10700b.hashCode()) * 1000003) ^ this.f10701c) * 1000003) ^ this.f10702d) * 1000003;
        long j6 = this.f10703e;
        int i6 = (hashCode2 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        long j7 = this.f10704f;
        int i7 = (i6 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003;
        long j8 = this.f10705g;
        int i8 = (i7 ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003;
        String str = this.f10706h;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return i8 ^ hashCode;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    public String i() {
        return this.f10706h;
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.f10699a + ", processName=" + this.f10700b + ", reasonCode=" + this.f10701c + ", importance=" + this.f10702d + ", pss=" + this.f10703e + ", rss=" + this.f10704f + ", timestamp=" + this.f10705g + ", traceFile=" + this.f10706h + "}";
    }

    private c(int i6, String str, int i7, int i8, long j6, long j7, long j8, String str2) {
        this.f10699a = i6;
        this.f10700b = str;
        this.f10701c = i7;
        this.f10702d = i8;
        this.f10703e = j6;
        this.f10704f = j7;
        this.f10705g = j8;
        this.f10706h = str2;
    }
}
