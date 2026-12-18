package j$.util.stream;

import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public abstract class p2 extends h2 implements d2 {
    @Override // j$.util.stream.e2
    public final /* synthetic */ Object[] m(IntFunction intFunction) {
        return u3.M(this, intFunction);
    }

    @Override // j$.util.stream.d2
    public final void g(Object obj) {
        ((d2) this.f12636a).g(obj);
        ((d2) this.f12637b).g(obj);
    }

    @Override // j$.util.stream.d2
    public final void f(int i6, Object obj) {
        e2 e2Var = this.f12636a;
        ((d2) e2Var).f(i6, obj);
        ((d2) this.f12637b).f(i6 + ((int) ((d2) e2Var).count()), obj);
    }

    @Override // j$.util.stream.d2
    public final Object b() {
        long j6 = this.f12638c;
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object newArray = newArray((int) j6);
        f(0, newArray);
        return newArray;
    }

    public final String toString() {
        long j6 = this.f12638c;
        return j6 < 32 ? String.format("%s[%s.%s]", getClass().getName(), this.f12636a, this.f12637b) : String.format("%s[size=%d]", getClass().getName(), Long.valueOf(j6));
    }
}
