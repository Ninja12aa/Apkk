package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
/* JADX INFO: loaded from: classes.dex */
public final class t extends CrashlyticsReport.f.d.a.b.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> f22009c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
    public static final class b extends CrashlyticsReport.f.d.a.b.e.AbstractC0261a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> f22012c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte f22013d;

        public final t a() {
            String str;
            List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> list;
            if (this.f22013d == 1 && (str = this.f22010a) != null && (list = this.f22012c) != null) {
                return new t(str, this.f22011b, list);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f22010a == null) {
                sb2.append(" name");
            }
            if ((1 & this.f22013d) == 0) {
                sb2.append(" importance");
            }
            if (this.f22012c == null) {
                sb2.append(" frames");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private t(String str, int i10, List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> list) {
        this.f22007a = str;
        this.f22008b = i10;
        this.f22009c = list;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.e
    @NonNull
    public final List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> a() {
        return this.f22009c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.e
    public final int b() {
        return this.f22008b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.e
    @NonNull
    public final String c() {
        return this.f22007a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.d.a.b.e)) {
            return false;
        }
        CrashlyticsReport.f.d.a.b.e eVar = (CrashlyticsReport.f.d.a.b.e) obj;
        return this.f22007a.equals(eVar.c()) && this.f22008b == eVar.b() && this.f22009c.equals(eVar.a());
    }

    public final int hashCode() {
        return ((((this.f22007a.hashCode() ^ 1000003) * 1000003) ^ this.f22008b) * 1000003) ^ this.f22009c.hashCode();
    }

    public final String toString() {
        return "Thread{name=" + this.f22007a + ", importance=" + this.f22008b + ", frames=" + this.f22009c + "}";
    }
}
