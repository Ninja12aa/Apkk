package com.google.android.datatransport.runtime.backends;

import com.google.android.datatransport.runtime.backends.e;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class b extends e {

    /* renamed from: a, reason: collision with root package name */
    private final e.a f6767a;

    /* renamed from: b, reason: collision with root package name */
    private final long f6768b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(e.a aVar, long j6) {
        if (aVar != null) {
            this.f6767a = aVar;
            this.f6768b = j6;
            return;
        }
        throw new NullPointerException("Null status");
    }

    @Override // com.google.android.datatransport.runtime.backends.e
    public long b() {
        return this.f6768b;
    }

    @Override // com.google.android.datatransport.runtime.backends.e
    public e.a c() {
        return this.f6767a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f6767a.equals(eVar.c()) && this.f6768b == eVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f6767a.hashCode() ^ 1000003) * 1000003;
        long j6 = this.f6768b;
        return hashCode ^ ((int) (j6 ^ (j6 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f6767a + ", nextRequestWaitMillis=" + this.f6768b + "}";
    }
}
