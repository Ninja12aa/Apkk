package k8;

import aa.k;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final a f30187a;

    /* renamed from: b, reason: collision with root package name */
    private final a f30188b;

    public e(a aVar, a aVar2) {
        k.g(aVar, "deviceOrientation");
        k.g(aVar2, "screenOrientation");
        this.f30187a = aVar;
        this.f30188b = aVar2;
    }

    public final a a() {
        return this.f30187a;
    }

    public final a b() {
        return this.f30188b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return k.a(this.f30187a, eVar.f30187a) && k.a(this.f30188b, eVar.f30188b);
    }

    public int hashCode() {
        a aVar = this.f30187a;
        int hashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
        a aVar2 = this.f30188b;
        return hashCode + (aVar2 != null ? aVar2.hashCode() : 0);
    }

    public String toString() {
        return "OrientationState(deviceOrientation=" + this.f30187a + ", screenOrientation=" + this.f30188b + ")";
    }
}
