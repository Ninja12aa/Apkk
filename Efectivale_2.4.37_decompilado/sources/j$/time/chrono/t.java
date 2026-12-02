package j$.time.chrono;

import j$.time.LocalDateTime;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class t extends a implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final t f12181c = new t();
    private static final long serialVersionUID = -1440403870442975015L;

    @Override // j$.time.chrono.m
    public final n p(int i6) {
        if (i6 == 0) {
            return u.BCE;
        }
        if (i6 == 1) {
            return u.CE;
        }
        throw new RuntimeException("Invalid era: " + i6);
    }

    @Override // j$.time.chrono.m
    public final String getId() {
        return "ISO";
    }

    @Override // j$.time.chrono.m
    public final String m() {
        return "iso8601";
    }

    @Override // j$.time.chrono.m
    public final b s(j$.time.temporal.n nVar) {
        return j$.time.g.D(nVar);
    }

    private t() {
    }

    @Override // j$.time.chrono.a, j$.time.chrono.m
    public final e t(LocalDateTime localDateTime) {
        return LocalDateTime.C(localDateTime);
    }

    public static boolean i(long j6) {
        if ((3 & j6) == 0) {
            return j6 % 100 != 0 || j6 % 400 == 0;
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new f0((byte) 1, this);
    }
}
