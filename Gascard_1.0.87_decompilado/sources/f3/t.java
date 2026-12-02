package f3;

import B.AbstractC0025m0;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t extends AbstractC0951c {

    /* renamed from: b, reason: collision with root package name */
    public final int f7474b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7475c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7476d;

    /* renamed from: e, reason: collision with root package name */
    public final C0958j f7477e;

    public t(int i6, int i7, int i8, C0958j c0958j) {
        this.f7474b = i6;
        this.f7475c = i7;
        this.f7476d = i8;
        this.f7477e = c0958j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (tVar.f7474b != this.f7474b || tVar.f7475c != this.f7475c || tVar.f7476d != this.f7476d || tVar.f7477e != this.f7477e) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(t.class, Integer.valueOf(this.f7474b), Integer.valueOf(this.f7475c), Integer.valueOf(this.f7476d), this.f7477e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesGcm Parameters (variant: ");
        sb.append(this.f7477e);
        sb.append(", ");
        sb.append(this.f7475c);
        sb.append("-byte IV, ");
        sb.append(this.f7476d);
        sb.append("-byte tag, and ");
        return AbstractC0025m0.n(sb, this.f7474b, "-byte key)");
    }
}
