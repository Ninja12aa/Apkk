package com.google.android.datatransport.runtime.scheduling.persistence;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b extends h {

    /* renamed from: a, reason: collision with root package name */
    private final long f6894a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.k f6895b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.f f6896c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(long j6, com.google.android.datatransport.runtime.k kVar, com.google.android.datatransport.runtime.f fVar) {
        this.f6894a = j6;
        if (kVar != null) {
            this.f6895b = kVar;
            if (fVar != null) {
                this.f6896c = fVar;
                return;
            }
            throw new NullPointerException("Null event");
        }
        throw new NullPointerException("Null transportContext");
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.h
    public com.google.android.datatransport.runtime.f b() {
        return this.f6896c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.h
    public long c() {
        return this.f6894a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.h
    public com.google.android.datatransport.runtime.k d() {
        return this.f6895b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f6894a == hVar.c() && this.f6895b.equals(hVar.d()) && this.f6896c.equals(hVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j6 = this.f6894a;
        return ((((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ this.f6895b.hashCode()) * 1000003) ^ this.f6896c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f6894a + ", transportContext=" + this.f6895b + ", event=" + this.f6896c + "}";
    }
}
