package D4;

import java.util.Objects;

/* loaded from: classes.dex */
public final class n extends AbstractC0035c {

    /* renamed from: b, reason: collision with root package name */
    public final int f1482b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1483c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1484d;

    /* renamed from: e, reason: collision with root package name */
    public final j f1485e;

    public n(int i9, int i10, int i11, j jVar) {
        this.f1482b = i9;
        this.f1483c = i10;
        this.f1484d = i11;
        this.f1485e = jVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return nVar.f1482b == this.f1482b && nVar.f1483c == this.f1483c && nVar.f1484d == this.f1484d && nVar.f1485e == this.f1485e;
    }

    public final int hashCode() {
        return Objects.hash(n.class, Integer.valueOf(this.f1482b), Integer.valueOf(this.f1483c), Integer.valueOf(this.f1484d), this.f1485e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesEax Parameters (variant: ");
        sb.append(this.f1485e);
        sb.append(", ");
        sb.append(this.f1483c);
        sb.append("-byte IV, ");
        sb.append(this.f1484d);
        sb.append("-byte tag, and ");
        return B2.v.m(sb, this.f1482b, "-byte key)");
    }
}
