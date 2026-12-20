package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
/* JADX INFO: loaded from: classes.dex */
public final class u extends CrashlyticsReport.f.d.a.b.e.AbstractC0262b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f22017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22018e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
    public static final class b extends CrashlyticsReport.f.d.a.b.e.AbstractC0262b.AbstractC0263a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f22019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f22020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f22021c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f22022d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f22023e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte f22024f;

        public final u a() {
            String str;
            if (this.f22024f == 7 && (str = this.f22020b) != null) {
                return new u(this.f22019a, str, this.f22021c, this.f22022d, this.f22023e);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f22024f & 1) == 0) {
                sb2.append(" pc");
            }
            if (this.f22020b == null) {
                sb2.append(" symbol");
            }
            if ((this.f22024f & 2) == 0) {
                sb2.append(" offset");
            }
            if ((this.f22024f & 4) == 0) {
                sb2.append(" importance");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private u(long j10, String str, String str2, long j11, int i10) {
        this.f22014a = j10;
        this.f22015b = str;
        this.f22016c = str2;
        this.f22017d = j11;
        this.f22018e = i10;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.e.AbstractC0262b
    public final String a() {
        return this.f22016c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.e.AbstractC0262b
    public final int b() {
        return this.f22018e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.e.AbstractC0262b
    public final long c() {
        return this.f22017d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.e.AbstractC0262b
    public final long d() {
        return this.f22014a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.a.b.e.AbstractC0262b
    @NonNull
    public final String e() {
        return this.f22015b;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.d.a.b.e.AbstractC0262b)) {
            return false;
        }
        CrashlyticsReport.f.d.a.b.e.AbstractC0262b abstractC0262b = (CrashlyticsReport.f.d.a.b.e.AbstractC0262b) obj;
        return this.f22014a == abstractC0262b.d() && this.f22015b.equals(abstractC0262b.e()) && ((str = this.f22016c) != null ? str.equals(abstractC0262b.a()) : abstractC0262b.a() == null) && this.f22017d == abstractC0262b.c() && this.f22018e == abstractC0262b.b();
    }

    public final int hashCode() {
        long j10 = this.f22014a;
        int iHashCode = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f22015b.hashCode()) * 1000003;
        String str = this.f22016c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j11 = this.f22017d;
        return ((iHashCode2 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f22018e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Frame{pc=");
        sb2.append(this.f22014a);
        sb2.append(", symbol=");
        sb2.append(this.f22015b);
        sb2.append(", file=");
        sb2.append(this.f22016c);
        sb2.append(", offset=");
        sb2.append(this.f22017d);
        sb2.append(", importance=");
        return p183l7.h.g(sb2, this.f22018e, "}");
    }
}
