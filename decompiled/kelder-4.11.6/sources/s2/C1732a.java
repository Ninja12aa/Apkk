package s2;

import j2.EnumC1468d;
import java.util.HashMap;
import v2.InterfaceC1810a;

/* renamed from: s2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1732a {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1810a f11715a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f11716b;

    public C1732a(InterfaceC1810a interfaceC1810a, HashMap hashMap) {
        this.f11715a = interfaceC1810a;
        this.f11716b = hashMap;
    }

    public final long a(EnumC1468d enumC1468d, long j, int i5) {
        long a3 = j - this.f11715a.a();
        b bVar = (b) this.f11716b.get(enumC1468d);
        long j6 = bVar.f11717a;
        return Math.min(Math.max((long) (Math.pow(3.0d, i5 - 1) * j6 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j6 > 1 ? j6 : 2L) * r12))), a3), bVar.f11718b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1732a)) {
            return false;
        }
        C1732a c1732a = (C1732a) obj;
        return this.f11715a.equals(c1732a.f11715a) && this.f11716b.equals(c1732a.f11716b);
    }

    public final int hashCode() {
        return ((this.f11715a.hashCode() ^ 1000003) * 1000003) ^ this.f11716b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f11715a + ", values=" + this.f11716b + "}";
    }
}
