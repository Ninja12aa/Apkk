package H;

import B.AbstractC0025m0;
import B.C0010f;
import B.C0012g;
import B.C0031t;
import B.EnumC0033v;
import B.RunnableC0004c;
import B0.RunnableC0042e;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import s5.C1686n;
import t5.AbstractC1730i;
import t5.AbstractC1731j;
import u.C1753m;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f1151a;

    /* renamed from: c, reason: collision with root package name */
    public C1753m f1153c;

    /* renamed from: d, reason: collision with root package name */
    public K f1154d;

    /* renamed from: e, reason: collision with root package name */
    public B.n0 f1155e;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1152b = new Object();

    /* renamed from: f, reason: collision with root package name */
    public final Q3.c f1156f = new Q3.c(7, this);

    /* renamed from: g, reason: collision with root package name */
    public volatile Object f1157g = t5.p.f13078H;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f1158h = new AtomicBoolean(false);

    /* renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f1159i = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList j = new CopyOnWriteArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f1160k = new LinkedHashMap();

    public G(Executor executor) {
        this.f1151a = executor;
    }

    public final void a(String str) {
        K k6 = this.f1154d;
        if (k6 == null) {
            return;
        }
        try {
            C m6 = k6.b(str).m();
            G5.i.e("getCameraInfoInternal(...)", m6);
            d(m6);
        } catch (IllegalArgumentException unused) {
            E1.x.m("CameraPresencePrvdr", "CameraInternal not found for " + str + ". Cannot setup state observer.");
        }
    }

    public final void b(Set set, Set set2) {
        boolean isEmpty = set.isEmpty();
        CopyOnWriteArrayList copyOnWriteArrayList = this.j;
        if (!isEmpty) {
            E1.x.h("CameraPresencePrvdr", "Notifying " + set.size() + " cameras added.");
            Iterator it = copyOnWriteArrayList.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
        if (!set2.isEmpty()) {
            E1.x.h("CameraPresencePrvdr", "Notifying " + set2.size() + " cameras removed.");
            Iterator it2 = copyOnWriteArrayList.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                throw new ClassCastException();
            }
        }
    }

    public final void c(String str) {
        synchronized (this.f1152b) {
            androidx.lifecycle.E e5 = (androidx.lifecycle.E) this.f1160k.remove(str);
            K k6 = this.f1154d;
            if (e5 != null && k6 != null) {
                try {
                    O2.O0.d().execute(new RunnableC0004c(k6.b(str), 5, e5));
                    E1.x.a("CameraPresencePrvdr", "Removed state observer for: " + str);
                } catch (IllegalArgumentException unused) {
                }
            }
        }
    }

    public final void d(C c6) {
        final String d6 = c6.d();
        G5.i.e("getCameraId(...)", d6);
        if (!this.f1158h.get()) {
            return;
        }
        synchronized (this.f1152b) {
            if (this.f1160k.containsKey(d6)) {
                return;
            }
            androidx.lifecycle.E e5 = new androidx.lifecycle.E() { // from class: H.F
                @Override // androidx.lifecycle.E
                public final void a(Object obj) {
                    C0012g c0012g;
                    EnumC0033v enumC0033v;
                    C0010f c0010f = (C0010f) obj;
                    G g6 = G.this;
                    if (!g6.f1158h.get()) {
                        E1.x.a("CameraPresencePrvdr", "Ignore camera state change handling since already stop monitoring");
                        return;
                    }
                    Integer num = null;
                    if (c0010f != null) {
                        c0012g = c0010f.f241b;
                    } else {
                        c0012g = null;
                    }
                    if (c0012g == null) {
                        if (c0010f != null) {
                            enumC0033v = c0010f.f240a;
                        } else {
                            enumC0033v = null;
                        }
                        if (enumC0033v != EnumC0033v.CLOSED) {
                            return;
                        }
                    }
                    StringBuilder q6 = AbstractC0025m0.q("Camera ", d6, " state changed to ");
                    q6.append(c0010f.f240a);
                    q6.append(" with error: ");
                    C0012g c0012g2 = c0010f.f241b;
                    if (c0012g2 != null) {
                        num = Integer.valueOf(c0012g2.f245a);
                    }
                    q6.append(num);
                    q6.append(". Triggering refresh.");
                    E1.x.m("CameraPresencePrvdr", q6.toString());
                    B.n0 n0Var = g6.f1155e;
                    if (n0Var != null) {
                        n0Var.f();
                    }
                }
            };
            O2.O0.d().execute(new RunnableC0004c(c6, 6, e5));
            this.f1160k.put(d6, e5);
            E1.x.a("CameraPresencePrvdr", "Registered state observer for camera: ".concat(d6));
        }
    }

    public final void e() {
        C0063a c0063a;
        if (!this.f1158h.getAndSet(false)) {
            E1.x.a("CameraPresencePrvdr", "Shutdown called when not monitoring. Ignoring.");
            return;
        }
        E1.x.h("CameraPresencePrvdr", "Shutting down CameraPresenceProvider monitoring.");
        B.n0 n0Var = this.f1155e;
        if (n0Var != null) {
            Q3.c cVar = this.f1156f;
            Iterator it = ((CopyOnWriteArrayList) n0Var.f275d).iterator();
            while (true) {
                if (it.hasNext()) {
                    c0063a = (C0063a) it.next();
                    if (c0063a.f1271b.equals(cVar)) {
                        break;
                    }
                } else {
                    c0063a = null;
                    break;
                }
            }
            if (c0063a != null) {
                ((CopyOnWriteArrayList) n0Var.f275d).remove(c0063a);
            }
            synchronized (n0Var.f274c) {
                try {
                    if (n0Var.f272a && ((CopyOnWriteArrayList) n0Var.f275d).isEmpty()) {
                        Log.i("CameraPresenceSrc", "Last observer removed. Stopping monitoring.");
                        n0Var.f272a = false;
                        n0Var.k();
                    }
                } finally {
                }
            }
        }
        synchronized (this.f1152b) {
            if (!this.f1160k.isEmpty()) {
                Map h6 = t5.s.h(this.f1160k);
                this.f1160k.clear();
                K k6 = this.f1154d;
                if (k6 != null) {
                    LinkedHashSet c6 = k6.c();
                    ArrayList arrayList = new ArrayList(AbstractC1731j.f(c6));
                    Iterator it2 = c6.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((E) it2.next()).m());
                    }
                    E1.x.a("CameraPresencePrvdr", "Clearing all " + h6.size() + " state observers.");
                    ArrayList arrayList2 = new ArrayList(h6.size());
                    for (Map.Entry entry : h6.entrySet()) {
                        O2.O0.d().execute(new RunnableC0042e(arrayList, (androidx.lifecycle.E) entry.getValue(), (String) entry.getKey(), 5));
                        arrayList2.add(C1686n.f12852a);
                    }
                }
            }
        }
        this.f1159i.clear();
        this.j.clear();
        this.f1157g = t5.p.f13078H;
        this.f1153c = null;
        this.f1154d = null;
    }

    public final void f(C1753m c1753m, K k6) {
        List unmodifiableList;
        Throwable th;
        G5.i.f("cameraFactory", c1753m);
        G5.i.f("cameraRepository", k6);
        if (this.f1158h.compareAndSet(false, true)) {
            E1.x.h("CameraPresencePrvdr", "Starting CameraPresenceProvider monitoring.");
            LinkedHashSet<String> a6 = c1753m.a();
            ArrayList arrayList = new ArrayList(AbstractC1731j.f(a6));
            for (String str : a6) {
                G5.i.c(str);
                arrayList.add(new C0031t(AbstractC1730i.e(str), null));
            }
            this.f1157g = arrayList;
            this.f1153c = c1753m;
            this.f1154d = k6;
            B.n0 n0Var = c1753m.j;
            this.f1155e = n0Var;
            if (n0Var != null) {
                Executor executor = this.f1151a;
                Q3.c cVar = this.f1156f;
                ((CopyOnWriteArrayList) n0Var.f275d).add(new C0063a(executor, cVar));
                synchronized (n0Var.f274c) {
                    try {
                        if (!n0Var.f272a && !((CopyOnWriteArrayList) n0Var.f275d).isEmpty()) {
                            Log.i("CameraPresenceSrc", "First observer added. Starting monitoring.");
                            n0Var.f272a = true;
                            n0Var.j();
                        }
                        unmodifiableList = Collections.unmodifiableList((List) n0Var.f273b);
                        th = (Throwable) n0Var.f276e;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                executor.execute(new RunnableC0042e(th, new C0063a(executor, cVar), unmodifiableList, 4));
            }
        }
    }
}
