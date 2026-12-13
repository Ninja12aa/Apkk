package j$.time.zone;

import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class b implements Comparable, Serializable {
    private static final long serialVersionUID = -6946044323557704546L;

    /* renamed from: a, reason: collision with root package name */
    private final long f13244a;

    /* renamed from: b, reason: collision with root package name */
    private final LocalDateTime f13245b;

    /* renamed from: c, reason: collision with root package name */
    private final ZoneOffset f13246c;

    /* renamed from: d, reason: collision with root package name */
    private final ZoneOffset f13247d;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f13244a, ((b) obj).f13244a);
    }

    b(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f13244a = localDateTime.b0(zoneOffset);
        this.f13245b = localDateTime;
        this.f13246c = zoneOffset;
        this.f13247d = zoneOffset2;
    }

    b(long j9, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f13244a = j9;
        this.f13245b = LocalDateTime.l0(j9, 0, zoneOffset);
        this.f13246c = zoneOffset;
        this.f13247d = zoneOffset2;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 2, this);
    }

    final void writeExternal(ObjectOutput objectOutput) {
        a.c(this.f13244a, objectOutput);
        a.d(this.f13246c, objectOutput);
        a.d(this.f13247d, objectOutput);
    }

    public final long Q() {
        return this.f13244a;
    }

    public final LocalDateTime s() {
        return this.f13245b;
    }

    public final ZoneOffset U() {
        return this.f13246c;
    }

    public final ZoneOffset K() {
        return this.f13247d;
    }

    public final j$.time.e C() {
        return j$.time.e.U(this.f13247d.e0() - this.f13246c.e0());
    }

    public final LocalDateTime q() {
        return this.f13245b.n0(this.f13247d.e0() - this.f13246c.e0());
    }

    public final boolean Y() {
        return this.f13247d.e0() > this.f13246c.e0();
    }

    final List V() {
        return Y() ? Collections.EMPTY_LIST : j$.time.b.b(new Object[]{this.f13246c, this.f13247d});
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f13244a == bVar.f13244a && this.f13246c.equals(bVar.f13246c) && this.f13247d.equals(bVar.f13247d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f13245b.hashCode() ^ this.f13246c.hashCode()) ^ Integer.rotateLeft(this.f13247d.hashCode(), 16);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Transition[");
        sb.append(Y() ? "Gap" : "Overlap");
        sb.append(" at ");
        sb.append(this.f13245b);
        sb.append(this.f13246c);
        sb.append(" to ");
        sb.append(this.f13247d);
        sb.append(']');
        return sb.toString();
    }
}
