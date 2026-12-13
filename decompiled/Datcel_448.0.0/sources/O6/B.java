package O6;

import android.view.KeyEvent;
import android.view.View;
import com.google.android.gms.common.api.internal.InterfaceC0559s;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import g5.C0764g;
import j5.AbstractC0876n;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.WeakHashMap;
import l0.C0938V;
import l5.C0980c;
import m5.InterfaceC0992a;
import m5.InterfaceC0993b;
import u3.C1285d;

/* loaded from: classes.dex */
public final class B implements InterfaceC0993b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5045a;

    /* renamed from: b, reason: collision with root package name */
    public int f5046b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f5047c;

    /* renamed from: d, reason: collision with root package name */
    public Object f5048d;

    /* renamed from: e, reason: collision with root package name */
    public Object f5049e;

    public /* synthetic */ B() {
        this.f5045a = 2;
    }

    public com.google.android.gms.common.api.internal.J a() {
        com.google.android.gms.common.internal.D.a("execute parameter required", ((InterfaceC0559s) this.f5048d) != null);
        return new com.google.android.gms.common.api.internal.J(this, (C1285d[]) this.f5049e, this.f5047c, this.f5046b);
    }

    @Override // m5.InterfaceC0993b
    public o5.m b(o5.m mVar, o5.m mVar2, P6.c cVar) {
        o5.m mVar3;
        Iterator it;
        o5.q qVar;
        o5.q qVar2;
        int i9;
        boolean o8 = mVar2.f14685a.o();
        o5.l lVar = (o5.l) this.f5049e;
        C0938V c0938v = (C0938V) this.f5048d;
        if (!o8) {
            o5.s sVar = mVar2.f14685a;
            if (!sVar.isEmpty()) {
                mVar3 = new o5.m(sVar.j(o5.k.f14683e), mVar2.f14687c, mVar2.f14686b);
                if (this.f5047c) {
                    mVar2.i();
                    it = com.google.android.gms.common.internal.D.j(mVar2.f14686b, o5.m.f14684d) ? sVar.t() : new d5.e(mVar2.f14686b.f11450a.t(), 0);
                    qVar = (o5.q) c0938v.f13835d;
                    qVar2 = (o5.q) c0938v.f13834c;
                    i9 = -1;
                } else {
                    it = mVar2.iterator();
                    qVar = (o5.q) c0938v.f13834c;
                    qVar2 = (o5.q) c0938v.f13835d;
                    i9 = 1;
                }
                boolean z8 = false;
                int i10 = 0;
                while (it.hasNext()) {
                    o5.q qVar3 = (o5.q) it.next();
                    if (!z8 && lVar.compare(qVar, qVar3) * i9 <= 0) {
                        z8 = true;
                    }
                    if (!z8 || i10 >= this.f5046b || lVar.compare(qVar3, qVar2) * i9 > 0) {
                        mVar3 = mVar3.v(qVar3.f14694a, o5.k.f14683e);
                    } else {
                        i10++;
                    }
                }
                ((Y6.f) c0938v.f13832a).b(mVar, mVar3, cVar);
                return mVar3;
            }
        }
        mVar3 = new o5.m(o5.k.f14683e, lVar);
        ((Y6.f) c0938v.f13832a).b(mVar, mVar3, cVar);
        return mVar3;
    }

    @Override // m5.InterfaceC0993b
    public Y6.f c() {
        return (Y6.f) ((C0938V) this.f5048d).f13832a;
    }

    @Override // m5.InterfaceC0993b
    public boolean d() {
        return true;
    }

    public void e(int i9) {
        switch (this.f5045a) {
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f5049e;
                WeakReference weakReference = bottomSheetBehavior.f10278U;
                if (weakReference != null && weakReference.get() != null) {
                    this.f5046b = i9;
                    if (!this.f5047c) {
                        View view = (View) bottomSheetBehavior.f10278U.get();
                        C6.c cVar = (C6.c) this.f5048d;
                        WeakHashMap weakHashMap = U.L.f6624a;
                        view.postOnAnimation(cVar);
                        this.f5047c = true;
                        break;
                    }
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f5049e;
                WeakReference weakReference2 = sideSheetBehavior.f10480p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f5046b = i9;
                    if (!this.f5047c) {
                        View view2 = (View) sideSheetBehavior.f10480p.get();
                        com.google.android.material.timepicker.e eVar = (com.google.android.material.timepicker.e) this.f5048d;
                        WeakHashMap weakHashMap2 = U.L.f6624a;
                        view2.postOnAnimation(eVar);
                        this.f5047c = true;
                        break;
                    }
                }
                break;
        }
    }

    @Override // m5.InterfaceC0993b
    public o5.l f() {
        return (o5.l) this.f5049e;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0162  */
    @Override // m5.InterfaceC0993b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o5.m g(o5.m mVar, o5.c cVar, o5.s sVar, C0764g c0764g, InterfaceC0992a interfaceC0992a, P6.c cVar2) {
        o5.q qVar;
        boolean h9;
        o5.q qVar2 = new o5.q(cVar, sVar);
        C0938V c0938v = (C0938V) this.f5048d;
        o5.s sVar2 = !c0938v.p(qVar2) ? o5.k.f14683e : sVar;
        if (mVar.f14685a.r(cVar).equals(sVar2)) {
            return mVar;
        }
        o5.s sVar3 = mVar.f14685a;
        int q4 = sVar3.q();
        int i9 = this.f5046b;
        if (q4 < i9) {
            return ((Y6.f) c0938v.f13832a).g(mVar, cVar, sVar2, c0764g, interfaceC0992a, cVar2);
        }
        o5.s sVar4 = sVar2;
        int i10 = 1;
        AbstractC0876n.c(sVar3.q() == i9);
        o5.q qVar3 = new o5.q(cVar, sVar4);
        o5.q qVar4 = null;
        boolean z8 = this.f5047c;
        if (z8) {
            if (sVar3 instanceof o5.f) {
                mVar.i();
                if (com.google.android.gms.common.internal.D.j(mVar.f14686b, o5.m.f14684d)) {
                    o5.c cVar3 = (o5.c) ((o5.f) sVar3).f14669a.x();
                    qVar = new o5.q(cVar3, sVar3.r(cVar3));
                    qVar4 = qVar;
                } else {
                    qVar4 = (o5.q) mVar.f14686b.f11450a.x();
                }
            }
            o5.q qVar5 = qVar4;
            boolean p9 = c0938v.p(qVar3);
            h9 = sVar3.h(cVar);
            o5.l lVar = (o5.l) this.f5049e;
            if (h9) {
                if (sVar4.isEmpty() || !p9) {
                    return mVar;
                }
                if ((z8 ? lVar.compare(qVar3, qVar5) : lVar.compare(qVar5, qVar3)) < 0) {
                    return mVar;
                }
                if (cVar2 != null) {
                    cVar2.g(new C0980c(1, o5.m.k(qVar5.f14695b), qVar5.f14694a, null, null));
                    cVar2.g(new C0980c(2, o5.m.k(sVar4), cVar, null, null));
                }
                return mVar.v(cVar, sVar4).v(qVar5.f14694a, o5.k.f14683e);
            }
            o5.s r9 = sVar3.r(cVar);
            o5.q a2 = interfaceC0992a.a(lVar, qVar5, z8);
            while (a2 != null) {
                o5.c cVar4 = a2.f14694a;
                if (!cVar4.equals(cVar) && !sVar3.h(cVar4)) {
                    break;
                }
                a2 = interfaceC0992a.a(lVar, a2, z8);
            }
            if (a2 != null) {
                i10 = z8 ? lVar.compare(qVar3, a2) : lVar.compare(a2, qVar3);
            }
            if (p9 && !sVar4.isEmpty() && i10 >= 0) {
                if (cVar2 != null) {
                    cVar2.g(new C0980c(4, o5.m.k(sVar4), cVar, null, o5.m.k(r9)));
                }
                return mVar.v(cVar, sVar4);
            }
            if (cVar2 != null) {
                cVar2.g(new C0980c(1, o5.m.k(r9), cVar, null, null));
            }
            o5.m v9 = mVar.v(cVar, o5.k.f14683e);
            if (a2 == null || !c0938v.p(a2)) {
                return v9;
            }
            o5.s sVar5 = a2.f14695b;
            o5.c cVar5 = a2.f14694a;
            if (cVar2 != null) {
                cVar2.g(new C0980c(2, o5.m.k(sVar5), cVar5, null, null));
            }
            return v9.v(cVar5, sVar5);
        }
        if (sVar3 instanceof o5.f) {
            mVar.i();
            if (com.google.android.gms.common.internal.D.j(mVar.f14686b, o5.m.f14684d)) {
                o5.c cVar6 = (o5.c) ((o5.f) sVar3).f14669a.w();
                qVar = new o5.q(cVar6, sVar3.r(cVar6));
                qVar4 = qVar;
            } else {
                qVar4 = (o5.q) mVar.f14686b.f11450a.w();
            }
        }
        o5.q qVar52 = qVar4;
        boolean p92 = c0938v.p(qVar3);
        h9 = sVar3.h(cVar);
        o5.l lVar2 = (o5.l) this.f5049e;
        if (h9) {
        }
    }

    public B(l5.h hVar) {
        this.f5045a = 4;
        this.f5048d = new C0938V(hVar);
        this.f5049e = hVar.f14187g;
        if (!hVar.d()) {
            throw new IllegalArgumentException("Cannot get limit if limit has not been set");
        }
        this.f5046b = hVar.f14181a.intValue();
        this.f5047c = !hVar.g();
    }

    public B(p2.b bVar, KeyEvent keyEvent) {
        this.f5045a = 0;
        this.f5049e = bVar;
        this.f5046b = ((C[]) bVar.f14912b).length;
        this.f5047c = false;
        this.f5048d = keyEvent;
    }

    public B(SideSheetBehavior sideSheetBehavior) {
        this.f5045a = 3;
        this.f5049e = sideSheetBehavior;
        this.f5048d = new com.google.android.material.timepicker.e(this, 7);
    }

    public B(BottomSheetBehavior bottomSheetBehavior) {
        this.f5045a = 1;
        this.f5049e = bottomSheetBehavior;
        this.f5048d = new C6.c(this, 5);
    }

    @Override // m5.InterfaceC0993b
    public o5.m h(o5.m mVar, o5.s sVar) {
        return mVar;
    }
}
