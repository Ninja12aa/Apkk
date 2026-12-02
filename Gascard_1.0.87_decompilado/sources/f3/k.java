package f3;

import B.AbstractC0025m0;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends AbstractC0951c {

    /* renamed from: b, reason: collision with root package name */
    public final int f7453b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7454c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7455d;

    /* renamed from: e, reason: collision with root package name */
    public final C0958j f7456e;

    /* renamed from: f, reason: collision with root package name */
    public final C0958j f7457f;

    public k(int i6, int i7, int i8, C0958j c0958j, C0958j c0958j2) {
        this.f7453b = i6;
        this.f7454c = i7;
        this.f7455d = i8;
        this.f7456e = c0958j;
        this.f7457f = c0958j2;
    }

    public final int b() {
        C0958j c0958j = C0958j.j;
        int i6 = this.f7455d;
        C0958j c0958j2 = this.f7456e;
        if (c0958j2 == c0958j) {
            return i6 + 16;
        }
        if (c0958j2 != C0958j.f7434h && c0958j2 != C0958j.f7435i) {
            throw new IllegalStateException("Unknown variant");
        }
        return i6 + 21;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (kVar.f7453b != this.f7453b || kVar.f7454c != this.f7454c || kVar.b() != b() || kVar.f7456e != this.f7456e || kVar.f7457f != this.f7457f) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(k.class, Integer.valueOf(this.f7453b), Integer.valueOf(this.f7454c), Integer.valueOf(this.f7455d), this.f7456e, this.f7457f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesCtrHmacAead Parameters (variant: ");
        sb.append(this.f7456e);
        sb.append(", hashType: ");
        sb.append(this.f7457f);
        sb.append(", ");
        sb.append(this.f7455d);
        sb.append("-byte tags, and ");
        sb.append(this.f7453b);
        sb.append("-byte AES key, and ");
        return AbstractC0025m0.n(sb, this.f7454c, "-byte HMAC key)");
    }
}
