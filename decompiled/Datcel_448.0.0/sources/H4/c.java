package H4;

import B2.v;
import java.util.Objects;

/* loaded from: classes.dex */
public final class c extends C4.b {

    /* renamed from: b, reason: collision with root package name */
    public final int f2846b;

    /* renamed from: c, reason: collision with root package name */
    public final b f2847c;

    public c(int i9, b bVar) {
        this.f2846b = i9;
        this.f2847c = bVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return cVar.f2846b == this.f2846b && cVar.f2847c == this.f2847c;
    }

    public final int hashCode() {
        return Objects.hash(c.class, Integer.valueOf(this.f2846b), this.f2847c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesSiv Parameters (variant: ");
        sb.append(this.f2847c);
        sb.append(", ");
        return v.m(sb, this.f2846b, "-byte key)");
    }
}
