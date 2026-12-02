package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class t extends CrashlyticsReport.e.d.AbstractC0116d {

    /* renamed from: a, reason: collision with root package name */
    private final String f10862a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.e.d.AbstractC0116d.a {

        /* renamed from: a, reason: collision with root package name */
        private String f10863a;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.AbstractC0116d.a
        public CrashlyticsReport.e.d.AbstractC0116d a() {
            String str = "";
            if (this.f10863a == null) {
                str = " content";
            }
            if (str.isEmpty()) {
                return new t(this.f10863a);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.AbstractC0116d.a
        public CrashlyticsReport.e.d.AbstractC0116d.a b(String str) {
            if (str != null) {
                this.f10863a = str;
                return this;
            }
            throw new NullPointerException("Null content");
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.AbstractC0116d
    public String b() {
        return this.f10862a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d.AbstractC0116d) {
            return this.f10862a.equals(((CrashlyticsReport.e.d.AbstractC0116d) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f10862a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Log{content=" + this.f10862a + "}";
    }

    private t(String str) {
        this.f10862a = str;
    }
}
