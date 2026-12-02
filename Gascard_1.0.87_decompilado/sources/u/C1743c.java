package u;

import B.AbstractC0025m0;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1743c {

    /* renamed from: a, reason: collision with root package name */
    public final List f13221a;

    /* renamed from: b, reason: collision with root package name */
    public final List f13222b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13223c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13224d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13225e;

    public C1743c(List list, List list2, int i6, int i7, int i8) {
        this.f13221a = list;
        this.f13222b = list2;
        this.f13223c = i6;
        this.f13224d = i7;
        this.f13225e = i8;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1743c) {
            C1743c c1743c = (C1743c) obj;
            List list = c1743c.f13222b;
            List list2 = c1743c.f13221a;
            List list3 = this.f13221a;
            if (list3 != null ? list3.equals(list2) : list2 == null) {
                List list4 = this.f13222b;
                if (list4 != null ? list4.equals(list) : list == null) {
                    if (this.f13223c == c1743c.f13223c && this.f13224d == c1743c.f13224d && this.f13225e == c1743c.f13225e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i6 = 0;
        List list = this.f13221a;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i7 = (hashCode ^ 1000003) * 1000003;
        List list2 = this.f13222b;
        if (list2 != null) {
            i6 = list2.hashCode();
        }
        return ((((((i6 ^ i7) * 1000003) ^ this.f13223c) * 1000003) ^ this.f13224d) * 1000003) ^ this.f13225e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BestSizesAndMaxFpsForConfigs{bestSizes=");
        sb.append(this.f13221a);
        sb.append(", bestSizesForStreamUseCase=");
        sb.append(this.f13222b);
        sb.append(", maxFpsForBestSizes=");
        sb.append(this.f13223c);
        sb.append(", maxFpsForStreamUseCase=");
        sb.append(this.f13224d);
        sb.append(", maxFpsForAllSizes=");
        return AbstractC0025m0.n(sb, this.f13225e, "}");
    }
}
