package L4;

import C4.f;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final f f4331a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4332b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4333c;

    /* renamed from: d, reason: collision with root package name */
    public final String f4334d;

    public b(f fVar, int i9, String str, String str2) {
        this.f4331a = fVar;
        this.f4332b = i9;
        this.f4333c = str;
        this.f4334d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f4331a == bVar.f4331a && this.f4332b == bVar.f4332b && this.f4333c.equals(bVar.f4333c) && this.f4334d.equals(bVar.f4334d);
    }

    public final int hashCode() {
        return Objects.hash(this.f4331a, Integer.valueOf(this.f4332b), this.f4333c, this.f4334d);
    }

    public final String toString() {
        return "(status=" + this.f4331a + ", keyId=" + this.f4332b + ", keyType='" + this.f4333c + "', keyPrefix='" + this.f4334d + "')";
    }
}
