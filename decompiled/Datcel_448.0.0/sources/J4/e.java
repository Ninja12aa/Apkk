package J4;

import B2.v;
import D4.AbstractC0035c;
import java.util.Objects;

/* loaded from: classes.dex */
public final class e extends AbstractC0035c {

    /* renamed from: b, reason: collision with root package name */
    public final int f3801b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3802c;

    /* renamed from: d, reason: collision with root package name */
    public final d f3803d;

    public e(int i9, int i10, d dVar) {
        this.f3801b = i9;
        this.f3802c = i10;
        this.f3803d = dVar;
    }

    public final int b() {
        d dVar = d.f3791f;
        int i9 = this.f3802c;
        d dVar2 = this.f3803d;
        if (dVar2 == dVar) {
            return i9;
        }
        if (dVar2 == d.f3788c) {
            return i9 + 5;
        }
        if (dVar2 == d.f3789d) {
            return i9 + 5;
        }
        if (dVar2 == d.f3790e) {
            return i9 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return eVar.f3801b == this.f3801b && eVar.b() == b() && eVar.f3803d == this.f3803d;
    }

    public final int hashCode() {
        return Objects.hash(e.class, Integer.valueOf(this.f3801b), Integer.valueOf(this.f3802c), this.f3803d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AES-CMAC Parameters (variant: ");
        sb.append(this.f3803d);
        sb.append(", ");
        sb.append(this.f3802c);
        sb.append("-byte tags, and ");
        return v.m(sb, this.f3801b, "-byte key)");
    }
}
