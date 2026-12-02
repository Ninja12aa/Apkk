package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class r extends CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b {

    /* renamed from: a, reason: collision with root package name */
    private final long f10839a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10840b;

    /* renamed from: c, reason: collision with root package name */
    private final String f10841c;

    /* renamed from: d, reason: collision with root package name */
    private final long f10842d;

    /* renamed from: e, reason: collision with root package name */
    private final int f10843e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.AbstractC0115a {

        /* renamed from: a, reason: collision with root package name */
        private Long f10844a;

        /* renamed from: b, reason: collision with root package name */
        private String f10845b;

        /* renamed from: c, reason: collision with root package name */
        private String f10846c;

        /* renamed from: d, reason: collision with root package name */
        private Long f10847d;

        /* renamed from: e, reason: collision with root package name */
        private Integer f10848e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.AbstractC0115a
        public CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b a() {
            String str = "";
            if (this.f10844a == null) {
                str = " pc";
            }
            if (this.f10845b == null) {
                str = str + " symbol";
            }
            if (this.f10847d == null) {
                str = str + " offset";
            }
            if (this.f10848e == null) {
                str = str + " importance";
            }
            if (str.isEmpty()) {
                return new r(this.f10844a.longValue(), this.f10845b, this.f10846c, this.f10847d.longValue(), this.f10848e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.AbstractC0115a
        public CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.AbstractC0115a b(String str) {
            this.f10846c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.AbstractC0115a
        public CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.AbstractC0115a c(int i6) {
            this.f10848e = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.AbstractC0115a
        public CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.AbstractC0115a d(long j6) {
            this.f10847d = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.AbstractC0115a
        public CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.AbstractC0115a e(long j6) {
            this.f10844a = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.AbstractC0115a
        public CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.AbstractC0115a f(String str) {
            if (str != null) {
                this.f10845b = str;
                return this;
            }
            throw new NullPointerException("Null symbol");
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b
    public String b() {
        return this.f10841c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b
    public int c() {
        return this.f10843e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b
    public long d() {
        return this.f10842d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b
    public long e() {
        return this.f10839a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b) {
            CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b abstractC0114b = (CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b) obj;
            if (this.f10839a == abstractC0114b.e() && this.f10840b.equals(abstractC0114b.f()) && ((str = this.f10841c) != null ? str.equals(abstractC0114b.b()) : abstractC0114b.b() == null) && this.f10842d == abstractC0114b.d() && this.f10843e == abstractC0114b.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b
    public String f() {
        return this.f10840b;
    }

    public int hashCode() {
        int hashCode;
        long j6 = this.f10839a;
        int hashCode2 = (((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ this.f10840b.hashCode()) * 1000003;
        String str = this.f10841c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i6 = (hashCode2 ^ hashCode) * 1000003;
        long j7 = this.f10842d;
        return ((i6 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ this.f10843e;
    }

    public String toString() {
        return "Frame{pc=" + this.f10839a + ", symbol=" + this.f10840b + ", file=" + this.f10841c + ", offset=" + this.f10842d + ", importance=" + this.f10843e + "}";
    }

    private r(long j6, String str, String str2, long j7, int i6) {
        this.f10839a = j6;
        this.f10840b = str;
        this.f10841c = str2;
        this.f10842d = j7;
        this.f10843e = i6;
    }
}
