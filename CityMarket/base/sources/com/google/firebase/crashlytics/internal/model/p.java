package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
/* JADX INFO: loaded from: classes.dex */
public final class p extends CrashlyticsReport.f.d.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<CrashlyticsReport.f.d.a.b.e> f21968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CrashlyticsReport.f.d.a.b.c f21969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CrashlyticsReport.a f21970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CrashlyticsReport.e f21971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CrashlyticsReport.f.d.a.b.AbstractC0259d f21972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<CrashlyticsReport.f.d.a.b.AbstractC0255a> f21973f;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
    public static final class b extends CrashlyticsReport.f.d.a.b.AbstractC0257b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<CrashlyticsReport.f.d.a.b.e> f21974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CrashlyticsReport.f.d.a.b.c f21975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CrashlyticsReport.a f21976c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CrashlyticsReport.e f21977d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CrashlyticsReport.f.d.a.b.AbstractC0259d f21978e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<CrashlyticsReport.f.d.a.b.AbstractC0255a> f21979f;

        public b() {
        }

        public b(CrashlyticsReport.f.d.a.b bVar) {
            this.f21974a = bVar.f();
            this.f21975b = bVar.c();
            this.f21976c = bVar.a();
            this.f21977d = bVar.d();
            this.f21978e = bVar.e();
            this.f21979f = bVar.b();
        }

        public final p a() {
            List<CrashlyticsReport.f.d.a.b.AbstractC0255a> list;
            CrashlyticsReport.f.d.a.b.AbstractC0259d abstractC0259d = this.f21978e;
            if (abstractC0259d != null && (list = this.f21979f) != null) {
                return new p(this.f21974a, this.f21975b, this.f21976c, this.f21977d, abstractC0259d, list);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f21978e == null) {
                sb2.append(" signal");
            }
            if (this.f21979f == null) {
                sb2.append(" binaries");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private p(List<CrashlyticsReport.f.d.a.b.e> list, CrashlyticsReport.f.d.a.b.c cVar, CrashlyticsReport.a aVar, CrashlyticsReport.e eVar, CrashlyticsReport.f.d.a.b.AbstractC0259d abstractC0259d, List<CrashlyticsReport.f.d.a.b.AbstractC0255a> list2) {
        this.f21968a = list;
        this.f21969b = cVar;
        this.f21970c = aVar;
        this.f21971d = eVar;
        this.f21972e = abstractC0259d;
        this.f21973f = list2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b
    public final CrashlyticsReport.a a() {
        return this.f21970c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b
    @NonNull
    public final List<CrashlyticsReport.f.d.a.b.AbstractC0255a> b() {
        return this.f21973f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b
    public final CrashlyticsReport.f.d.a.b.c c() {
        return this.f21969b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b
    public final CrashlyticsReport.e d() {
        return this.f21971d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b
    @NonNull
    public final CrashlyticsReport.f.d.a.b.AbstractC0259d e() {
        return this.f21972e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.d.a.b)) {
            return false;
        }
        CrashlyticsReport.f.d.a.b bVar = (CrashlyticsReport.f.d.a.b) obj;
        List<CrashlyticsReport.f.d.a.b.e> list = this.f21968a;
        if (list != null ? list.equals(bVar.f()) : bVar.f() == null) {
            CrashlyticsReport.f.d.a.b.c cVar = this.f21969b;
            if (cVar != null ? cVar.equals(bVar.c()) : bVar.c() == null) {
                CrashlyticsReport.a aVar = this.f21970c;
                if (aVar != null ? aVar.equals(bVar.a()) : bVar.a() == null) {
                    CrashlyticsReport.e eVar = this.f21971d;
                    if (eVar != null ? eVar.equals(bVar.d()) : bVar.d() == null) {
                        if (this.f21972e.equals(bVar.e()) && this.f21973f.equals(bVar.b())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b
    public final List<CrashlyticsReport.f.d.a.b.e> f() {
        return this.f21968a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b
    public final b g() {
        return new b(this);
    }

    public final int hashCode() {
        List<CrashlyticsReport.f.d.a.b.e> list = this.f21968a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        CrashlyticsReport.f.d.a.b.c cVar = this.f21969b;
        int iHashCode2 = (iHashCode ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        CrashlyticsReport.a aVar = this.f21970c;
        int iHashCode3 = (iHashCode2 ^ (aVar == null ? 0 : aVar.hashCode())) * 1000003;
        CrashlyticsReport.e eVar = this.f21971d;
        return (((((eVar != null ? eVar.hashCode() : 0) ^ iHashCode3) * 1000003) ^ this.f21972e.hashCode()) * 1000003) ^ this.f21973f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.f21968a + ", exception=" + this.f21969b + ", appExitInfo=" + this.f21970c + ", profilingManagerInfo=" + this.f21971d + ", signal=" + this.f21972e + ", binaries=" + this.f21973f + "}";
    }
}
