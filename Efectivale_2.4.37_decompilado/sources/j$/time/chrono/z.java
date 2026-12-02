package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class z implements n, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final z f12190d;

    /* renamed from: e, reason: collision with root package name */
    public static final z[] f12191e;
    private static final long serialVersionUID = 1466499369062886794L;

    /* renamed from: a, reason: collision with root package name */
    public final transient int f12192a;

    /* renamed from: b, reason: collision with root package name */
    public final transient j$.time.g f12193b;

    /* renamed from: c, reason: collision with root package name */
    public final transient String f12194c;

    @Override // j$.time.temporal.n
    public final /* synthetic */ boolean e(j$.time.temporal.q qVar) {
        return j$.com.android.tools.r8.a.q(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final /* synthetic */ int h(j$.time.temporal.q qVar) {
        return j$.com.android.tools.r8.a.n(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final /* synthetic */ Object k(j$.time.format.a aVar) {
        return j$.com.android.tools.r8.a.v(this, aVar);
    }

    @Override // j$.time.temporal.n
    public final /* synthetic */ long v(j$.time.temporal.q qVar) {
        return j$.com.android.tools.r8.a.o(this, qVar);
    }

    static {
        z zVar = new z(-1, j$.time.g.J(1868, 1, 1), "Meiji");
        f12190d = zVar;
        z zVar2 = new z(0, j$.time.g.J(1912, 7, 30), "Taisho");
        z zVar3 = new z(1, j$.time.g.J(1926, 12, 25), "Showa");
        z zVar4 = new z(2, j$.time.g.J(1989, 1, 8), "Heisei");
        z zVar5 = new z(3, j$.time.g.J(2019, 5, 1), "Reiwa");
        f12191e = r7;
        z[] zVarArr = {zVar, zVar2, zVar3, zVar4, zVar5};
    }

    public final z p() {
        if (this == f12191e[r0.length - 1]) {
            return null;
        }
        return s(this.f12192a + 1);
    }

    public z(int i6, j$.time.g gVar, String str) {
        this.f12192a = i6;
        this.f12193b = gVar;
        this.f12194c = str;
    }

    public static z s(int i6) {
        int i7 = i6 + 1;
        if (i7 >= 0) {
            z[] zVarArr = f12191e;
            if (i7 < zVarArr.length) {
                return zVarArr[i7];
            }
        }
        throw new RuntimeException("Invalid era: " + i6);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m n(j$.time.temporal.m mVar) {
        return mVar.c(getValue(), j$.time.temporal.a.ERA);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x001f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x001d, code lost:
    
        if (r5.w() < r0.w()) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r5.B(r0) < 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0021, code lost:
    
        r0 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static z m(j$.time.g gVar) {
        boolean z6;
        j$.time.g gVar2 = y.f12186d;
        if (j$.time.b.b(gVar2)) {
            gVar.getClass();
        }
        if (z6) {
            throw new RuntimeException("JapaneseDate before Meiji 6 are not supported");
        }
        for (int length = f12191e.length - 1; length >= 0; length--) {
            z zVar = f12191e[length];
            if (gVar.compareTo(zVar.f12193b) >= 0) {
                return zVar;
            }
        }
        return null;
    }

    @Override // j$.time.chrono.n
    public final int getValue() {
        return this.f12192a;
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        if (qVar != aVar) {
            return j$.time.temporal.r.d(this, qVar);
        }
        return w.f12184c.i(aVar);
    }

    public final String toString() {
        return this.f12194c;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 5, this);
    }
}
