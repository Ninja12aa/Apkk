package e3;

import h3.InterfaceC0781a;
import java.util.HashMap;

/* renamed from: e3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0680a {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0781a f11535a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f11536b;

    public C0680a(InterfaceC0781a interfaceC0781a, HashMap hashMap) {
        this.f11535a = interfaceC0781a;
        this.f11536b = hashMap;
    }

    public final long a(V2.d dVar, long j9, int i9) {
        long d4 = j9 - this.f11535a.d();
        b bVar = (b) this.f11536b.get(dVar);
        long j10 = bVar.f11537a;
        return Math.min(Math.max((long) (Math.pow(3.0d, i9 - 1) * j10 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j10 > 1 ? j10 : 2L) * r12))), d4), bVar.f11538b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0680a)) {
            return false;
        }
        C0680a c0680a = (C0680a) obj;
        return this.f11535a.equals(c0680a.f11535a) && this.f11536b.equals(c0680a.f11536b);
    }

    public final int hashCode() {
        return ((this.f11535a.hashCode() ^ 1000003) * 1000003) ^ this.f11536b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f11535a + ", values=" + this.f11536b + "}";
    }
}
