package C0;

import java.util.Objects;

/* loaded from: classes.dex */
public final class Y {

    /* renamed from: a, reason: collision with root package name */
    public final long f785a;

    /* renamed from: b, reason: collision with root package name */
    public final float f786b;

    /* renamed from: c, reason: collision with root package name */
    public final long f787c;

    public Y(X x8) {
        this.f785a = x8.f782a;
        this.f786b = x8.f783b;
        this.f787c = x8.f784c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y8 = (Y) obj;
        return this.f785a == y8.f785a && this.f786b == y8.f786b && this.f787c == y8.f787c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f785a), Float.valueOf(this.f786b), Long.valueOf(this.f787c));
    }
}
