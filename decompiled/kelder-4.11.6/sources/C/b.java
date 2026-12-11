package C;

import B.AbstractC0020i;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final M.b f404a;

    /* renamed from: b, reason: collision with root package name */
    public final int f405b;

    public b(M.b bVar, int i5) {
        if (bVar == null) {
            throw new NullPointerException("Null packet");
        }
        this.f404a = bVar;
        this.f405b = i5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f404a.equals(bVar.f404a) && this.f405b == bVar.f405b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f404a.hashCode() ^ 1000003) * 1000003) ^ this.f405b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{packet=");
        sb.append(this.f404a);
        sb.append(", jpegQuality=");
        return AbstractC0020i.k(sb, this.f405b, "}");
    }
}
