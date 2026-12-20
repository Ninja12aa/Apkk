package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.java */
/* JADX INFO: loaded from: classes.dex */
public final class y extends CrashlyticsReport.f.d.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CrashlyticsReport.f.d.e.b f22049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f22052d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.java */
    public static final class b extends CrashlyticsReport.f.d.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CrashlyticsReport.f.d.e.b f22053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f22054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f22055c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f22056d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f22057e;

        public final y a() {
            CrashlyticsReport.f.d.e.b bVar;
            String str;
            String str2;
            if (this.f22057e == 1 && (bVar = this.f22053a) != null && (str = this.f22054b) != null && (str2 = this.f22055c) != null) {
                return new y(bVar, str, str2, this.f22056d);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f22053a == null) {
                sb2.append(" rolloutVariant");
            }
            if (this.f22054b == null) {
                sb2.append(" parameterKey");
            }
            if (this.f22055c == null) {
                sb2.append(" parameterValue");
            }
            if ((1 & this.f22057e) == 0) {
                sb2.append(" templateVersion");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private y(CrashlyticsReport.f.d.e.b bVar, String str, String str2, long j10) {
        this.f22049a = bVar;
        this.f22050b = str;
        this.f22051c = str2;
        this.f22052d = j10;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.e
    @NonNull
    public final String a() {
        return this.f22050b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.e
    @NonNull
    public final String b() {
        return this.f22051c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.e
    @NonNull
    public final CrashlyticsReport.f.d.e.b c() {
        return this.f22049a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.e
    @NonNull
    public final long d() {
        return this.f22052d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.d.e)) {
            return false;
        }
        CrashlyticsReport.f.d.e eVar = (CrashlyticsReport.f.d.e) obj;
        return this.f22049a.equals(eVar.c()) && this.f22050b.equals(eVar.a()) && this.f22051c.equals(eVar.b()) && this.f22052d == eVar.d();
    }

    public final int hashCode() {
        int iHashCode = (((((this.f22049a.hashCode() ^ 1000003) * 1000003) ^ this.f22050b.hashCode()) * 1000003) ^ this.f22051c.hashCode()) * 1000003;
        long j10 = this.f22052d;
        return iHashCode ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb2.append(this.f22049a);
        sb2.append(", parameterKey=");
        sb2.append(this.f22050b);
        sb2.append(", parameterValue=");
        sb2.append(this.f22051c);
        sb2.append(", templateVersion=");
        return android.support.v4.media.session.c.l(sb2, this.f22052d, "}");
    }
}
