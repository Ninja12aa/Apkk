package M4;

import B.RunnableC0004c;
import O2.F8;
import android.os.HandlerThread;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import w3.C1870a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements h {

    /* renamed from: a, reason: collision with root package name */
    public String f2144a;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f2145b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f2146c;

    /* renamed from: d, reason: collision with root package name */
    public int f2147d;

    /* renamed from: e, reason: collision with root package name */
    public int f2148e;

    /* renamed from: f, reason: collision with root package name */
    public Object f2149f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f2150g;

    public i(int i6, int i7) {
        this.f2149f = new LinkedList();
        this.f2145b = new HashSet();
        this.f2146c = new HashSet();
        this.f2150g = new HashMap();
        this.f2144a = "Sqflite";
        this.f2147d = i6;
        this.f2148e = i7;
    }

    @Override // M4.h
    public synchronized void a(f fVar) {
        ((LinkedList) this.f2149f).add(fVar);
        Iterator it = new HashSet(this.f2145b).iterator();
        while (it.hasNext()) {
            g((g) it.next());
        }
    }

    @Override // M4.h
    public synchronized void b() {
        try {
            Iterator it = this.f2145b.iterator();
            while (it.hasNext()) {
                g gVar = (g) it.next();
                synchronized (gVar) {
                    HandlerThread handlerThread = gVar.f2140c;
                    if (handlerThread != null) {
                        handlerThread.quit();
                        gVar.f2140c = null;
                        gVar.f2141d = null;
                    }
                }
            }
            Iterator it2 = this.f2146c.iterator();
            while (it2.hasNext()) {
                g gVar2 = (g) it2.next();
                synchronized (gVar2) {
                    HandlerThread handlerThread2 = gVar2.f2140c;
                    if (handlerThread2 != null) {
                        handlerThread2.quit();
                        gVar2.f2140c = null;
                        gVar2.f2141d = null;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void d(w3.h hVar) {
        if (!this.f2145b.contains(hVar.f13965a)) {
            this.f2146c.add(hVar);
            return;
        }
        throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
    }

    public C1870a e() {
        boolean z3;
        if (((w3.c) this.f2149f) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            return new C1870a(this.f2144a, new HashSet(this.f2145b), new HashSet(this.f2146c), this.f2147d, this.f2148e, (w3.c) this.f2149f, (HashSet) this.f2150g);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public synchronized f f(g gVar) {
        g gVar2;
        f fVar;
        try {
            ListIterator listIterator = ((LinkedList) this.f2149f).listIterator();
            do {
                gVar2 = null;
                if (!listIterator.hasNext()) {
                    return null;
                }
                fVar = (f) listIterator.next();
                if (fVar.a() != null) {
                    gVar2 = (g) ((HashMap) this.f2150g).get(fVar.a());
                }
                if (gVar2 == null) {
                    break;
                }
            } while (gVar2 != gVar);
            listIterator.remove();
            return fVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void g(g gVar) {
        try {
            f f2 = f(gVar);
            if (f2 != null) {
                this.f2146c.add(gVar);
                this.f2145b.remove(gVar);
                if (f2.a() != null) {
                    ((HashMap) this.f2150g).put(f2.a(), gVar);
                }
                gVar.f2141d.post(new RunnableC0004c(gVar, 13, f2));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // M4.h
    public synchronized void start() {
        for (int i6 = 0; i6 < this.f2147d; i6++) {
            g gVar = new g(this.f2144a + i6, this.f2148e);
            gVar.a(new RunnableC0004c(this, 14, gVar));
            this.f2145b.add(gVar);
        }
    }

    public i(Class cls, Class[] clsArr) {
        this.f2144a = null;
        HashSet hashSet = new HashSet();
        this.f2145b = hashSet;
        this.f2146c = new HashSet();
        this.f2147d = 0;
        this.f2148e = 0;
        this.f2150g = new HashSet();
        hashSet.add(w3.r.a(cls));
        for (Class cls2 : clsArr) {
            F8.a("Null interface", cls2);
            this.f2145b.add(w3.r.a(cls2));
        }
    }

    public i(w3.r rVar, w3.r[] rVarArr) {
        this.f2144a = null;
        HashSet hashSet = new HashSet();
        this.f2145b = hashSet;
        this.f2146c = new HashSet();
        this.f2147d = 0;
        this.f2148e = 0;
        this.f2150g = new HashSet();
        hashSet.add(rVar);
        for (w3.r rVar2 : rVarArr) {
            F8.a("Null interface", rVar2);
        }
        Collections.addAll(this.f2145b, rVarArr);
    }
}
