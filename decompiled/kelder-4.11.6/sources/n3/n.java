package n3;

import Y2.W;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class n extends AbstractC1650a {

    /* renamed from: d, reason: collision with root package name */
    public final Comparator f11367d;

    public n(Comparator comparator) {
        super(4);
        comparator.getClass();
        this.f11367d = comparator;
    }

    public final C1647D e() {
        C1647D c1647d;
        Object[] objArr = this.f11343a;
        int i5 = this.f11344b;
        Comparator comparator = this.f11367d;
        if (i5 == 0) {
            c1647d = p.r(comparator);
        } else {
            int i6 = p.f11370X;
            W.a(i5, objArr);
            Arrays.sort(objArr, 0, i5, comparator);
            int i7 = 1;
            for (int i8 = 1; i8 < i5; i8++) {
                Object obj = objArr[i8];
                if (comparator.compare(obj, objArr[i7 - 1]) != 0) {
                    objArr[i7] = obj;
                    i7++;
                }
            }
            Arrays.fill(objArr, i7, i5, (Object) null);
            if (i7 < objArr.length / 2) {
                objArr = Arrays.copyOf(objArr, i7);
            }
            c1647d = new C1647D(h.o(i7, objArr), comparator);
        }
        this.f11344b = c1647d.f11341Y.size();
        this.f11345c = true;
        return c1647d;
    }
}
