package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class u extends CrashlyticsReport.e.AbstractC0117e {

    /* renamed from: a, reason: collision with root package name */
    private final int f10864a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10865b;

    /* renamed from: c, reason: collision with root package name */
    private final String f10866c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f10867d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.e.AbstractC0117e.a {

        /* renamed from: a, reason: collision with root package name */
        private Integer f10868a;

        /* renamed from: b, reason: collision with root package name */
        private String f10869b;

        /* renamed from: c, reason: collision with root package name */
        private String f10870c;

        /* renamed from: d, reason: collision with root package name */
        private Boolean f10871d;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0117e.a
        public CrashlyticsReport.e.AbstractC0117e a() {
            String str = "";
            if (this.f10868a == null) {
                str = " platform";
            }
            if (this.f10869b == null) {
                str = str + " version";
            }
            if (this.f10870c == null) {
                str = str + " buildVersion";
            }
            if (this.f10871d == null) {
                str = str + " jailbroken";
            }
            if (str.isEmpty()) {
                return new u(this.f10868a.intValue(), this.f10869b, this.f10870c, this.f10871d.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0117e.a
        public CrashlyticsReport.e.AbstractC0117e.a b(String str) {
            if (str != null) {
                this.f10870c = str;
                return this;
            }
            throw new NullPointerException("Null buildVersion");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0117e.a
        public CrashlyticsReport.e.AbstractC0117e.a c(boolean z6) {
            this.f10871d = Boolean.valueOf(z6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0117e.a
        public CrashlyticsReport.e.AbstractC0117e.a d(int i6) {
            this.f10868a = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0117e.a
        public CrashlyticsReport.e.AbstractC0117e.a e(String str) {
            if (str != null) {
                this.f10869b = str;
                return this;
            }
            throw new NullPointerException("Null version");
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0117e
    public String b() {
        return this.f10866c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0117e
    public int c() {
        return this.f10864a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0117e
    public String d() {
        return this.f10865b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0117e
    public boolean e() {
        return this.f10867d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.AbstractC0117e) {
            CrashlyticsReport.e.AbstractC0117e abstractC0117e = (CrashlyticsReport.e.AbstractC0117e) obj;
            if (this.f10864a == abstractC0117e.c() && this.f10865b.equals(abstractC0117e.d()) && this.f10866c.equals(abstractC0117e.b()) && this.f10867d == abstractC0117e.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i6;
        int hashCode = (((((this.f10864a ^ 1000003) * 1000003) ^ this.f10865b.hashCode()) * 1000003) ^ this.f10866c.hashCode()) * 1000003;
        if (this.f10867d) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return hashCode ^ i6;
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.f10864a + ", version=" + this.f10865b + ", buildVersion=" + this.f10866c + ", jailbroken=" + this.f10867d + "}";
    }

    private u(int i6, String str, String str2, boolean z6) {
        this.f10864a = i6;
        this.f10865b = str;
        this.f10866c = str2;
        this.f10867d = z6;
    }
}
