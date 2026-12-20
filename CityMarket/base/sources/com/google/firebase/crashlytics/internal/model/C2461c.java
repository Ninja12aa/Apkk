package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2461c extends CrashlyticsReport.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f21839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f21840f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f21841g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f21842h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<CrashlyticsReport.a.AbstractC0251a> f21843i;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.c$b */
    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
    public static final class b extends CrashlyticsReport.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f21847d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f21848e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f21849f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f21850g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f21851h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public List<CrashlyticsReport.a.AbstractC0251a> f21852i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte f21853j;

        public final C2461c a() {
            String str;
            if (this.f21853j == 63 && (str = this.f21845b) != null) {
                return new C2461c(this.f21844a, str, this.f21846c, this.f21847d, this.f21848e, this.f21849f, this.f21850g, this.f21851h, this.f21852i);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f21853j & 1) == 0) {
                sb2.append(" pid");
            }
            if (this.f21845b == null) {
                sb2.append(" processName");
            }
            if ((this.f21853j & 2) == 0) {
                sb2.append(" reasonCode");
            }
            if ((this.f21853j & 4) == 0) {
                sb2.append(" importance");
            }
            if ((this.f21853j & 8) == 0) {
                sb2.append(" pss");
            }
            if ((this.f21853j & 16) == 0) {
                sb2.append(" rss");
            }
            if ((this.f21853j & 32) == 0) {
                sb2.append(" timestamp");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private C2461c(int i10, String str, int i11, int i12, long j10, long j11, long j12, String str2, List<CrashlyticsReport.a.AbstractC0251a> list) {
        this.f21835a = i10;
        this.f21836b = str;
        this.f21837c = i11;
        this.f21838d = i12;
        this.f21839e = j10;
        this.f21840f = j11;
        this.f21841g = j12;
        this.f21842h = str2;
        this.f21843i = list;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    public final List<CrashlyticsReport.a.AbstractC0251a> a() {
        return this.f21843i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    @NonNull
    public final int b() {
        return this.f21838d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    @NonNull
    public final int c() {
        return this.f21835a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    @NonNull
    public final String d() {
        return this.f21836b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    @NonNull
    public final long e() {
        return this.f21839e;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.a)) {
            return false;
        }
        CrashlyticsReport.a aVar = (CrashlyticsReport.a) obj;
        if (this.f21835a == aVar.c() && this.f21836b.equals(aVar.d()) && this.f21837c == aVar.f() && this.f21838d == aVar.b() && this.f21839e == aVar.e() && this.f21840f == aVar.g() && this.f21841g == aVar.h() && ((str = this.f21842h) != null ? str.equals(aVar.i()) : aVar.i() == null)) {
            List<CrashlyticsReport.a.AbstractC0251a> list = this.f21843i;
            if (list == null) {
                if (aVar.a() == null) {
                    return true;
                }
            } else if (list.equals(aVar.a())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    @NonNull
    public final int f() {
        return this.f21837c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    @NonNull
    public final long g() {
        return this.f21840f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    @NonNull
    public final long h() {
        return this.f21841g;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f21835a ^ 1000003) * 1000003) ^ this.f21836b.hashCode()) * 1000003) ^ this.f21837c) * 1000003) ^ this.f21838d) * 1000003;
        long j10 = this.f21839e;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f21840f;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f21841g;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        String str = this.f21842h;
        int iHashCode2 = (i12 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<CrashlyticsReport.a.AbstractC0251a> list = this.f21843i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.a
    public final String i() {
        return this.f21842h;
    }

    public final String toString() {
        return "ApplicationExitInfo{pid=" + this.f21835a + ", processName=" + this.f21836b + ", reasonCode=" + this.f21837c + ", importance=" + this.f21838d + ", pss=" + this.f21839e + ", rss=" + this.f21840f + ", timestamp=" + this.f21841g + ", traceFile=" + this.f21842h + ", buildIdMappingForArch=" + this.f21843i + "}";
    }
}
