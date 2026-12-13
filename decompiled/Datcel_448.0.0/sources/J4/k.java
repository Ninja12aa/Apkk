package J4;

import B2.v;
import D4.AbstractC0035c;
import java.util.Objects;

/* loaded from: classes.dex */
public final class k extends AbstractC0035c {

    /* renamed from: b, reason: collision with root package name */
    public final int f3811b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3812c;

    /* renamed from: d, reason: collision with root package name */
    public final d f3813d;

    /* renamed from: e, reason: collision with root package name */
    public final d f3814e;

    public k(int i9, int i10, d dVar, d dVar2) {
        this.f3811b = i9;
        this.f3812c = i10;
        this.f3813d = dVar;
        this.f3814e = dVar2;
    }

    public final int b() {
        d dVar = d.f3798o;
        int i9 = this.f3812c;
        d dVar2 = this.f3813d;
        if (dVar2 == dVar) {
            return i9;
        }
        if (dVar2 == d.l) {
            return i9 + 5;
        }
        if (dVar2 == d.m) {
            return i9 + 5;
        }
        if (dVar2 == d.f3797n) {
            return i9 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kVar.f3811b == this.f3811b && kVar.b() == b() && kVar.f3813d == this.f3813d && kVar.f3814e == this.f3814e;
    }

    public final int hashCode() {
        return Objects.hash(k.class, Integer.valueOf(this.f3811b), Integer.valueOf(this.f3812c), this.f3813d, this.f3814e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HMAC Parameters (variant: ");
        sb.append(this.f3813d);
        sb.append(", hashType: ");
        sb.append(this.f3814e);
        sb.append(", ");
        sb.append(this.f3812c);
        sb.append("-byte tags, and ");
        return v.m(sb, this.f3811b, "-byte key)");
    }
}
