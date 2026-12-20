package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1569b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1806p2 f17893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A1 f17894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile AbstractC1754m1 f17895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile InterfaceC1806p2 f17896d;

    public C1569b2(InterfaceC1806p2 interfaceC1806p2) {
        if (interfaceC1806p2 == null) {
            throw new IllegalArgumentException("message cannot be null");
        }
        this.f17896d = interfaceC1806p2;
        this.f17893a = interfaceC1806p2.a();
        A1 a10 = A1.f17265b;
        int i10 = C1585c1.f17929a;
        this.f17894b = A1.f17266c;
        this.f17895c = null;
    }

    public final InterfaceC1806p2 a() {
        try {
            return this.f17896d;
        } catch (C1603d2 unused) {
            this.f17894b.getClass();
            return this.f17893a;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1569b2)) {
            return a().equals(obj);
        }
        C1569b2 c1569b2 = (C1569b2) obj;
        if (this.f17895c == null || c1569b2.f17895c == null || this.f17894b != c1569b2.f17894b || !this.f17895c.equals(c1569b2.f17895c)) {
            return a().equals(c1569b2.a());
        }
        return true;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}
