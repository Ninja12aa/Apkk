package T;

import E1.x;
import H.C;
import H.E;
import H.W0;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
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
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: h, reason: collision with root package name */
    public static final double f4154h = Math.sqrt(2.3703703703703702d);

    /* renamed from: a, reason: collision with root package name */
    public final Size f4155a;

    /* renamed from: b, reason: collision with root package name */
    public final Rational f4156b;

    /* renamed from: c, reason: collision with root package name */
    public final Rational f4157c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f4158d;

    /* renamed from: e, reason: collision with root package name */
    public final C1567k f4159e;

    /* renamed from: f, reason: collision with root package name */
    public final C f4160f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f4161g;

    public c(E e5, HashSet hashSet) {
        Rational rational;
        Size f2 = I.i.f(e5.m().l());
        C m6 = e5.m();
        C1567k c1567k = new C1567k(m6, f2);
        this.f4161g = new HashMap();
        this.f4155a = f2;
        if (f2.getWidth() / f2.getHeight() > f4154h) {
            rational = I.b.f1437c;
        } else {
            rational = I.b.f1435a;
        }
        x.a("ResolutionsMerger", "The closer aspect ratio to the sensor size (" + f2 + ") is " + rational + ".");
        this.f4156b = rational;
        Rational rational2 = I.b.f1435a;
        if (rational.equals(rational2)) {
            rational2 = I.b.f1437c;
        } else if (!rational.equals(I.b.f1437c)) {
            throw new IllegalArgumentException("Invalid sensor aspect-ratio: " + rational);
        }
        this.f4157c = rational2;
        this.f4160f = m6;
        this.f4158d = hashSet;
        this.f4159e = c1567k;
    }

    public static Rect a(Size size, Size size2) {
        RectF rectF;
        RectF rectF2;
        Rational h6 = h(size2);
        int width = size.getWidth();
        int height = size.getHeight();
        Rational h7 = h(size);
        if (h6.floatValue() == h7.floatValue()) {
            rectF2 = new RectF(0.0f, 0.0f, width, height);
        } else {
            if (h6.floatValue() > h7.floatValue()) {
                float f2 = width;
                float floatValue = f2 / h6.floatValue();
                float f6 = (height - floatValue) / 2.0f;
                rectF = new RectF(0.0f, f6, f2, floatValue + f6);
            } else {
                float f7 = height;
                float floatValue2 = h6.floatValue() * f7;
                float f8 = (width - floatValue2) / 2.0f;
                rectF = new RectF(f8, 0.0f, floatValue2 + f8, f7);
            }
            rectF2 = rectF;
        }
        Rect rect = new Rect();
        rectF2.round(rect);
        return rect;
    }

    public static boolean d(Size size, Size size2) {
        if (size.getHeight() <= size2.getHeight() && size.getWidth() <= size2.getWidth()) {
            return false;
        }
        return true;
    }

    public static Rational h(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    public final a b(W0 w02, Rect rect, int i6, boolean z3) {
        boolean z4;
        Size size;
        Size size2;
        Pair create;
        if (I.i.c(i6)) {
            z4 = true;
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
        } else {
            z4 = false;
        }
        if (z3) {
            Size f2 = I.i.f(rect);
            Iterator it = c(w02).iterator();
            while (true) {
                if (it.hasNext()) {
                    Size size3 = (Size) it.next();
                    Size f6 = I.i.f(a(size3, f2));
                    if (!d(f6, f2)) {
                        create = Pair.create(size3, f6);
                        break;
                    }
                } else {
                    create = Pair.create(f2, f2);
                    break;
                }
            }
            size = (Size) create.first;
            size2 = (Size) create.second;
        } else {
            Size f7 = I.i.f(rect);
            List c6 = c(w02);
            Iterator it2 = c6.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Size size4 = (Size) it2.next();
                    Rational rational = I.b.f1435a;
                    if (!I.b.a(rational, f7)) {
                        rational = I.b.f1437c;
                        if (!I.b.a(rational, f7)) {
                            rational = h(f7);
                        }
                    }
                    if (!e(rational, size4) && !d(size4, f7)) {
                        size = size4;
                        break;
                    }
                } else {
                    Iterator it3 = c6.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            size = (Size) it3.next();
                            if (!d(size, f7)) {
                                break;
                            }
                        } else {
                            size = f7;
                            break;
                        }
                    }
                }
            }
            rect = a(f7, size);
            size2 = size;
        }
        a aVar = new a(rect, size2, size);
        if (z4) {
            return new a(new Rect(rect.top, rect.left, rect.bottom, rect.right), new Size(size2.getHeight(), size2.getWidth()), size);
        }
        return aVar;
    }

    public final List c(W0 w02) {
        Rational rational;
        if (this.f4158d.contains(w02)) {
            HashMap hashMap = this.f4161g;
            if (hashMap.containsKey(w02)) {
                List list = (List) hashMap.get(w02);
                Objects.requireNonNull(list);
                return list;
            }
            ArrayList<Size> u6 = this.f4159e.u(w02);
            HashMap hashMap2 = new HashMap();
            ArrayList arrayList = new ArrayList();
            for (Size size : u6) {
                Iterator it = hashMap2.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        rational = (Rational) it.next();
                        if (I.b.a(rational, size)) {
                            break;
                        }
                    } else {
                        rational = null;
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
                    rational = h(size);
                }
                arrayList.add(size);
                hashMap2.put(rational, size);
            }
            hashMap.put(w02, arrayList);
            return arrayList;
        }
        throw new IllegalArgumentException("Invalid child config: " + w02);
    }

    public final boolean e(Rational rational, Size size) {
        Rational rational2 = this.f4156b;
        if (!rational2.equals(rational) && !I.b.a(rational, size)) {
            float floatValue = rational2.floatValue();
            float floatValue2 = rational.floatValue();
            Rational rational3 = I.b.f1435a;
            if (!I.b.a(rational3, size)) {
                rational3 = I.b.f1437c;
                if (!I.b.a(rational3, size)) {
                    rational3 = h(size);
                }
            }
            float floatValue3 = rational3.floatValue();
            if (floatValue != floatValue2 && floatValue2 != floatValue3) {
                if (floatValue > floatValue2) {
                    if (floatValue2 < floatValue3) {
                        return true;
                    }
                    return false;
                }
                if (floatValue2 > floatValue3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final ArrayList f(List list, boolean z3) {
        List list2;
        HashMap hashMap = new HashMap();
        Rational rational = I.b.f1435a;
        hashMap.put(rational, new ArrayList());
        Rational rational2 = I.b.f1437c;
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
                    if (it2.hasNext()) {
                        Rational rational3 = (Rational) it2.next();
                        if (I.b.a(rational3, size)) {
                            list2 = (List) hashMap.get(rational3);
                            break;
                        }
                    } else {
                        list2 = null;
                        break;
                    }
                }
                if (list2 == null) {
                    list2 = new ArrayList();
                    Rational h6 = h(size);
                    arrayList.add(h6);
                    hashMap.put(h6, list2);
                }
                list2.add(size);
            }
        }
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        Collections.sort(arrayList2, new b(h(this.f4155a)));
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Rational rational4 = (Rational) it3.next();
            if (!rational4.equals(I.b.f1437c) && !rational4.equals(I.b.f1435a)) {
                List list3 = (List) hashMap.get(rational4);
                Objects.requireNonNull(list3);
                arrayList3.addAll(g(rational4, list3, z3));
            }
        }
        return arrayList3;
    }

    public final ArrayList g(Rational rational, List list, boolean z3) {
        ArrayList arrayList;
        ArrayList<Size> arrayList2;
        ArrayList<Size> arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (I.b.a(rational, size)) {
                arrayList3.add(size);
            }
        }
        Collections.sort(arrayList3, new I.c(true));
        HashSet hashSet = new HashSet(arrayList3);
        Iterator it2 = this.f4158d.iterator();
        while (it2.hasNext()) {
            List<Size> c6 = c((W0) it2.next());
            if (!z3) {
                ArrayList arrayList4 = new ArrayList();
                for (Size size2 : c6) {
                    if (!e(rational, size2)) {
                        arrayList4.add(size2);
                    }
                }
                c6 = arrayList4;
            }
            if (c6.isEmpty()) {
                return new ArrayList();
            }
            if (!c6.isEmpty() && !arrayList3.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                for (Size size3 : arrayList3) {
                    Iterator it3 = c6.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        if (!d((Size) it3.next(), size3)) {
                            arrayList5.add(size3);
                            break;
                        }
                    }
                }
                arrayList3 = arrayList5;
            } else {
                arrayList3 = new ArrayList();
            }
            if (!c6.isEmpty() && !arrayList3.isEmpty()) {
                if (arrayList3.isEmpty()) {
                    arrayList2 = arrayList3;
                } else {
                    arrayList2 = new ArrayList(new LinkedHashSet(arrayList3));
                }
                arrayList = new ArrayList();
                for (Size size4 : arrayList2) {
                    Iterator it4 = c6.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (d((Size) it4.next(), size4)) {
                                break;
                            }
                        } else {
                            arrayList.add(size4);
                            break;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    arrayList.remove(arrayList.size() - 1);
                }
            } else {
                arrayList = new ArrayList();
            }
            hashSet.retainAll(arrayList);
        }
        ArrayList arrayList6 = new ArrayList();
        for (Size size5 : arrayList3) {
            if (!hashSet.contains(size5)) {
                arrayList6.add(size5);
            }
        }
        return arrayList6;
    }
}
