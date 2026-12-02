package h2;

import java.util.HashMap;
import k2.InterfaceC1369a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: h2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1030a {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1369a f7654a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f7655b;

    public C1030a(InterfaceC1369a interfaceC1369a, HashMap hashMap) {
        this.f7654a = interfaceC1369a;
        this.f7655b = hashMap;
    }

    public final long a(Y1.d dVar, long j, int i6) {
        long j6;
        long d6 = j - this.f7654a.d();
        C1031b c1031b = (C1031b) this.f7655b.get(dVar);
        long j7 = c1031b.f7656a;
        int i7 = i6 - 1;
        if (j7 > 1) {
            j6 = j7;
        } else {
            j6 = 2;
        }
        return Math.min(Math.max((long) (Math.pow(3.0d, i7) * j7 * Math.max(1.0d, Math.log(10000.0d) / Math.log(j6 * i7))), d6), c1031b.f7657b);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C1030a) {
                C1030a c1030a = (C1030a) obj;
                if (this.f7654a.equals(c1030a.f7654a) && this.f7655b.equals(c1030a.f7655b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f7654a.hashCode() ^ 1000003) * 1000003) ^ this.f7655b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f7654a + ", values=" + this.f7655b + "}";
    }
}
