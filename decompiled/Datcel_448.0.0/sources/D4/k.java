package D4;

import java.util.Objects;

/* loaded from: classes.dex */
public final class k extends AbstractC0035c {

    /* renamed from: b, reason: collision with root package name */
    public final int f1473b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1474c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1475d;

    /* renamed from: e, reason: collision with root package name */
    public final j f1476e;

    /* renamed from: f, reason: collision with root package name */
    public final j f1477f;

    public k(int i9, int i10, int i11, j jVar, j jVar2) {
        this.f1473b = i9;
        this.f1474c = i10;
        this.f1475d = i11;
        this.f1476e = jVar;
        this.f1477f = jVar2;
    }

    public final int b() {
        j jVar = j.f1457j;
        int i9 = this.f1475d;
        j jVar2 = this.f1476e;
        if (jVar2 == jVar) {
            return i9 + 16;
        }
        if (jVar2 == j.f1455h || jVar2 == j.f1456i) {
            return i9 + 21;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kVar.f1473b == this.f1473b && kVar.f1474c == this.f1474c && kVar.b() == b() && kVar.f1476e == this.f1476e && kVar.f1477f == this.f1477f;
    }

    public final int hashCode() {
        return Objects.hash(k.class, Integer.valueOf(this.f1473b), Integer.valueOf(this.f1474c), Integer.valueOf(this.f1475d), this.f1476e, this.f1477f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesCtrHmacAead Parameters (variant: ");
        sb.append(this.f1476e);
        sb.append(", hashType: ");
        sb.append(this.f1477f);
        sb.append(", ");
        sb.append(this.f1475d);
        sb.append("-byte tags, and ");
        sb.append(this.f1473b);
        sb.append("-byte AES key, and ");
        return B2.v.m(sb, this.f1474c, "-byte HMAC key)");
    }
}
