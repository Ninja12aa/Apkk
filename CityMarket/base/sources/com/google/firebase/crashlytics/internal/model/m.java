package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
/* JADX INFO: loaded from: classes.dex */
public final class m extends CrashlyticsReport.f.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f21924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f21925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f21926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f21928h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f21929i;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
    public static final class b extends CrashlyticsReport.f.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21932c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f21933d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f21934e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f21935f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f21936g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f21937h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f21938i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte f21939j;

        public final m a() {
            String str;
            String str2;
            String str3;
            if (this.f21939j == 63 && (str = this.f21931b) != null && (str2 = this.f21937h) != null && (str3 = this.f21938i) != null) {
                return new m(this.f21930a, str, this.f21932c, this.f21933d, this.f21934e, this.f21935f, this.f21936g, str2, str3);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f21939j & 1) == 0) {
                sb2.append(" arch");
            }
            if (this.f21931b == null) {
                sb2.append(" model");
            }
            if ((this.f21939j & 2) == 0) {
                sb2.append(" cores");
            }
            if ((this.f21939j & 4) == 0) {
                sb2.append(" ram");
            }
            if ((this.f21939j & 8) == 0) {
                sb2.append(" diskSpace");
            }
            if ((this.f21939j & 16) == 0) {
                sb2.append(" simulator");
            }
            if ((this.f21939j & 32) == 0) {
                sb2.append(" state");
            }
            if (this.f21937h == null) {
                sb2.append(" manufacturer");
            }
            if (this.f21938i == null) {
                sb2.append(" modelClass");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private m(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.f21921a = i10;
        this.f21922b = str;
        this.f21923c = i11;
        this.f21924d = j10;
        this.f21925e = j11;
        this.f21926f = z10;
        this.f21927g = i12;
        this.f21928h = str2;
        this.f21929i = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.c
    @NonNull
    public final int a() {
        return this.f21921a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.c
    public final int b() {
        return this.f21923c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.c
    public final long c() {
        return this.f21925e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.c
    @NonNull
    public final String d() {
        return this.f21928h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.c
    @NonNull
    public final String e() {
        return this.f21922b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.c)) {
            return false;
        }
        CrashlyticsReport.f.c cVar = (CrashlyticsReport.f.c) obj;
        return this.f21921a == cVar.a() && this.f21922b.equals(cVar.e()) && this.f21923c == cVar.b() && this.f21924d == cVar.g() && this.f21925e == cVar.c() && this.f21926f == cVar.i() && this.f21927g == cVar.h() && this.f21928h.equals(cVar.d()) && this.f21929i.equals(cVar.f());
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.c
    @NonNull
    public final String f() {
        return this.f21929i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.c
    public final long g() {
        return this.f21924d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.c
    public final int h() {
        return this.f21927g;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f21921a ^ 1000003) * 1000003) ^ this.f21922b.hashCode()) * 1000003) ^ this.f21923c) * 1000003;
        long j10 = this.f21924d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f21925e;
        return ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f21926f ? 1231 : 1237)) * 1000003) ^ this.f21927g) * 1000003) ^ this.f21928h.hashCode()) * 1000003) ^ this.f21929i.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.c
    public final boolean i() {
        return this.f21926f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{arch=");
        sb2.append(this.f21921a);
        sb2.append(", model=");
        sb2.append(this.f21922b);
        sb2.append(", cores=");
        sb2.append(this.f21923c);
        sb2.append(", ram=");
        sb2.append(this.f21924d);
        sb2.append(", diskSpace=");
        sb2.append(this.f21925e);
        sb2.append(", simulator=");
        sb2.append(this.f21926f);
        sb2.append(", state=");
        sb2.append(this.f21927g);
        sb2.append(", manufacturer=");
        sb2.append(this.f21928h);
        sb2.append(", modelClass=");
        return p246p8.a.h(this.f21929i, "}", sb2);
    }
}
