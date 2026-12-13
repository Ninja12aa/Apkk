package D4;

import java.util.Objects;

/* loaded from: classes.dex */
public final class t extends AbstractC0035c {

    /* renamed from: b, reason: collision with root package name */
    public final int f1498b;

    /* renamed from: c, reason: collision with root package name */
    public final j f1499c;

    public t(int i9, j jVar) {
        this.f1498b = i9;
        this.f1499c = jVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return tVar.f1498b == this.f1498b && tVar.f1499c == this.f1499c;
    }

    public final int hashCode() {
        return Objects.hash(t.class, Integer.valueOf(this.f1498b), this.f1499c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesGcmSiv Parameters (variant: ");
        sb.append(this.f1499c);
        sb.append(", ");
        return B2.v.m(sb, this.f1498b, "-byte key)");
    }
}
