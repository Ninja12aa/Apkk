package com.google.firebase.installations.local;

import androidx.annotation.NonNull;
import p183l7.i;

/* JADX INFO: compiled from: AutoValue_PersistedInstallationEntry.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends com.google.firebase.installations.local.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PersistedInstallation.RegistrationStatus f22172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f22174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f22175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f22176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f22177h;

    /* JADX INFO: compiled from: AutoValue_PersistedInstallationEntry.java */
    public static final class b extends com.google.firebase.installations.local.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public PersistedInstallation.RegistrationStatus f22179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f22180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f22181d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f22182e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f22183f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f22184g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte f22185h;

        public b() {
        }

        public b(com.google.firebase.installations.local.b bVar) {
            this.f22178a = bVar.c();
            this.f22179b = bVar.f();
            this.f22180c = bVar.a();
            this.f22181d = bVar.e();
            this.f22182e = bVar.b();
            this.f22183f = bVar.g();
            this.f22184g = bVar.d();
            this.f22185h = (byte) 3;
        }

        public final a a() {
            if (this.f22185h == 3 && this.f22179b != null) {
                return new a(this.f22178a, this.f22179b, this.f22180c, this.f22181d, this.f22182e, this.f22183f, this.f22184g);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f22179b == null) {
                sb2.append(" registrationStatus");
            }
            if ((this.f22185h & 1) == 0) {
                sb2.append(" expiresInSecs");
            }
            if ((this.f22185h & 2) == 0) {
                sb2.append(" tokenCreationEpochInSecs");
            }
            throw new IllegalStateException(i.i(sb2, "Missing required properties:"));
        }

        public final b b(long j10) {
            this.f22182e = j10;
            this.f22185h = (byte) (this.f22185h | 1);
            return this;
        }

        public final b c(PersistedInstallation.RegistrationStatus registrationStatus) {
            if (registrationStatus == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f22179b = registrationStatus;
            return this;
        }

        public final b d(long j10) {
            this.f22183f = j10;
            this.f22185h = (byte) (this.f22185h | 2);
            return this;
        }
    }

    private a(String str, PersistedInstallation.RegistrationStatus registrationStatus, String str2, String str3, long j10, long j11, String str4) {
        this.f22171b = str;
        this.f22172c = registrationStatus;
        this.f22173d = str2;
        this.f22174e = str3;
        this.f22175f = j10;
        this.f22176g = j11;
        this.f22177h = str4;
    }

    @Override // com.google.firebase.installations.local.b
    public final String a() {
        return this.f22173d;
    }

    @Override // com.google.firebase.installations.local.b
    public final long b() {
        return this.f22175f;
    }

    @Override // com.google.firebase.installations.local.b
    public final String c() {
        return this.f22171b;
    }

    @Override // com.google.firebase.installations.local.b
    public final String d() {
        return this.f22177h;
    }

    @Override // com.google.firebase.installations.local.b
    public final String e() {
        return this.f22174e;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.firebase.installations.local.b)) {
            return false;
        }
        com.google.firebase.installations.local.b bVar = (com.google.firebase.installations.local.b) obj;
        String str3 = this.f22171b;
        if (str3 != null ? str3.equals(bVar.c()) : bVar.c() == null) {
            if (this.f22172c.equals(bVar.f()) && ((str = this.f22173d) != null ? str.equals(bVar.a()) : bVar.a() == null) && ((str2 = this.f22174e) != null ? str2.equals(bVar.e()) : bVar.e() == null) && this.f22175f == bVar.b() && this.f22176g == bVar.g()) {
                String str4 = this.f22177h;
                if (str4 == null) {
                    if (bVar.d() == null) {
                        return true;
                    }
                } else if (str4.equals(bVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.installations.local.b
    @NonNull
    public final PersistedInstallation.RegistrationStatus f() {
        return this.f22172c;
    }

    @Override // com.google.firebase.installations.local.b
    public final long g() {
        return this.f22176g;
    }

    public final int hashCode() {
        String str = this.f22171b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f22172c.hashCode()) * 1000003;
        String str2 = this.f22173d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f22174e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j10 = this.f22175f;
        int i10 = (iHashCode3 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f22176g;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.f22177h;
        return (str4 != null ? str4.hashCode() : 0) ^ i11;
    }

    @Override // com.google.firebase.installations.local.b
    public final b i() {
        return new b(this);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb2.append(this.f22171b);
        sb2.append(", registrationStatus=");
        sb2.append(this.f22172c);
        sb2.append(", authToken=");
        sb2.append(this.f22173d);
        sb2.append(", refreshToken=");
        sb2.append(this.f22174e);
        sb2.append(", expiresInSecs=");
        sb2.append(this.f22175f);
        sb2.append(", tokenCreationEpochInSecs=");
        sb2.append(this.f22176g);
        sb2.append(", fisError=");
        return p246p8.a.h(this.f22177h, "}", sb2);
    }
}
