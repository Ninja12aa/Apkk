package j$.util;

/* loaded from: classes2.dex */
public final class e0 {

    /* renamed from: c, reason: collision with root package name */
    public static final e0 f12453c = new e0();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12454a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12455b;

    public e0() {
        this.f12454a = false;
        this.f12455b = 0;
    }

    public e0(int i6) {
        this.f12454a = true;
        this.f12455b = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        boolean z6 = e0Var.f12454a;
        boolean z7 = this.f12454a;
        return (z7 && z6) ? this.f12455b == e0Var.f12455b : z7 == z6;
    }

    public final int hashCode() {
        if (this.f12454a) {
            return this.f12455b;
        }
        return 0;
    }

    public final String toString() {
        if (this.f12454a) {
            return "OptionalInt[" + this.f12455b + "]";
        }
        return "OptionalInt.empty";
    }
}
