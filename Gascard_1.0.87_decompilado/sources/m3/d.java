package m3;

import B.AbstractC0025m0;
import f3.AbstractC0951c;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d extends AbstractC0951c {

    /* renamed from: b, reason: collision with root package name */
    public final int f11727b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11728c;

    /* renamed from: d, reason: collision with root package name */
    public final c f11729d;

    public d(int i6, int i7, c cVar) {
        this.f11727b = i6;
        this.f11728c = i7;
        this.f11729d = cVar;
    }

    public final int b() {
        c cVar = c.f11716f;
        int i6 = this.f11728c;
        c cVar2 = this.f11729d;
        if (cVar2 == cVar) {
            return i6;
        }
        if (cVar2 == c.f11713c) {
            return i6 + 5;
        }
        if (cVar2 == c.f11714d) {
            return i6 + 5;
        }
        if (cVar2 == c.f11715e) {
            return i6 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (dVar.f11727b != this.f11727b || dVar.b() != b() || dVar.f11729d != this.f11729d) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(d.class, Integer.valueOf(this.f11727b), Integer.valueOf(this.f11728c), this.f11729d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AES-CMAC Parameters (variant: ");
        sb.append(this.f11729d);
        sb.append(", ");
        sb.append(this.f11728c);
        sb.append("-byte tags, and ");
        return AbstractC0025m0.n(sb, this.f11727b, "-byte key)");
    }
}
