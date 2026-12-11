package E2;

import B.B0;
import B.C0009c0;
import D.C0102q0;
import F2.AbstractC0129e;
import F2.C0139o;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import h0.C1434e;
import h0.C1435f;
import h3.C1446a;
import i3.C1452a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import k3.C1498k;
import r3.I;
import u.o0;

/* loaded from: classes.dex */
public final class n implements D2.h, D2.i {

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f1365c;

    /* renamed from: d, reason: collision with root package name */
    public final D2.c f1366d;

    /* renamed from: e, reason: collision with root package name */
    public final C0120a f1367e;

    /* renamed from: f, reason: collision with root package name */
    public final C0009c0 f1368f;

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f1369g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f1370h;

    /* renamed from: i, reason: collision with root package name */
    public final int f1371i;
    public final z j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f1372k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f1373l;

    /* renamed from: m, reason: collision with root package name */
    public C2.b f1374m;

    /* renamed from: n, reason: collision with root package name */
    public int f1375n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0123d f1376o;

    /* JADX WARN: Multi-variable type inference failed */
    public n(C0123d c0123d, D2.g gVar) {
        Objects.requireNonNull(c0123d);
        this.f1376o = c0123d;
        this.f1365c = new LinkedList();
        this.f1369g = new HashSet();
        this.f1370h = new HashMap();
        this.f1373l = new ArrayList();
        this.f1374m = null;
        this.f1375n = 0;
        Looper looper = c0123d.f1346n.getLooper();
        B0 a3 = gVar.a();
        o0 o0Var = new o0((String) a3.f65V, (String) a3.f64U, (C1435f) a3.f63T);
        H2.d dVar = (H2.d) gVar.f1203d.f192T;
        F2.C.h(dVar);
        D2.c a6 = dVar.a(gVar.f1200a, looper, o0Var, gVar.f1204e, this, this);
        J3.c cVar = gVar.f1202c;
        if (cVar == null || !(a6 instanceof AbstractC0129e)) {
            String str = gVar.f1201b;
            if (str != null && (a6 instanceof AbstractC0129e)) {
                ((AbstractC0129e) a6).f1550s = str;
            }
        } else {
            ((AbstractC0129e) a6).f1551t = cVar;
        }
        this.f1366d = a6;
        this.f1367e = gVar.f1205f;
        this.f1368f = new C0009c0(15);
        this.f1371i = gVar.f1207h;
        if (!a6.b()) {
            this.j = null;
            return;
        }
        Context context = c0123d.f1338e;
        R2.f fVar = c0123d.f1346n;
        B0 a7 = gVar.a();
        this.j = new z(context, fVar, new o0((String) a7.f65V, (String) a7.f64U, (C1435f) a7.f63T));
    }

    public final void a() {
        Object obj = this.f1366d;
        C0123d c0123d = this.f1376o;
        F2.C.d(c0123d.f1346n);
        this.f1374m = null;
        l(C2.b.f805X);
        if (this.f1372k) {
            R2.f fVar = c0123d.f1346n;
            C0120a c0120a = this.f1367e;
            fVar.removeMessages(11, c0120a);
            c0123d.f1346n.removeMessages(9, c0120a);
            this.f1372k = false;
        }
        Iterator it = this.f1370h.values().iterator();
        while (it.hasNext()) {
            x xVar = ((w) it.next()).f1400a;
            if (m((C2.d[]) xVar.f1405V) != null) {
                it.remove();
            } else {
                try {
                    ((i) ((C0102q0) xVar.f1406W).f1157U).v(obj, new C1498k());
                } catch (DeadObjectException unused) {
                    d(3);
                    ((AbstractC0129e) obj).f("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException e6) {
                    e = e6;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                } catch (RuntimeException e7) {
                    e = e7;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                }
            }
        }
        g();
        k();
    }

    public final void b(int i5) {
        F2.C.d(this.f1376o.f1346n);
        this.f1374m = null;
        this.f1372k = true;
        String str = ((AbstractC0129e) this.f1366d).f1533a;
        C0009c0 c0009c0 = this.f1368f;
        c0009c0.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i5 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i5 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        c0009c0.A(true, new Status(20, sb.toString(), null, null));
        C0120a c0120a = this.f1367e;
        C0123d c0123d = this.f1376o;
        R2.f fVar = c0123d.f1346n;
        fVar.sendMessageDelayed(Message.obtain(fVar, 9, c0120a), 5000L);
        R2.f fVar2 = c0123d.f1346n;
        fVar2.sendMessageDelayed(Message.obtain(fVar2, 11, c0120a), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) c0123d.f1340g.f192T;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f1370h.values().iterator();
        while (it.hasNext()) {
            ((w) it.next()).getClass();
        }
    }

    public final boolean c(C2.b bVar) {
        synchronized (C0123d.f1332r) {
            try {
                C0123d c0123d = this.f1376o;
                if (c0123d.f1343k == null || !c0123d.f1344l.contains(this.f1367e)) {
                    return false;
                }
                k kVar = c0123d.f1343k;
                int i5 = this.f1371i;
                kVar.getClass();
                C c6 = new C(bVar, i5);
                AtomicReference atomicReference = kVar.f1356U;
                while (true) {
                    if (atomicReference.compareAndSet(null, c6)) {
                        kVar.f1357V.post(new I(kVar, c6));
                        break;
                    }
                    if (atomicReference.get() != null) {
                        break;
                    }
                }
                c0123d.f1339f.h(c0123d.f1338e, bVar, true);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // D2.h
    public final void d(int i5) {
        C0123d c0123d = this.f1376o;
        if (Looper.myLooper() == c0123d.f1346n.getLooper()) {
            b(i5);
        } else {
            c0123d.f1346n.post(new m(this, i5));
        }
    }

    @Override // D2.i
    public final void e(C2.b bVar) {
        o(bVar, null);
    }

    @Override // D2.h
    public final void f() {
        C0123d c0123d = this.f1376o;
        if (Looper.myLooper() == c0123d.f1346n.getLooper()) {
            a();
        } else {
            c0123d.f1346n.post(new A3.a(this));
        }
    }

    public final void g() {
        LinkedList linkedList = this.f1365c;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            u uVar = (u) arrayList.get(i5);
            if (!((AbstractC0129e) this.f1366d).r()) {
                return;
            }
            if (h(uVar)) {
                linkedList.remove(uVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean h(u uVar) {
        if (uVar == null) {
            D2.c cVar = this.f1366d;
            uVar.f(this.f1368f, cVar.b());
            try {
                uVar.g(this);
                return true;
            } catch (DeadObjectException unused) {
                d(1);
                ((AbstractC0129e) cVar).f("DeadObjectException thrown while running ApiCallRunner.");
            }
        } else {
            C2.d m6 = m(uVar.a(this));
            if (m6 != null) {
                String name = this.f1366d.getClass().getName();
                String str = m6.f814S;
                long a3 = m6.a();
                int length = name.length();
                StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(a3).length() + 2);
                sb.append(name);
                sb.append(" could not execute call because it requires feature (");
                sb.append(str);
                sb.append(", ");
                sb.append(a3);
                sb.append(").");
                Log.w("GoogleApiManager", sb.toString());
                C0123d c0123d = this.f1376o;
                if (!c0123d.f1347o || !uVar.b(this)) {
                    uVar.e(new D2.n(m6));
                    return true;
                }
                int c6 = uVar.c(this);
                o oVar = new o(this.f1367e, m6);
                ArrayList arrayList = this.f1373l;
                int indexOf = arrayList.indexOf(oVar);
                if (indexOf >= 0) {
                    o oVar2 = (o) arrayList.get(indexOf);
                    c0123d.f1346n.removeMessages(15, oVar2);
                    c0123d.f1346n.sendMessageDelayed(Message.obtain(c0123d.f1346n, 15, oVar2), 5000L);
                    return false;
                }
                arrayList.add(oVar);
                c0123d.f1346n.sendMessageDelayed(Message.obtain(c0123d.f1346n, 15, oVar), 5000L);
                c0123d.f1346n.sendMessageDelayed(Message.obtain(c0123d.f1346n, 16, oVar), 120000L);
                C2.b bVar = new C2.b(1, 2, null, null, Integer.valueOf(c6));
                if (c(bVar)) {
                    String str2 = m6.f814S;
                    long a6 = m6.a();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(a6).length());
                    sb2.append("A dialog should be displayed for missing feature: ");
                    sb2.append(str2);
                    sb2.append(", version: ");
                    sb2.append(a6);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                if (!c0123d.g(bVar, this.f1371i)) {
                    return false;
                }
                String str3 = m6.f814S;
                long a7 = m6.a();
                StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(a7).length());
                sb3.append("Notification displayed for missing feature: ");
                sb3.append(str3);
                sb3.append(", version: ");
                sb3.append(a7);
                Log.w("GoogleApiManager", sb3.toString());
                return false;
            }
            D2.c cVar2 = this.f1366d;
            uVar.f(this.f1368f, cVar2.b());
            try {
                uVar.g(this);
                return true;
            } catch (DeadObjectException unused2) {
                d(1);
                ((AbstractC0129e) cVar2).f("DeadObjectException thrown while running ApiCallRunner.");
            }
        }
        return true;
    }

    public final void i(Status status, RuntimeException runtimeException, boolean z2) {
        F2.C.d(this.f1376o.f1346n);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f1365c.iterator();
        while (it.hasNext()) {
            u uVar = (u) it.next();
            if (!z2 || uVar.f1396a == 2) {
                if (status != null) {
                    uVar.d(status);
                } else {
                    uVar.e(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void j(Status status) {
        F2.C.d(this.f1376o.f1346n);
        i(status, null, false);
    }

    public final void k() {
        C0123d c0123d = this.f1376o;
        R2.f fVar = c0123d.f1346n;
        C0120a c0120a = this.f1367e;
        fVar.removeMessages(12, c0120a);
        R2.f fVar2 = c0123d.f1346n;
        fVar2.sendMessageDelayed(fVar2.obtainMessage(12, c0120a), c0123d.f1334a);
    }

    public final void l(C2.b bVar) {
        HashSet hashSet = this.f1369g;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        }
        if (F2.C.l(bVar, C2.b.f805X)) {
            AbstractC0129e abstractC0129e = (AbstractC0129e) this.f1366d;
            if (!abstractC0129e.r() || abstractC0129e.f1534b == null) {
                throw new RuntimeException("Failed to connect when checking package");
            }
        }
        throw null;
    }

    public final C2.d m(C2.d[] dVarArr) {
        if (dVarArr != null && dVarArr.length != 0) {
            C2.d[] i5 = ((AbstractC0129e) this.f1366d).i();
            if (i5 == null) {
                i5 = new C2.d[0];
            }
            C1434e c1434e = new C1434e(i5.length);
            for (C2.d dVar : i5) {
                c1434e.put(dVar.f814S, Long.valueOf(dVar.a()));
            }
            for (C2.d dVar2 : dVarArr) {
                Long l6 = (Long) c1434e.get(dVar2.f814S);
                if (l6 == null || l6.longValue() < dVar2.a()) {
                    return dVar2;
                }
            }
        }
        return null;
    }

    public final void n(C2.b bVar) {
        F2.C.d(this.f1376o.f1346n);
        Object obj = this.f1366d;
        String name = obj.getClass().getName();
        String valueOf = String.valueOf(bVar);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        ((AbstractC0129e) obj).f(sb.toString());
        o(bVar, null);
    }

    public final void o(C2.b bVar, RuntimeException runtimeException) {
        C1452a c1452a;
        C0123d c0123d = this.f1376o;
        F2.C.d(c0123d.f1346n);
        z zVar = this.j;
        if (zVar != null && (c1452a = zVar.f1415i) != null) {
            c1452a.e();
        }
        F2.C.d(this.f1376o.f1346n);
        this.f1374m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) c0123d.f1340g.f192T;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        l(bVar);
        if ((this.f1366d instanceof H2.f) && bVar.f807T != 24) {
            c0123d.f1335b = true;
            R2.f fVar = c0123d.f1346n;
            fVar.sendMessageDelayed(fVar.obtainMessage(19), 300000L);
        }
        int i5 = bVar.f807T;
        if (i5 == 4) {
            j(C0123d.f1331q);
            return;
        }
        if (i5 == 25) {
            j(C0123d.c(this.f1367e, bVar));
            return;
        }
        LinkedList linkedList = this.f1365c;
        if (linkedList.isEmpty()) {
            this.f1374m = bVar;
            return;
        }
        if (runtimeException != null) {
            F2.C.d(c0123d.f1346n);
            i(null, runtimeException, false);
            return;
        }
        if (!c0123d.f1347o) {
            j(C0123d.c(this.f1367e, bVar));
            return;
        }
        C0120a c0120a = this.f1367e;
        i(C0123d.c(c0120a, bVar), null, true);
        if (linkedList.isEmpty() || c(bVar) || c0123d.g(bVar, this.f1371i)) {
            return;
        }
        if (bVar.f807T == 18) {
            this.f1372k = true;
        }
        if (!this.f1372k) {
            j(C0123d.c(c0120a, bVar));
        } else {
            R2.f fVar2 = c0123d.f1346n;
            fVar2.sendMessageDelayed(Message.obtain(fVar2, 9, c0120a), 5000L);
        }
    }

    public final void p(u uVar) {
        F2.C.d(this.f1376o.f1346n);
        boolean r6 = ((AbstractC0129e) this.f1366d).r();
        LinkedList linkedList = this.f1365c;
        if (r6) {
            if (h(uVar)) {
                k();
                return;
            } else {
                linkedList.add(uVar);
                return;
            }
        }
        linkedList.add(uVar);
        C2.b bVar = this.f1374m;
        if (bVar == null || bVar.f807T == 0 || bVar.f808U == null) {
            r();
        } else {
            o(bVar, null);
        }
    }

    public final void q() {
        F2.C.d(this.f1376o.f1346n);
        Status status = C0123d.f1330p;
        j(status);
        this.f1368f.A(false, status);
        for (g gVar : (g[]) this.f1370h.keySet().toArray(new g[0])) {
            p(new A(gVar, new C1498k()));
        }
        l(new C2.b(4, null, null));
        if (((AbstractC0129e) this.f1366d).r()) {
            J3.c cVar = new J3.c(this);
            ((n) cVar.f2167T).f1376o.f1346n.post(new A3.a(3, cVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r() {
        C0123d c0123d = this.f1376o;
        F2.C.d(c0123d.f1346n);
        D2.c cVar = this.f1366d;
        AbstractC0129e abstractC0129e = (AbstractC0129e) cVar;
        if (abstractC0129e.r() || abstractC0129e.s()) {
            return;
        }
        try {
            int z2 = c0123d.f1340g.z(c0123d.f1338e, cVar);
            if (z2 != 0) {
                C2.b bVar = new C2.b(z2, null, null);
                String name = cVar.getClass().getName();
                String bVar2 = bVar.toString();
                StringBuilder sb = new StringBuilder(name.length() + 35 + bVar2.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(bVar2);
                Log.w("GoogleApiManager", sb.toString());
                o(bVar, null);
                return;
            }
            p pVar = new p(c0123d, cVar, this.f1367e);
            if (cVar.b()) {
                z zVar = this.j;
                F2.C.h(zVar);
                C1452a c1452a = zVar.f1415i;
                if (c1452a != null) {
                    c1452a.e();
                }
                Integer valueOf = Integer.valueOf(System.identityHashCode(zVar));
                o0 o0Var = zVar.f1414h;
                o0Var.f12066f = valueOf;
                R2.f fVar = zVar.f1411e;
                Looper looper = fVar.getLooper();
                zVar.f1415i = (C1452a) zVar.f1412f.a(zVar.f1410d, looper, o0Var, (C1446a) o0Var.f12065e, zVar, zVar);
                zVar.j = pVar;
                Set set = zVar.f1413g;
                if (set == null || set.isEmpty()) {
                    fVar.post(new A3.a(zVar));
                } else {
                    C1452a c1452a2 = zVar.f1415i;
                    c1452a2.getClass();
                    c1452a2.j = new C0139o((AbstractC0129e) c1452a2);
                    c1452a2.w(2, null);
                }
            }
            try {
                abstractC0129e.j = pVar;
                abstractC0129e.w(2, null);
            } catch (SecurityException e6) {
                o(new C2.b(10, null, null), e6);
            }
        } catch (IllegalStateException e7) {
            o(new C2.b(10, null, null), e7);
        }
    }
}
