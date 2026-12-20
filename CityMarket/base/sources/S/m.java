package S;

import O.InterfaceC0969u;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.h0;
import androidx.camera.core.impl.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: SupportedOutputSizesSorter.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0969u f6708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rational f6709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f6710c;

    public m(InterfaceC0969u interfaceC0969u, Size size) {
        Rational rational;
        this.f6708a = interfaceC0969u;
        interfaceC0969u.d();
        interfaceC0969u.s();
        if (size != null) {
            rational = new Rational(size.getWidth(), size.getHeight());
        } else {
            List<Size> listC = interfaceC0969u.C(256);
            if (listC.isEmpty()) {
                rational = null;
            } else {
                Size size2 = (Size) Collections.max(listC, new Q.d());
                rational = new Rational(size2.getWidth(), size2.getHeight());
            }
        }
        this.f6709b = rational;
        this.f6710c = new n(interfaceC0969u, rational);
    }

    public static ArrayList a(List list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Q.a.f6065a);
        arrayList.add(Q.a.f6067c);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList.contains(rational)) {
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        arrayList.add(rational);
                        break;
                    }
                } while (!Q.a.a((Rational) it2.next(), size));
            }
        }
        return arrayList;
    }

    public static Rational c(int i10, boolean z10) {
        if (i10 == -1 || i10 == 0) {
            return z10 ? Q.a.f6065a : Q.a.f6066b;
        }
        if (i10 == 1) {
            return z10 ? Q.a.f6067c : Q.a.f6068d;
        }
        h0.b("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i10);
        return null;
    }

    public static HashMap d(List list) {
        HashMap map = new HashMap();
        Iterator it = a(list).iterator();
        while (it.hasNext()) {
            map.put((Rational) it.next(), new ArrayList());
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            for (Rational rational : map.keySet()) {
                if (Q.a.a(rational, size)) {
                    ((List) map.get(rational)).add(size);
                }
            }
        }
        return map;
    }

    public static ArrayList e(Z.c cVar, List list, Size size, Rational rational) {
        Z.a aVar = cVar.f10138a;
        HashMap mapD = d(list);
        boolean z10 = rational == null || rational.getNumerator() >= rational.getDenominator();
        Rational rationalC = c(aVar.f10136a, z10);
        if (aVar.f10137b == 0) {
            Rational rationalC2 = c(aVar.f10136a, z10);
            for (Rational rational2 : new ArrayList(mapD.keySet())) {
                if (!rational2.equals(rationalC2)) {
                    mapD.remove(rational2);
                }
            }
        }
        ArrayList<Rational> arrayList = new ArrayList(mapD.keySet());
        Collections.sort(arrayList, new Q.a.C0088a(rationalC, rational));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Rational rational3 : arrayList) {
            linkedHashMap.put(rational3, (List) mapD.get(rational3));
        }
        if (size != null) {
            Size size2 = V.c.f8410a;
            int height = size.getHeight() * size.getWidth();
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                List<Size> list2 = (List) linkedHashMap.get((Rational) it.next());
                ArrayList arrayList2 = new ArrayList();
                for (Size size3 : list2) {
                    if (V.c.a(size3) <= height) {
                        arrayList2.add(size3);
                    }
                }
                list2.clear();
                list2.addAll(arrayList2);
            }
        }
        Z.d dVar = cVar.f10139b;
        if (dVar != null) {
            Iterator it2 = linkedHashMap.keySet().iterator();
            while (it2.hasNext()) {
                List list3 = (List) linkedHashMap.get((Rational) it2.next());
                if (!list3.isEmpty() && !dVar.equals(Z.d.f10144c)) {
                    int i10 = dVar.f10146b;
                    Size size4 = dVar.f10145a;
                    if (i10 == 0) {
                        boolean zContains = list3.contains(size4);
                        list3.clear();
                        if (zContains) {
                            list3.add(size4);
                        }
                    } else if (i10 == 1) {
                        f(list3, size4, true);
                    } else if (i10 == 2) {
                        f(list3, size4, false);
                    } else if (i10 == 3) {
                        g(list3, size4, true);
                    } else if (i10 == 4) {
                        g(list3, size4, false);
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = linkedHashMap.values().iterator();
        while (it3.hasNext()) {
            for (Size size5 : (List) it3.next()) {
                if (!arrayList3.contains(size5)) {
                    arrayList3.add(size5);
                }
            }
        }
        return arrayList3;
    }

    public static void f(List<Size> list, Size size, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z10) {
            list.addAll(arrayList);
        }
    }

    public static void g(List<Size> list, Size size, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Size size2 = list.get(i10);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z10) {
            list.addAll(arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b4  */
    public final List<Size> b(v<?> vVar) {
        Size[] sizeArr;
        androidx.camera.core.impl.o oVar = (androidx.camera.core.impl.o) vVar;
        ArrayList arrayListV = oVar.v();
        if (arrayListV != null) {
            return arrayListV;
        }
        Z.c cVarK = oVar.k();
        List listJ = oVar.j();
        int iM = vVar.m();
        Rational rational = null;
        if (listJ == null) {
            sizeArr = null;
            break;
        }
        Iterator it = listJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                sizeArr = null;
                break;
            }
            Pair pair = (Pair) it.next();
            if (((Integer) pair.first).intValue() == iM) {
                sizeArr = (Size[]) pair.second;
                break;
            }
        }
        List<Size> listAsList = sizeArr == null ? null : Arrays.asList(sizeArr);
        InterfaceC0969u interfaceC0969u = this.f6708a;
        if (listAsList == null) {
            listAsList = interfaceC0969u.C(iM);
        }
        ArrayList arrayList = new ArrayList(listAsList);
        Collections.sort(arrayList, new Q.d(true));
        if (arrayList.isEmpty()) {
            h0.f("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + iM + ".");
        }
        if (cVarK != null) {
            Size sizeQ = ((androidx.camera.core.impl.o) vVar).Q();
            oVar.S(0);
            if (!vVar.u()) {
                int iM2 = vVar.m();
                if (cVarK.f10140c == 1) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(arrayList);
                    arrayList2.addAll(interfaceC0969u.t(iM2));
                    Collections.sort(arrayList2, new Q.d(true));
                    arrayList = arrayList2;
                }
            }
            h0.a("SupportedOutputSizesCollector", "useCaseConfig = " + vVar + ", candidateSizes = " + arrayList);
            return e(oVar.w(), arrayList, sizeQ, this.f6709b);
        }
        n nVar = this.f6710c;
        nVar.getClass();
        if (!arrayList.isEmpty()) {
            ArrayList<Size> arrayList3 = new ArrayList(arrayList);
            Collections.sort(arrayList3, new Q.d(true));
            ArrayList arrayList4 = new ArrayList();
            androidx.camera.core.impl.o oVar2 = (androidx.camera.core.impl.o) vVar;
            Size sizeQ2 = oVar2.Q();
            Size size = (Size) arrayList3.get(0);
            if (sizeQ2 == null) {
                sizeQ2 = size;
            } else if (V.c.a(size) < sizeQ2.getHeight() * sizeQ2.getWidth()) {
                sizeQ2 = size;
            }
            Size sizeA = nVar.a(oVar2);
            Size size2 = V.c.f8411b;
            int iA = V.c.a(size2);
            if (V.c.a(sizeQ2) < iA) {
                size2 = V.c.f8410a;
            } else if (sizeA != null) {
                if (sizeA.getHeight() * sizeA.getWidth() < iA) {
                    size2 = sizeA;
                }
            }
            for (Size size3 : arrayList3) {
                if (V.c.a(size3) <= sizeQ2.getHeight() * sizeQ2.getWidth()) {
                    if (size3.getHeight() * size3.getWidth() >= V.c.a(size2) && !arrayList4.contains(size3)) {
                        arrayList4.add(size3);
                    }
                }
            }
            if (arrayList4.isEmpty()) {
                throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size2 + "\nmaxSize = " + sizeQ2 + "\ninitial size list: " + arrayList3);
            }
            if (!oVar2.L()) {
                Size sizeA2 = nVar.a(oVar2);
                if (sizeA2 != null) {
                    Iterator it2 = a(arrayList4).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            rational = new Rational(sizeA2.getWidth(), sizeA2.getHeight());
                            break;
                        }
                        Rational rational2 = (Rational) it2.next();
                        if (Q.a.a(rational2, sizeA2)) {
                            rational = rational2;
                            break;
                        }
                    }
                }
            } else {
                rational = c(oVar2.M(), nVar.f6714d);
            }
            if (sizeA == null) {
                sizeA = oVar2.z();
            }
            arrayList = new ArrayList();
            new HashMap();
            if (rational == null) {
                arrayList.addAll(arrayList4);
                if (sizeA != null) {
                    f(arrayList, sizeA, true);
                }
            } else {
                HashMap mapD = d(arrayList4);
                if (sizeA != null) {
                    Iterator it3 = mapD.keySet().iterator();
                    while (it3.hasNext()) {
                        f((List) mapD.get((Rational) it3.next()), sizeA, true);
                    }
                }
                ArrayList arrayList5 = new ArrayList(mapD.keySet());
                Collections.sort(arrayList5, new Q.a.C0088a(rational, nVar.f6713c));
                Iterator it4 = arrayList5.iterator();
                while (it4.hasNext()) {
                    for (Size size4 : (List) mapD.get((Rational) it4.next())) {
                        if (!arrayList.contains(size4)) {
                            arrayList.add(size4);
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
