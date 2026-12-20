package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
/* JADX INFO: loaded from: classes.dex */
public final class o extends CrashlyticsReport.f.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CrashlyticsReport.f.d.a.b f21953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<CrashlyticsReport.c> f21954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<CrashlyticsReport.c> f21955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f21956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CrashlyticsReport.f.d.a.c f21957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<CrashlyticsReport.f.d.a.c> f21958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21959g;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
    public static final class b extends CrashlyticsReport.f.d.a.AbstractC0254a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CrashlyticsReport.f.d.a.b f21960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<CrashlyticsReport.c> f21961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<CrashlyticsReport.c> f21962c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Boolean f21963d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CrashlyticsReport.f.d.a.c f21964e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<CrashlyticsReport.f.d.a.c> f21965f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f21966g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte f21967h;

        public b() {
        }

        public b(CrashlyticsReport.f.d.a aVar) {
            this.f21960a = aVar.e();
            this.f21961b = aVar.d();
            this.f21962c = aVar.f();
            this.f21963d = aVar.b();
            this.f21964e = aVar.c();
            this.f21965f = aVar.a();
            this.f21966g = aVar.g();
            this.f21967h = (byte) 1;
        }

        public final o a() {
            CrashlyticsReport.f.d.a.b bVar;
            if (this.f21967h == 1 && (bVar = this.f21960a) != null) {
                return new o(bVar, this.f21961b, this.f21962c, this.f21963d, this.f21964e, this.f21965f, this.f21966g);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f21960a == null) {
                sb2.append(" execution");
            }
            if ((1 & this.f21967h) == 0) {
                sb2.append(" uiOrientation");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private o(CrashlyticsReport.f.d.a.b bVar, List<CrashlyticsReport.c> list, List<CrashlyticsReport.c> list2, Boolean bool, CrashlyticsReport.f.d.a.c cVar, List<CrashlyticsReport.f.d.a.c> list3, int i10) {
        this.f21953a = bVar;
        this.f21954b = list;
        this.f21955c = list2;
        this.f21956d = bool;
        this.f21957e = cVar;
        this.f21958f = list3;
        this.f21959g = i10;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a
    public final List<CrashlyticsReport.f.d.a.c> a() {
        return this.f21958f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a
    public final Boolean b() {
        return this.f21956d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a
    public final CrashlyticsReport.f.d.a.c c() {
        return this.f21957e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a
    public final List<CrashlyticsReport.c> d() {
        return this.f21954b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a
    @NonNull
    public final CrashlyticsReport.f.d.a.b e() {
        return this.f21953a;
    }

    public final boolean equals(Object obj) {
        List<CrashlyticsReport.c> list;
        List<CrashlyticsReport.c> list2;
        Boolean bool;
        CrashlyticsReport.f.d.a.c cVar;
        List<CrashlyticsReport.f.d.a.c> list3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.d.a)) {
            return false;
        }
        CrashlyticsReport.f.d.a aVar = (CrashlyticsReport.f.d.a) obj;
        return this.f21953a.equals(aVar.e()) && ((list = this.f21954b) != null ? list.equals(aVar.d()) : aVar.d() == null) && ((list2 = this.f21955c) != null ? list2.equals(aVar.f()) : aVar.f() == null) && ((bool = this.f21956d) != null ? bool.equals(aVar.b()) : aVar.b() == null) && ((cVar = this.f21957e) != null ? cVar.equals(aVar.c()) : aVar.c() == null) && ((list3 = this.f21958f) != null ? list3.equals(aVar.a()) : aVar.a() == null) && this.f21959g == aVar.g();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a
    public final List<CrashlyticsReport.c> f() {
        return this.f21955c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a
    public final int g() {
        return this.f21959g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a
    public final b h() {
        return new b(this);
    }

    public final int hashCode() {
        int iHashCode = (this.f21953a.hashCode() ^ 1000003) * 1000003;
        List<CrashlyticsReport.c> list = this.f21954b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List<CrashlyticsReport.c> list2 = this.f21955c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.f21956d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        CrashlyticsReport.f.d.a.c cVar = this.f21957e;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List<CrashlyticsReport.f.d.a.c> list3 = this.f21958f;
        return ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.f21959g;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{execution=");
        sb2.append(this.f21953a);
        sb2.append(", customAttributes=");
        sb2.append(this.f21954b);
        sb2.append(", internalKeys=");
        sb2.append(this.f21955c);
        sb2.append(", background=");
        sb2.append(this.f21956d);
        sb2.append(", currentProcessDetails=");
        sb2.append(this.f21957e);
        sb2.append(", appProcessDetails=");
        sb2.append(this.f21958f);
        sb2.append(", uiOrientation=");
        return p183l7.h.g(sb2, this.f21959g, "}");
    }
}
