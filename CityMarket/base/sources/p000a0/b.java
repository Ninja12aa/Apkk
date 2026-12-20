package p000a0;

import O.InterfaceC0969u;
import Q.d;
import Q.r;
import S.m;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.h0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: ResolutionsMerger.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final double f10436h = Math.sqrt(2.3703703703703702d);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f10437i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f10438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rational f10439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rational f10440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<v<?>> f10441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f10442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC0969u f10443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f10444g;

    /* JADX INFO: compiled from: ResolutionsMerger.java */
    public static class a implements Comparator<Rational> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rational f10445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10446b;

        public a(Rational rational, boolean z10) {
            this.f10445a = rational;
            this.f10446b = z10;
        }

        @Override // java.util.Comparator
        public final int compare(Rational rational, Rational rational2) {
            Rational rational3 = rational2;
            int i10 = b.f10437i;
            float fFloatValue = rational.floatValue();
            Rational rational4 = this.f10445a;
            float fFloatValue2 = rational4.floatValue();
            float f10 = fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
            float fFloatValue3 = rational3.floatValue();
            float fFloatValue4 = rational4.floatValue();
            float f11 = fFloatValue3 > fFloatValue4 ? fFloatValue4 / fFloatValue3 : fFloatValue3 / fFloatValue4;
            return this.f10446b ? Float.compare(f11, f10) : Float.compare(f10, f11);
        }
    }

    private b(Size size, InterfaceC0969u interfaceC0969u, Set<v<?>> set) {
        this(size, interfaceC0969u, set, new m(interfaceC0969u, size));
    }

    public b(Size size, InterfaceC0969u interfaceC0969u, Set<v<?>> set, m mVar) {
        this.f10444g = new HashMap();
        this.f10438a = size;
        Rational rational = ((double) size.getWidth()) / ((double) size.getHeight()) > f10436h ? Q.a.f6067c : Q.a.f6065a;
        h0.a("ResolutionsMerger", "The closer aspect ratio to the sensor size (" + size + ") is " + rational + ".");
        this.f10439b = rational;
        Rational rational2 = Q.a.f6065a;
        if (rational.equals(rational2)) {
            rational2 = Q.a.f6067c;
        } else if (!rational.equals(Q.a.f6067c)) {
            throw new IllegalArgumentException("Invalid sensor aspect-ratio: " + rational);
        }
        this.f10440c = rational2;
        this.f10443f = interfaceC0969u;
        this.f10441d = set;
        this.f10442e = mVar;
    }

    public b(CameraInternal cameraInternal, Set<v<?>> set) {
        this(r.g(cameraInternal.p().p()), cameraInternal.p(), set);
    }

    public static Rect a(Size size, Size size2) {
        RectF rectF;
        RectF rectF2;
        Rational rationalH = h(size2);
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rationalH2 = h(size);
        if (rationalH.floatValue() == rationalH2.floatValue()) {
            rectF2 = new RectF(0.0f, 0.0f, width, height);
        } else {
            if (rationalH.floatValue() > rationalH2.floatValue()) {
                float f10 = width;
                float fFloatValue = f10 / rationalH.floatValue();
                float f11 = (height - fFloatValue) / 2.0f;
                rectF = new RectF(0.0f, f11, f10, fFloatValue + f11);
            } else {
                float f12 = height;
                float fFloatValue2 = rationalH.floatValue() * f12;
                float f13 = (width - fFloatValue2) / 2.0f;
                rectF = new RectF(f13, 0.0f, fFloatValue2 + f13, f12);
            }
            rectF2 = rectF;
        }
        Rect rect = new Rect();
        rectF2.round(rect);
        return rect;
    }

    public static boolean d(Size size, Size size2) {
        return size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth();
    }

    public static Rational h(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    public final p000a0.a b(v<?> vVar, Rect rect, int i10, boolean z10) {
        boolean z11;
        Size next;
        Size size;
        Pair pairCreate;
        if (r.d(i10)) {
            z11 = true;
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
        } else {
            z11 = false;
        }
        if (z10) {
            Size sizeG = r.g(rect);
            Iterator<Size> it = c(vVar).iterator();
            while (true) {
                if (!it.hasNext()) {
                    pairCreate = Pair.create(sizeG, sizeG);
                    break;
                }
                Size next2 = it.next();
                Size sizeG2 = r.g(a(next2, sizeG));
                if (!d(sizeG2, sizeG)) {
                    pairCreate = Pair.create(next2, sizeG2);
                    break;
                }
            }
            next = (Size) pairCreate.first;
            size = (Size) pairCreate.second;
        } else {
            Size sizeG3 = r.g(rect);
            List<Size> listC = c(vVar);
            Iterator<Size> it2 = listC.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    Iterator<Size> it3 = listC.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next = sizeG3;
                            break;
                        }
                        next = it3.next();
                    } while (d(next, sizeG3));
                } else {
                    Size next3 = it2.next();
                    Rational rationalH = Q.a.f6065a;
                    if (!Q.a.a(rationalH, sizeG3)) {
                        rationalH = Q.a.f6067c;
                        if (!Q.a.a(rationalH, sizeG3)) {
                            rationalH = h(sizeG3);
                        }
                    }
                    if (!e(rationalH, next3) && !d(next3, sizeG3)) {
                        next = next3;
                        break;
                    }
                }
            }
            rect = a(sizeG3, next);
            size = next;
        }
        p000a0.a aVar = new p000a0.a(rect, size, next);
        if (!z11) {
            return aVar;
        }
        Rect rect2 = aVar.f10433a;
        Rect rect3 = new Rect(rect2.top, rect2.left, rect2.bottom, rect2.right);
        Size size2 = aVar.f10434b;
        return new p000a0.a(rect3, new Size(size2.getHeight(), size2.getWidth()), aVar.f10435c);
    }

    public final List<Size> c(v<?> vVar) {
        Rational rationalH;
        if (!this.f10441d.contains(vVar)) {
            throw new IllegalArgumentException("Invalid child config: " + vVar);
        }
        HashMap map = this.f10444g;
        if (map.containsKey(vVar)) {
            List<Size> list = (List) map.get(vVar);
            Objects.requireNonNull(list);
            return list;
        }
        List<Size> listB = this.f10442e.b(vVar);
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Size size : listB) {
            Iterator it = map2.keySet().iterator();
            do {
                if (!it.hasNext()) {
                    rationalH = null;
                    break;
                }
                rationalH = (Rational) it.next();
            } while (!Q.a.a(rationalH, size));
            if (rationalH != null) {
                Size size2 = (Size) map2.get(rationalH);
                Objects.requireNonNull(size2);
                if (size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth() || (size.getWidth() == size2.getWidth() && size.getHeight() == size2.getHeight())) {
                }
            } else {
                rationalH = h(size);
            }
            arrayList.add(size);
            map2.put(rationalH, size);
        }
        map.put(vVar, arrayList);
        return arrayList;
    }

    public final boolean e(Rational rational, Size size) {
        Rational rational2 = this.f10439b;
        if (rational2.equals(rational) || Q.a.a(rational, size)) {
            return false;
        }
        float fFloatValue = rational2.floatValue();
        float fFloatValue2 = rational.floatValue();
        Rational rationalH = Q.a.f6065a;
        if (!Q.a.a(rationalH, size)) {
            rationalH = Q.a.f6067c;
            if (!Q.a.a(rationalH, size)) {
                rationalH = h(size);
            }
        }
        float fFloatValue3 = rationalH.floatValue();
        if (fFloatValue == fFloatValue2 || fFloatValue2 == fFloatValue3) {
            return false;
        }
        if (fFloatValue > fFloatValue2) {
            if (fFloatValue2 >= fFloatValue3) {
                return false;
            }
        } else if (fFloatValue2 <= fFloatValue3) {
            return false;
        }
        return true;
    }

    public final ArrayList f(List list, boolean z10) {
        List arrayList;
        HashMap map = new HashMap();
        Rational rational = Q.a.f6065a;
        map.put(rational, new ArrayList());
        Rational rational2 = Q.a.f6067c;
        map.put(rational2, new ArrayList());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(rational);
        arrayList2.add(rational2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (size.getHeight() > 0) {
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList = null;
                        break;
                    }
                    Rational rational3 = (Rational) it2.next();
                    if (Q.a.a(rational3, size)) {
                        arrayList = (List) map.get(rational3);
                        break;
                    }
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    Rational rationalH = h(size);
                    arrayList2.add(rationalH);
                    map.put(rationalH, arrayList);
                }
                arrayList.add(size);
            }
        }
        ArrayList<Rational> arrayList3 = new ArrayList(map.keySet());
        Collections.sort(arrayList3, new a(h(this.f10438a), true));
        ArrayList arrayList4 = new ArrayList();
        for (Rational rational4 : arrayList3) {
            if (!rational4.equals(Q.a.f6067c) && !rational4.equals(Q.a.f6065a)) {
                List list2 = (List) map.get(rational4);
                Objects.requireNonNull(list2);
                arrayList4.addAll(g(rational4, list2, z10));
            }
        }
        return arrayList4;
    }

    public final ArrayList g(Rational rational, List list, boolean z10) {
        ArrayList arrayList;
        ArrayList<Size> arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (Q.a.a(rational, size)) {
                arrayList2.add(size);
            }
        }
        Collections.sort(arrayList2, new d(true));
        HashSet hashSet = new HashSet(arrayList2);
        Iterator<v<?>> it2 = this.f10441d.iterator();
        while (it2.hasNext()) {
            List<Size> listC = c(it2.next());
            if (!z10) {
                ArrayList arrayList3 = new ArrayList();
                for (Size size2 : listC) {
                    if (!e(rational, size2)) {
                        arrayList3.add(size2);
                    }
                }
                listC = arrayList3;
            }
            if (listC.isEmpty()) {
                return new ArrayList();
            }
            if (listC.isEmpty() || arrayList2.isEmpty()) {
                arrayList2 = new ArrayList();
            } else {
                ArrayList arrayList4 = new ArrayList();
                for (Size size3 : arrayList2) {
                    Iterator<Size> it3 = listC.iterator();
                    while (it3.hasNext()) {
                        if (!d(it3.next(), size3)) {
                            arrayList4.add(size3);
                            break;
                        }
                    }
                }
                arrayList2 = arrayList4;
            }
            if (listC.isEmpty() || arrayList2.isEmpty()) {
                arrayList = new ArrayList();
            } else {
                ArrayList<Size> arrayList5 = arrayList2.isEmpty() ? arrayList2 : new ArrayList(new LinkedHashSet(arrayList2));
                arrayList = new ArrayList();
                for (Size size4 : arrayList5) {
                    Iterator<Size> it4 = listC.iterator();
                    do {
                        if (!it4.hasNext()) {
                            arrayList.add(size4);
                            break;
                        }
                    } while (!d(it4.next(), size4));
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
