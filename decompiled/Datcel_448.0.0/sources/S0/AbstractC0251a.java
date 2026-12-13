package S0;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import v0.AbstractC1352O;
import v0.C1381x;
import y0.AbstractC1506a;

/* renamed from: S0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0251a {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f5961a = new ArrayList(1);

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f5962b = new HashSet(1);

    /* renamed from: c, reason: collision with root package name */
    public final H0.f f5963c;

    /* renamed from: d, reason: collision with root package name */
    public final H0.f f5964d;

    /* renamed from: e, reason: collision with root package name */
    public Looper f5965e;

    /* renamed from: f, reason: collision with root package name */
    public AbstractC1352O f5966f;

    /* renamed from: t, reason: collision with root package name */
    public D0.o f5967t;

    public AbstractC0251a() {
        int i9 = 0;
        J j9 = null;
        this.f5963c = new H0.f(new CopyOnWriteArrayList(), i9, j9);
        this.f5964d = new H0.f(new CopyOnWriteArrayList(), i9, j9);
    }

    public final H0.f a(J j9) {
        return new H0.f(this.f5963c.f2489c, 0, j9);
    }

    public abstract H b(J j9, W0.e eVar, long j10);

    public final void c(K k2) {
        HashSet hashSet = this.f5962b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(k2);
        if (isEmpty || !hashSet.isEmpty()) {
            return;
        }
        e();
    }

    public final void f(K k2) {
        this.f5965e.getClass();
        HashSet hashSet = this.f5962b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(k2);
        if (isEmpty) {
            g();
        }
    }

    public AbstractC1352O h() {
        return null;
    }

    public abstract C1381x j();

    public boolean k() {
        return !(this instanceof C0270u);
    }

    public abstract void l();

    public final void m(K k2, A0.B b9, D0.o oVar) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f5965e;
        AbstractC1506a.c(looper == null || looper == myLooper);
        this.f5967t = oVar;
        AbstractC1352O abstractC1352O = this.f5966f;
        this.f5961a.add(k2);
        if (this.f5965e == null) {
            this.f5965e = myLooper;
            this.f5962b.add(k2);
            n(b9);
        } else if (abstractC1352O != null) {
            f(k2);
            k2.a(this, abstractC1352O);
        }
    }

    public abstract void n(A0.B b9);

    public final void o(AbstractC1352O abstractC1352O) {
        this.f5966f = abstractC1352O;
        Iterator it = this.f5961a.iterator();
        while (it.hasNext()) {
            ((K) it.next()).a(this, abstractC1352O);
        }
    }

    public abstract void q(H h9);

    public final void s(K k2) {
        ArrayList arrayList = this.f5961a;
        arrayList.remove(k2);
        if (!arrayList.isEmpty()) {
            c(k2);
            return;
        }
        this.f5965e = null;
        this.f5966f = null;
        this.f5967t = null;
        this.f5962b.clear();
        t();
    }

    public abstract void t();

    public final void u(H0.g gVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5964d.f2489c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            H0.e eVar = (H0.e) it.next();
            if (eVar.f2486a == gVar) {
                copyOnWriteArrayList.remove(eVar);
            }
        }
    }

    public final void v(P p9) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5963c.f2489c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            O o8 = (O) it.next();
            if (o8.f5917b == p9) {
                copyOnWriteArrayList.remove(o8);
            }
        }
    }

    public void e() {
    }

    public void g() {
    }

    public void w(C1381x c1381x) {
    }
}
