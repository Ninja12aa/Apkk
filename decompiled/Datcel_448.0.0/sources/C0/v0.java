package C0;

/* loaded from: classes.dex */
public final class v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final v0 f1025c = new v0(0, false);

    /* renamed from: a, reason: collision with root package name */
    public final int f1026a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f1027b;

    public v0(int i9, boolean z8) {
        this.f1026a = i9;
        this.f1027b = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v0.class == obj.getClass()) {
            v0 v0Var = (v0) obj;
            if (this.f1026a == v0Var.f1026a && this.f1027b == v0Var.f1027b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f1026a << 1) + (this.f1027b ? 1 : 0);
    }
}
