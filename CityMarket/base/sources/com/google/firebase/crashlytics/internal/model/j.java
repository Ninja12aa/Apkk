package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session.java */
/* JADX INFO: loaded from: classes.dex */
public final class j extends CrashlyticsReport.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f21884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f21885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f21886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CrashlyticsReport.f.a f21887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CrashlyticsReport.f.AbstractC0267f f21888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CrashlyticsReport.f.e f21889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CrashlyticsReport.f.c f21890j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<CrashlyticsReport.f.d> f21891k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f21892l;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session.java */
    public static final class b extends CrashlyticsReport.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21894b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f21895c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f21896d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Long f21897e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f21898f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public CrashlyticsReport.f.a f21899g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CrashlyticsReport.f.AbstractC0267f f21900h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CrashlyticsReport.f.e f21901i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CrashlyticsReport.f.c f21902j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<CrashlyticsReport.f.d> f21903k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f21904l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public byte f21905m;

        public b() {
        }

        public b(CrashlyticsReport.f fVar) {
            this.f21893a = fVar.f();
            this.f21894b = fVar.h();
            this.f21895c = fVar.b();
            this.f21896d = fVar.j();
            this.f21897e = fVar.d();
            this.f21898f = fVar.l();
            this.f21899g = fVar.a();
            this.f21900h = fVar.k();
            this.f21901i = fVar.i();
            this.f21902j = fVar.c();
            this.f21903k = fVar.e();
            this.f21904l = fVar.g();
            this.f21905m = (byte) 7;
        }

        public final j a() {
            String str;
            String str2;
            CrashlyticsReport.f.a aVar;
            if (this.f21905m == 7 && (str = this.f21893a) != null && (str2 = this.f21894b) != null && (aVar = this.f21899g) != null) {
                return new j(str, str2, this.f21895c, this.f21896d, this.f21897e, this.f21898f, aVar, this.f21900h, this.f21901i, this.f21902j, this.f21903k, this.f21904l);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f21893a == null) {
                sb2.append(" generator");
            }
            if (this.f21894b == null) {
                sb2.append(" identifier");
            }
            if ((this.f21905m & 1) == 0) {
                sb2.append(" startedAt");
            }
            if ((this.f21905m & 2) == 0) {
                sb2.append(" crashed");
            }
            if (this.f21899g == null) {
                sb2.append(" app");
            }
            if ((this.f21905m & 4) == 0) {
                sb2.append(" generatorType");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }

        public final b b(boolean z10) {
            this.f21898f = z10;
            this.f21905m = (byte) (this.f21905m | 2);
            return this;
        }
    }

    private j(String str, String str2, String str3, long j10, Long l9, boolean z10, CrashlyticsReport.f.a aVar, CrashlyticsReport.f.AbstractC0267f abstractC0267f, CrashlyticsReport.f.e eVar, CrashlyticsReport.f.c cVar, List<CrashlyticsReport.f.d> list, int i10) {
        this.f21881a = str;
        this.f21882b = str2;
        this.f21883c = str3;
        this.f21884d = j10;
        this.f21885e = l9;
        this.f21886f = z10;
        this.f21887g = aVar;
        this.f21888h = abstractC0267f;
        this.f21889i = eVar;
        this.f21890j = cVar;
        this.f21891k = list;
        this.f21892l = i10;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f
    @NonNull
    public final CrashlyticsReport.f.a a() {
        return this.f21887g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f
    public final String b() {
        return this.f21883c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f
    public final CrashlyticsReport.f.c c() {
        return this.f21890j;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f
    public final Long d() {
        return this.f21885e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f
    public final List<CrashlyticsReport.f.d> e() {
        return this.f21891k;
    }

    public final boolean equals(Object obj) {
        String str;
        Long l9;
        CrashlyticsReport.f.AbstractC0267f abstractC0267f;
        CrashlyticsReport.f.e eVar;
        CrashlyticsReport.f.c cVar;
        List<CrashlyticsReport.f.d> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f)) {
            return false;
        }
        CrashlyticsReport.f fVar = (CrashlyticsReport.f) obj;
        return this.f21881a.equals(fVar.f()) && this.f21882b.equals(fVar.h()) && ((str = this.f21883c) != null ? str.equals(fVar.b()) : fVar.b() == null) && this.f21884d == fVar.j() && ((l9 = this.f21885e) != null ? l9.equals(fVar.d()) : fVar.d() == null) && this.f21886f == fVar.l() && this.f21887g.equals(fVar.a()) && ((abstractC0267f = this.f21888h) != null ? abstractC0267f.equals(fVar.k()) : fVar.k() == null) && ((eVar = this.f21889i) != null ? eVar.equals(fVar.i()) : fVar.i() == null) && ((cVar = this.f21890j) != null ? cVar.equals(fVar.c()) : fVar.c() == null) && ((list = this.f21891k) != null ? list.equals(fVar.e()) : fVar.e() == null) && this.f21892l == fVar.g();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f
    @NonNull
    public final String f() {
        return this.f21881a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f
    public final int g() {
        return this.f21892l;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f
    @NonNull
    public final String h() {
        return this.f21882b;
    }

    public final int hashCode() {
        int iHashCode = (((this.f21881a.hashCode() ^ 1000003) * 1000003) ^ this.f21882b.hashCode()) * 1000003;
        String str = this.f21883c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j10 = this.f21884d;
        int i10 = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003;
        Long l9 = this.f21885e;
        int iHashCode3 = (((((i10 ^ (l9 == null ? 0 : l9.hashCode())) * 1000003) ^ (this.f21886f ? 1231 : 1237)) * 1000003) ^ this.f21887g.hashCode()) * 1000003;
        CrashlyticsReport.f.AbstractC0267f abstractC0267f = this.f21888h;
        int iHashCode4 = (iHashCode3 ^ (abstractC0267f == null ? 0 : abstractC0267f.hashCode())) * 1000003;
        CrashlyticsReport.f.e eVar = this.f21889i;
        int iHashCode5 = (iHashCode4 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        CrashlyticsReport.f.c cVar = this.f21890j;
        int iHashCode6 = (iHashCode5 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List<CrashlyticsReport.f.d> list = this.f21891k;
        return ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.f21892l;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f
    public final CrashlyticsReport.f.e i() {
        return this.f21889i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f
    public final long j() {
        return this.f21884d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f
    public final CrashlyticsReport.f.AbstractC0267f k() {
        return this.f21888h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f
    public final boolean l() {
        return this.f21886f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f
    public final b m() {
        return new b(this);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Session{generator=");
        sb2.append(this.f21881a);
        sb2.append(", identifier=");
        sb2.append(this.f21882b);
        sb2.append(", appQualitySessionId=");
        sb2.append(this.f21883c);
        sb2.append(", startedAt=");
        sb2.append(this.f21884d);
        sb2.append(", endedAt=");
        sb2.append(this.f21885e);
        sb2.append(", crashed=");
        sb2.append(this.f21886f);
        sb2.append(", app=");
        sb2.append(this.f21887g);
        sb2.append(", user=");
        sb2.append(this.f21888h);
        sb2.append(", os=");
        sb2.append(this.f21889i);
        sb2.append(", device=");
        sb2.append(this.f21890j);
        sb2.append(", events=");
        sb2.append(this.f21891k);
        sb2.append(", generatorType=");
        return p183l7.h.g(sb2, this.f21892l, "}");
    }
}
