package T0;

import B.AbstractC0025m0;
import O2.I7;
import java.math.BigInteger;
import s5.C1682j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k implements Comparable {

    /* renamed from: Y, reason: collision with root package name */
    public static final k f4223Y;

    /* renamed from: H, reason: collision with root package name */
    public final int f4224H;

    /* renamed from: L, reason: collision with root package name */
    public final int f4225L;

    /* renamed from: M, reason: collision with root package name */
    public final int f4226M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f4227Q;

    /* renamed from: X, reason: collision with root package name */
    public final C1682j f4228X = I7.b(new j(0, this));

    static {
        new k("", 0, 0, 0);
        f4223Y = new k("", 0, 1, 0);
        new k("", 1, 0, 0);
    }

    public k(String str, int i6, int i7, int i8) {
        this.f4224H = i6;
        this.f4225L = i7;
        this.f4226M = i8;
        this.f4227Q = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        k kVar = (k) obj;
        G5.i.f("other", kVar);
        Object value = this.f4228X.getValue();
        G5.i.e("<get-bigInteger>(...)", value);
        Object value2 = kVar.f4228X.getValue();
        G5.i.e("<get-bigInteger>(...)", value2);
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f4224H != kVar.f4224H || this.f4225L != kVar.f4225L || this.f4226M != kVar.f4226M) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((527 + this.f4224H) * 31) + this.f4225L) * 31) + this.f4226M;
    }

    public final String toString() {
        String str;
        String str2 = this.f4227Q;
        if (!O5.h.m(str2)) {
            str = AbstractC0025m0.C("-", str2);
        } else {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4224H);
        sb.append('.');
        sb.append(this.f4225L);
        sb.append('.');
        return AbstractC0025m0.n(sb, this.f4226M, str);
    }
}
