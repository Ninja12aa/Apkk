package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
/* JADX INFO: loaded from: classes.dex */
public final class n extends CrashlyticsReport.f.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CrashlyticsReport.f.d.a f21942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CrashlyticsReport.f.d.c f21943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CrashlyticsReport.f.d.AbstractC0265d f21944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CrashlyticsReport.f.d.AbstractC0266f f21945f;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
    public static final class b extends CrashlyticsReport.f.d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f21946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CrashlyticsReport.f.d.a f21948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CrashlyticsReport.f.d.c f21949d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CrashlyticsReport.f.d.AbstractC0265d f21950e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CrashlyticsReport.f.d.AbstractC0266f f21951f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public byte f21952g;

        public b() {
        }

        public b(CrashlyticsReport.f.d dVar) {
            this.f21946a = dVar.e();
            this.f21947b = dVar.f();
            this.f21948c = dVar.a();
            this.f21949d = dVar.b();
            this.f21950e = dVar.c();
            this.f21951f = dVar.d();
            this.f21952g = (byte) 1;
        }

        public final n a() {
            String str;
            CrashlyticsReport.f.d.a aVar;
            CrashlyticsReport.f.d.c cVar;
            if (this.f21952g == 1 && (str = this.f21947b) != null && (aVar = this.f21948c) != null && (cVar = this.f21949d) != null) {
                return new n(this.f21946a, str, aVar, cVar, this.f21950e, this.f21951f);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((1 & this.f21952g) == 0) {
                sb2.append(" timestamp");
            }
            if (this.f21947b == null) {
                sb2.append(" type");
            }
            if (this.f21948c == null) {
                sb2.append(" app");
            }
            if (this.f21949d == null) {
                sb2.append(" device");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private n(long j10, String str, CrashlyticsReport.f.d.a aVar, CrashlyticsReport.f.d.c cVar, CrashlyticsReport.f.d.AbstractC0265d abstractC0265d, CrashlyticsReport.f.d.AbstractC0266f abstractC0266f) {
        this.f21940a = j10;
        this.f21941b = str;
        this.f21942c = aVar;
        this.f21943d = cVar;
        this.f21944e = abstractC0265d;
        this.f21945f = abstractC0266f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d
    @NonNull
    public final CrashlyticsReport.f.d.a a() {
        return this.f21942c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d
    @NonNull
    public final CrashlyticsReport.f.d.c b() {
        return this.f21943d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d
    public final CrashlyticsReport.f.d.AbstractC0265d c() {
        return this.f21944e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d
    public final CrashlyticsReport.f.d.AbstractC0266f d() {
        return this.f21945f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d
    public final long e() {
        return this.f21940a;
    }

    public final boolean equals(Object obj) {
        CrashlyticsReport.f.d.AbstractC0265d abstractC0265d;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.d)) {
            return false;
        }
        CrashlyticsReport.f.d dVar = (CrashlyticsReport.f.d) obj;
        if (this.f21940a == dVar.e() && this.f21941b.equals(dVar.f()) && this.f21942c.equals(dVar.a()) && this.f21943d.equals(dVar.b()) && ((abstractC0265d = this.f21944e) != null ? abstractC0265d.equals(dVar.c()) : dVar.c() == null)) {
            CrashlyticsReport.f.d.AbstractC0266f abstractC0266f = this.f21945f;
            if (abstractC0266f == null) {
                if (dVar.d() == null) {
                    return true;
                }
            } else if (abstractC0266f.equals(dVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d
    @NonNull
    public final String f() {
        return this.f21941b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d
    public final b g() {
        return new b(this);
    }

    public final int hashCode() {
        long j10 = this.f21940a;
        int iHashCode = (((((((((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * 1000003) ^ this.f21941b.hashCode()) * 1000003) ^ this.f21942c.hashCode()) * 1000003) ^ this.f21943d.hashCode()) * 1000003;
        CrashlyticsReport.f.d.AbstractC0265d abstractC0265d = this.f21944e;
        int iHashCode2 = (iHashCode ^ (abstractC0265d == null ? 0 : abstractC0265d.hashCode())) * 1000003;
        CrashlyticsReport.f.d.AbstractC0266f abstractC0266f = this.f21945f;
        return iHashCode2 ^ (abstractC0266f != null ? abstractC0266f.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.f21940a + ", type=" + this.f21941b + ", app=" + this.f21942c + ", device=" + this.f21943d + ", log=" + this.f21944e + ", rollouts=" + this.f21945f + "}";
    }
}
