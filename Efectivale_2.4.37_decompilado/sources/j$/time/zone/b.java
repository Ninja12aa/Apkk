package j$.time.zone;

import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class b implements Comparable, Serializable {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f12333e = 0;
    private static final long serialVersionUID = -6946044323557704546L;

    /* renamed from: a, reason: collision with root package name */
    public final long f12334a;

    /* renamed from: b, reason: collision with root package name */
    public final LocalDateTime f12335b;

    /* renamed from: c, reason: collision with root package name */
    public final ZoneOffset f12336c;

    /* renamed from: d, reason: collision with root package name */
    public final ZoneOffset f12337d;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f12334a, ((b) obj).f12334a);
    }

    public b(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        localDateTime.getClass();
        this.f12334a = j$.com.android.tools.r8.a.w(localDateTime, zoneOffset);
        this.f12335b = localDateTime;
        this.f12336c = zoneOffset;
        this.f12337d = zoneOffset2;
    }

    public b(long j6, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f12334a = j6;
        this.f12335b = LocalDateTime.F(j6, 0, zoneOffset);
        this.f12336c = zoneOffset;
        this.f12337d = zoneOffset2;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 2, this);
    }

    public final boolean h() {
        return this.f12337d.f12132b > this.f12336c.f12132b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f12334a == bVar.f12334a && this.f12336c.equals(bVar.f12336c) && this.f12337d.equals(bVar.f12337d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f12335b.hashCode() ^ this.f12336c.f12132b) ^ Integer.rotateLeft(this.f12337d.f12132b, 16);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Transition[");
        sb.append(h() ? "Gap" : "Overlap");
        sb.append(" at ");
        sb.append(this.f12335b);
        sb.append(this.f12336c);
        sb.append(" to ");
        sb.append(this.f12337d);
        sb.append(']');
        return sb.toString();
    }
}
