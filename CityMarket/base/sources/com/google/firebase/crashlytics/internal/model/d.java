package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends CrashlyticsReport.a.AbstractC0251a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21856c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch.java */
    public static final class b extends CrashlyticsReport.a.AbstractC0251a.AbstractC0252a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f21859c;

        public final d a() {
            String str;
            String str2;
            String str3 = this.f21857a;
            if (str3 != null && (str = this.f21858b) != null && (str2 = this.f21859c) != null) {
                return new d(str3, str, str2);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f21857a == null) {
                sb2.append(" arch");
            }
            if (this.f21858b == null) {
                sb2.append(" libraryName");
            }
            if (this.f21859c == null) {
                sb2.append(" buildId");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private d(String str, String str2, String str3) {
        this.f21854a = str;
        this.f21855b = str2;
        this.f21856c = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a.AbstractC0251a
    @NonNull
    public final String a() {
        return this.f21854a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a.AbstractC0251a
    @NonNull
    public final String b() {
        return this.f21856c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a.AbstractC0251a
    @NonNull
    public final String c() {
        return this.f21855b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.a.AbstractC0251a)) {
            return false;
        }
        CrashlyticsReport.a.AbstractC0251a abstractC0251a = (CrashlyticsReport.a.AbstractC0251a) obj;
        return this.f21854a.equals(abstractC0251a.a()) && this.f21855b.equals(abstractC0251a.c()) && this.f21856c.equals(abstractC0251a.b());
    }

    public final int hashCode() {
        return ((((this.f21854a.hashCode() ^ 1000003) * 1000003) ^ this.f21855b.hashCode()) * 1000003) ^ this.f21856c.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BuildIdMappingForArch{arch=");
        sb2.append(this.f21854a);
        sb2.append(", libraryName=");
        sb2.append(this.f21855b);
        sb2.append(", buildId=");
        return p246p8.a.h(this.f21856c, "}", sb2);
    }
}
