package m3;

import B.AbstractC0025m0;
import f3.AbstractC0951c;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l extends AbstractC0951c {

    /* renamed from: b, reason: collision with root package name */
    public final int f11739b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11740c;

    /* renamed from: d, reason: collision with root package name */
    public final c f11741d;

    /* renamed from: e, reason: collision with root package name */
    public final c f11742e;

    public l(int i6, int i7, c cVar, c cVar2) {
        this.f11739b = i6;
        this.f11740c = i7;
        this.f11741d = cVar;
        this.f11742e = cVar2;
    }

    public final int b() {
        c cVar = c.f11724o;
        int i6 = this.f11740c;
        c cVar2 = this.f11741d;
        if (cVar2 == cVar) {
            return i6;
        }
        if (cVar2 == c.f11721l) {
            return i6 + 5;
        }
        if (cVar2 == c.f11722m) {
            return i6 + 5;
        }
        if (cVar2 == c.f11723n) {
            return i6 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (lVar.f11739b != this.f11739b || lVar.b() != b() || lVar.f11741d != this.f11741d || lVar.f11742e != this.f11742e) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(l.class, Integer.valueOf(this.f11739b), Integer.valueOf(this.f11740c), this.f11741d, this.f11742e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HMAC Parameters (variant: ");
        sb.append(this.f11741d);
        sb.append(", hashType: ");
        sb.append(this.f11742e);
        sb.append(", ");
        sb.append(this.f11740c);
        sb.append("-byte tags, and ");
        return AbstractC0025m0.n(sb, this.f11739b, "-byte key)");
    }
}
