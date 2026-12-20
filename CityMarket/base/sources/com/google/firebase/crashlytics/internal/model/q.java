package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
/* JADX INFO: loaded from: classes.dex */
public final class q extends CrashlyticsReport.f.d.a.b.AbstractC0255a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f21981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21983d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
    public static final class b extends CrashlyticsReport.f.d.a.b.AbstractC0255a.AbstractC0256a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f21984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f21985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f21986c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f21987d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f21988e;

        public final q a() {
            String str;
            if (this.f21988e == 3 && (str = this.f21986c) != null) {
                return new q(this.f21984a, this.f21985b, str, this.f21987d);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f21988e & 1) == 0) {
                sb2.append(" baseAddress");
            }
            if ((this.f21988e & 2) == 0) {
                sb2.append(" size");
            }
            if (this.f21986c == null) {
                sb2.append(" name");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private q(long j10, long j11, String str, String str2) {
        this.f21980a = j10;
        this.f21981b = j11;
        this.f21982c = str;
        this.f21983d = str2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.AbstractC0255a
    @NonNull
    public final long a() {
        return this.f21980a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.AbstractC0255a
    @NonNull
    public final String b() {
        return this.f21982c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.AbstractC0255a
    public final long c() {
        return this.f21981b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.AbstractC0255a
    public final String d() {
        return this.f21983d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.d.a.b.AbstractC0255a)) {
            return false;
        }
        CrashlyticsReport.f.d.a.b.AbstractC0255a abstractC0255a = (CrashlyticsReport.f.d.a.b.AbstractC0255a) obj;
        if (this.f21980a == abstractC0255a.a() && this.f21981b == abstractC0255a.c() && this.f21982c.equals(abstractC0255a.b())) {
            String str = this.f21983d;
            if (str == null) {
                if (abstractC0255a.d() == null) {
                    return true;
                }
            } else if (str.equals(abstractC0255a.d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f21980a;
        long j11 = this.f21981b;
        int iHashCode = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f21982c.hashCode()) * 1000003;
        String str = this.f21983d;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BinaryImage{baseAddress=");
        sb2.append(this.f21980a);
        sb2.append(", size=");
        sb2.append(this.f21981b);
        sb2.append(", name=");
        sb2.append(this.f21982c);
        sb2.append(", uuid=");
        return p246p8.a.h(this.f21983d, "}", sb2);
    }
}
