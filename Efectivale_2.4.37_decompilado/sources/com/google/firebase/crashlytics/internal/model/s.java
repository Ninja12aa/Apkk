package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class s extends CrashlyticsReport.e.d.c {

    /* renamed from: a, reason: collision with root package name */
    private final Double f10849a;

    /* renamed from: b, reason: collision with root package name */
    private final int f10850b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f10851c;

    /* renamed from: d, reason: collision with root package name */
    private final int f10852d;

    /* renamed from: e, reason: collision with root package name */
    private final long f10853e;

    /* renamed from: f, reason: collision with root package name */
    private final long f10854f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.e.d.c.a {

        /* renamed from: a, reason: collision with root package name */
        private Double f10855a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f10856b;

        /* renamed from: c, reason: collision with root package name */
        private Boolean f10857c;

        /* renamed from: d, reason: collision with root package name */
        private Integer f10858d;

        /* renamed from: e, reason: collision with root package name */
        private Long f10859e;

        /* renamed from: f, reason: collision with root package name */
        private Long f10860f;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.c.a
        public CrashlyticsReport.e.d.c a() {
            String str = "";
            if (this.f10856b == null) {
                str = " batteryVelocity";
            }
            if (this.f10857c == null) {
                str = str + " proximityOn";
            }
            if (this.f10858d == null) {
                str = str + " orientation";
            }
            if (this.f10859e == null) {
                str = str + " ramUsed";
            }
            if (this.f10860f == null) {
                str = str + " diskUsed";
            }
            if (str.isEmpty()) {
                return new s(this.f10855a, this.f10856b.intValue(), this.f10857c.booleanValue(), this.f10858d.intValue(), this.f10859e.longValue(), this.f10860f.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.c.a
        public CrashlyticsReport.e.d.c.a b(Double d6) {
            this.f10855a = d6;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.c.a
        public CrashlyticsReport.e.d.c.a c(int i6) {
            this.f10856b = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.c.a
        public CrashlyticsReport.e.d.c.a d(long j6) {
            this.f10860f = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.c.a
        public CrashlyticsReport.e.d.c.a e(int i6) {
            this.f10858d = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.c.a
        public CrashlyticsReport.e.d.c.a f(boolean z6) {
            this.f10857c = Boolean.valueOf(z6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.c.a
        public CrashlyticsReport.e.d.c.a g(long j6) {
            this.f10859e = Long.valueOf(j6);
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.c
    public Double b() {
        return this.f10849a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.c
    public int c() {
        return this.f10850b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.c
    public long d() {
        return this.f10854f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.c
    public int e() {
        return this.f10852d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d.c) {
            CrashlyticsReport.e.d.c cVar = (CrashlyticsReport.e.d.c) obj;
            Double d6 = this.f10849a;
            if (d6 != null ? d6.equals(cVar.b()) : cVar.b() == null) {
                if (this.f10850b == cVar.c() && this.f10851c == cVar.g() && this.f10852d == cVar.e() && this.f10853e == cVar.f() && this.f10854f == cVar.d()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.c
    public long f() {
        return this.f10853e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.c
    public boolean g() {
        return this.f10851c;
    }

    public int hashCode() {
        int hashCode;
        int i6;
        Double d6 = this.f10849a;
        if (d6 == null) {
            hashCode = 0;
        } else {
            hashCode = d6.hashCode();
        }
        int i7 = (((hashCode ^ 1000003) * 1000003) ^ this.f10850b) * 1000003;
        if (this.f10851c) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int i8 = (((i7 ^ i6) * 1000003) ^ this.f10852d) * 1000003;
        long j6 = this.f10853e;
        long j7 = this.f10854f;
        return ((i8 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)));
    }

    public String toString() {
        return "Device{batteryLevel=" + this.f10849a + ", batteryVelocity=" + this.f10850b + ", proximityOn=" + this.f10851c + ", orientation=" + this.f10852d + ", ramUsed=" + this.f10853e + ", diskUsed=" + this.f10854f + "}";
    }

    private s(Double d6, int i6, boolean z6, int i7, long j6, long j7) {
        this.f10849a = d6;
        this.f10850b = i6;
        this.f10851c = z6;
        this.f10852d = i7;
        this.f10853e = j6;
        this.f10854f = j7;
    }
}
