package j3;

import B.AbstractC0025m0;
import e3.AbstractC0924c;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: j3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1363c extends AbstractC0924c {

    /* renamed from: b, reason: collision with root package name */
    public final int f11363b;

    /* renamed from: c, reason: collision with root package name */
    public final C1362b f11364c;

    public C1363c(int i6, C1362b c1362b) {
        this.f11363b = i6;
        this.f11364c = c1362b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1363c)) {
            return false;
        }
        C1363c c1363c = (C1363c) obj;
        if (c1363c.f11363b != this.f11363b || c1363c.f11364c != this.f11364c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(C1363c.class, Integer.valueOf(this.f11363b), this.f11364c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesSiv Parameters (variant: ");
        sb.append(this.f11364c);
        sb.append(", ");
        return AbstractC0025m0.n(sb, this.f11363b, "-byte key)");
    }
}
