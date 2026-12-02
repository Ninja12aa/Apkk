package u2;

import B.AbstractC0025m0;
import B.C0006d;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import io.sentry.C1174q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import n.w0;
import t2.AbstractC1711g;
import t2.InterfaceC1708d;
import t2.InterfaceC1712h;
import t2.InterfaceC1713i;
import u.f0;
import v2.AbstractC1844f;
import x2.C1887c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t implements InterfaceC1712h, InterfaceC1713i {

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC1708d f13556f;

    /* renamed from: g, reason: collision with root package name */
    public final C1803b f13557g;

    /* renamed from: h, reason: collision with root package name */
    public final io.sentry.util.q f13558h;

    /* renamed from: k, reason: collision with root package name */
    public final int f13560k;

    /* renamed from: l, reason: collision with root package name */
    public final BinderC1794D f13561l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13562m;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1807f f13566q;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f13555e = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final HashSet f13559i = new HashSet();
    public final HashMap j = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f13563n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public s2.b f13564o = null;

    /* renamed from: p, reason: collision with root package name */
    public int f13565p = 0;

    public t(C1807f c1807f, AbstractC1711g abstractC1711g) {
        this.f13566q = c1807f;
        Looper looper = c1807f.f13532n.getLooper();
        v.u a6 = abstractC1711g.a();
        f0 f0Var = new f0((Y.g) a6.f13680a, (String) a6.f13681b, (String) a6.f13682c);
        A2.g gVar = (A2.g) abstractC1711g.f13026c.f10417L;
        v2.v.g(gVar);
        InterfaceC1708d a7 = gVar.a(abstractC1711g.f13024a, looper, f0Var, abstractC1711g.f13027d, this, this);
        String str = abstractC1711g.f13025b;
        if (str != null && (a7 instanceof AbstractC1844f)) {
            ((AbstractC1844f) a7).f13775r = str;
        }
        if (str != null && (a7 instanceof m)) {
            AbstractC0025m0.x(a7);
            throw null;
        }
        this.f13556f = a7;
        this.f13557g = abstractC1711g.f13028e;
        this.f13558h = new io.sentry.util.q(16);
        this.f13560k = abstractC1711g.f13030g;
        if (a7.m()) {
            Context context = c1807f.f13524e;
            I2.e eVar = c1807f.f13532n;
            v.u a8 = abstractC1711g.a();
            this.f13561l = new BinderC1794D(context, eVar, new f0((Y.g) a8.f13680a, (String) a8.f13681b, (String) a8.f13682c));
            return;
        }
        this.f13561l = null;
    }

    public final void a(s2.b bVar) {
        HashSet hashSet = this.f13559i;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (v2.v.k(bVar, s2.b.f12763Y)) {
                    this.f13556f.i();
                }
                throw null;
            }
            throw new ClassCastException();
        }
        hashSet.clear();
    }

    public final void b(Status status) {
        v2.v.c(this.f13566q.f13532n);
        d(status, null, false);
    }

    @Override // t2.InterfaceC1712h
    public final void c(int i6) {
        Looper myLooper = Looper.myLooper();
        I2.e eVar = this.f13566q.f13532n;
        if (myLooper == eVar.getLooper()) {
            h(i6);
        } else {
            eVar.post(new c4.c(this, i6, 1));
        }
    }

    public final void d(Status status, Exception exc, boolean z3) {
        boolean z4;
        v2.v.c(this.f13566q.f13532n);
        boolean z6 = true;
        if (status != null) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (exc != null) {
            z6 = false;
        }
        if (z4 != z6) {
            Iterator it = this.f13555e.iterator();
            while (it.hasNext()) {
                AbstractC1798H abstractC1798H = (AbstractC1798H) it.next();
                if (!z3 || abstractC1798H.f13500a == 2) {
                    if (status != null) {
                        abstractC1798H.a(status);
                    } else {
                        abstractC1798H.b(exc);
                    }
                    it.remove();
                }
            }
            return;
        }
        throw new IllegalArgumentException("Status XOR exception should be null");
    }

    public final void e() {
        LinkedList linkedList = this.f13555e;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            AbstractC1798H abstractC1798H = (AbstractC1798H) arrayList.get(i6);
            if (this.f13556f.a()) {
                if (j(abstractC1798H)) {
                    linkedList.remove(abstractC1798H);
                }
            } else {
                return;
            }
        }
    }

    @Override // t2.InterfaceC1712h
    public final void f() {
        Looper myLooper = Looper.myLooper();
        I2.e eVar = this.f13566q.f13532n;
        if (myLooper == eVar.getLooper()) {
            g();
        } else {
            eVar.post(new w0(3, this));
        }
    }

    public final void g() {
        InterfaceC1708d interfaceC1708d = this.f13556f;
        C1807f c1807f = this.f13566q;
        v2.v.c(c1807f.f13532n);
        this.f13564o = null;
        a(s2.b.f12763Y);
        I2.e eVar = c1807f.f13532n;
        if (this.f13562m) {
            C1803b c1803b = this.f13557g;
            eVar.removeMessages(11, c1803b);
            eVar.removeMessages(9, c1803b);
            this.f13562m = false;
        }
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            C0006d c0006d = ((C1792B) it.next()).f13483a;
            try {
                ((o) c0006d.f237M).f13540a.accept(interfaceC1708d, new b3.j());
            } catch (DeadObjectException unused) {
                c(3);
                interfaceC1708d.e("DeadObjectException thrown while calling register listener method.");
            } catch (RemoteException unused2) {
                it.remove();
            }
        }
        e();
        i();
    }

    public final void h(int i6) {
        C1807f c1807f = this.f13566q;
        I2.e eVar = c1807f.f13532n;
        v2.v.c(c1807f.f13532n);
        this.f13564o = null;
        this.f13562m = true;
        String j = this.f13556f.j();
        io.sentry.util.q qVar = this.f13558h;
        qVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i6 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i6 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (j != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(j);
        }
        qVar.D(true, new Status(20, sb.toString(), null, null));
        C1803b c1803b = this.f13557g;
        eVar.sendMessageDelayed(Message.obtain(eVar, 9, c1803b), 5000L);
        eVar.sendMessageDelayed(Message.obtain(eVar, 11, c1803b), 120000L);
        ((SparseIntArray) c1807f.f13526g.f10417L).clear();
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            ((C1792B) it.next()).getClass();
        }
    }

    public final void i() {
        C1807f c1807f = this.f13566q;
        I2.e eVar = c1807f.f13532n;
        C1803b c1803b = this.f13557g;
        eVar.removeMessages(12, c1803b);
        eVar.sendMessageDelayed(eVar.obtainMessage(12, c1803b), c1807f.f13520a);
    }

    public final boolean j(AbstractC1798H abstractC1798H) {
        s2.d dVar;
        if (!(abstractC1798H instanceof x)) {
            io.sentry.util.q qVar = this.f13558h;
            InterfaceC1708d interfaceC1708d = this.f13556f;
            abstractC1798H.d(qVar, interfaceC1708d.m());
            try {
                abstractC1798H.c(this);
                return true;
            } catch (DeadObjectException unused) {
                c(1);
                interfaceC1708d.e("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        x xVar = (x) abstractC1798H;
        s2.d[] g6 = xVar.g(this);
        if (g6 != null && g6.length != 0) {
            s2.d[] h6 = this.f13556f.h();
            if (h6 == null) {
                h6 = new s2.d[0];
            }
            Y.k kVar = new Y.k(h6.length);
            for (s2.d dVar2 : h6) {
                kVar.put(dVar2.f12772H, Long.valueOf(dVar2.b()));
            }
            int length = g6.length;
            for (int i6 = 0; i6 < length; i6++) {
                dVar = g6[i6];
                Long l4 = (Long) kVar.get(dVar.f12772H);
                if (l4 == null || l4.longValue() < dVar.b()) {
                    break;
                }
            }
        }
        dVar = null;
        if (dVar == null) {
            io.sentry.util.q qVar2 = this.f13558h;
            InterfaceC1708d interfaceC1708d2 = this.f13556f;
            abstractC1798H.d(qVar2, interfaceC1708d2.m());
            try {
                abstractC1798H.c(this);
                return true;
            } catch (DeadObjectException unused2) {
                c(1);
                interfaceC1708d2.e("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        Log.w("GoogleApiManager", this.f13556f.getClass().getName() + " could not execute call because it requires feature (" + dVar.f12772H + ", " + dVar.b() + ").");
        if (this.f13566q.f13533o && xVar.f(this)) {
            u uVar = new u(this.f13557g, dVar);
            int indexOf = this.f13563n.indexOf(uVar);
            if (indexOf >= 0) {
                u uVar2 = (u) this.f13563n.get(indexOf);
                this.f13566q.f13532n.removeMessages(15, uVar2);
                I2.e eVar = this.f13566q.f13532n;
                eVar.sendMessageDelayed(Message.obtain(eVar, 15, uVar2), 5000L);
                return false;
            }
            this.f13563n.add(uVar);
            I2.e eVar2 = this.f13566q.f13532n;
            eVar2.sendMessageDelayed(Message.obtain(eVar2, 15, uVar), 5000L);
            I2.e eVar3 = this.f13566q.f13532n;
            eVar3.sendMessageDelayed(Message.obtain(eVar3, 16, uVar), 120000L);
            s2.b bVar = new s2.b(2, null, null);
            if (!l(bVar)) {
                this.f13566q.c(bVar, this.f13560k);
                return false;
            }
            return false;
        }
        xVar.b(new t2.o(dVar));
        return true;
    }

    @Override // t2.InterfaceC1713i
    public final void k(s2.b bVar) {
        o(bVar, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        if (r7.get() == null) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(s2.b bVar) {
        synchronized (C1807f.f13518r) {
            try {
                C1807f c1807f = this.f13566q;
                if (c1807f.f13529k != null && c1807f.f13530l.contains(this.f13557g)) {
                    r rVar = this.f13566q.f13529k;
                    int i6 = this.f13560k;
                    rVar.getClass();
                    C1799I c1799i = new C1799I(bVar, i6);
                    loop0: while (true) {
                        AtomicReference atomicReference = rVar.f13549M;
                        while (true) {
                            if (atomicReference.compareAndSet(null, c1799i)) {
                                rVar.f13550Q.post(new K.h(rVar, c1799i, 12, false));
                                break loop0;
                            }
                            if (atomicReference.get() != null) {
                                break;
                            }
                        }
                    }
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m() {
        C1807f c1807f = this.f13566q;
        v2.v.c(c1807f.f13532n);
        InterfaceC1708d interfaceC1708d = this.f13556f;
        if (!interfaceC1708d.a() && !interfaceC1708d.g()) {
            try {
                io.sentry.util.q qVar = c1807f.f13526g;
                Context context = c1807f.f13524e;
                SparseIntArray sparseIntArray = (SparseIntArray) qVar.f10417L;
                v2.v.g(context);
                int f2 = interfaceC1708d.f();
                int i6 = ((SparseIntArray) qVar.f10417L).get(f2, -1);
                if (i6 == -1) {
                    i6 = 0;
                    int i7 = 0;
                    while (true) {
                        if (i7 < sparseIntArray.size()) {
                            int keyAt = sparseIntArray.keyAt(i7);
                            if (keyAt > f2 && sparseIntArray.get(keyAt) == 0) {
                                break;
                            } else {
                                i7++;
                            }
                        } else {
                            i6 = -1;
                            break;
                        }
                    }
                    if (i6 == -1) {
                        i6 = ((s2.e) qVar.f10418M).c(context, f2);
                    }
                    sparseIntArray.put(f2, i6);
                }
                if (i6 != 0) {
                    s2.b bVar = new s2.b(i6, null, null);
                    Log.w("GoogleApiManager", "The service for " + interfaceC1708d.getClass().getName() + " is not available: " + bVar.toString());
                    o(bVar, null);
                    return;
                }
                v vVar = new v(c1807f, interfaceC1708d, this.f13557g);
                if (interfaceC1708d.m()) {
                    BinderC1794D binderC1794D = this.f13561l;
                    v2.v.g(binderC1794D);
                    Handler handler = binderC1794D.f13488g;
                    f0 f0Var = binderC1794D.j;
                    Z2.a aVar = binderC1794D.f13491k;
                    if (aVar != null) {
                        aVar.l();
                    }
                    f0Var.f13244Y = Integer.valueOf(System.identityHashCode(binderC1794D));
                    binderC1794D.f13491k = (Z2.a) binderC1794D.f13489h.a(binderC1794D.f13487f, handler.getLooper(), f0Var, (Y2.a) f0Var.f13243X, binderC1794D, binderC1794D);
                    binderC1794D.f13492l = vVar;
                    Set set = binderC1794D.f13490i;
                    if (set != null && !set.isEmpty()) {
                        Z2.a aVar2 = binderC1794D.f13491k;
                        aVar2.getClass();
                        aVar2.k(new v2.k(aVar2));
                    } else {
                        handler.post(new w0(5, binderC1794D));
                    }
                }
                try {
                    interfaceC1708d.k(vVar);
                } catch (SecurityException e5) {
                    o(new s2.b(10, null, null), e5);
                }
            } catch (IllegalStateException e6) {
                o(new s2.b(10, null, null), e6);
            }
        }
    }

    public final void n(AbstractC1798H abstractC1798H) {
        v2.v.c(this.f13566q.f13532n);
        boolean a6 = this.f13556f.a();
        LinkedList linkedList = this.f13555e;
        if (a6) {
            if (j(abstractC1798H)) {
                i();
                return;
            } else {
                linkedList.add(abstractC1798H);
                return;
            }
        }
        linkedList.add(abstractC1798H);
        s2.b bVar = this.f13564o;
        if (bVar != null && bVar.f12765L != 0 && bVar.f12766M != null) {
            o(bVar, null);
        } else {
            m();
        }
    }

    public final void o(s2.b bVar, RuntimeException runtimeException) {
        Z2.a aVar;
        v2.v.c(this.f13566q.f13532n);
        BinderC1794D binderC1794D = this.f13561l;
        if (binderC1794D != null && (aVar = binderC1794D.f13491k) != null) {
            aVar.l();
        }
        v2.v.c(this.f13566q.f13532n);
        this.f13564o = null;
        ((SparseIntArray) this.f13566q.f13526g.f10417L).clear();
        a(bVar);
        if ((this.f13556f instanceof C1887c) && bVar.f12765L != 24) {
            C1807f c1807f = this.f13566q;
            c1807f.f13521b = true;
            I2.e eVar = c1807f.f13532n;
            eVar.sendMessageDelayed(eVar.obtainMessage(19), 300000L);
        }
        if (bVar.f12765L == 4) {
            b(C1807f.f13517q);
            return;
        }
        if (this.f13555e.isEmpty()) {
            this.f13564o = bVar;
            return;
        }
        if (runtimeException != null) {
            v2.v.c(this.f13566q.f13532n);
            d(null, runtimeException, false);
            return;
        }
        if (this.f13566q.f13533o) {
            d(C1807f.d(this.f13557g, bVar), null, true);
            if (!this.f13555e.isEmpty() && !l(bVar) && !this.f13566q.c(bVar, this.f13560k)) {
                if (bVar.f12765L == 18) {
                    this.f13562m = true;
                }
                if (this.f13562m) {
                    C1807f c1807f2 = this.f13566q;
                    C1803b c1803b = this.f13557g;
                    I2.e eVar2 = c1807f2.f13532n;
                    eVar2.sendMessageDelayed(Message.obtain(eVar2, 9, c1803b), 5000L);
                    return;
                }
                b(C1807f.d(this.f13557g, bVar));
                return;
            }
            return;
        }
        b(C1807f.d(this.f13557g, bVar));
    }

    public final void p(s2.b bVar) {
        v2.v.c(this.f13566q.f13532n);
        InterfaceC1708d interfaceC1708d = this.f13556f;
        interfaceC1708d.e("onSignInFailed for " + interfaceC1708d.getClass().getName() + " with " + String.valueOf(bVar));
        o(bVar, null);
    }

    public final void q() {
        v2.v.c(this.f13566q.f13532n);
        Status status = C1807f.f13516p;
        b(status);
        this.f13558h.D(false, status);
        for (C1811j c1811j : (C1811j[]) this.j.keySet().toArray(new C1811j[0])) {
            n(new C1796F(c1811j, new b3.j()));
        }
        a(new s2.b(4, null, null));
        InterfaceC1708d interfaceC1708d = this.f13556f;
        if (interfaceC1708d.a()) {
            interfaceC1708d.b(new C1174q(this));
        }
    }
}
