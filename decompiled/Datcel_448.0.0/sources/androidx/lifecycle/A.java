package androidx.lifecycle;

import android.os.Looper;
import java.util.Map;
import r.C1181a;
import r.C1182b;
import s.C1222c;
import s.C1223d;
import s.C1225f;

/* loaded from: classes.dex */
public abstract class A {

    /* renamed from: k, reason: collision with root package name */
    public static final Object f9036k = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f9037a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final C1225f f9038b = new C1225f();

    /* renamed from: c, reason: collision with root package name */
    public int f9039c = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9040d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f9041e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f9042f;

    /* renamed from: g, reason: collision with root package name */
    public int f9043g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f9044h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f9045i;

    /* renamed from: j, reason: collision with root package name */
    public final C6.c f9046j;

    public A() {
        Object obj = f9036k;
        this.f9042f = obj;
        this.f9046j = new C6.c(this, 10);
        this.f9041e = obj;
        this.f9043g = -1;
    }

    public static void a(String str) {
        C1181a.y().f15652a.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(B2.v.k("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(AbstractC0414z abstractC0414z) {
        if (abstractC0414z.f9127b) {
            if (!abstractC0414z.k()) {
                abstractC0414z.h(false);
                return;
            }
            int i9 = abstractC0414z.f9128c;
            int i10 = this.f9043g;
            if (i9 >= i10) {
                return;
            }
            abstractC0414z.f9128c = i10;
            abstractC0414z.f9126a.n(this.f9041e);
        }
    }

    public final void c(AbstractC0414z abstractC0414z) {
        if (this.f9044h) {
            this.f9045i = true;
            return;
        }
        this.f9044h = true;
        do {
            this.f9045i = false;
            if (abstractC0414z != null) {
                b(abstractC0414z);
                abstractC0414z = null;
            } else {
                C1225f c1225f = this.f9038b;
                c1225f.getClass();
                C1223d c1223d = new C1223d(c1225f);
                c1225f.f15841c.put(c1223d, Boolean.FALSE);
                while (c1223d.hasNext()) {
                    b((AbstractC0414z) ((Map.Entry) c1223d.next()).getValue());
                    if (this.f9045i) {
                        break;
                    }
                }
            }
        } while (this.f9045i);
        this.f9044h = false;
    }

    public final void d(InterfaceC0408t interfaceC0408t, C c3) {
        Object obj;
        a("observe");
        if (interfaceC0408t.k().f9115c == EnumC0403n.f9104a) {
            return;
        }
        C0413y c0413y = new C0413y(this, interfaceC0408t, c3);
        C1225f c1225f = this.f9038b;
        C1222c i9 = c1225f.i(c3);
        if (i9 != null) {
            obj = i9.f15833b;
        } else {
            C1222c c1222c = new C1222c(c3, c0413y);
            c1225f.f15842d++;
            C1222c c1222c2 = c1225f.f15840b;
            if (c1222c2 == null) {
                c1225f.f15839a = c1222c;
                c1225f.f15840b = c1222c;
            } else {
                c1222c2.f15834c = c1222c;
                c1222c.f15835d = c1222c2;
                c1225f.f15840b = c1222c;
            }
            obj = null;
        }
        AbstractC0414z abstractC0414z = (AbstractC0414z) obj;
        if (abstractC0414z != null && !abstractC0414z.j(interfaceC0408t)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (abstractC0414z != null) {
            return;
        }
        interfaceC0408t.k().a(c0413y);
    }

    public final void e(C c3) {
        Object obj;
        a("observeForever");
        C0412x c0412x = new C0412x(this, c3);
        C1225f c1225f = this.f9038b;
        C1222c i9 = c1225f.i(c3);
        if (i9 != null) {
            obj = i9.f15833b;
        } else {
            C1222c c1222c = new C1222c(c3, c0412x);
            c1225f.f15842d++;
            C1222c c1222c2 = c1225f.f15840b;
            if (c1222c2 == null) {
                c1225f.f15839a = c1222c;
                c1225f.f15840b = c1222c;
            } else {
                c1222c2.f15834c = c1222c;
                c1222c.f15835d = c1222c2;
                c1225f.f15840b = c1222c;
            }
            obj = null;
        }
        AbstractC0414z abstractC0414z = (AbstractC0414z) obj;
        if (abstractC0414z instanceof C0413y) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (abstractC0414z != null) {
            return;
        }
        c0412x.h(true);
    }

    public void f() {
    }

    public void g() {
    }

    public void h(Object obj) {
        boolean z8;
        synchronized (this.f9037a) {
            z8 = this.f9042f == f9036k;
            this.f9042f = obj;
        }
        if (z8) {
            C1181a y8 = C1181a.y();
            C6.c cVar = this.f9046j;
            C1182b c1182b = y8.f15652a;
            if (c1182b.f15655c == null) {
                synchronized (c1182b.f15653a) {
                    try {
                        if (c1182b.f15655c == null) {
                            c1182b.f15655c = C1182b.y(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
            }
            c1182b.f15655c.post(cVar);
        }
    }

    public void i(C c3) {
        a("removeObserver");
        AbstractC0414z abstractC0414z = (AbstractC0414z) this.f9038b.k(c3);
        if (abstractC0414z == null) {
            return;
        }
        abstractC0414z.i();
        abstractC0414z.h(false);
    }

    public void j(Object obj) {
        a("setValue");
        this.f9043g++;
        this.f9041e = obj;
        c(null);
    }
}
