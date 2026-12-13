package p7;

/* renamed from: p7.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1076N {

    /* renamed from: a, reason: collision with root package name */
    public final String f15018a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC1074L f15019b;

    public C1076N(String str, EnumC1074L enumC1074L) {
        this.f15018a = str;
        this.f15019b = enumC1074L;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1076N)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1076N c1076n = (C1076N) obj;
        return B2.x.i(y7.h.K(this.f15018a, this.f15019b), y7.h.K(c1076n.f15018a, c1076n.f15019b));
    }

    public final int hashCode() {
        return y7.h.K(this.f15018a, this.f15019b).hashCode();
    }

    public final String toString() {
        return "StringListResult(jsonEncodedValue=" + this.f15018a + ", type=" + this.f15019b + ")";
    }
}
