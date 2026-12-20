package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
/* JADX INFO: loaded from: classes.dex */
public final class s extends CrashlyticsReport.f.d.a.b.AbstractC0259d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22002c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
    public static final class b extends CrashlyticsReport.f.d.a.b.AbstractC0259d.AbstractC0260a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f22004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f22005c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte f22006d;

        public final s a() {
            String str;
            String str2;
            if (this.f22006d == 1 && (str = this.f22003a) != null && (str2 = this.f22004b) != null) {
                return new s(str, str2, this.f22005c);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f22003a == null) {
                sb2.append(" name");
            }
            if (this.f22004b == null) {
                sb2.append(" code");
            }
            if ((1 & this.f22006d) == 0) {
                sb2.append(" address");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private s(String str, String str2, long j10) {
        this.f22000a = str;
        this.f22001b = str2;
        this.f22002c = j10;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.AbstractC0259d
    @NonNull
    public final long a() {
        return this.f22002c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.AbstractC0259d
    @NonNull
    public final String b() {
        return this.f22001b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.AbstractC0259d
    @NonNull
    public final String c() {
        return this.f22000a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.d.a.b.AbstractC0259d)) {
            return false;
        }
        CrashlyticsReport.f.d.a.b.AbstractC0259d abstractC0259d = (CrashlyticsReport.f.d.a.b.AbstractC0259d) obj;
        return this.f22000a.equals(abstractC0259d.c()) && this.f22001b.equals(abstractC0259d.b()) && this.f22002c == abstractC0259d.a();
    }

    public final int hashCode() {
        int iHashCode = (((this.f22000a.hashCode() ^ 1000003) * 1000003) ^ this.f22001b.hashCode()) * 1000003;
        long j10 = this.f22002c;
        return iHashCode ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Signal{name=");
        sb2.append(this.f22000a);
        sb2.append(", code=");
        sb2.append(this.f22001b);
        sb2.append(", address=");
        return android.support.v4.media.session.c.l(sb2, this.f22002c, "}");
    }
}
