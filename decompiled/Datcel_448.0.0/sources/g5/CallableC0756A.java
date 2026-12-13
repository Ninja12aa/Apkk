package g5;

import h5.C0783a;
import j5.AbstractC0876n;
import j5.C0869g;
import j5.InterfaceC0863a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import r2.AbstractC1198l;

/* renamed from: g5.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC0756A implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f12127a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f12128b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f12129c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0863a f12130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ E f12131e;

    public CallableC0756A(E e9, boolean z8, long j9, boolean z9, InterfaceC0863a interfaceC0863a) {
        this.f12131e = e9;
        this.f12127a = z8;
        this.f12128b = j9;
        this.f12129c = z9;
        this.f12130d = interfaceC0863a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        H h9;
        H h10;
        C0764g c0764g;
        boolean z8;
        boolean z9 = this.f12127a;
        long j9 = this.f12128b;
        E e9 = this.f12131e;
        if (z9) {
            e9.f12143g.h(j9);
        }
        Iterator it = ((ArrayList) e9.f12138b.f12162b).iterator();
        while (true) {
            h9 = null;
            if (!it.hasNext()) {
                h10 = null;
                break;
            }
            h10 = (H) it.next();
            if (h10.f12147a == j9) {
                break;
            }
        }
        M m = e9.f12138b;
        Iterator it2 = ((ArrayList) m.f12162b).iterator();
        boolean z10 = false;
        int i9 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            H h11 = (H) it2.next();
            if (h11.f12147a == j9) {
                h9 = h11;
                break;
            }
            i9++;
        }
        AbstractC0876n.b("removeWrite called with nonexistent writeId", h9 != null);
        ((ArrayList) m.f12162b).remove(h9);
        boolean z11 = h9.f12151e;
        int size = ((ArrayList) m.f12162b).size() - 1;
        boolean z12 = false;
        while (true) {
            c0764g = h9.f12148b;
            if (!z11 || size < 0) {
                break;
            }
            H h12 = (H) ((ArrayList) m.f12162b).get(size);
            if (h12.f12151e) {
                C0764g c0764g2 = h12.f12148b;
                if (size >= i9) {
                    if (!h12.c()) {
                        Iterator it3 = h12.a().f12170a.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z8 = false;
                                break;
                            }
                            if (c0764g2.k((C0764g) ((Map.Entry) it3.next()).getKey()).x(c0764g)) {
                                z8 = true;
                                break;
                            }
                        }
                    } else {
                        z8 = c0764g2.x(c0764g);
                    }
                    if (z8) {
                        z11 = false;
                    }
                }
                if (c0764g.x(c0764g2)) {
                    z12 = true;
                }
            }
            size--;
        }
        if (z11) {
            if (z12) {
                m.f12161a = M.b((ArrayList) m.f12162b, M.f12160d, C0764g.f12192d);
                if (((ArrayList) m.f12162b).size() > 0) {
                    ArrayList arrayList = (ArrayList) m.f12162b;
                    m.f12163c = Long.valueOf(((H) arrayList.get(arrayList.size() - 1)).f12147a);
                } else {
                    m.f12163c = -1L;
                }
            } else if (h9.c()) {
                C0759b c0759b = (C0759b) m.f12161a;
                c0759b.getClass();
                m.f12161a = c0764g.isEmpty() ? C0759b.f12169b : new C0759b(c0759b.f12170a.C(c0764g, C0869g.f13392d));
            } else {
                Iterator it4 = h9.a().f12170a.iterator();
                while (it4.hasNext()) {
                    C0764g c0764g3 = (C0764g) ((Map.Entry) it4.next()).getKey();
                    C0759b c0759b2 = (C0759b) m.f12161a;
                    C0764g k2 = c0764g.k(c0764g3);
                    c0759b2.getClass();
                    m.f12161a = k2.isEmpty() ? C0759b.f12169b : new C0759b(c0759b2.f12170a.C(k2, C0869g.f13392d));
                }
            }
            z10 = true;
        }
        boolean z13 = h10.f12151e;
        boolean z14 = this.f12129c;
        C0764g c0764g4 = h10.f12148b;
        if (z13 && !z14) {
            HashMap f9 = AbstractC1198l.f(this.f12130d);
            boolean c3 = h10.c();
            i5.b bVar = e9.f12143g;
            if (c3) {
                bVar.p(c0764g4, AbstractC1198l.y(h10.b(), new K(e9, c0764g4), f9));
            } else {
                bVar.a(c0764g4, AbstractC1198l.x(h10.a(), e9, c0764g4, f9));
            }
        }
        if (!z10) {
            return Collections.EMPTY_LIST;
        }
        C0869g c0869g = C0869g.f13392d;
        if (h10.c()) {
            c0869g = c0869g.B(C0764g.f12192d, Boolean.TRUE);
        } else {
            Iterator it5 = h10.a().f12170a.iterator();
            while (it5.hasNext()) {
                c0869g = c0869g.B((C0764g) ((Map.Entry) it5.next()).getKey(), Boolean.TRUE);
            }
        }
        return E.a(e9, new C0783a(c0764g4, c0869g, z14));
    }
}
