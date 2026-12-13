package j$.time.chrono;

import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class y implements m, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final y f13080d;

    /* renamed from: e, reason: collision with root package name */
    private static final y[] f13081e;
    private static final long serialVersionUID = 1466499369062886794L;

    /* renamed from: a, reason: collision with root package name */
    private final transient int f13082a;

    /* renamed from: b, reason: collision with root package name */
    private final transient j$.time.h f13083b;

    /* renamed from: c, reason: collision with root package name */
    private final transient String f13084c;

    static {
        y yVar = new y(-1, j$.time.h.l0(1868, 1, 1), "Meiji");
        f13080d = yVar;
        f13081e = new y[]{yVar, new y(0, j$.time.h.l0(1912, 7, 30), "Taisho"), new y(1, j$.time.h.l0(1926, 12, 25), "Showa"), new y(2, j$.time.h.l0(1989, 1, 8), "Heisei"), new y(3, j$.time.h.l0(2019, 5, 1), "Reiwa")};
    }

    static y s() {
        return f13081e[r0.length - 1];
    }

    static long A() {
        int f02 = 1000000000 - s().f13083b.f0();
        y[] yVarArr = f13081e;
        int f03 = yVarArr[0].f13083b.f0();
        for (int i9 = 1; i9 < yVarArr.length; i9++) {
            y yVar = yVarArr[i9];
            f02 = Math.min(f02, (yVar.f13083b.f0() - f03) + 1);
            f03 = yVar.f13083b.f0();
        }
        return f02;
    }

    static long y() {
        long f9 = j$.time.temporal.a.DAY_OF_YEAR.C().f();
        for (y yVar : f13081e) {
            f9 = Math.min(f9, ((yVar.f13083b.h0() ? 366 : 365) - yVar.f13083b.c0()) + 1);
            if (yVar.u() != null) {
                f9 = Math.min(f9, yVar.u().f13083b.c0() - 1);
            }
        }
        return f9;
    }

    private y(int i9, j$.time.h hVar, String str) {
        this.f13082a = i9;
        this.f13083b = hVar;
        this.f13084c = str;
    }

    final j$.time.h t() {
        return this.f13083b;
    }

    public static y x(int i9) {
        int i10 = i9 + 1;
        if (i10 >= 0) {
            y[] yVarArr = f13081e;
            if (i10 < yVarArr.length) {
                return yVarArr[i10];
            }
        }
        throw new j$.time.c("Invalid era: " + i9);
    }

    public static y[] C() {
        y[] yVarArr = f13081e;
        return (y[]) Arrays.copyOf(yVarArr, yVarArr.length);
    }

    static y r(j$.time.h hVar) {
        if (hVar.g0(x.f13076d)) {
            throw new j$.time.c("JapaneseDate before Meiji 6 are not supported");
        }
        y[] yVarArr = f13081e;
        for (int length = yVarArr.length - 1; length >= 0; length--) {
            y yVar = yVarArr[length];
            if (hVar.compareTo(yVar.f13083b) >= 0) {
                return yVar;
            }
        }
        return null;
    }

    @Override // j$.time.chrono.m
    public final int q() {
        return this.f13082a;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        if (pVar == aVar) {
            return v.f13074d.W(aVar);
        }
        return super.l(pVar);
    }

    public final String toString() {
        return this.f13084c;
    }

    final y u() {
        if (this == s()) {
            return null;
        }
        return x(this.f13082a + 1);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new E((byte) 5, this);
    }

    final void D(DataOutput dataOutput) {
        dataOutput.writeByte(this.f13082a);
    }
}
