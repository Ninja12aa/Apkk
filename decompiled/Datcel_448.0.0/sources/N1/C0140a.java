package N1;

/* renamed from: N1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0140a {

    /* renamed from: a, reason: collision with root package name */
    public int f4512a;

    /* renamed from: b, reason: collision with root package name */
    public int f4513b;

    /* renamed from: c, reason: collision with root package name */
    public int f4514c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || C0140a.class != obj.getClass()) {
                return false;
            }
            C0140a c0140a = (C0140a) obj;
            int i9 = this.f4512a;
            if (i9 != c0140a.f4512a) {
                return false;
            }
            if (i9 != 8 || Math.abs(this.f4514c - this.f4513b) != 1 || this.f4514c != c0140a.f4513b || this.f4513b != c0140a.f4514c) {
                return this.f4514c == c0140a.f4514c && this.f4513b == c0140a.f4513b;
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f4512a * 31) + this.f4513b) * 31) + this.f4514c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i9 = this.f4512a;
        sb.append(i9 != 1 ? i9 != 2 ? i9 != 4 ? i9 != 8 ? "??" : "mv" : "up" : "rm" : "add");
        sb.append(",s:");
        sb.append(this.f4513b);
        sb.append("c:");
        return B2.v.m(sb, this.f4514c, ",p:null]");
    }
}
