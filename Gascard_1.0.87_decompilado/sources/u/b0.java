package u;

import O2.I7;
import O2.J7;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import s5.C1679g;
import s5.C1682j;
import t5.AbstractC1728g;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: e, reason: collision with root package name */
    public static final Range f13216e = new Range(120, 120);

    /* renamed from: a, reason: collision with root package name */
    public final v.i f13217a;

    /* renamed from: b, reason: collision with root package name */
    public final C1682j f13218b;

    /* renamed from: c, reason: collision with root package name */
    public final C1682j f13219c;

    /* renamed from: d, reason: collision with root package name */
    public final C1682j f13220d;

    public b0(v.i iVar) {
        G5.i.f("characteristics", iVar);
        this.f13217a = iVar;
        final int i6 = 0;
        this.f13218b = I7.b(new Function0(this) { // from class: u.a0

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ b0 f13208L;

            {
                this.f13208L = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        int[] iArr = (int[]) this.f13208L.f13217a.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                        boolean z3 = false;
                        if (iArr != null) {
                            int length = iArr.length;
                            int i7 = 0;
                            while (true) {
                                if (i7 < length) {
                                    if (iArr[i7] == 9) {
                                        z3 = true;
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                        }
                        return Boolean.valueOf(z3);
                    case 1:
                        List list = (List) this.f13208L.f13220d.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                int a6 = O.a.a((Size) next);
                                do {
                                    Object next2 = it.next();
                                    int a7 = O.a.a((Size) next2);
                                    if (a6 < a7) {
                                        next = next2;
                                        a6 = a7;
                                    }
                                } while (it.hasNext());
                            }
                            return (Size) next;
                        }
                        throw new NoSuchElementException();
                    default:
                        Size[] highSpeedVideoSizes = ((StreamConfigurationMap) ((io.flutter.plugin.editing.a) this.f13208L.f13217a.c().f13680a).f7823L).getHighSpeedVideoSizes();
                        if (highSpeedVideoSizes != null) {
                            return AbstractC1728g.f(highSpeedVideoSizes);
                        }
                        return t5.p.f13078H;
                }
            }
        });
        final int i7 = 1;
        this.f13219c = I7.b(new Function0(this) { // from class: u.a0

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ b0 f13208L;

            {
                this.f13208L = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        int[] iArr = (int[]) this.f13208L.f13217a.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                        boolean z3 = false;
                        if (iArr != null) {
                            int length = iArr.length;
                            int i72 = 0;
                            while (true) {
                                if (i72 < length) {
                                    if (iArr[i72] == 9) {
                                        z3 = true;
                                    } else {
                                        i72++;
                                    }
                                }
                            }
                        }
                        return Boolean.valueOf(z3);
                    case 1:
                        List list = (List) this.f13208L.f13220d.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                int a6 = O.a.a((Size) next);
                                do {
                                    Object next2 = it.next();
                                    int a7 = O.a.a((Size) next2);
                                    if (a6 < a7) {
                                        next = next2;
                                        a6 = a7;
                                    }
                                } while (it.hasNext());
                            }
                            return (Size) next;
                        }
                        throw new NoSuchElementException();
                    default:
                        Size[] highSpeedVideoSizes = ((StreamConfigurationMap) ((io.flutter.plugin.editing.a) this.f13208L.f13217a.c().f13680a).f7823L).getHighSpeedVideoSizes();
                        if (highSpeedVideoSizes != null) {
                            return AbstractC1728g.f(highSpeedVideoSizes);
                        }
                        return t5.p.f13078H;
                }
            }
        });
        final int i8 = 2;
        this.f13220d = I7.b(new Function0(this) { // from class: u.a0

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ b0 f13208L;

            {
                this.f13208L = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i8) {
                    case 0:
                        int[] iArr = (int[]) this.f13208L.f13217a.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                        boolean z3 = false;
                        if (iArr != null) {
                            int length = iArr.length;
                            int i72 = 0;
                            while (true) {
                                if (i72 < length) {
                                    if (iArr[i72] == 9) {
                                        z3 = true;
                                    } else {
                                        i72++;
                                    }
                                }
                            }
                        }
                        return Boolean.valueOf(z3);
                    case 1:
                        List list = (List) this.f13208L.f13220d.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                int a6 = O.a.a((Size) next);
                                do {
                                    Object next2 = it.next();
                                    int a7 = O.a.a((Size) next2);
                                    if (a6 < a7) {
                                        next = next2;
                                        a6 = a7;
                                    }
                                } while (it.hasNext());
                            }
                            return (Size) next;
                        }
                        throw new NoSuchElementException();
                    default:
                        Size[] highSpeedVideoSizes = ((StreamConfigurationMap) ((io.flutter.plugin.editing.a) this.f13208L.f13217a.c().f13680a).f7823L).getHighSpeedVideoSizes();
                        if (highSpeedVideoSizes != null) {
                            return AbstractC1728g.f(highSpeedVideoSizes);
                        }
                        return t5.p.f13078H;
                }
            }
        });
    }

    public static List a(List list) {
        if (list.isEmpty()) {
            return t5.p.f13078H;
        }
        ArrayList y2 = AbstractC1729h.y((Collection) AbstractC1729h.n(list));
        Iterator it = AbstractC1729h.m(list, 1).iterator();
        while (it.hasNext()) {
            y2.retainAll((List) it.next());
        }
        return y2;
    }

    public final Range[] b(List list) {
        G5.i.f("surfaceSizes", list);
        int size = list.size();
        if (1 <= size && size < 3 && AbstractC1729h.x(AbstractC1729h.z(list)).size() == 1) {
            List c6 = c((Size) list.get(0));
            if (c6.isEmpty()) {
                c6 = null;
            }
            if (c6 != null) {
                if (list.size() == 2) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : c6) {
                        Range range = (Range) obj;
                        if (G5.i.a(range.getLower(), range.getUpper())) {
                            arrayList.add(obj);
                        }
                    }
                    c6 = arrayList;
                }
                return (Range[]) c6.toArray(new Range[0]);
            }
        }
        return null;
    }

    public final List c(Size size) {
        Object a6;
        try {
            a6 = ((StreamConfigurationMap) ((io.flutter.plugin.editing.a) this.f13217a.c().f13680a).f7823L).getHighSpeedVideoFpsRangesFor(size);
        } catch (Throwable th) {
            a6 = J7.a(th);
        }
        if (a6 instanceof C1679g) {
            a6 = null;
        }
        Range[] rangeArr = (Range[]) a6;
        if (rangeArr != null) {
            return AbstractC1729h.x(AbstractC1728g.f(rangeArr));
        }
        return t5.p.f13078H;
    }
}
