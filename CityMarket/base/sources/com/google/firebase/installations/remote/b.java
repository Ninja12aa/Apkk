package com.google.firebase.installations.remote;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_TokenResult.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends TokenResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f22197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TokenResult.ResponseCode f22198c;

    /* JADX INFO: renamed from: com.google.firebase.installations.remote.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_TokenResult.java */
    public static final class C0274b extends TokenResult.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f22200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public TokenResult.ResponseCode f22201c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte f22202d;

        public C0274b() {
        }

        public C0274b(TokenResult tokenResult) {
            this.f22199a = tokenResult.b();
            this.f22200b = tokenResult.c();
            this.f22201c = tokenResult.a();
            this.f22202d = (byte) 1;
        }

        public final b a() {
            if (this.f22202d == 1) {
                return new b(this.f22199a, this.f22200b, this.f22201c);
            }
            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
        }
    }

    private b(String str, long j10, TokenResult.ResponseCode responseCode) {
        this.f22196a = str;
        this.f22197b = j10;
        this.f22198c = responseCode;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    public final TokenResult.ResponseCode a() {
        return this.f22198c;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    public final String b() {
        return this.f22196a;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    @NonNull
    public final long c() {
        return this.f22197b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TokenResult)) {
            return false;
        }
        TokenResult tokenResult = (TokenResult) obj;
        String str = this.f22196a;
        if (str != null ? str.equals(tokenResult.b()) : tokenResult.b() == null) {
            if (this.f22197b == tokenResult.c()) {
                TokenResult.ResponseCode responseCode = this.f22198c;
                if (responseCode == null) {
                    if (tokenResult.a() == null) {
                        return true;
                    }
                } else if (responseCode.equals(tokenResult.a())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f22196a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j10 = this.f22197b;
        int i10 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003;
        TokenResult.ResponseCode responseCode = this.f22198c;
        return (responseCode != null ? responseCode.hashCode() : 0) ^ i10;
    }

    public final String toString() {
        return "TokenResult{token=" + this.f22196a + ", tokenExpirationTimestamp=" + this.f22197b + ", responseCode=" + this.f22198c + "}";
    }
}
