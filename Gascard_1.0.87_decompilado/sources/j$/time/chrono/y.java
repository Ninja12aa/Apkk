package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class y implements m, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final y f10571d;

    /* renamed from: e, reason: collision with root package name */
    public static final y[] f10572e;
    private static final long serialVersionUID = 1466499369062886794L;

    /* renamed from: a, reason: collision with root package name */
    public final transient int f10573a;

    /* renamed from: b, reason: collision with root package name */
    public final transient j$.time.g f10574b;

    /* renamed from: c, reason: collision with root package name */
    public final transient String f10575c;

    static {
        y yVar = new y(-1, j$.time.g.b0(1868, 1, 1), "Meiji");
        f10571d = yVar;
        y yVar2 = new y(0, j$.time.g.b0(1912, 7, 30), "Taisho");
        y yVar3 = new y(1, j$.time.g.b0(1926, 12, 25), "Showa");
        y yVar4 = new y(2, j$.time.g.b0(1989, 1, 8), "Heisei");
        y yVar5 = new y(3, j$.time.g.b0(2019, 5, 1), "Reiwa");
        f10572e = r7;
        y[] yVarArr = {yVar, yVar2, yVar3, yVar4, yVar5};
    }

    public final y q() {
        if (this == f10572e[r0.length - 1]) {
            return null;
        }
        return r(this.f10573a + 1);
    }

    public y(int i6, j$.time.g gVar, String str) {
        this.f10573a = i6;
        this.f10574b = gVar;
        this.f10575c = str;
    }

    public static y r(int i6) {
        int i7 = i6 + 1;
        if (i7 >= 0) {
            y[] yVarArr = f10572e;
            if (i7 < yVarArr.length) {
                return yVarArr[i7];
            }
        }
        throw new RuntimeException("Invalid era: " + i6);
    }

    public static y p(j$.time.g gVar) {
        if (gVar.X(x.f10567d)) {
            throw new RuntimeException("JapaneseDate before Meiji 6 are not supported");
        }
        for (int length = f10572e.length - 1; length >= 0; length--) {
            y yVar = f10572e[length];
            if (gVar.compareTo(yVar.f10574b) >= 0) {
                return yVar;
            }
        }
        return null;
    }

    @Override // j$.time.chrono.m
    public final int getValue() {
        return this.f10573a;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u l(j$.time.temporal.q qVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        if (qVar == aVar) {
            return v.f10565c.y(aVar);
        }
        return super.l(qVar);
    }

    public final String toString() {
        return this.f10575c;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new E((byte) 5, this);
    }
}
