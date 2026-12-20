package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application.java */
/* JADX INFO: loaded from: classes.dex */
public final class k extends CrashlyticsReport.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CrashlyticsReport.f.a.b f21909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f21910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f21911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f21912g;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application.java */
    public static final class b extends CrashlyticsReport.f.a.AbstractC0253a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f21915c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final CrashlyticsReport.f.a.b f21916d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f21917e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f21918f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f21919g;

        public b() {
        }

        public b(CrashlyticsReport.f.a aVar) {
            this.f21913a = aVar.d();
            this.f21914b = aVar.g();
            this.f21915c = aVar.c();
            this.f21916d = aVar.f();
            this.f21917e = aVar.e();
            this.f21918f = aVar.a();
            this.f21919g = aVar.b();
        }

        public final k a() {
            String str;
            String str2 = this.f21913a;
            if (str2 != null && (str = this.f21914b) != null) {
                return new k(str2, str, this.f21915c, this.f21916d, this.f21917e, this.f21918f, this.f21919g);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f21913a == null) {
                sb2.append(" identifier");
            }
            if (this.f21914b == null) {
                sb2.append(" version");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private k(String str, String str2, String str3, CrashlyticsReport.f.a.b bVar, String str4, String str5, String str6) {
        this.f21906a = str;
        this.f21907b = str2;
        this.f21908c = str3;
        this.f21909d = bVar;
        this.f21910e = str4;
        this.f21911f = str5;
        this.f21912g = str6;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.a
    public final String a() {
        return this.f21911f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.a
    public final String b() {
        return this.f21912g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.a
    public final String c() {
        return this.f21908c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.a
    @NonNull
    public final String d() {
        return this.f21906a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.a
    public final String e() {
        return this.f21910e;
    }

    public final boolean equals(Object obj) {
        String str;
        CrashlyticsReport.f.a.b bVar;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.a)) {
            return false;
        }
        CrashlyticsReport.f.a aVar = (CrashlyticsReport.f.a) obj;
        if (this.f21906a.equals(aVar.d()) && this.f21907b.equals(aVar.g()) && ((str = this.f21908c) != null ? str.equals(aVar.c()) : aVar.c() == null) && ((bVar = this.f21909d) != null ? bVar.equals(aVar.f()) : aVar.f() == null) && ((str2 = this.f21910e) != null ? str2.equals(aVar.e()) : aVar.e() == null) && ((str3 = this.f21911f) != null ? str3.equals(aVar.a()) : aVar.a() == null)) {
            String str4 = this.f21912g;
            if (str4 == null) {
                if (aVar.b() == null) {
                    return true;
                }
            } else if (str4.equals(aVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.a
    public final CrashlyticsReport.f.a.b f() {
        return this.f21909d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.a
    @NonNull
    public final String g() {
        return this.f21907b;
    }

    public final int hashCode() {
        int iHashCode = (((this.f21906a.hashCode() ^ 1000003) * 1000003) ^ this.f21907b.hashCode()) * 1000003;
        String str = this.f21908c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        CrashlyticsReport.f.a.b bVar = this.f21909d;
        int iHashCode3 = (iHashCode2 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        String str2 = this.f21910e;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f21911f;
        int iHashCode5 = (iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f21912g;
        return iHashCode5 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{identifier=");
        sb2.append(this.f21906a);
        sb2.append(", version=");
        sb2.append(this.f21907b);
        sb2.append(", displayVersion=");
        sb2.append(this.f21908c);
        sb2.append(", organization=");
        sb2.append(this.f21909d);
        sb2.append(", installationUuid=");
        sb2.append(this.f21910e);
        sb2.append(", developmentPlatform=");
        sb2.append(this.f21911f);
        sb2.append(", developmentPlatformVersion=");
        return p246p8.a.h(this.f21912g, "}", sb2);
    }
}
