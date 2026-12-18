package j$.time.zone;

import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class b implements Comparable, Serializable {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f12330e = 0;
    private static final long serialVersionUID = -6946044323557704546L;

    /* renamed from: a, reason: collision with root package name */
    public final long f12331a;

    /* renamed from: b, reason: collision with root package name */
    public final LocalDateTime f12332b;

    /* renamed from: c, reason: collision with root package name */
    public final ZoneOffset f12333c;

    /* renamed from: d, reason: collision with root package name */
    public final ZoneOffset f12334d;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f12331a, ((b) obj).f12331a);
    }

    public b(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        localDateTime.getClass();
        this.f12331a = j$.com.android.tools.r8.a.w(localDateTime, zoneOffset);
        this.f12332b = localDateTime;
        this.f12333c = zoneOffset;
        this.f12334d = zoneOffset2;
    }

    public b(long j6, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f12331a = j6;
        this.f12332b = LocalDateTime.F(j6, 0, zoneOffset);
        this.f12333c = zoneOffset;
        this.f12334d = zoneOffset2;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 2, this);
    }

    public final boolean h() {
        return this.f12334d.f12129b > this.f12333c.f12129b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f12331a == bVar.f12331a && this.f12333c.equals(bVar.f12333c) && this.f12334d.equals(bVar.f12334d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f12332b.hashCode() ^ this.f12333c.f12129b) ^ Integer.rotateLeft(this.f12334d.f12129b, 16);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Transition[");
        sb.append(h() ? "Gap" : "Overlap");
        sb.append(" at ");
        sb.append(this.f12332b);
        sb.append(this.f12333c);
        sb.append(" to ");
        sb.append(this.f12334d);
        sb.append(']');
        return sb.toString();
    }
}
