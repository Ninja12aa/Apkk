package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
/* JADX INFO: loaded from: classes.dex */
public final class B extends CrashlyticsReport.f.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f21647d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
    public static final class b extends CrashlyticsReport.f.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f21650c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f21651d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f21652e;

        public final B a() {
            String str;
            String str2;
            if (this.f21652e == 3 && (str = this.f21649b) != null && (str2 = this.f21650c) != null) {
                return new B(this.f21648a, str, str2, this.f21651d);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f21652e & 1) == 0) {
                sb2.append(" platform");
            }
            if (this.f21649b == null) {
                sb2.append(" version");
            }
            if (this.f21650c == null) {
                sb2.append(" buildVersion");
            }
            if ((this.f21652e & 2) == 0) {
                sb2.append(" jailbroken");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private B(int i10, String str, String str2, boolean z10) {
        this.f21644a = i10;
        this.f21645b = str;
        this.f21646c = str2;
        this.f21647d = z10;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.e
    @NonNull
    public final String a() {
        return this.f21646c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.e
    public final int b() {
        return this.f21644a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.e
    @NonNull
    public final String c() {
        return this.f21645b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.e
    public final boolean d() {
        return this.f21647d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.e)) {
            return false;
        }
        CrashlyticsReport.f.e eVar = (CrashlyticsReport.f.e) obj;
        return this.f21644a == eVar.b() && this.f21645b.equals(eVar.c()) && this.f21646c.equals(eVar.a()) && this.f21647d == eVar.d();
    }

    public final int hashCode() {
        return ((((((this.f21644a ^ 1000003) * 1000003) ^ this.f21645b.hashCode()) * 1000003) ^ this.f21646c.hashCode()) * 1000003) ^ (this.f21647d ? 1231 : 1237);
    }

    public final String toString() {
        return "OperatingSystem{platform=" + this.f21644a + ", version=" + this.f21645b + ", buildVersion=" + this.f21646c + ", jailbroken=" + this.f21647d + "}";
    }
}
