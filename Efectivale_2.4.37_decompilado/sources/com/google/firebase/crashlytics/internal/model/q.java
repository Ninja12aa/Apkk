package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class q extends CrashlyticsReport.e.d.a.b.AbstractC0112e {

    /* renamed from: a, reason: collision with root package name */
    private final String f10833a;

    /* renamed from: b, reason: collision with root package name */
    private final int f10834b;

    /* renamed from: c, reason: collision with root package name */
    private final q3.e f10835c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0113a {

        /* renamed from: a, reason: collision with root package name */
        private String f10836a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f10837b;

        /* renamed from: c, reason: collision with root package name */
        private q3.e f10838c;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0113a
        public CrashlyticsReport.e.d.a.b.AbstractC0112e a() {
            String str = "";
            if (this.f10836a == null) {
                str = " name";
            }
            if (this.f10837b == null) {
                str = str + " importance";
            }
            if (this.f10838c == null) {
                str = str + " frames";
            }
            if (str.isEmpty()) {
                return new q(this.f10836a, this.f10837b.intValue(), this.f10838c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0113a
        public CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0113a b(q3.e eVar) {
            if (eVar != null) {
                this.f10838c = eVar;
                return this;
            }
            throw new NullPointerException("Null frames");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0113a
        public CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0113a c(int i6) {
            this.f10837b = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0113a
        public CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0113a d(String str) {
            if (str != null) {
                this.f10836a = str;
                return this;
            }
            throw new NullPointerException("Null name");
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e
    public q3.e b() {
        return this.f10835c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e
    public int c() {
        return this.f10834b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0112e
    public String d() {
        return this.f10833a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d.a.b.AbstractC0112e) {
            CrashlyticsReport.e.d.a.b.AbstractC0112e abstractC0112e = (CrashlyticsReport.e.d.a.b.AbstractC0112e) obj;
            if (this.f10833a.equals(abstractC0112e.d()) && this.f10834b == abstractC0112e.c() && this.f10835c.equals(abstractC0112e.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f10833a.hashCode() ^ 1000003) * 1000003) ^ this.f10834b) * 1000003) ^ this.f10835c.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.f10833a + ", importance=" + this.f10834b + ", frames=" + this.f10835c + "}";
    }

    private q(String str, int i6, q3.e eVar) {
        this.f10833a = str;
        this.f10834b = i6;
        this.f10835c = eVar;
    }
}
