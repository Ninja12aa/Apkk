package j$.time;

import java.io.ObjectInputStream;
import java.io.Serializable;

/* renamed from: j$.time.a, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0835a extends b implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    static final C0835a f13026b;
    private static final long serialVersionUID = 6740630888130243051L;

    /* renamed from: a, reason: collision with root package name */
    private final ZoneId f13027a;

    C0835a(ZoneId zoneId) {
        this.f13027a = zoneId;
    }

    static {
        System.currentTimeMillis();
        f13026b = new C0835a(ZoneOffset.UTC);
    }

    @Override // j$.time.b
    public final ZoneId a() {
        return this.f13027a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0835a)) {
            return false;
        }
        return this.f13027a.equals(((C0835a) obj).f13027a);
    }

    public final int hashCode() {
        return this.f13027a.hashCode() + 1;
    }

    public final String toString() {
        return "SystemClock[" + this.f13027a + "]";
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
    }
}
