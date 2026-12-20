package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
/* JADX INFO: loaded from: classes.dex */
public final class r extends CrashlyticsReport.f.d.a.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> f21991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CrashlyticsReport.f.d.a.b.c f21992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21993e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
    public static final class b extends CrashlyticsReport.f.d.a.b.c.AbstractC0258a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> f21996c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CrashlyticsReport.f.d.a.b.c f21997d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f21998e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte f21999f;

        public final r a() {
            String str;
            List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> list;
            if (this.f21999f == 1 && (str = this.f21994a) != null && (list = this.f21996c) != null) {
                return new r(str, this.f21995b, list, this.f21997d, this.f21998e);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f21994a == null) {
                sb2.append(" type");
            }
            if (this.f21996c == null) {
                sb2.append(" frames");
            }
            if ((1 & this.f21999f) == 0) {
                sb2.append(" overflowCount");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private r(String str, String str2, List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> list, CrashlyticsReport.f.d.a.b.c cVar, int i10) {
        this.f21989a = str;
        this.f21990b = str2;
        this.f21991c = list;
        this.f21992d = cVar;
        this.f21993e = i10;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.c
    public final CrashlyticsReport.f.d.a.b.c a() {
        return this.f21992d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.c
    @NonNull
    public final List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> b() {
        return this.f21991c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.c
    public final int c() {
        return this.f21993e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.c
    public final String d() {
        return this.f21990b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.c
    @NonNull
    public final String e() {
        return this.f21989a;
    }

    public final boolean equals(Object obj) {
        String str;
        CrashlyticsReport.f.d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.d.a.b.c)) {
            return false;
        }
        CrashlyticsReport.f.d.a.b.c cVar2 = (CrashlyticsReport.f.d.a.b.c) obj;
        return this.f21989a.equals(cVar2.e()) && ((str = this.f21990b) != null ? str.equals(cVar2.d()) : cVar2.d() == null) && this.f21991c.equals(cVar2.b()) && ((cVar = this.f21992d) != null ? cVar.equals(cVar2.a()) : cVar2.a() == null) && this.f21993e == cVar2.c();
    }

    public final int hashCode() {
        int iHashCode = (this.f21989a.hashCode() ^ 1000003) * 1000003;
        String str = this.f21990b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f21991c.hashCode()) * 1000003;
        CrashlyticsReport.f.d.a.b.c cVar = this.f21992d;
        return ((iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * 1000003) ^ this.f21993e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Exception{type=");
        sb2.append(this.f21989a);
        sb2.append(", reason=");
        sb2.append(this.f21990b);
        sb2.append(", frames=");
        sb2.append(this.f21991c);
        sb2.append(", causedBy=");
        sb2.append(this.f21992d);
        sb2.append(", overflowCount=");
        return p183l7.h.g(sb2, this.f21993e, "}");
    }
}
