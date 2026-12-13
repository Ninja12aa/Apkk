package x4;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: x4.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1442C extends h0 implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Comparator[] f17484a;

    public C1442C(C1483s c1483s, C1483s c1483s2) {
        this.f17484a = new Comparator[]{c1483s, c1483s2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i9 = 0;
        while (true) {
            Comparator[] comparatorArr = this.f17484a;
            if (i9 >= comparatorArr.length) {
                return 0;
            }
            int compare = comparatorArr[i9].compare(obj, obj2);
            if (compare != 0) {
                return compare;
            }
            i9++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1442C) {
            return Arrays.equals(this.f17484a, ((C1442C) obj).f17484a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f17484a);
    }

    public final String toString() {
        return B2.v.n(new StringBuilder("Ordering.compound("), Arrays.toString(this.f17484a), ")");
    }
}
