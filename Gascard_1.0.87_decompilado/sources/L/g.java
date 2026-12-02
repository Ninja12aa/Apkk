package L;

import B.C0003b0;
import B.C0031t;
import B.D;
import B.InterfaceC0026n;
import B.L0;
import B.M;
import B.Z;
import B.t0;
import E1.x;
import H.C;
import H.C0065b;
import H.C0067c;
import H.C0069d;
import H.C0072e0;
import H.C0075g;
import H.C0077h;
import H.C0085l;
import H.C0090n0;
import H.C0099s0;
import H.C0101t0;
import H.C0110y;
import H.E;
import H.G0;
import H.InterfaceC0074f0;
import H.InterfaceC0076g0;
import H.InterfaceC0106w;
import H.T;
import H.U;
import H.W0;
import H.Y0;
import H.Z0;
import O2.O0;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import m0.AbstractC1394c;
import t5.AbstractC1730i;
import z.C1931a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g implements InterfaceC0026n {

    /* renamed from: H, reason: collision with root package name */
    public final C0069d f1713H;

    /* renamed from: L, reason: collision with root package name */
    public final C0069d f1714L;

    /* renamed from: M, reason: collision with root package name */
    public final Z0 f1715M;

    /* renamed from: Q, reason: collision with root package name */
    public final C0031t f1716Q;

    /* renamed from: Z, reason: collision with root package name */
    public final C1931a f1719Z;

    /* renamed from: c0, reason: collision with root package name */
    public final InterfaceC0106w f1722c0;

    /* renamed from: g0, reason: collision with root package name */
    public L0 f1726g0;
    public T.e h0;

    /* renamed from: i0, reason: collision with root package name */
    public final D f1727i0;

    /* renamed from: j0, reason: collision with root package name */
    public final D f1728j0;

    /* renamed from: l0, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f1730l0;

    /* renamed from: X, reason: collision with root package name */
    public final ArrayList f1717X = new ArrayList();

    /* renamed from: Y, reason: collision with root package name */
    public final ArrayList f1718Y = new ArrayList();

    /* renamed from: a0, reason: collision with root package name */
    public List f1720a0 = Collections.EMPTY_LIST;

    /* renamed from: b0, reason: collision with root package name */
    public Range f1721b0 = C0085l.f1337h;

    /* renamed from: d0, reason: collision with root package name */
    public final Object f1723d0 = new Object();

    /* renamed from: e0, reason: collision with root package name */
    public boolean f1724e0 = true;

    /* renamed from: f0, reason: collision with root package name */
    public U f1725f0 = null;

    /* renamed from: k0, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f1729k0 = new io.sentry.internal.debugmeta.b(14);

    public g(E e5, E e6, C0067c c0067c, C0067c c0067c2, D d6, D d7, C1931a c1931a, io.sentry.internal.debugmeta.b bVar, Z0 z02) {
        InterfaceC0106w interfaceC0106w = c0067c.f1277c;
        this.f1722c0 = interfaceC0106w;
        this.f1713H = new C0069d(e5, c0067c);
        if (e6 != null && c0067c2 != null) {
            this.f1714L = new C0069d(e6, c0067c2);
        } else {
            this.f1714L = null;
        }
        this.f1727i0 = d6;
        this.f1728j0 = d7;
        this.f1719Z = c1931a;
        this.f1715M = z02;
        String d8 = c0067c2 != null ? c0067c2.f1278a.d() : null;
        C0077h c0077h = ((C0110y) interfaceC0106w).f1380H;
        G5.i.e("getCompatibilityId(...)", c0077h);
        String d9 = c0067c.f1278a.d();
        G5.i.e("getCameraId(...)", d9);
        ArrayList e7 = AbstractC1730i.e(d9);
        if (d8 != null) {
            e7.add(d8);
        }
        this.f1716Q = new C0031t(e7, c0077h);
        this.f1730l0 = bVar;
    }

    public static void B(HashMap hashMap) {
        HashSet hashSet;
        for (Map.Entry entry : hashMap.entrySet()) {
            L0 l02 = (L0) entry.getKey();
            Set set = (Set) entry.getValue();
            if (set != null) {
                l02.getClass();
                hashSet = new HashSet(set);
            } else {
                hashSet = null;
            }
            l02.f149f = hashSet;
        }
    }

    public static ArrayList C(ArrayList arrayList, List list) {
        ArrayList arrayList2 = new ArrayList(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((L0) it.next()).getClass();
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                throw new ClassCastException();
            }
        }
        return arrayList2;
    }

    public static HashMap i(LinkedHashSet linkedHashSet, D.c cVar) {
        LinkedHashSet linkedHashSet2;
        HashMap hashMap = new HashMap();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            L0 l02 = (L0) it.next();
            hashMap.put(l02, l02.f149f);
            HashSet hashSet = null;
            if (cVar != null) {
                linkedHashSet2 = cVar.f734a;
            } else {
                linkedHashSet2 = null;
            }
            if (linkedHashSet2 != null) {
                hashSet = new HashSet(linkedHashSet2);
            }
            l02.f149f = hashSet;
        }
        return hashMap;
    }

    public static Matrix r(Rect rect, Size size) {
        boolean z3;
        if (rect.width() > 0 && rect.height() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.a("Cannot compute viewport crop rects zero sized sensor rect.", z3);
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static C0003b0 s() {
        M m6 = new M(1);
        C0075g c0075g = l.f1741K;
        C0090n0 c0090n0 = m6.f159b;
        c0090n0.r(c0075g, "ImageCapture-Extra");
        Integer valueOf = Integer.valueOf(RecognitionOptions.QR_CODE);
        Integer num = (Integer) c0090n0.h(C0072e0.f1300Q, null);
        if (num != null) {
            c0090n0.r(InterfaceC0074f0.f1310g, num);
        } else {
            Z z3 = C0003b0.f222y;
            C0075g c0075g2 = C0072e0.f1301X;
            if (Objects.equals(c0090n0.h(c0075g2, null), 2)) {
                c0090n0.r(InterfaceC0074f0.f1310g, 32);
            } else if (Objects.equals(c0090n0.h(c0075g2, null), 3)) {
                c0090n0.r(InterfaceC0074f0.f1310g, 32);
                c0090n0.r(InterfaceC0074f0.f1311h, valueOf);
            } else if (Objects.equals(c0090n0.h(c0075g2, null), 1)) {
                c0090n0.r(InterfaceC0074f0.f1310g, 4101);
                c0090n0.r(InterfaceC0074f0.f1312i, B.E.f106c);
            } else {
                c0090n0.r(InterfaceC0074f0.f1310g, valueOf);
            }
        }
        C0072e0 c0072e0 = new C0072e0(C0099s0.c(c0090n0));
        InterfaceC0076g0.n(c0072e0);
        C0003b0 c0003b0 = new C0003b0(c0072e0);
        Size size = (Size) c0090n0.h(InterfaceC0076g0.f1319n, null);
        if (size != null) {
            new Rational(size.getWidth(), size.getHeight());
        }
        AbstractC1394c.e("The IO executor can't be null", (Executor) c0090n0.h(h.f1731J, O0.c()));
        C0075g c0075g3 = C0072e0.f1299M;
        if (c0090n0.f1367H.containsKey(c0075g3)) {
            Integer num2 = (Integer) c0090n0.b(c0075g3);
            if (num2 != null && (num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                if (num2.intValue() == 3 && c0090n0.h(C0072e0.f1305b0, null) == null) {
                    throw new IllegalArgumentException("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
                }
            } else {
                throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
            }
        }
        return c0003b0;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [L.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9, types: [B.t0, B.L0] */
    public static HashMap v(ArrayList arrayList, Z0 z02, Z0 z03, Range range) {
        W0 f2;
        C0090n0 k6;
        HashMap hashMap = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            L0 l02 = (L0) it.next();
            if (l02 instanceof T.e) {
                T.e eVar = (T.e) l02;
                C0101t0 c0101t0 = new C0101t0(C0099s0.c(new A.i(1).f22b));
                InterfaceC0076g0.n(c0101t0);
                ?? l03 = new L0(c0101t0);
                l03.f309q = t0.f307x;
                W0 f6 = l03.f(false, z02);
                if (f6 == null) {
                    f2 = null;
                } else {
                    C0090n0 p6 = C0090n0.p(f6);
                    p6.f1367H.remove(l.f1742N);
                    f2 = ((M) eVar.l(p6)).b();
                }
            } else {
                f2 = l02.f(false, z02);
            }
            W0 f7 = l02.f(true, z03);
            if (f7 != null) {
                k6 = C0090n0.p(f7);
            } else {
                k6 = C0090n0.k();
            }
            k6.r(W0.f1250y, 0);
            if (!C0085l.f1337h.equals(range)) {
                k6.q(W0.f1251z, T.HIGH_PRIORITY_REQUIRED, range);
                k6.r(W0.f1237A, Boolean.TRUE);
            }
            W0 b6 = l02.l(k6).b();
            ?? obj = new Object();
            obj.f1711a = f2;
            obj.f1712b = b6;
            hashMap.put(l02, obj);
        }
        return hashMap;
    }

    public static boolean z(L0 l02) {
        if (l02 != null) {
            if (l02.f150g.d(W0.f1240D)) {
                if (l02.f150g.m() != Y0.VIDEO_CAPTURE) {
                    return false;
                }
                return true;
            }
            Log.e("CameraUseCaseAdapter", l02 + " UseCase does not have capture type.");
        }
        return false;
    }

    public final void A(ArrayList arrayList) {
        boolean z3;
        synchronized (this.f1723d0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((L0) it.next()).f149f = null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f1717X);
            linkedHashSet.removeAll(arrayList);
            if (this.f1714L != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            e(q(linkedHashSet, z3));
        }
    }

    @Override // B.InterfaceC0026n
    public final C a() {
        return this.f1713H.f1280L;
    }

    public final void c(Collection collection, D.c cVar) {
        boolean z3;
        x.a("CameraUseCaseAdapter", "addUseCases: appUseCasesToAdd = " + collection + ", featureGroup = " + cVar);
        synchronized (this.f1723d0) {
            try {
                C0069d c0069d = this.f1713H;
                InterfaceC0106w interfaceC0106w = this.f1722c0;
                c0069d.b(interfaceC0106w);
                C0069d c0069d2 = this.f1714L;
                if (c0069d2 != null) {
                    c0069d2.b(interfaceC0106w);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.f1717X);
                linkedHashSet.addAll(collection);
                HashMap i6 = i(linkedHashSet, cVar);
                try {
                    if (this.f1714L != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    e(q(linkedHashSet, z3));
                } catch (IllegalArgumentException e5) {
                    B(i6);
                    throw new Exception(e5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(b bVar) {
        Map map = bVar.f1706i.f1735a;
        ArrayList arrayList = bVar.f1699b;
        synchronized (this.f1723d0) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    L0 l02 = (L0) it.next();
                    Rect l4 = this.f1713H.f1280L.f1278a.l();
                    C0085l c0085l = (C0085l) map.get(l02);
                    c0085l.getClass();
                    l02.z(r(l4, c0085l.f1338a));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        List list = this.f1720a0;
        ArrayList arrayList2 = bVar.f1699b;
        LinkedHashSet linkedHashSet = bVar.f1698a;
        ArrayList C6 = C(arrayList2, list);
        ArrayList arrayList3 = new ArrayList(linkedHashSet);
        arrayList3.removeAll(arrayList2);
        ArrayList C7 = C(arrayList3, C6);
        if (!C7.isEmpty()) {
            x.m("CameraUseCaseAdapter", "Unused effects: " + C7);
        }
        Iterator it2 = bVar.f1702e.iterator();
        while (it2.hasNext()) {
            ((L0) it2.next()).B(this.f1713H);
        }
        this.f1713H.h(bVar.f1702e);
        if (this.f1714L != null) {
            Iterator it3 = bVar.f1702e.iterator();
            while (it3.hasNext()) {
                L0 l03 = (L0) it3.next();
                C0069d c0069d = this.f1714L;
                Objects.requireNonNull(c0069d);
                l03.B(c0069d);
            }
            C0069d c0069d2 = this.f1714L;
            Objects.requireNonNull(c0069d2);
            c0069d2.h(bVar.f1702e);
        }
        if (bVar.f1702e.isEmpty()) {
            Iterator it4 = bVar.f1701d.iterator();
            while (it4.hasNext()) {
                L0 l04 = (L0) it4.next();
                Map map2 = bVar.f1706i.f1735a;
                if (map2.containsKey(l04)) {
                    C0085l c0085l2 = (C0085l) map2.get(l04);
                    Objects.requireNonNull(c0085l2);
                    U u6 = c0085l2.f1343f;
                    if (u6 != null) {
                        G0 g02 = l04.f156n;
                        C0099s0 c0099s0 = g02.f1167g.f1220b;
                        Objects.requireNonNull(u6);
                        if (u6.e().size() == g02.f1167g.f1220b.e().size()) {
                            for (C0075g c0075g : u6.e()) {
                                if (c0099s0.f1367H.containsKey(c0075g) && Objects.equals(c0099s0.b(c0075g), u6.b(c0075g))) {
                                }
                            }
                        }
                        l04.f151h = l04.w(u6);
                        if (this.f1724e0) {
                            this.f1713H.i(l04);
                            C0069d c0069d3 = this.f1714L;
                            if (c0069d3 != null) {
                                c0069d3.i(l04);
                            }
                        }
                    }
                }
            }
        }
        Iterator it5 = bVar.f1700c.iterator();
        while (it5.hasNext()) {
            L0 l05 = (L0) it5.next();
            f fVar = (f) bVar.f1705h.get(l05);
            Objects.requireNonNull(fVar);
            C0069d c0069d4 = this.f1714L;
            if (c0069d4 != null) {
                l05.b(this.f1713H, c0069d4, fVar.f1711a, fVar.f1712b);
                C0085l c0085l3 = (C0085l) bVar.f1706i.f1735a.get(l05);
                c0085l3.getClass();
                j jVar = bVar.j;
                jVar.getClass();
                l05.f151h = l05.x(c0085l3, (C0085l) jVar.f1735a.get(l05));
            } else {
                l05.b(this.f1713H, null, fVar.f1711a, fVar.f1712b);
                C0085l c0085l4 = (C0085l) bVar.f1706i.f1735a.get(l05);
                c0085l4.getClass();
                l05.f151h = l05.x(c0085l4, null);
            }
        }
        if (this.f1724e0) {
            this.f1713H.f(bVar.f1700c);
            C0069d c0069d5 = this.f1714L;
            if (c0069d5 != null) {
                c0069d5.f(bVar.f1700c);
            }
        }
        Iterator it6 = bVar.f1700c.iterator();
        while (it6.hasNext()) {
            ((L0) it6.next()).q();
        }
        this.f1717X.clear();
        this.f1717X.addAll(bVar.f1698a);
        this.f1718Y.clear();
        this.f1718Y.addAll(bVar.f1699b);
        this.f1726g0 = bVar.f1704g;
        this.h0 = bVar.f1703f;
    }

    public final void o() {
        synchronized (this.f1723d0) {
            try {
                if (!this.f1724e0) {
                    if (!this.f1718Y.isEmpty()) {
                        this.f1713H.b(this.f1722c0);
                        C0069d c0069d = this.f1714L;
                        if (c0069d != null) {
                            c0069d.b(this.f1722c0);
                        }
                    }
                    this.f1713H.f(this.f1718Y);
                    C0069d c0069d2 = this.f1714L;
                    if (c0069d2 != null) {
                        c0069d2.f(this.f1718Y);
                    }
                    synchronized (this.f1723d0) {
                        try {
                            U u6 = this.f1725f0;
                            if (u6 != null) {
                                this.f1713H.f1281M.c(u6);
                            }
                        } finally {
                        }
                    }
                    Iterator it = this.f1718Y.iterator();
                    while (it.hasNext()) {
                        ((L0) it.next()).q();
                    }
                    this.f1724e0 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007f, code lost:
    
        throw new java.lang.IllegalArgumentException("Ultra HDR image and Raw capture does not support for use with CameraEffect.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x016c, code lost:
    
        return q(r25, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0166, code lost:
    
        if (r2 != false) goto L90;
     */
    /* JADX WARN: Type inference failed for: r0v27, types: [B.t0, B.L0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b q(LinkedHashSet linkedHashSet, boolean z3) {
        int i6;
        T.e eVar;
        boolean z4;
        HashSet hashSet;
        boolean z6;
        L0 l02;
        j jVar;
        L0 l03;
        boolean z7;
        boolean z8;
        boolean z9;
        y();
        synchronized (this.f1723d0) {
            try {
                if (!this.f1720a0.isEmpty()) {
                    Iterator it = linkedHashSet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            L0 l04 = (L0) it.next();
                            if (l04 instanceof C0003b0) {
                                W0 w02 = l04.f150g;
                                C0075g c0075g = C0072e0.f1301X;
                                if (w02.d(c0075g)) {
                                    Integer num = (Integer) w02.b(c0075g);
                                    num.getClass();
                                    if (num.intValue() == 1) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else {
                            Iterator it2 = linkedHashSet.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    L0 l05 = (L0) it2.next();
                                    if (l05 instanceof C0003b0) {
                                        W0 w03 = l05.f150g;
                                        C0075g c0075g2 = C0072e0.f1301X;
                                        if (w03.d(c0075g2)) {
                                            Integer num2 = (Integer) w03.b(c0075g2);
                                            num2.getClass();
                                            if (num2.intValue() == 2) {
                                                z9 = true;
                                                break;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                } else {
                                    z9 = false;
                                    break;
                                }
                            }
                            if (!z9) {
                            }
                        }
                    }
                }
            } finally {
            }
        }
        if (!z3) {
            y();
            io.sentry.internal.debugmeta.b bVar = this.f1729k0;
            String d6 = this.f1713H.f1280L.f1278a.d();
            if (((ImageCaptureFailedForSpecificCombinationQuirk) bVar.f9933L) != null) {
                HashSet hashSet2 = ImageCaptureFailedForSpecificCombinationQuirk.f5778a;
                String str = Build.BRAND;
                if ("oneplus".equalsIgnoreCase(str)) {
                }
            } else if (((PreviewGreenTintQuirk) bVar.f9934M) != null) {
                PreviewGreenTintQuirk previewGreenTintQuirk = PreviewGreenTintQuirk.f5782a;
                G5.i.f("cameraId", d6);
                PreviewGreenTintQuirk.f5782a.getClass();
                if ("motorola".equalsIgnoreCase(Build.BRAND) && "moto e20".equalsIgnoreCase(Build.MODEL) && d6.equals("0") && linkedHashSet.size() == 2) {
                    if (!linkedHashSet.isEmpty()) {
                        Iterator it3 = linkedHashSet.iterator();
                        while (it3.hasNext()) {
                            if (((L0) it3.next()) instanceof t0) {
                                z7 = true;
                                break;
                            }
                        }
                    }
                    z7 = false;
                    if (!linkedHashSet.isEmpty()) {
                        Iterator it4 = linkedHashSet.iterator();
                        while (it4.hasNext()) {
                            L0 l06 = (L0) it4.next();
                            if (l06.f150g.d(W0.f1240D) && l06.f150g.m() == Y0.VIDEO_CAPTURE) {
                                z8 = true;
                                break;
                            }
                        }
                    }
                    z8 = false;
                    if (z7) {
                    }
                }
            }
        }
        synchronized (this.f1723d0) {
            try {
                HashSet w6 = w(linkedHashSet, z3);
                if (w6.size() < 2) {
                    y();
                } else {
                    T.e eVar2 = this.h0;
                    if (eVar2 != null && eVar2.f4171q.f4186H.equals(w6)) {
                        T.e eVar3 = this.h0;
                        eVar3.getClass();
                        HashSet hashSet3 = ((L0) w6.iterator().next()).f149f;
                        if (hashSet3 != null) {
                            hashSet = new HashSet(hashSet3);
                        } else {
                            hashSet = null;
                        }
                        eVar3.f149f = hashSet;
                        T.e eVar4 = this.h0;
                        Objects.requireNonNull(eVar4);
                        eVar = eVar4;
                    } else {
                        int[] iArr = {1, 2, 4};
                        HashSet hashSet4 = new HashSet();
                        Iterator it5 = w6.iterator();
                        loop8: while (it5.hasNext()) {
                            L0 l07 = (L0) it5.next();
                            for (int i7 = 0; i7 < 3; i7++) {
                                int i8 = iArr[i7];
                                Iterator it6 = l07.k().iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        int intValue = ((Integer) it6.next()).intValue();
                                        if ((i8 & intValue) == intValue) {
                                            z4 = true;
                                            break;
                                        }
                                    } else {
                                        z4 = false;
                                        break;
                                    }
                                }
                                if (z4) {
                                    if (!hashSet4.contains(Integer.valueOf(i8))) {
                                        hashSet4.add(Integer.valueOf(i8));
                                    }
                                }
                            }
                        }
                        eVar = new T.e(this.f1713H, this.f1714L, this.f1727i0, this.f1728j0, w6, this.f1715M);
                    }
                }
                eVar = null;
                break loop8;
            } finally {
            }
        }
        synchronized (this.f1723d0) {
            try {
                ArrayList arrayList = new ArrayList(linkedHashSet);
                if (eVar != null) {
                    arrayList.add(eVar);
                    arrayList.removeAll(eVar.f4171q.f4186H);
                }
                synchronized (this.f1723d0) {
                    if (((Integer) this.f1722c0.h(InterfaceC0106w.f1373c, 0)).intValue() == 1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                }
                if (z6) {
                    Iterator it7 = arrayList.iterator();
                    boolean z10 = false;
                    boolean z11 = false;
                    while (it7.hasNext()) {
                        L0 l08 = (L0) it7.next();
                        if (!(l08 instanceof t0) && !(l08 instanceof T.e)) {
                            if (l08 instanceof C0003b0) {
                                z10 = true;
                            }
                        }
                        z11 = true;
                    }
                    if (z10 && !z11) {
                        L0 l09 = this.f1726g0;
                        boolean z12 = l09 instanceof t0;
                        l03 = l09;
                        if (!z12) {
                            A.i iVar = new A.i(1);
                            iVar.f22b.r(l.f1741K, "Preview-Extra");
                            C0101t0 c0101t0 = new C0101t0(C0099s0.c(iVar.f22b));
                            InterfaceC0076g0.n(c0101t0);
                            ?? l010 = new L0(c0101t0);
                            l010.f309q = t0.f307x;
                            l010.E(new B1.a(5));
                            l03 = l010;
                        }
                    } else {
                        Iterator it8 = arrayList.iterator();
                        boolean z13 = false;
                        boolean z14 = false;
                        while (it8.hasNext()) {
                            L0 l011 = (L0) it8.next();
                            if (!(l011 instanceof t0) && !(l011 instanceof T.e)) {
                                if (l011 instanceof C0003b0) {
                                    z14 = true;
                                }
                            }
                            z13 = true;
                        }
                        if (z13 && !z14) {
                            L0 l012 = this.f1726g0;
                            if (!(l012 instanceof C0003b0)) {
                                l03 = s();
                            }
                        }
                    }
                    l02 = l03;
                }
                l02 = null;
            } finally {
            }
        }
        ArrayList arrayList2 = new ArrayList(linkedHashSet);
        if (l02 != null) {
            arrayList2.add(l02);
        }
        if (eVar != null) {
            arrayList2.add(eVar);
            arrayList2.removeAll(eVar.f4171q.f4186H);
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList3.removeAll(this.f1718Y);
        ArrayList arrayList4 = new ArrayList(arrayList2);
        arrayList4.retainAll(this.f1718Y);
        ArrayList arrayList5 = new ArrayList(this.f1718Y);
        arrayList5.removeAll(arrayList2);
        HashMap v6 = v(arrayList3, (Z0) this.f1722c0.h(InterfaceC0106w.f1372b, Z0.f1269a), this.f1715M, this.f1721b0);
        List[] listArr = {arrayList3, arrayList4};
        boolean z15 = false;
        for (i6 = 0; i6 < 2; i6++) {
            Iterator it9 = listArr[i6].iterator();
            while (true) {
                if (!it9.hasNext()) {
                    break;
                }
                if (((L0) it9.next()).f149f != null) {
                    z15 = true;
                    break;
                }
            }
            if (z15) {
                break;
            }
        }
        boolean z16 = z15;
        try {
            j e5 = this.f1730l0.e(u(), this.f1713H.f1280L, arrayList3, arrayList4, this.f1722c0, this.f1721b0, z16);
            if (this.f1714L != null) {
                io.sentry.internal.debugmeta.b bVar2 = this.f1730l0;
                int u6 = u();
                C0069d c0069d = this.f1714L;
                Objects.requireNonNull(c0069d);
                jVar = bVar2.e(u6, c0069d.f1280L, arrayList3, arrayList4, this.f1722c0, this.f1721b0, z16);
            } else {
                jVar = null;
            }
            return new b(linkedHashSet, arrayList2, arrayList3, arrayList4, arrayList5, eVar, l02, v6, e5, jVar);
        } catch (IllegalArgumentException e6) {
            if (!z3) {
                y();
                if (this.f1714L == null) {
                    return q(linkedHashSet, true);
                }
            }
            throw e6;
        }
    }

    public final void t() {
        synchronized (this.f1723d0) {
            try {
                if (this.f1724e0) {
                    this.f1713H.h(new ArrayList(this.f1718Y));
                    C0069d c0069d = this.f1714L;
                    if (c0069d != null) {
                        c0069d.h(new ArrayList(this.f1718Y));
                    }
                    synchronized (this.f1723d0) {
                        C0065b c0065b = this.f1713H.f1281M;
                        this.f1725f0 = c0065b.f1275b.b();
                        c0065b.e();
                    }
                    this.f1724e0 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int u() {
        synchronized (this.f1723d0) {
            try {
                if (this.f1719Z.b() == 2) {
                    return 1;
                }
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet w(LinkedHashSet linkedHashSet, boolean z3) {
        int i6;
        HashSet hashSet = new HashSet();
        synchronized (this.f1723d0) {
            Iterator it = this.f1720a0.iterator();
            if (!it.hasNext()) {
                if (z3) {
                    i6 = 3;
                } else {
                    i6 = 0;
                }
            } else {
                if (it.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            L0 l02 = (L0) it2.next();
            AbstractC1394c.a("Only support one level of sharing for now.", !(l02 instanceof T.e));
            Iterator it3 = l02.k().iterator();
            while (true) {
                if (it3.hasNext()) {
                    int intValue = ((Integer) it3.next()).intValue();
                    if ((i6 & intValue) == intValue) {
                        hashSet.add(l02);
                        break;
                    }
                }
            }
        }
        return hashSet;
    }

    public final List x() {
        ArrayList arrayList;
        synchronized (this.f1723d0) {
            arrayList = new ArrayList(this.f1717X);
        }
        return arrayList;
    }

    public final void y() {
        synchronized (this.f1723d0) {
            this.f1722c0.o();
        }
    }
}
