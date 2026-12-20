package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails.java */
/* JADX INFO: loaded from: classes.dex */
public final class v extends CrashlyticsReport.f.d.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22028d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails.java */
    public static final class b extends CrashlyticsReport.f.d.a.c.AbstractC0264a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22030b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22031c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f22032d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f22033e;

        public final v a() {
            String str;
            if (this.f22033e == 7 && (str = this.f22029a) != null) {
                return new v(str, this.f22030b, this.f22031c, this.f22032d);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f22029a == null) {
                sb2.append(" processName");
            }
            if ((this.f22033e & 1) == 0) {
                sb2.append(" pid");
            }
            if ((this.f22033e & 2) == 0) {
                sb2.append(" importance");
            }
            if ((this.f22033e & 4) == 0) {
                sb2.append(" defaultProcess");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private v(String str, int i10, int i11, boolean z10) {
        this.f22025a = str;
        this.f22026b = i10;
        this.f22027c = i11;
        this.f22028d = z10;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.c
    public final int a() {
        return this.f22027c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.c
    public final int b() {
        return this.f22026b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.c
    @NonNull
    public final String c() {
        return this.f22025a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.c
    public final boolean d() {
        return this.f22028d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.d.a.c)) {
            return false;
        }
        CrashlyticsReport.f.d.a.c cVar = (CrashlyticsReport.f.d.a.c) obj;
        return this.f22025a.equals(cVar.c()) && this.f22026b == cVar.b() && this.f22027c == cVar.a() && this.f22028d == cVar.d();
    }

    public final int hashCode() {
        return ((((((this.f22025a.hashCode() ^ 1000003) * 1000003) ^ this.f22026b) * 1000003) ^ this.f22027c) * 1000003) ^ (this.f22028d ? 1231 : 1237);
    }

    public final String toString() {
        return "ProcessDetails{processName=" + this.f22025a + ", pid=" + this.f22026b + ", importance=" + this.f22027c + ", defaultProcess=" + this.f22028d + "}";
    }
}
