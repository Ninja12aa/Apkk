package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class p extends CrashlyticsReport.e.d.a.b.AbstractC0110d {

    /* renamed from: a, reason: collision with root package name */
    private final String f10827a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10828b;

    /* renamed from: c, reason: collision with root package name */
    private final long f10829c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0110d.AbstractC0111a {

        /* renamed from: a, reason: collision with root package name */
        private String f10830a;

        /* renamed from: b, reason: collision with root package name */
        private String f10831b;

        /* renamed from: c, reason: collision with root package name */
        private Long f10832c;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0110d.AbstractC0111a
        public CrashlyticsReport.e.d.a.b.AbstractC0110d a() {
            String str = "";
            if (this.f10830a == null) {
                str = " name";
            }
            if (this.f10831b == null) {
                str = str + " code";
            }
            if (this.f10832c == null) {
                str = str + " address";
            }
            if (str.isEmpty()) {
                return new p(this.f10830a, this.f10831b, this.f10832c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0110d.AbstractC0111a
        public CrashlyticsReport.e.d.a.b.AbstractC0110d.AbstractC0111a b(long j6) {
            this.f10832c = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0110d.AbstractC0111a
        public CrashlyticsReport.e.d.a.b.AbstractC0110d.AbstractC0111a c(String str) {
            if (str != null) {
                this.f10831b = str;
                return this;
            }
            throw new NullPointerException("Null code");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0110d.AbstractC0111a
        public CrashlyticsReport.e.d.a.b.AbstractC0110d.AbstractC0111a d(String str) {
            if (str != null) {
                this.f10830a = str;
                return this;
            }
            throw new NullPointerException("Null name");
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0110d
    public long b() {
        return this.f10829c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0110d
    public String c() {
        return this.f10828b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0110d
    public String d() {
        return this.f10827a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d.a.b.AbstractC0110d) {
            CrashlyticsReport.e.d.a.b.AbstractC0110d abstractC0110d = (CrashlyticsReport.e.d.a.b.AbstractC0110d) obj;
            if (this.f10827a.equals(abstractC0110d.d()) && this.f10828b.equals(abstractC0110d.c()) && this.f10829c == abstractC0110d.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((this.f10827a.hashCode() ^ 1000003) * 1000003) ^ this.f10828b.hashCode()) * 1000003;
        long j6 = this.f10829c;
        return hashCode ^ ((int) (j6 ^ (j6 >>> 32)));
    }

    public String toString() {
        return "Signal{name=" + this.f10827a + ", code=" + this.f10828b + ", address=" + this.f10829c + "}";
    }

    private p(String str, String str2, long j6) {
        this.f10827a = str;
        this.f10828b = str2;
        this.f10829c = j6;
    }
}
