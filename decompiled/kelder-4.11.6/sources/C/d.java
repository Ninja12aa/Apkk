package C;

import B.InterfaceC0021i0;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final p f410a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0021i0 f411b;

    public d(p pVar, InterfaceC0021i0 interfaceC0021i0) {
        if (pVar == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.f410a = pVar;
        this.f411b = interfaceC0021i0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f410a.equals(dVar.f410a) && this.f411b.equals(dVar.f411b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f410a.hashCode() ^ 1000003) * 1000003) ^ this.f411b.hashCode();
    }

    public final String toString() {
        return "InputPacket{processingRequest=" + this.f410a + ", imageProxy=" + this.f411b + "}";
    }
}
