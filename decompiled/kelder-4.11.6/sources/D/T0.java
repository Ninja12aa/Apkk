package D;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class T0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f988a = new ArrayList();

    public static void b(ArrayList arrayList, int i5, int[] iArr, int i6) {
        if (i6 >= iArr.length) {
            arrayList.add((int[]) iArr.clone());
            return;
        }
        for (int i7 = 0; i7 < i5; i7++) {
            int i8 = 0;
            while (true) {
                if (i8 >= i6) {
                    iArr[i6] = i7;
                    b(arrayList, i5, iArr, i6 + 1);
                    break;
                } else if (i7 == iArr[i8]) {
                    break;
                } else {
                    i8++;
                }
            }
        }
    }

    public final void a(C0093m c0093m) {
        this.f988a.add(c0093m);
    }

    public final List c(List list) {
        if (list.isEmpty()) {
            return new ArrayList();
        }
        int size = list.size();
        ArrayList arrayList = this.f988a;
        if (size != arrayList.size()) {
            return null;
        }
        int size2 = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        boolean z2 = false;
        b(arrayList2, size2, new int[size2], 0);
        C0093m[] c0093mArr = new C0093m[list.size()];
        Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int[] iArr = (int[]) it.next();
            boolean z6 = true;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                if (iArr[i5] < list.size()) {
                    C0093m c0093m = (C0093m) arrayList.get(i5);
                    C0093m c0093m2 = (C0093m) list.get(iArr[i5]);
                    c0093m.getClass();
                    z6 &= c0093m2.f1141b.f1002S <= c0093m.f1141b.f1002S && c0093m2.f1140a == c0093m.f1140a;
                    if (!z6) {
                        break;
                    }
                    c0093mArr[iArr[i5]] = (C0093m) arrayList.get(i5);
                }
            }
            if (z6) {
                z2 = true;
                break;
            }
        }
        if (z2) {
            return Arrays.asList(c0093mArr);
        }
        return null;
    }
}
