package H;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class K0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1190a;

    public K0() {
        this.f1190a = new ArrayList();
    }

    public static void b(ArrayList arrayList, int i6, int[] iArr, int i7) {
        if (i7 >= iArr.length) {
            arrayList.add((int[]) iArr.clone());
            return;
        }
        for (int i8 = 0; i8 < i6; i8++) {
            int i9 = 0;
            while (true) {
                if (i9 < i7) {
                    if (i8 == iArr[i9]) {
                        break;
                    } else {
                        i9++;
                    }
                } else {
                    iArr[i7] = i8;
                    b(arrayList, i6, iArr, i7 + 1);
                    break;
                }
            }
        }
    }

    public final void a(P0 p02) {
        this.f1190a.add(p02);
    }

    public final List c(List list) {
        J0 j02;
        J0 j03;
        boolean z3;
        J0 j04;
        if (list.isEmpty()) {
            return new ArrayList();
        }
        int size = list.size();
        ArrayList arrayList = this.f1190a;
        if (size == arrayList.size()) {
            int size2 = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            b(arrayList2, size2, new int[size2], 0);
            P0[] p0Arr = new P0[list.size()];
            Iterator it = arrayList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int[] iArr = (int[]) it.next();
                boolean z6 = true;
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    if (iArr[i6] < list.size()) {
                        P0 p02 = (P0) arrayList.get(i6);
                        P0 p03 = (P0) list.get(iArr[i6]);
                        p02.getClass();
                        G5.i.f("other", p03);
                        if (p03.f1208b.a() > p02.f1208b.a() || p03.f1207a != p02.f1207a || ((j02 = p02.f1209c) != (j03 = J0.DEFAULT) && (j04 = p03.f1209c) != j03 && j04 != j02)) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        z6 &= z3;
                        if (!z6) {
                            break;
                        }
                        p0Arr[iArr[i6]] = (P0) arrayList.get(i6);
                    }
                }
                if (z6) {
                    z4 = true;
                    break;
                }
            }
            if (z4) {
                return Arrays.asList(p0Arr);
            }
            return null;
        }
        return null;
    }

    public K0(P0... p0Arr) {
        ArrayList arrayList = new ArrayList();
        this.f1190a = arrayList;
        Collections.addAll(arrayList, p0Arr);
    }
}
