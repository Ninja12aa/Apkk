package u;

import H.C0071e;
import H.C0072e0;
import H.C0075g;
import H.C0085l;
import H.C0090n0;
import H.P0;
import H.W0;
import H.Y0;
import O2.AbstractC0193d8;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import n.H0;
import t.C1688a;
import u5.C1817c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class h0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0075g f13252a;

    /* renamed from: b, reason: collision with root package name */
    public static final C1817c f13253b;

    /* renamed from: c, reason: collision with root package name */
    public static final C1817c f13254c;

    static {
        Class cls = Long.TYPE;
        G5.i.c(cls);
        f13252a = new C0075g("camera2.streamSpec.streamUseCase", cls, null);
        C1817c c1817c = new C1817c(8);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33) {
            Y0 y02 = Y0.PREVIEW;
            Y0 y03 = Y0.METERING_REPEATING;
            Y0 y04 = Y0.IMAGE_ANALYSIS;
            c1817c.put(4L, t5.v.c(y02, y03, y04));
            c1817c.put(1L, t5.v.c(y02, y03, y04));
            Set singleton = Collections.singleton(Y0.IMAGE_CAPTURE);
            G5.i.e("singleton(...)", singleton);
            c1817c.put(2L, singleton);
            Set singleton2 = Collections.singleton(Y0.VIDEO_CAPTURE);
            G5.i.e("singleton(...)", singleton2);
            c1817c.put(3L, singleton2);
        }
        f13253b = t5.s.a(c1817c);
        C1817c c1817c2 = new C1817c(8);
        if (i6 >= 33) {
            Y0 y05 = Y0.PREVIEW;
            Y0 y06 = Y0.IMAGE_CAPTURE;
            Y0 y07 = Y0.VIDEO_CAPTURE;
            c1817c2.put(4L, t5.v.c(y05, y06, y07));
            c1817c2.put(3L, t5.v.c(y05, y07));
        }
        f13254c = t5.s.a(c1817c2);
    }

    public static final boolean a(v.i iVar, List list) {
        CameraCharacteristics.Key key;
        G5.i.f("characteristicsCompat", iVar);
        if (Build.VERSION.SDK_INT >= 33) {
            key = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
            long[] jArr = (long[]) iVar.a(key);
            if (jArr != null && jArr.length != 0) {
                HashSet hashSet = new HashSet();
                for (long j : jArr) {
                    hashSet.add(Long.valueOf(j));
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!hashSet.contains(Long.valueOf(((P0) it.next()).f1209c.a()))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [t.a, A.j] */
    public static C1688a b(H.U u6, Long l4) {
        C0075g c0075g = f13252a;
        if (u6.d(c0075g) && G5.i.a(u6.b(c0075g), l4)) {
            return null;
        }
        C0090n0 p6 = C0090n0.p(u6);
        p6.r(c0075g, l4);
        return new A.j(0, p6);
    }

    public static boolean c(Y0 y02, long j, List list) {
        if (Build.VERSION.SDK_INT >= 33) {
            if (y02 == Y0.STREAM_SHARING) {
                Long valueOf = Long.valueOf(j);
                C1817c c1817c = f13254c;
                if (c1817c.containsKey(valueOf)) {
                    Object obj = c1817c.get(Long.valueOf(j));
                    G5.i.c(obj);
                    Set set = (Set) obj;
                    if (list.size() == set.size()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (!set.contains((Y0) it.next())) {
                                return false;
                            }
                        }
                        return true;
                    }
                    return false;
                }
                return false;
            }
            Long valueOf2 = Long.valueOf(j);
            C1817c c1817c2 = f13253b;
            if (c1817c2.containsKey(valueOf2)) {
                Object obj2 = c1817c2.get(Long.valueOf(j));
                G5.i.c(obj2);
                if (((Set) obj2).contains(y02)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean d(v.i iVar) {
        CameraCharacteristics.Key key;
        G5.i.f("characteristicsCompat", iVar);
        if (Build.VERSION.SDK_INT >= 33) {
            key = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
            long[] jArr = (long[]) iVar.a(key);
            if (jArr == null || jArr.length == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean e(H.U u6, Y0 y02) {
        Object h6 = u6.h(W0.f1238B, Boolean.FALSE);
        G5.i.c(h6);
        if (!((Boolean) h6).booleanValue()) {
            C0075g c0075g = C0072e0.f1298L;
            if (u6.d(c0075g)) {
                Object b6 = u6.b(c0075g);
                G5.i.c(b6);
                if (AbstractC0193d8.a(y02, ((Number) b6).intValue()) == 5) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean f(v.i iVar, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        boolean z3;
        boolean z4;
        G5.i.f("characteristicsCompat", iVar);
        if (Build.VERSION.SDK_INT >= 33) {
            ArrayList arrayList2 = new ArrayList(hashMap.keySet());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C0071e) it.next()).f1294f.getClass();
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object obj = hashMap.get((W0) it2.next());
                obj.getClass();
                ((C0085l) obj).f1343f.getClass();
            }
            long[] jArr = (long[]) iVar.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
            if (jArr != null && jArr.length != 0) {
                HashSet hashSet = new HashSet();
                for (long j : jArr) {
                    hashSet.add(Long.valueOf(j));
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    C0071e c0071e = (C0071e) it3.next();
                    H.U u6 = c0071e.f1294f;
                    G5.i.c(u6);
                    C0075g c0075g = C1688a.f12856Q;
                    if (u6.d(c0075g)) {
                        H.U u7 = c0071e.f1294f;
                        G5.i.c(u7);
                        Object b6 = u7.b(c0075g);
                        G5.i.c(b6);
                        if (((Number) b6).longValue() != 0) {
                            z4 = false;
                            z3 = true;
                        }
                    }
                    z3 = false;
                    z4 = true;
                } else {
                    z3 = false;
                    z4 = false;
                }
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    W0 w02 = (W0) it4.next();
                    C0075g c0075g2 = C1688a.f12856Q;
                    if (!w02.d(c0075g2)) {
                        if (z3) {
                            throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                        }
                    } else {
                        Object b7 = w02.b(c0075g2);
                        G5.i.c(b7);
                        long longValue = ((Number) b7).longValue();
                        if (longValue == 0) {
                            if (z3) {
                                throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                            }
                        } else if (!z4) {
                            linkedHashSet.add(Long.valueOf(longValue));
                            z3 = true;
                        } else {
                            throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                        }
                    }
                    z4 = true;
                }
                if (!z4) {
                    Iterator it5 = linkedHashSet.iterator();
                    while (it5.hasNext()) {
                        if (!hashSet.contains(Long.valueOf(((Number) it5.next()).longValue()))) {
                        }
                    }
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        C0071e c0071e2 = (C0071e) it6.next();
                        H.U u8 = c0071e2.f1294f;
                        G5.i.c(u8);
                        C1688a b8 = b(u8, (Long) u8.b(C1688a.f12856Q));
                        if (b8 != null) {
                            H0 a6 = C0085l.a(c0071e2.f1291c);
                            a6.f11850Q = Integer.valueOf(c0071e2.f1295g);
                            Range range = c0071e2.f1296h;
                            if (range != null) {
                                a6.f11851X = range;
                                B.E e5 = c0071e2.f1292d;
                                if (e5 != null) {
                                    a6.f11849M = e5;
                                    a6.f11852Y = b8;
                                    hashMap2.put(c0071e2, a6.b());
                                } else {
                                    throw new NullPointerException("Null dynamicRange");
                                }
                            } else {
                                throw new NullPointerException("Null expectedFrameRateRange");
                            }
                        }
                    }
                    Iterator it7 = arrayList2.iterator();
                    while (it7.hasNext()) {
                        W0 w03 = (W0) it7.next();
                        C0085l c0085l = (C0085l) hashMap.get(w03);
                        G5.i.c(c0085l);
                        H.U u9 = c0085l.f1343f;
                        G5.i.c(u9);
                        C1688a b9 = b(u9, (Long) u9.b(C1688a.f12856Q));
                        if (b9 != null) {
                            H0 b10 = c0085l.b();
                            b10.f11852Y = b9;
                            hashMap.put(w03, b10.b());
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
