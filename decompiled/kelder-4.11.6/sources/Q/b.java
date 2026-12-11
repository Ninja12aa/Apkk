package Q;

import B.B0;
import D.D;
import D.F;
import D.a1;
import F.s;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: h, reason: collision with root package name */
    public static final double f2882h = Math.sqrt(2.3703703703703702d);

    /* renamed from: a, reason: collision with root package name */
    public final Size f2883a;

    /* renamed from: b, reason: collision with root package name */
    public final Rational f2884b;

    /* renamed from: c, reason: collision with root package name */
    public final Rational f2885c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f2886d;

    /* renamed from: e, reason: collision with root package name */
    public final B0 f2887e;

    /* renamed from: f, reason: collision with root package name */
    public final D f2888f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f2889g;

    public b(F f6, HashSet hashSet) {
        Size e6 = s.e(f6.l().j());
        D k6 = f6.k();
        B0 b02 = new B0(k6, e6);
        this.f2889g = new HashMap();
        this.f2883a = e6;
        Rational rational = ((double) e6.getWidth()) / ((double) e6.getHeight()) > f2882h ? F.b.f1424c : F.b.f1422a;
        B5.a.b("ResolutionsMerger", "The closer aspect ratio to the sensor size (" + e6 + ") is " + rational + ".");
        this.f2884b = rational;
        Rational rational2 = F.b.f1422a;
        if (rational.equals(rational2)) {
            rational2 = F.b.f1424c;
        } else if (!rational.equals(F.b.f1424c)) {
            throw new IllegalArgumentException("Invalid sensor aspect-ratio: " + rational);
        }
        this.f2885c = rational2;
        this.f2888f = k6;
        this.f2886d = hashSet;
        this.f2887e = b02;
    }

    public static Rect a(Size size, Size size2) {
        RectF rectF;
        RectF rectF2;
        Rational g2 = g(size2);
        int width = size.getWidth();
        int height = size.getHeight();
        Rational g6 = g(size);
        if (g2.floatValue() == g6.floatValue()) {
            rectF2 = new RectF(0.0f, 0.0f, width, height);
        } else {
            if (g2.floatValue() > g6.floatValue()) {
                float f6 = width;
                float floatValue = f6 / g2.floatValue();
                float f7 = (height - floatValue) / 2.0f;
                rectF = new RectF(0.0f, f7, f6, floatValue + f7);
            } else {
                float f8 = height;
                float floatValue2 = g2.floatValue() * f8;
                float f9 = (width - floatValue2) / 2.0f;
                rectF = new RectF(f9, 0.0f, floatValue2 + f9, f8);
            }
            rectF2 = rectF;
        }
        Rect rect = new Rect();
        rectF2.round(rect);
        return rect;
    }

    public static boolean c(Size size, Size size2) {
        return size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth();
    }

    public static Rational g(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    public final List b(a1 a1Var) {
        Rational rational;
        if (!this.f2886d.contains(a1Var)) {
            throw new IllegalArgumentException("Invalid child config: " + a1Var);
        }
        HashMap hashMap = this.f2889g;
        if (hashMap.containsKey(a1Var)) {
            List list = (List) hashMap.get(a1Var);
            Objects.requireNonNull(list);
            return list;
        }
        ArrayList u3 = this.f2887e.u(a1Var);
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = u3.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Iterator it2 = hashMap2.keySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    rational = null;
                    break;
                }
                rational = (Rational) it2.next();
                Rational rational2 = F.b.f1422a;
                if (F.b.a(size, rational, L.b.f2324c)) {
                    break;
                }
            }
            if (rational != null) {
                Size size2 = (Size) hashMap2.get(rational);
                Objects.requireNonNull(size2);
                if (size.getHeight() <= size2.getHeight()) {
                    if (size.getWidth() <= size2.getWidth()) {
                        if (size.getWidth() == size2.getWidth() && size.getHeight() == size2.getHeight()) {
                        }
                    }
                }
            } else {
                rational = g(size);
            }
            arrayList.add(size);
            hashMap2.put(rational, size);
        }
        hashMap.put(a1Var, arrayList);
        return arrayList;
    }

    public final boolean d(Rational rational, Size size) {
        Rational rational2 = this.f2884b;
        if (rational2.equals(rational)) {
            return false;
        }
        Rational rational3 = F.b.f1422a;
        Size size2 = L.b.f2324c;
        if (F.b.a(size, rational, size2)) {
            return false;
        }
        float floatValue = rational2.floatValue();
        float floatValue2 = rational.floatValue();
        Rational rational4 = F.b.f1422a;
        if (!F.b.a(size, rational4, size2)) {
            rational4 = F.b.f1424c;
            if (!F.b.a(size, rational4, size2)) {
                rational4 = g(size);
            }
        }
        float floatValue3 = rational4.floatValue();
        if (floatValue == floatValue2 || floatValue2 == floatValue3) {
            return false;
        }
        return floatValue > floatValue2 ? floatValue2 < floatValue3 : floatValue2 > floatValue3;
    }

    public final ArrayList e(List list, boolean z2) {
        List list2;
        HashMap hashMap = new HashMap();
        Rational rational = F.b.f1422a;
        hashMap.put(rational, new ArrayList());
        Rational rational2 = F.b.f1424c;
        hashMap.put(rational2, new ArrayList());
        ArrayList arrayList = new ArrayList();
        arrayList.add(rational);
        arrayList.add(rational2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (size.getHeight() > 0) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        list2 = null;
                        break;
                    }
                    Rational rational3 = (Rational) it2.next();
                    if (F.b.a(size, rational3, L.b.f2324c)) {
                        list2 = (List) hashMap.get(rational3);
                        break;
                    }
                }
                if (list2 == null) {
                    list2 = new ArrayList();
                    Rational g2 = g(size);
                    arrayList.add(g2);
                    hashMap.put(g2, list2);
                }
                list2.add(size);
            }
        }
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        Collections.sort(arrayList2, new a(g(this.f2883a)));
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Rational rational4 = (Rational) it3.next();
            if (!rational4.equals(F.b.f1424c) && !rational4.equals(F.b.f1422a)) {
                List list3 = (List) hashMap.get(rational4);
                Objects.requireNonNull(list3);
                arrayList3.addAll(f(rational4, list3, z2));
            }
        }
        return arrayList3;
    }

    public final ArrayList f(Rational rational, List list, boolean z2) {
        ArrayList arrayList;
        ArrayList<Size> arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Rational rational2 = F.b.f1422a;
            if (F.b.a(size, rational, L.b.f2324c)) {
                arrayList2.add(size);
            }
        }
        Collections.sort(arrayList2, new F.f(true));
        HashSet hashSet = new HashSet(arrayList2);
        Iterator it2 = this.f2886d.iterator();
        while (it2.hasNext()) {
            List<Size> b2 = b((a1) it2.next());
            if (!z2) {
                ArrayList arrayList3 = new ArrayList();
                for (Size size2 : b2) {
                    if (!d(rational, size2)) {
                        arrayList3.add(size2);
                    }
                }
                b2 = arrayList3;
            }
            if (b2.isEmpty()) {
                return new ArrayList();
            }
            if (b2.isEmpty() || arrayList2.isEmpty()) {
                arrayList2 = new ArrayList();
            } else {
                ArrayList arrayList4 = new ArrayList();
                for (Size size3 : arrayList2) {
                    Iterator it3 = b2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        if (!c((Size) it3.next(), size3)) {
                            arrayList4.add(size3);
                            break;
                        }
                    }
                }
                arrayList2 = arrayList4;
            }
            if (b2.isEmpty() || arrayList2.isEmpty()) {
                arrayList = new ArrayList();
            } else {
                ArrayList<Size> arrayList5 = arrayList2.isEmpty() ? arrayList2 : new ArrayList(new LinkedHashSet(arrayList2));
                arrayList = new ArrayList();
                for (Size size4 : arrayList5) {
                    Iterator it4 = b2.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            arrayList.add(size4);
                            break;
                        }
                        if (c((Size) it4.next(), size4)) {
                            break;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    arrayList.remove(arrayList.size() - 1);
                }
            }
            hashSet.retainAll(arrayList);
        }
        ArrayList arrayList6 = new ArrayList();
        for (Size size5 : arrayList2) {
            if (!hashSet.contains(size5)) {
                arrayList6.add(size5);
            }
        }
        return arrayList6;
    }
}
