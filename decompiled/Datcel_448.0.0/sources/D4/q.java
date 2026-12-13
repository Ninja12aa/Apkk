package D4;

import java.util.Objects;

/* loaded from: classes.dex */
public final class q extends AbstractC0035c {

    /* renamed from: b, reason: collision with root package name */
    public final int f1490b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1491c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1492d;

    /* renamed from: e, reason: collision with root package name */
    public final j f1493e;

    public q(int i9, int i10, int i11, j jVar) {
        this.f1490b = i9;
        this.f1491c = i10;
        this.f1492d = i11;
        this.f1493e = jVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return qVar.f1490b == this.f1490b && qVar.f1491c == this.f1491c && qVar.f1492d == this.f1492d && qVar.f1493e == this.f1493e;
    }

    public final int hashCode() {
        return Objects.hash(q.class, Integer.valueOf(this.f1490b), Integer.valueOf(this.f1491c), Integer.valueOf(this.f1492d), this.f1493e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesGcm Parameters (variant: ");
        sb.append(this.f1493e);
        sb.append(", ");
        sb.append(this.f1491c);
        sb.append("-byte IV, ");
        sb.append(this.f1492d);
        sb.append("-byte tag, and ");
        return B2.v.m(sb, this.f1490b, "-byte key)");
    }
}
