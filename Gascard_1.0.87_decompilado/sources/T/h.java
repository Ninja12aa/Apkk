package T;

import B.C0003b0;
import B.K0;
import B.L0;
import B.o0;
import B.t0;
import E1.x;
import H.D0;
import H.E;
import H.E0;
import H.G0;
import H.InterfaceC0076g0;
import H.W;
import H.W0;
import H.Y;
import H.Z0;
import O2.M0;
import P.l;
import android.graphics.Rect;
import android.util.Size;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import m0.AbstractC1394c;
import n.H0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements K0 {

    /* renamed from: H, reason: collision with root package name */
    public final HashSet f4186H;

    /* renamed from: X, reason: collision with root package name */
    public final Z0 f4190X;

    /* renamed from: Y, reason: collision with root package name */
    public final E f4191Y;

    /* renamed from: Z, reason: collision with root package name */
    public final E f4192Z;

    /* renamed from: b0, reason: collision with root package name */
    public final HashSet f4194b0;

    /* renamed from: c0, reason: collision with root package name */
    public final HashMap f4195c0;

    /* renamed from: d0, reason: collision with root package name */
    public final c f4196d0;

    /* renamed from: e0, reason: collision with root package name */
    public final c f4197e0;

    /* renamed from: L, reason: collision with root package name */
    public final HashMap f4187L = new HashMap();

    /* renamed from: M, reason: collision with root package name */
    public final HashMap f4188M = new HashMap();

    /* renamed from: Q, reason: collision with root package name */
    public final HashMap f4189Q = new HashMap();

    /* renamed from: a0, reason: collision with root package name */
    public final o0 f4193a0 = new o0(this);

    public h(E e5, E e6, HashSet hashSet, Z0 z02, B1.a aVar) {
        this.f4191Y = e5;
        this.f4192Z = e6;
        this.f4190X = z02;
        this.f4186H = hashSet;
        HashMap hashMap = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            L0 l02 = (L0) it.next();
            hashMap.put(l02, l02.n(e5.m(), null, l02.f(true, z02)));
        }
        this.f4195c0 = hashMap;
        HashSet hashSet2 = new HashSet(hashMap.values());
        this.f4194b0 = hashSet2;
        this.f4196d0 = new c(e5, hashSet2);
        if (this.f4192Z != null) {
            this.f4197e0 = new c(this.f4192Z, hashSet2);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            L0 l03 = (L0) it2.next();
            this.f4189Q.put(l03, Boolean.FALSE);
            this.f4188M.put(l03, new g(e5, this, aVar));
        }
    }

    public static void r(l lVar, Y y2, G0 g02) {
        lVar.d();
        try {
            M0.a();
            lVar.a();
            P.k kVar = lVar.f3379l;
            Objects.requireNonNull(kVar);
            kVar.g(y2, new P.f(kVar, 0));
        } catch (W unused) {
            D0 d02 = g02.f1166f;
            if (d02 != null) {
                d02.a(g02, E0.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    public static Y s(L0 l02) {
        List unmodifiableList;
        boolean z3;
        if (l02 instanceof C0003b0) {
            unmodifiableList = l02.f156n.b();
        } else {
            unmodifiableList = Collections.unmodifiableList(l02.f156n.f1167g.f1219a);
        }
        if (unmodifiableList.size() <= 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.f(null, z3);
        if (unmodifiableList.size() != 1) {
            return null;
        }
        return (Y) unmodifiableList.get(0);
    }

    @Override // B.K0
    public final void c(L0 l02) {
        M0.a();
        if (!u(l02)) {
            this.f4189Q.put(l02, Boolean.TRUE);
            Y s6 = s(l02);
            if (s6 != null) {
                l lVar = (l) this.f4187L.get(l02);
                Objects.requireNonNull(lVar);
                r(lVar, s6, l02.f156n);
            }
        }
    }

    @Override // B.K0
    public final void e(L0 l02) {
        M0.a();
        if (!u(l02)) {
            return;
        }
        this.f4189Q.put(l02, Boolean.FALSE);
        l lVar = (l) this.f4187L.get(l02);
        Objects.requireNonNull(lVar);
        M0.a();
        lVar.a();
        lVar.f3379l.a();
    }

    @Override // B.K0
    public final void i(L0 l02) {
        M0.a();
        if (!u(l02)) {
            return;
        }
        l lVar = (l) this.f4187L.get(l02);
        Objects.requireNonNull(lVar);
        Y s6 = s(l02);
        if (s6 != null) {
            r(lVar, s6, l02.f156n);
            return;
        }
        M0.a();
        lVar.a();
        lVar.f3379l.a();
    }

    @Override // B.K0
    public final void o(L0 l02) {
        Y s6;
        M0.a();
        l lVar = (l) this.f4187L.get(l02);
        Objects.requireNonNull(lVar);
        if (u(l02) && (s6 = s(l02)) != null) {
            r(lVar, s6, l02.f156n);
        }
    }

    public final R.b q(L0 l02, c cVar, E e5, l lVar, int i6, boolean z3) {
        int i7;
        int i8;
        int f2 = e5.a().f(i6);
        boolean e6 = I.i.e(lVar.f3370b);
        W0 w02 = (W0) this.f4195c0.get(l02);
        Objects.requireNonNull(w02);
        a b6 = cVar.b(w02, lVar.f3372d, I.i.b(lVar.f3370b), z3);
        Rect rect = b6.f4150a;
        Size size = b6.f4151b;
        int i9 = I.i.i((lVar.f3377i + e5.a().f(((InterfaceC0076g0) l02.f150g).l())) - f2);
        boolean m6 = l02.m(e5) ^ e6;
        if (l02 instanceof t0) {
            i7 = 1;
        } else if (l02 instanceof C0003b0) {
            i7 = 4;
        } else {
            i7 = 2;
        }
        int i10 = i7;
        if (l02 instanceof C0003b0) {
            i8 = RecognitionOptions.QR_CODE;
        } else {
            i8 = 34;
        }
        return new R.b(UUID.randomUUID(), i10, i8, rect, I.i.g(size, i9), i9, m6);
    }

    public final HashMap t(l lVar, boolean z3) {
        HashMap hashMap = new HashMap();
        Iterator it = this.f4186H.iterator();
        while (it.hasNext()) {
            L0 l02 = (L0) it.next();
            W0 w02 = (W0) this.f4195c0.get(l02);
            Objects.requireNonNull(w02);
            Size size = this.f4196d0.b(w02, lVar.f3372d, I.i.b(lVar.f3370b), z3).f4152c;
            hashMap.put(l02, size);
            x.a("VirtualCameraAdapter", "Selected child size: " + size + ", useCase: " + l02);
        }
        return hashMap;
    }

    public final boolean u(L0 l02) {
        Boolean bool = (Boolean) this.f4189Q.get(l02);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    public final void v(HashMap hashMap, HashMap hashMap2) {
        HashMap hashMap3 = this.f4187L;
        hashMap3.clear();
        hashMap3.putAll(hashMap);
        for (Map.Entry entry : hashMap3.entrySet()) {
            L0 l02 = (L0) entry.getKey();
            l lVar = (l) entry.getValue();
            l02.A(lVar.f3372d);
            l02.z(lVar.f3370b);
            H0 b6 = lVar.f3375g.b();
            Size size = (Size) hashMap2.get(l02);
            if (size != null) {
                b6.f11848L = size;
            }
            l02.f151h = l02.x(b6.b(), null);
            l02.q();
        }
    }
}
