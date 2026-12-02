package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class n extends CrashlyticsReport.e.d.a.b.AbstractC0106a {

    /* renamed from: a, reason: collision with root package name */
    private final long f10809a;

    /* renamed from: b, reason: collision with root package name */
    private final long f10810b;

    /* renamed from: c, reason: collision with root package name */
    private final String f10811c;

    /* renamed from: d, reason: collision with root package name */
    private final String f10812d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0106a.AbstractC0107a {

        /* renamed from: a, reason: collision with root package name */
        private Long f10813a;

        /* renamed from: b, reason: collision with root package name */
        private Long f10814b;

        /* renamed from: c, reason: collision with root package name */
        private String f10815c;

        /* renamed from: d, reason: collision with root package name */
        private String f10816d;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0106a.AbstractC0107a
        public CrashlyticsReport.e.d.a.b.AbstractC0106a a() {
            String str = "";
            if (this.f10813a == null) {
                str = " baseAddress";
            }
            if (this.f10814b == null) {
                str = str + " size";
            }
            if (this.f10815c == null) {
                str = str + " name";
            }
            if (str.isEmpty()) {
                return new n(this.f10813a.longValue(), this.f10814b.longValue(), this.f10815c, this.f10816d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0106a.AbstractC0107a
        public CrashlyticsReport.e.d.a.b.AbstractC0106a.AbstractC0107a b(long j6) {
            this.f10813a = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0106a.AbstractC0107a
        public CrashlyticsReport.e.d.a.b.AbstractC0106a.AbstractC0107a c(String str) {
            if (str != null) {
                this.f10815c = str;
                return this;
            }
            throw new NullPointerException("Null name");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0106a.AbstractC0107a
        public CrashlyticsReport.e.d.a.b.AbstractC0106a.AbstractC0107a d(long j6) {
            this.f10814b = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0106a.AbstractC0107a
        public CrashlyticsReport.e.d.a.b.AbstractC0106a.AbstractC0107a e(String str) {
            this.f10816d = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0106a
    public long b() {
        return this.f10809a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0106a
    public String c() {
        return this.f10811c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0106a
    public long d() {
        return this.f10810b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0106a
    public String e() {
        return this.f10812d;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d.a.b.AbstractC0106a) {
            CrashlyticsReport.e.d.a.b.AbstractC0106a abstractC0106a = (CrashlyticsReport.e.d.a.b.AbstractC0106a) obj;
            if (this.f10809a == abstractC0106a.b() && this.f10810b == abstractC0106a.d() && this.f10811c.equals(abstractC0106a.c()) && ((str = this.f10812d) != null ? str.equals(abstractC0106a.e()) : abstractC0106a.e() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        long j6 = this.f10809a;
        long j7 = this.f10810b;
        int hashCode2 = (((((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ this.f10811c.hashCode()) * 1000003;
        String str = this.f10812d;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 ^ hashCode;
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.f10809a + ", size=" + this.f10810b + ", name=" + this.f10811c + ", uuid=" + this.f10812d + "}";
    }

    private n(long j6, long j7, String str, String str2) {
        this.f10809a = j6;
        this.f10810b = j7;
        this.f10811c = str;
        this.f10812d = str2;
    }
}
