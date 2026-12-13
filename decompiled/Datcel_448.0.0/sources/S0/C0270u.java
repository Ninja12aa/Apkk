package S0;

import C0.AbstractC0006a;
import android.net.Uri;
import android.os.Handler;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.apache.tika.utils.StringUtils;
import v0.AbstractC1352O;
import v0.C1338A;
import v0.C1376s;
import v0.C1377t;
import v0.C1378u;
import v0.C1379v;
import v0.C1381x;
import x4.AbstractC1451L;
import x4.C1448I;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: S0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0270u extends AbstractC0262l {

    /* renamed from: I, reason: collision with root package name */
    public static final C1381x f6169I;

    /* renamed from: A, reason: collision with root package name */
    public final ArrayList f6170A;

    /* renamed from: B, reason: collision with root package name */
    public final IdentityHashMap f6171B;

    /* renamed from: C, reason: collision with root package name */
    public final HashMap f6172C;

    /* renamed from: D, reason: collision with root package name */
    public final HashSet f6173D;

    /* renamed from: E, reason: collision with root package name */
    public final boolean f6174E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f6175F;

    /* renamed from: G, reason: collision with root package name */
    public HashSet f6176G;

    /* renamed from: H, reason: collision with root package name */
    public m0 f6177H;

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList f6178x;

    /* renamed from: y, reason: collision with root package name */
    public final HashSet f6179y;

    /* renamed from: z, reason: collision with root package name */
    public Handler f6180z;

    static {
        a1.u uVar = new a1.u();
        C1448I c1448i = AbstractC1451L.f17499b;
        x4.i0 i0Var = x4.i0.f17552e;
        List list = Collections.EMPTY_LIST;
        x4.i0 i0Var2 = x4.i0.f17552e;
        G0.t tVar = new G0.t();
        C1379v c1379v = C1379v.f17008a;
        Uri uri = Uri.EMPTY;
        f6169I = new C1381x(StringUtils.EMPTY, new C1376s(uVar), uri != null ? new C1378u(uri, null, null, list, i0Var2, null, -9223372036854775807L) : null, new C1377t(tVar), C1338A.f16729B, c1379v);
    }

    public C0270u(boolean z8, m0 m0Var, AbstractC0251a... abstractC0251aArr) {
        for (AbstractC0251a abstractC0251a : abstractC0251aArr) {
            abstractC0251a.getClass();
        }
        this.f6177H = m0Var.f6114b.length > 0 ? m0Var.a() : m0Var;
        this.f6171B = new IdentityHashMap();
        this.f6172C = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.f6178x = arrayList;
        this.f6170A = new ArrayList();
        this.f6176G = new HashSet();
        this.f6179y = new HashSet();
        this.f6173D = new HashSet();
        this.f6174E = z8;
        List asList = Arrays.asList(abstractC0251aArr);
        synchronized (this) {
            E(arrayList.size(), asList, null, null);
        }
    }

    @Override // S0.AbstractC0262l
    public final void A(Object obj, AbstractC0251a abstractC0251a, AbstractC1352O abstractC1352O) {
        C0268s c0268s = (C0268s) obj;
        int i9 = c0268s.f6156d + 1;
        ArrayList arrayList = this.f6170A;
        if (i9 < arrayList.size()) {
            int o8 = abstractC1352O.o() - (((C0268s) arrayList.get(c0268s.f6156d + 1)).f6157e - c0268s.f6157e);
            if (o8 != 0) {
                F(c0268s.f6156d + 1, 0, o8);
            }
        }
        L(null);
    }

    public final synchronized void C(int i9, ArrayList arrayList, Handler handler, C6.a aVar) {
        E(i9, arrayList, handler, aVar);
    }

    public final void D(int i9, Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            C0268s c0268s = (C0268s) it.next();
            int i10 = i9 + 1;
            ArrayList arrayList = this.f6170A;
            if (i9 > 0) {
                C0268s c0268s2 = (C0268s) arrayList.get(i9 - 1);
                int o8 = c0268s2.f6153a.f5891B.f6200b.o() + c0268s2.f6157e;
                c0268s.f6156d = i9;
                c0268s.f6157e = o8;
                c0268s.f6158f = false;
                c0268s.f6155c.clear();
            } else {
                c0268s.f6156d = i9;
                c0268s.f6157e = 0;
                c0268s.f6158f = false;
                c0268s.f6155c.clear();
            }
            F(i9, 1, c0268s.f6153a.f5891B.f6200b.o());
            arrayList.add(i9, c0268s);
            this.f6172C.put(c0268s.f6154b, c0268s);
            B(c0268s, c0268s.f6153a);
            if (this.f5962b.isEmpty() || !this.f6171B.isEmpty()) {
                C0261k c0261k = (C0261k) this.f6108u.get(c0268s);
                c0261k.getClass();
                c0261k.f6105a.c(c0261k.f6106b);
            } else {
                this.f6173D.add(c0268s);
            }
            i9 = i10;
        }
    }

    public final void E(int i9, List list, Handler handler, C6.a aVar) {
        AbstractC1506a.c((handler == null) == (aVar == null));
        Handler handler2 = this.f6180z;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AbstractC0251a) it.next()).getClass();
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(new C0268s((AbstractC0251a) it2.next(), this.f6174E));
        }
        this.f6178x.addAll(i9, arrayList);
        if (handler2 != null && !list.isEmpty()) {
            handler2.obtainMessage(1, new C0269t(i9, arrayList, G(handler, aVar))).sendToTarget();
        } else {
            if (aVar == null || handler == null) {
                return;
            }
            handler.post(aVar);
        }
    }

    public final void F(int i9, int i10, int i11) {
        while (true) {
            ArrayList arrayList = this.f6170A;
            if (i9 >= arrayList.size()) {
                return;
            }
            C0268s c0268s = (C0268s) arrayList.get(i9);
            c0268s.f6156d += i10;
            c0268s.f6157e += i11;
            i9++;
        }
    }

    public final r G(Handler handler, Runnable runnable) {
        if (handler == null || runnable == null) {
            return null;
        }
        r rVar = new r(handler, runnable);
        this.f6179y.add(rVar);
        return rVar;
    }

    public final void H() {
        Iterator it = this.f6173D.iterator();
        while (it.hasNext()) {
            C0268s c0268s = (C0268s) it.next();
            if (c0268s.f6155c.isEmpty()) {
                C0261k c0261k = (C0261k) this.f6108u.get(c0268s);
                c0261k.getClass();
                c0261k.f6105a.c(c0261k.f6106b);
                it.remove();
            }
        }
    }

    public final synchronized void I(Set set) {
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                r rVar = (r) it.next();
                rVar.f6149a.post(rVar.f6150b);
            }
            this.f6179y.removeAll(set);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void J(int i9, int i10, Handler handler, C6.a aVar) {
        AbstractC1506a.c(handler != null);
        Handler handler2 = this.f6180z;
        ArrayList arrayList = this.f6178x;
        arrayList.add(i10, (C0268s) arrayList.remove(i9));
        if (handler2 != null) {
            handler2.obtainMessage(3, new C0269t(i9, Integer.valueOf(i10), G(handler, aVar))).sendToTarget();
        } else if (handler != null) {
            handler.post(aVar);
        }
    }

    public final synchronized void K(int i9, int i10, Handler handler, C6.a aVar) {
        AbstractC1506a.c(handler != null);
        Handler handler2 = this.f6180z;
        AbstractC1527v.R(this.f6178x, i9, i10);
        if (handler2 != null) {
            handler2.obtainMessage(2, new C0269t(i9, Integer.valueOf(i10), G(handler, aVar))).sendToTarget();
        } else if (handler != null) {
            handler.post(aVar);
        }
    }

    public final void L(r rVar) {
        if (!this.f6175F) {
            Handler handler = this.f6180z;
            handler.getClass();
            handler.obtainMessage(5).sendToTarget();
            this.f6175F = true;
        }
        if (rVar != null) {
            this.f6176G.add(rVar);
        }
    }

    public final void M(m0 m0Var) {
        int size;
        Handler handler = this.f6180z;
        if (handler == null) {
            if (m0Var.f6114b.length > 0) {
                m0Var = m0Var.a();
            }
            this.f6177H = m0Var;
        } else {
            synchronized (this) {
                size = this.f6178x.size();
            }
            if (m0Var.f6114b.length != size) {
                m0Var = m0Var.a().b(0, size);
            }
            handler.obtainMessage(4, new C0269t(0, m0Var, null)).sendToTarget();
        }
    }

    public final synchronized void N(m0 m0Var) {
        M(m0Var);
    }

    public final void O() {
        this.f6175F = false;
        HashSet hashSet = this.f6176G;
        this.f6176G = new HashSet();
        o(new C0266p(this.f6170A, this.f6177H));
        Handler handler = this.f6180z;
        handler.getClass();
        handler.obtainMessage(6, hashSet).sendToTarget();
    }

    @Override // S0.AbstractC0251a
    public final H b(J j9, W0.e eVar, long j10) {
        int i9 = AbstractC0006a.f788d;
        Pair pair = (Pair) j9.f5898a;
        Object obj = pair.first;
        J a2 = j9.a(pair.second);
        C0268s c0268s = (C0268s) this.f6172C.get(obj);
        if (c0268s == null) {
            c0268s = new C0268s(new C0267q(), this.f6174E);
            c0268s.f6158f = true;
            B(c0268s, c0268s.f6153a);
        }
        this.f6173D.add(c0268s);
        C0261k c0261k = (C0261k) this.f6108u.get(c0268s);
        c0261k.getClass();
        c0261k.f6105a.f(c0261k.f6106b);
        c0268s.f6155c.add(a2);
        C b9 = c0268s.f6153a.b(a2, eVar, j10);
        this.f6171B.put(b9, c0268s);
        H();
        return b9;
    }

    @Override // S0.AbstractC0262l, S0.AbstractC0251a
    public final void e() {
        super.e();
        this.f6173D.clear();
    }

    @Override // S0.AbstractC0251a
    public final synchronized AbstractC1352O h() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return new C0266p(this.f6178x, this.f6177H.f6114b.length != this.f6178x.size() ? this.f6177H.a().b(0, this.f6178x.size()) : this.f6177H);
    }

    @Override // S0.AbstractC0251a
    public final C1381x j() {
        return f6169I;
    }

    @Override // S0.AbstractC0251a
    public final synchronized void n(A0.B b9) {
        try {
            this.f6110w = b9;
            this.f6109v = AbstractC1527v.n(null);
            this.f6180z = new Handler(new C0265o(this, 0));
            if (this.f6178x.isEmpty()) {
                O();
            } else {
                this.f6177H = this.f6177H.b(0, this.f6178x.size());
                D(0, this.f6178x);
                L(null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // S0.AbstractC0251a
    public final void q(H h9) {
        IdentityHashMap identityHashMap = this.f6171B;
        C0268s c0268s = (C0268s) identityHashMap.remove(h9);
        c0268s.getClass();
        c0268s.f6153a.q(h9);
        ArrayList arrayList = c0268s.f6155c;
        arrayList.remove(((C) h9).f5879a);
        if (!identityHashMap.isEmpty()) {
            H();
        }
        if (c0268s.f6158f && arrayList.isEmpty()) {
            this.f6173D.remove(c0268s);
            C0261k c0261k = (C0261k) this.f6108u.remove(c0268s);
            c0261k.getClass();
            C0259i c0259i = c0261k.f6106b;
            AbstractC0251a abstractC0251a = c0261k.f6105a;
            abstractC0251a.s(c0259i);
            C0260j c0260j = c0261k.f6107c;
            abstractC0251a.v(c0260j);
            abstractC0251a.u(c0260j);
        }
    }

    @Override // S0.AbstractC0262l, S0.AbstractC0251a
    public final synchronized void t() {
        try {
            super.t();
            this.f6170A.clear();
            this.f6173D.clear();
            this.f6172C.clear();
            this.f6177H = this.f6177H.a();
            Handler handler = this.f6180z;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.f6180z = null;
            }
            this.f6175F = false;
            this.f6176G.clear();
            I(this.f6179y);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // S0.AbstractC0262l
    public final J x(Object obj, J j9) {
        C0268s c0268s = (C0268s) obj;
        for (int i9 = 0; i9 < c0268s.f6155c.size(); i9++) {
            if (((J) c0268s.f6155c.get(i9)).f5901d == j9.f5901d) {
                Object obj2 = c0268s.f6154b;
                int i10 = AbstractC0006a.f788d;
                return j9.a(Pair.create(obj2, j9.f5898a));
            }
        }
        return null;
    }

    @Override // S0.AbstractC0262l
    public final int z(int i9, Object obj) {
        return i9 + ((C0268s) obj).f6157e;
    }

    @Override // S0.AbstractC0262l, S0.AbstractC0251a
    public final void g() {
    }
}
