package S0;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import p7.C1073K;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import v0.C1374q;
import v0.C1376s;
import v0.C1377t;
import v0.C1378u;
import v0.C1379v;
import v0.C1380w;
import v0.C1381x;
import x4.AbstractC1451L;
import x4.C1448I;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: S0.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0273x implements I {

    /* renamed from: a, reason: collision with root package name */
    public final C0272w f6191a;

    /* renamed from: b, reason: collision with root package name */
    public A0.l f6192b;

    /* renamed from: c, reason: collision with root package name */
    public C1073K f6193c;

    /* renamed from: d, reason: collision with root package name */
    public final long f6194d;

    /* renamed from: e, reason: collision with root package name */
    public final long f6195e;

    /* renamed from: f, reason: collision with root package name */
    public final long f6196f;

    /* renamed from: g, reason: collision with root package name */
    public final float f6197g;

    /* renamed from: h, reason: collision with root package name */
    public final float f6198h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6199i;

    public C0273x(Context context) {
        this(new A0.l(context, 0), new a1.o());
    }

    public static I e(Class cls, A0.l lVar) {
        try {
            return (I) cls.getConstructor(A0.g.class).newInstance(lVar);
        } catch (Exception e9) {
            throw new IllegalStateException(e9);
        }
    }

    @Override // S0.I
    public final void a() {
        C0272w c0272w = this.f6191a;
        c0272w.getClass();
        synchronized (((a1.o) c0272w.f6186b)) {
        }
    }

    @Override // S0.I
    public final void b(boolean z8) {
        this.f6199i = z8;
        C0272w c0272w = this.f6191a;
        c0272w.f6185a = z8;
        a1.o oVar = (a1.o) c0272w.f6186b;
        synchronized (oVar) {
            oVar.f8379e = z8;
        }
        Iterator it = ((HashMap) c0272w.f6188d).values().iterator();
        while (it.hasNext()) {
            ((I) it.next()).b(z8);
        }
    }

    @Override // S0.I
    public final AbstractC0251a c(C1381x c1381x) {
        c1381x.f17010b.getClass();
        String scheme = c1381x.f17010b.f17002a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        if (Objects.equals(c1381x.f17010b.f17003b, "application/x-image-uri")) {
            long j9 = c1381x.f17010b.f17007f;
            String str = AbstractC1527v.f17731a;
            throw null;
        }
        C1378u c1378u = c1381x.f17010b;
        int E8 = AbstractC1527v.E(c1378u.f17002a, c1378u.f17003b);
        if (c1381x.f17010b.f17007f != -9223372036854775807L) {
            a1.o oVar = (a1.o) this.f6191a.f6186b;
            synchronized (oVar) {
                oVar.f8381t = 1;
            }
        }
        try {
            C0272w c0272w = this.f6191a;
            HashMap hashMap = (HashMap) c0272w.f6188d;
            I i9 = (I) hashMap.get(Integer.valueOf(E8));
            if (i9 == null) {
                i9 = (I) c0272w.b(E8).get();
                i9.d((C1073K) c0272w.f6190f);
                i9.b(c0272w.f6185a);
                i9.a();
                hashMap.put(Integer.valueOf(E8), i9);
            }
            G0.t a2 = c1381x.f17011c.a();
            C1377t c1377t = c1381x.f17011c;
            if (c1377t.f16997a == -9223372036854775807L) {
                a2.f2372a = this.f6194d;
            }
            if (c1377t.f17000d == -3.4028235E38f) {
                a2.f2375d = this.f6197g;
            }
            if (c1377t.f17001e == -3.4028235E38f) {
                a2.f2376e = this.f6198h;
            }
            if (c1377t.f16998b == -9223372036854775807L) {
                a2.f2373b = this.f6195e;
            }
            if (c1377t.f16999c == -9223372036854775807L) {
                a2.f2374c = this.f6196f;
            }
            C1377t c1377t2 = new C1377t(a2);
            if (!c1377t2.equals(c1381x.f17011c)) {
                C1374q a4 = c1381x.a();
                a4.f16995k = c1377t2.a();
                c1381x = a4.a();
            }
            AbstractC0251a c3 = i9.c(c1381x);
            AbstractC1451L abstractC1451L = c1381x.f17010b.f17005d;
            if (!abstractC1451L.isEmpty()) {
                AbstractC0251a[] abstractC0251aArr = new AbstractC0251a[abstractC1451L.size() + 1];
                abstractC0251aArr[0] = c3;
                if (abstractC1451L.size() > 0) {
                    if (!this.f6199i) {
                        this.f6192b.getClass();
                        C1380w c1380w = (C1380w) abstractC1451L.get(0);
                        new ArrayList(1);
                        new HashSet(1);
                        new CopyOnWriteArrayList();
                        new CopyOnWriteArrayList();
                        C1448I c1448i = AbstractC1451L.f17499b;
                        x4.i0 i0Var = x4.i0.f17552e;
                        List list = Collections.EMPTY_LIST;
                        x4.i0 i0Var2 = x4.i0.f17552e;
                        C1379v c1379v = C1379v.f17008a;
                        Uri uri = Uri.EMPTY;
                        c1380w.getClass();
                        throw null;
                    }
                    C1371n c1371n = new C1371n();
                    ((C1380w) abstractC1451L.get(0)).getClass();
                    ArrayList arrayList = AbstractC1341D.f16757a;
                    c1371n.m = null;
                    ((C1380w) abstractC1451L.get(0)).getClass();
                    c1371n.f16923d = null;
                    ((C1380w) abstractC1451L.get(0)).getClass();
                    c1371n.f16924e = 0;
                    ((C1380w) abstractC1451L.get(0)).getClass();
                    c1371n.f16925f = 0;
                    ((C1380w) abstractC1451L.get(0)).getClass();
                    c1371n.f16921b = null;
                    ((C1380w) abstractC1451L.get(0)).getClass();
                    c1371n.f16920a = null;
                    C1372o c1372o = new C1372o(c1371n);
                    if (this.f6193c.e(c1372o)) {
                        C1371n a6 = c1372o.a();
                        a6.m = AbstractC1341D.n("application/x-media3-cues");
                        a6.f16929j = c1372o.f16970n;
                        a6.f16916K = this.f6193c.c(c1372o);
                        new C1372o(a6);
                    }
                    ((C1380w) abstractC1451L.get(0)).getClass();
                    throw null;
                }
                c3 = new U(abstractC0251aArr);
            }
            if (c1381x.f17013e.f16996a != Long.MIN_VALUE) {
                C0255e c0255e = new C0255e(c3);
                C1376s c1376s = c1381x.f17013e;
                AbstractC1506a.i(!c0255e.f6044e);
                c0255e.f6041b = 0L;
                long j10 = c1376s.f16996a;
                AbstractC1506a.i(!c0255e.f6044e);
                c0255e.f6042c = j10;
                AbstractC1506a.i(!c0255e.f6044e);
                c0255e.f6043d = true;
                AbstractC1506a.i(!c0255e.f6044e);
                AbstractC1506a.i(!c0255e.f6044e);
                AbstractC1506a.i(!c0255e.f6044e);
                c0255e.f6044e = true;
                c3 = new C0258h(c0255e);
            }
            c1381x.f17010b.getClass();
            c1381x.f17010b.getClass();
            return c3;
        } catch (ClassNotFoundException e9) {
            throw new IllegalStateException(e9);
        }
    }

    @Override // S0.I
    public final void d(C1073K c1073k) {
        this.f6193c = c1073k;
        C0272w c0272w = this.f6191a;
        c0272w.f6190f = c1073k;
        a1.o oVar = (a1.o) c0272w.f6186b;
        synchronized (oVar) {
            oVar.f8380f = c1073k;
        }
        Iterator it = ((HashMap) c0272w.f6188d).values().iterator();
        while (it.hasNext()) {
            ((I) it.next()).d(c1073k);
        }
    }

    public C0273x(Context context, a1.o oVar) {
        this(new A0.l(context, 0), oVar);
    }

    public C0273x(A0.l lVar, a1.o oVar) {
        this.f6192b = lVar;
        C1073K c1073k = new C1073K();
        this.f6193c = c1073k;
        C0272w c0272w = new C0272w(oVar, c1073k);
        this.f6191a = c0272w;
        if (lVar != ((A0.l) c0272w.f6189e)) {
            c0272w.f6189e = lVar;
            ((HashMap) c0272w.f6187c).clear();
            ((HashMap) c0272w.f6188d).clear();
        }
        this.f6194d = -9223372036854775807L;
        this.f6195e = -9223372036854775807L;
        this.f6196f = -9223372036854775807L;
        this.f6197g = -3.4028235E38f;
        this.f6198h = -3.4028235E38f;
        this.f6199i = true;
    }
}
