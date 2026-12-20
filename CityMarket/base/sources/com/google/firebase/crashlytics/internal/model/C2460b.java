package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CrashlyticsReport.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2460b extends CrashlyticsReport {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f21813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f21814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f21815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f21816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f21817i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f21818j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CrashlyticsReport.f f21819k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CrashlyticsReport.d f21820l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CrashlyticsReport.a f21821m;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport.java */
    public static final class C0269b extends CrashlyticsReport.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f21825d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f21826e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f21827f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f21828g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f21829h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f21830i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CrashlyticsReport.f f21831j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public CrashlyticsReport.d f21832k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CrashlyticsReport.a f21833l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public byte f21834m;

        public C0269b() {
        }

        public C0269b(CrashlyticsReport crashlyticsReport) {
            this.f21822a = crashlyticsReport.k();
            this.f21823b = crashlyticsReport.g();
            this.f21824c = crashlyticsReport.j();
            this.f21825d = crashlyticsReport.h();
            this.f21826e = crashlyticsReport.f();
            this.f21827f = crashlyticsReport.e();
            this.f21828g = crashlyticsReport.b();
            this.f21829h = crashlyticsReport.c();
            this.f21830i = crashlyticsReport.d();
            this.f21831j = crashlyticsReport.l();
            this.f21832k = crashlyticsReport.i();
            this.f21833l = crashlyticsReport.a();
            this.f21834m = (byte) 1;
        }

        public final C2460b a() {
            if (this.f21834m == 1 && this.f21822a != null && this.f21823b != null && this.f21825d != null && this.f21829h != null && this.f21830i != null) {
                return new C2460b(this.f21822a, this.f21823b, this.f21824c, this.f21825d, this.f21826e, this.f21827f, this.f21828g, this.f21829h, this.f21830i, this.f21831j, this.f21832k, this.f21833l);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f21822a == null) {
                sb2.append(" sdkVersion");
            }
            if (this.f21823b == null) {
                sb2.append(" gmpAppId");
            }
            if ((1 & this.f21834m) == 0) {
                sb2.append(" platform");
            }
            if (this.f21825d == null) {
                sb2.append(" installationUuid");
            }
            if (this.f21829h == null) {
                sb2.append(" buildVersion");
            }
            if (this.f21830i == null) {
                sb2.append(" displayVersion");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private C2460b(String str, String str2, int i10, String str3, String str4, String str5, String str6, String str7, String str8, CrashlyticsReport.f fVar, CrashlyticsReport.d dVar, CrashlyticsReport.a aVar) {
        this.f21810b = str;
        this.f21811c = str2;
        this.f21812d = i10;
        this.f21813e = str3;
        this.f21814f = str4;
        this.f21815g = str5;
        this.f21816h = str6;
        this.f21817i = str7;
        this.f21818j = str8;
        this.f21819k = fVar;
        this.f21820l = dVar;
        this.f21821m = aVar;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public final CrashlyticsReport.a a() {
        return this.f21821m;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public final String b() {
        return this.f21816h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    public final String c() {
        return this.f21817i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    public final String d() {
        return this.f21818j;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public final String e() {
        return this.f21815g;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        CrashlyticsReport.f fVar;
        CrashlyticsReport.d dVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport)) {
            return false;
        }
        CrashlyticsReport crashlyticsReport = (CrashlyticsReport) obj;
        if (this.f21810b.equals(crashlyticsReport.k()) && this.f21811c.equals(crashlyticsReport.g()) && this.f21812d == crashlyticsReport.j() && this.f21813e.equals(crashlyticsReport.h()) && ((str = this.f21814f) != null ? str.equals(crashlyticsReport.f()) : crashlyticsReport.f() == null) && ((str2 = this.f21815g) != null ? str2.equals(crashlyticsReport.e()) : crashlyticsReport.e() == null) && ((str3 = this.f21816h) != null ? str3.equals(crashlyticsReport.b()) : crashlyticsReport.b() == null) && this.f21817i.equals(crashlyticsReport.c()) && this.f21818j.equals(crashlyticsReport.d()) && ((fVar = this.f21819k) != null ? fVar.equals(crashlyticsReport.l()) : crashlyticsReport.l() == null) && ((dVar = this.f21820l) != null ? dVar.equals(crashlyticsReport.i()) : crashlyticsReport.i() == null)) {
            CrashlyticsReport.a aVar = this.f21821m;
            if (aVar == null) {
                if (crashlyticsReport.a() == null) {
                    return true;
                }
            } else if (aVar.equals(crashlyticsReport.a())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public final String f() {
        return this.f21814f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    public final String g() {
        return this.f21811c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    public final String h() {
        return this.f21813e;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f21810b.hashCode() ^ 1000003) * 1000003) ^ this.f21811c.hashCode()) * 1000003) ^ this.f21812d) * 1000003) ^ this.f21813e.hashCode()) * 1000003;
        String str = this.f21814f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f21815g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f21816h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f21817i.hashCode()) * 1000003) ^ this.f21818j.hashCode()) * 1000003;
        CrashlyticsReport.f fVar = this.f21819k;
        int iHashCode5 = (iHashCode4 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        CrashlyticsReport.d dVar = this.f21820l;
        int iHashCode6 = (iHashCode5 ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        CrashlyticsReport.a aVar = this.f21821m;
        return iHashCode6 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public final CrashlyticsReport.d i() {
        return this.f21820l;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public final int j() {
        return this.f21812d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    public final String k() {
        return this.f21810b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public final CrashlyticsReport.f l() {
        return this.f21819k;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public final C0269b m() {
        return new C0269b(this);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f21810b + ", gmpAppId=" + this.f21811c + ", platform=" + this.f21812d + ", installationUuid=" + this.f21813e + ", firebaseInstallationId=" + this.f21814f + ", firebaseAuthenticationToken=" + this.f21815g + ", appQualitySessionId=" + this.f21816h + ", buildVersion=" + this.f21817i + ", displayVersion=" + this.f21818j + ", session=" + this.f21819k + ", ndkPayload=" + this.f21820l + ", appExitInfo=" + this.f21821m + "}";
    }
}
