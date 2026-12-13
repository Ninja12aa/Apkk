package S0;

/* loaded from: classes.dex */
public final class Z {

    /* renamed from: a, reason: collision with root package name */
    public final int f5959a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5960b;

    public Z(int i9, boolean z8) {
        this.f5959a = i9;
        this.f5960b = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Z.class != obj.getClass()) {
            return false;
        }
        Z z8 = (Z) obj;
        return this.f5959a == z8.f5959a && this.f5960b == z8.f5960b;
    }

    public final int hashCode() {
        return (this.f5959a * 31) + (this.f5960b ? 1 : 0);
    }
}
