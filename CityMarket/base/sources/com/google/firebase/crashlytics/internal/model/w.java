package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
/* JADX INFO: loaded from: classes.dex */
public final class w extends CrashlyticsReport.f.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Double f22034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f22036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f22038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f22039f;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
    public static final class b extends CrashlyticsReport.f.d.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Double f22040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f22042c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f22043d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f22044e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f22045f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public byte f22046g;

        public final w a() {
            if (this.f22046g == 31) {
                return new w(this.f22040a, this.f22041b, this.f22042c, this.f22043d, this.f22044e, this.f22045f);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f22046g & 1) == 0) {
                sb2.append(" batteryVelocity");
            }
            if ((this.f22046g & 2) == 0) {
                sb2.append(" proximityOn");
            }
            if ((this.f22046g & 4) == 0) {
                sb2.append(" orientation");
            }
            if ((this.f22046g & 8) == 0) {
                sb2.append(" ramUsed");
            }
            if ((this.f22046g & 16) == 0) {
                sb2.append(" diskUsed");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private w(Double d10, int i10, boolean z10, int i11, long j10, long j11) {
        this.f22034a = d10;
        this.f22035b = i10;
        this.f22036c = z10;
        this.f22037d = i11;
        this.f22038e = j10;
        this.f22039f = j11;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.c
    public final Double a() {
        return this.f22034a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.c
    public final int b() {
        return this.f22035b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.c
    public final long c() {
        return this.f22039f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.c
    public final int d() {
        return this.f22037d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.c
    public final long e() {
        return this.f22038e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.d.c)) {
            return false;
        }
        CrashlyticsReport.f.d.c cVar = (CrashlyticsReport.f.d.c) obj;
        Double d10 = this.f22034a;
        if (d10 != null ? d10.equals(cVar.a()) : cVar.a() == null) {
            if (this.f22035b == cVar.b() && this.f22036c == cVar.f() && this.f22037d == cVar.d() && this.f22038e == cVar.e() && this.f22039f == cVar.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.c
    public final boolean f() {
        return this.f22036c;
    }

    public final int hashCode() {
        Double d10 = this.f22034a;
        int iHashCode = ((((((((d10 == null ? 0 : d10.hashCode()) ^ 1000003) * 1000003) ^ this.f22035b) * 1000003) ^ (this.f22036c ? 1231 : 1237)) * 1000003) ^ this.f22037d) * 1000003;
        long j10 = this.f22038e;
        long j11 = this.f22039f;
        return ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{batteryLevel=");
        sb2.append(this.f22034a);
        sb2.append(", batteryVelocity=");
        sb2.append(this.f22035b);
        sb2.append(", proximityOn=");
        sb2.append(this.f22036c);
        sb2.append(", orientation=");
        sb2.append(this.f22037d);
        sb2.append(", ramUsed=");
        sb2.append(this.f22038e);
        sb2.append(", diskUsed=");
        return android.support.v4.media.session.c.l(sb2, this.f22039f, "}");
    }
}
