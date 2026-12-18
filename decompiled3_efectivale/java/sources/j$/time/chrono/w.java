package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import okhttp3.internal.http2.Http2Connection;

/* loaded from: classes2.dex */
public final class w extends a implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final w f12181c = new w();
    private static final long serialVersionUID = 459996390165777884L;

    @Override // j$.time.chrono.m
    public final String getId() {
        return "Japanese";
    }

    @Override // j$.time.chrono.m
    public final String m() {
        return "japanese";
    }

    @Override // j$.time.chrono.m
    public final b s(j$.time.temporal.n nVar) {
        if (nVar instanceof y) {
            return (y) nVar;
        }
        return new y(j$.time.g.D(nVar));
    }

    private w() {
    }

    @Override // j$.time.chrono.m
    public final n p(int i6) {
        return z.s(i6);
    }

    public final j$.time.temporal.u i(j$.time.temporal.a aVar) {
        switch (v.f12180a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                throw new RuntimeException("Unsupported field: " + aVar);
            case 5:
                z[] zVarArr = z.f12188e;
                int i6 = zVarArr[zVarArr.length - 1].f12190b.f12250a;
                int i7 = Http2Connection.DEGRADED_PONG_TIMEOUT_NS - zVarArr[zVarArr.length - 1].f12190b.f12250a;
                int i8 = zVarArr[0].f12190b.f12250a;
                int i9 = 1;
                while (true) {
                    z[] zVarArr2 = z.f12188e;
                    if (i9 >= zVarArr2.length) {
                        return j$.time.temporal.u.f(i7, 999999999 - i6);
                    }
                    z zVar = zVarArr2[i9];
                    i7 = Math.min(i7, (zVar.f12190b.f12250a - i8) + 1);
                    i8 = zVar.f12190b.f12250a;
                    i9++;
                }
            case 6:
                z zVar2 = z.f12187d;
                long j6 = j$.time.temporal.a.DAY_OF_YEAR.f12287b.f12314c;
                for (z zVar3 : z.f12188e) {
                    j6 = Math.min(j6, ((zVar3.f12190b.H() ? 366 : 365) - zVar3.f12190b.G()) + 1);
                    if (zVar3.p() != null) {
                        j6 = Math.min(j6, zVar3.p().f12190b.G() - 1);
                    }
                }
                return j$.time.temporal.u.f(j6, j$.time.temporal.a.DAY_OF_YEAR.f12287b.f12315d);
            case 7:
                return j$.time.temporal.u.e(y.f12183d.f12250a, 999999999L);
            case 8:
                long j7 = z.f12187d.f12189a;
                z[] zVarArr3 = z.f12188e;
                return j$.time.temporal.u.e(j7, zVarArr3[zVarArr3.length - 1].f12189a);
            default:
                return aVar.f12287b;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new f0((byte) 1, this);
    }
}
