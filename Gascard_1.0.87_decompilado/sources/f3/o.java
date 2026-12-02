package f3;

import B.AbstractC0025m0;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o extends AbstractC0951c {

    /* renamed from: b, reason: collision with root package name */
    public final int f7464b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7465c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7466d;

    /* renamed from: e, reason: collision with root package name */
    public final C0958j f7467e;

    public o(int i6, int i7, int i8, C0958j c0958j) {
        this.f7464b = i6;
        this.f7465c = i7;
        this.f7466d = i8;
        this.f7467e = c0958j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (oVar.f7464b != this.f7464b || oVar.f7465c != this.f7465c || oVar.f7466d != this.f7466d || oVar.f7467e != this.f7467e) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(o.class, Integer.valueOf(this.f7464b), Integer.valueOf(this.f7465c), Integer.valueOf(this.f7466d), this.f7467e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesEax Parameters (variant: ");
        sb.append(this.f7467e);
        sb.append(", ");
        sb.append(this.f7465c);
        sb.append("-byte IV, ");
        sb.append(this.f7466d);
        sb.append("-byte tag, and ");
        return AbstractC0025m0.n(sb, this.f7464b, "-byte key)");
    }
}
