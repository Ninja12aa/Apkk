package j$.time.zone;

import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class b implements Comparable, Serializable {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f10733e = 0;
    private static final long serialVersionUID = -6946044323557704546L;

    /* renamed from: a, reason: collision with root package name */
    public final long f10734a;

    /* renamed from: b, reason: collision with root package name */
    public final LocalDateTime f10735b;

    /* renamed from: c, reason: collision with root package name */
    public final ZoneOffset f10736c;

    /* renamed from: d, reason: collision with root package name */
    public final ZoneOffset f10737d;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return j$.com.android.tools.r8.a.b(this.f10734a, ((b) obj).f10734a);
    }

    public b(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f10734a = localDateTime.w(zoneOffset);
        this.f10735b = localDateTime;
        this.f10736c = zoneOffset;
        this.f10737d = zoneOffset2;
    }

    public b(long j, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f10734a = j;
        this.f10735b = LocalDateTime.P(j, 0, zoneOffset);
        this.f10736c = zoneOffset;
        this.f10737d = zoneOffset2;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 2, this);
    }

    public final boolean s() {
        return this.f10737d.f10512b > this.f10736c.f10512b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f10734a == bVar.f10734a && this.f10736c.equals(bVar.f10736c) && this.f10737d.equals(bVar.f10737d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f10735b.hashCode() ^ this.f10736c.f10512b) ^ Integer.rotateLeft(this.f10737d.f10512b, 16);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Transition[");
        sb.append(s() ? "Gap" : "Overlap");
        sb.append(" at ");
        sb.append(this.f10735b);
        sb.append(this.f10736c);
        sb.append(" to ");
        sb.append(this.f10737d);
        sb.append(']');
        return sb.toString();
    }
}
