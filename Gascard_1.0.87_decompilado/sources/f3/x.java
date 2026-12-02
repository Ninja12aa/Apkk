package f3;

import B.AbstractC0025m0;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class x extends AbstractC0951c {

    /* renamed from: b, reason: collision with root package name */
    public final int f7483b;

    /* renamed from: c, reason: collision with root package name */
    public final C0958j f7484c;

    public x(int i6, C0958j c0958j) {
        this.f7483b = i6;
        this.f7484c = c0958j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (xVar.f7483b != this.f7483b || xVar.f7484c != this.f7484c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(x.class, Integer.valueOf(this.f7483b), this.f7484c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesGcmSiv Parameters (variant: ");
        sb.append(this.f7484c);
        sb.append(", ");
        return AbstractC0025m0.n(sb, this.f7483b, "-byte key)");
    }
}
