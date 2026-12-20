package com.google.android.datatransport.runtime.backends;

/* JADX INFO: compiled from: AutoValue_BackendResponse.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends BackendResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BackendResponse.Status f17082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17084c;

    public a(BackendResponse.Status status, long j10, String str) {
        if (status == null) {
            throw new NullPointerException("Null status");
        }
        this.f17082a = status;
        this.f17083b = j10;
        this.f17084c = str;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public final long a() {
        return this.f17083b;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public final BackendResponse.Status b() {
        return this.f17082a;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public final String c() {
        return this.f17084c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackendResponse)) {
            return false;
        }
        BackendResponse backendResponse = (BackendResponse) obj;
        if (this.f17082a.equals(backendResponse.b()) && this.f17083b == backendResponse.a()) {
            String str = this.f17084c;
            if (str == null) {
                if (backendResponse.c() == null) {
                    return true;
                }
            } else if (str.equals(backendResponse.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f17082a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f17083b;
        int i10 = (iHashCode ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003;
        String str = this.f17084c;
        return i10 ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackendResponse{status=");
        sb2.append(this.f17082a);
        sb2.append(", nextRequestWaitMillis=");
        sb2.append(this.f17083b);
        sb2.append(", updatedPseudonymousId=");
        return p246p8.a.h(this.f17084c, "}", sb2);
    }
}
