package j$.time.chrono;

import j$.time.LocalDateTime;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Locale;

/* loaded from: classes2.dex */
public abstract class a implements m {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f12136a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f12137b = new ConcurrentHashMap();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return getId().compareTo(((m) obj).getId());
    }

    static {
        new Locale("ja", "JP", "JP");
    }

    public static m h(m mVar, String str) {
        String m6;
        m mVar2 = (m) f12136a.putIfAbsent(str, mVar);
        if (mVar2 == null && (m6 = mVar.m()) != null) {
            f12137b.putIfAbsent(m6, mVar);
        }
        return mVar2;
    }

    @Override // j$.time.chrono.m
    public e t(LocalDateTime localDateTime) {
        try {
            return s(localDateTime).x(j$.time.j.D(localDateTime));
        } catch (j$.time.a e6) {
            throw new RuntimeException("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + LocalDateTime.class, e6);
        }
    }

    @Override // j$.time.chrono.m
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && getId().compareTo(((a) obj).getId()) == 0;
    }

    @Override // j$.time.chrono.m
    public final int hashCode() {
        return getClass().hashCode() ^ getId().hashCode();
    }

    @Override // j$.time.chrono.m
    public final String toString() {
        return getId();
    }
}
