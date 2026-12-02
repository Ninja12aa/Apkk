package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class o extends CrashlyticsReport.e.d.a.b.c {

    /* renamed from: a, reason: collision with root package name */
    private final String f10817a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10818b;

    /* renamed from: c, reason: collision with root package name */
    private final q3.e f10819c;

    /* renamed from: d, reason: collision with root package name */
    private final CrashlyticsReport.e.d.a.b.c f10820d;

    /* renamed from: e, reason: collision with root package name */
    private final int f10821e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.e.d.a.b.c.AbstractC0109a {

        /* renamed from: a, reason: collision with root package name */
        private String f10822a;

        /* renamed from: b, reason: collision with root package name */
        private String f10823b;

        /* renamed from: c, reason: collision with root package name */
        private q3.e f10824c;

        /* renamed from: d, reason: collision with root package name */
        private CrashlyticsReport.e.d.a.b.c f10825d;

        /* renamed from: e, reason: collision with root package name */
        private Integer f10826e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c.AbstractC0109a
        public CrashlyticsReport.e.d.a.b.c a() {
            String str = "";
            if (this.f10822a == null) {
                str = " type";
            }
            if (this.f10824c == null) {
                str = str + " frames";
            }
            if (this.f10826e == null) {
                str = str + " overflowCount";
            }
            if (str.isEmpty()) {
                return new o(this.f10822a, this.f10823b, this.f10824c, this.f10825d, this.f10826e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c.AbstractC0109a
        public CrashlyticsReport.e.d.a.b.c.AbstractC0109a b(CrashlyticsReport.e.d.a.b.c cVar) {
            this.f10825d = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c.AbstractC0109a
        public CrashlyticsReport.e.d.a.b.c.AbstractC0109a c(q3.e eVar) {
            if (eVar != null) {
                this.f10824c = eVar;
                return this;
            }
            throw new NullPointerException("Null frames");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c.AbstractC0109a
        public CrashlyticsReport.e.d.a.b.c.AbstractC0109a d(int i6) {
            this.f10826e = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c.AbstractC0109a
        public CrashlyticsReport.e.d.a.b.c.AbstractC0109a e(String str) {
            this.f10823b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c.AbstractC0109a
        public CrashlyticsReport.e.d.a.b.c.AbstractC0109a f(String str) {
            if (str != null) {
                this.f10822a = str;
                return this;
            }
            throw new NullPointerException("Null type");
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c
    public CrashlyticsReport.e.d.a.b.c b() {
        return this.f10820d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c
    public q3.e c() {
        return this.f10819c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c
    public int d() {
        return this.f10821e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c
    public String e() {
        return this.f10818b;
    }

    public boolean equals(Object obj) {
        String str;
        CrashlyticsReport.e.d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d.a.b.c) {
            CrashlyticsReport.e.d.a.b.c cVar2 = (CrashlyticsReport.e.d.a.b.c) obj;
            if (this.f10817a.equals(cVar2.f()) && ((str = this.f10818b) != null ? str.equals(cVar2.e()) : cVar2.e() == null) && this.f10819c.equals(cVar2.c()) && ((cVar = this.f10820d) != null ? cVar.equals(cVar2.b()) : cVar2.b() == null) && this.f10821e == cVar2.d()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c
    public String f() {
        return this.f10817a;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (this.f10817a.hashCode() ^ 1000003) * 1000003;
        String str = this.f10818b;
        int i6 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode3 = (((hashCode2 ^ hashCode) * 1000003) ^ this.f10819c.hashCode()) * 1000003;
        CrashlyticsReport.e.d.a.b.c cVar = this.f10820d;
        if (cVar != null) {
            i6 = cVar.hashCode();
        }
        return ((hashCode3 ^ i6) * 1000003) ^ this.f10821e;
    }

    public String toString() {
        return "Exception{type=" + this.f10817a + ", reason=" + this.f10818b + ", frames=" + this.f10819c + ", causedBy=" + this.f10820d + ", overflowCount=" + this.f10821e + "}";
    }

    private o(String str, String str2, q3.e eVar, CrashlyticsReport.e.d.a.b.c cVar, int i6) {
        this.f10817a = str;
        this.f10818b = str2;
        this.f10819c = eVar;
        this.f10820d = cVar;
        this.f10821e = i6;
    }
}
