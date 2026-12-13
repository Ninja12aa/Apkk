package D6;

import android.os.HandlerThread;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class i implements h {

    /* renamed from: a, reason: collision with root package name */
    public int f1553a;

    /* renamed from: b, reason: collision with root package name */
    public int f1554b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1555c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1556d;

    /* renamed from: e, reason: collision with root package name */
    public final Serializable f1557e;

    /* renamed from: f, reason: collision with root package name */
    public final Serializable f1558f;

    /* renamed from: t, reason: collision with root package name */
    public Object f1559t;

    public i(byte[] bArr, String str, ArrayList arrayList, String str2) {
        this(bArr, str, arrayList, str2, -1, -1);
    }

    @Override // D6.h
    public synchronized void a(f fVar) {
        ((LinkedList) this.f1556d).add(fVar);
        Iterator it = new HashSet((HashSet) this.f1557e).iterator();
        while (it.hasNext()) {
            g((g) it.next());
        }
    }

    @Override // D6.h
    public synchronized void b() {
        try {
            Iterator it = ((HashSet) this.f1557e).iterator();
            while (it.hasNext()) {
                g gVar = (g) it.next();
                synchronized (gVar) {
                    HandlerThread handlerThread = gVar.f1549c;
                    if (handlerThread != null) {
                        handlerThread.quit();
                        gVar.f1549c = null;
                        gVar.f1550d = null;
                    }
                }
            }
            Iterator it2 = ((HashSet) this.f1558f).iterator();
            while (it2.hasNext()) {
                g gVar2 = (g) it2.next();
                synchronized (gVar2) {
                    HandlerThread handlerThread2 = gVar2.f1549c;
                    if (handlerThread2 != null) {
                        handlerThread2.quit();
                        gVar2.f1549c = null;
                        gVar2.f1550d = null;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void d(Z4.h hVar) {
        if (((HashSet) this.f1557e).contains(hVar.f8149a)) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        ((HashSet) this.f1558f).add(hVar);
    }

    public Z4.a e() {
        if (((Z4.c) this.f1556d) != null) {
            return new Z4.a((String) this.f1555c, new HashSet((HashSet) this.f1557e), new HashSet((HashSet) this.f1558f), this.f1553a, this.f1554b, (Z4.c) this.f1556d, (HashSet) this.f1559t);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public synchronized f f(g gVar) {
        f fVar;
        g gVar2;
        try {
            ListIterator listIterator = ((LinkedList) this.f1556d).listIterator();
            do {
                if (!listIterator.hasNext()) {
                    return null;
                }
                fVar = (f) listIterator.next();
                gVar2 = fVar.a() != null ? (g) ((HashMap) this.f1559t).get(fVar.a()) : null;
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
            f f9 = f(gVar);
            if (f9 != null) {
                ((HashSet) this.f1558f).add(gVar);
                ((HashSet) this.f1557e).remove(gVar);
                if (f9.a() != null) {
                    ((HashMap) this.f1559t).put(f9.a(), gVar);
                }
                gVar.f1550d.post(new A6.l(8, gVar, f9));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // D6.h
    public synchronized void start() {
        for (int i9 = 0; i9 < this.f1553a; i9++) {
            g gVar = new g(((String) this.f1555c) + i9, this.f1554b);
            gVar.a(new A6.l(9, this, gVar));
            ((HashSet) this.f1557e).add(gVar);
        }
    }

    public i(byte[] bArr, String str, ArrayList arrayList, String str2, int i9, int i10) {
        this.f1556d = bArr;
        this.f1555c = str;
        this.f1557e = arrayList;
        this.f1558f = str2;
        this.f1553a = i10;
        this.f1554b = i9;
    }

    public i(int i9, int i10) {
        this.f1556d = new LinkedList();
        this.f1557e = new HashSet();
        this.f1558f = new HashSet();
        this.f1559t = new HashMap();
        this.f1555c = "Sqflite";
        this.f1553a = i9;
        this.f1554b = i10;
    }

    public i(Class cls, Class[] clsArr) {
        this.f1555c = null;
        HashSet hashSet = new HashSet();
        this.f1557e = hashSet;
        this.f1558f = new HashSet();
        this.f1553a = 0;
        this.f1554b = 0;
        this.f1559t = new HashSet();
        hashSet.add(Z4.p.a(cls));
        for (Class cls2 : clsArr) {
            AbstractC1404c.b(cls2, "Null interface");
            ((HashSet) this.f1557e).add(Z4.p.a(cls2));
        }
    }

    public i(Z4.p pVar, Z4.p[] pVarArr) {
        this.f1555c = null;
        HashSet hashSet = new HashSet();
        this.f1557e = hashSet;
        this.f1558f = new HashSet();
        this.f1553a = 0;
        this.f1554b = 0;
        this.f1559t = new HashSet();
        hashSet.add(pVar);
        for (Z4.p pVar2 : pVarArr) {
            AbstractC1404c.b(pVar2, "Null interface");
        }
        Collections.addAll((HashSet) this.f1557e, pVarArr);
    }

    public i(Integer num, int i9, Boolean bool, Integer num2, int i10, Integer num3, Boolean bool2) {
        this.f1555c = num;
        this.f1553a = i9;
        this.f1556d = bool;
        this.f1557e = num2;
        this.f1554b = i10;
        this.f1558f = num3;
        this.f1559t = bool2;
    }
}
