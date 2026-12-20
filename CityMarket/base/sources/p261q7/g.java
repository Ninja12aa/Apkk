package p261q7;

import K7.c;
import K7.d;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.l;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ComponentRuntime.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements p261q7.b, F7.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l f35224h = new l(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f35225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f35226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f35227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f35228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f35229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference<Boolean> f35230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f35231g;

    /* JADX INFO: compiled from: ComponentRuntime.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f35232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f35233b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f35234c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public e f35235d = e.f35222g3;

        public b(Executor executor) {
            this.f35232a = executor;
        }

        public final void a(p261q7.a aVar) {
            this.f35234c.add(aVar);
        }
    }

    private g(Executor executor, Iterable<N7.b<ComponentRegistrar>> iterable, Collection<p261q7.a<?>> collection, e eVar) {
        this.f35225a = new HashMap();
        this.f35226b = new HashMap();
        this.f35227c = new HashMap();
        this.f35228d = new HashSet();
        this.f35230f = new AtomicReference<>();
        l lVar = new l(executor);
        this.f35229e = lVar;
        this.f35231g = eVar;
        ArrayList<p261q7.a> arrayList = new ArrayList();
        arrayList.add(p261q7.a.c(lVar, l.class, d.class, c.class));
        arrayList.add(p261q7.a.c(this, F7.a.class, new Class[0]));
        for (p261q7.a<?> aVar : collection) {
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<N7.b<ComponentRegistrar>> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next());
        }
        ArrayList arrayList3 = new ArrayList();
        synchronized (this) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((N7.b) it2.next()).get();
                    if (componentRegistrar != null) {
                        arrayList.addAll(this.f35231g.a(componentRegistrar));
                        it2.remove();
                    }
                } catch (m e10) {
                    it2.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e10);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                for (Object obj : ((p261q7.a) it3.next()).f35206b.toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.f35228d.contains(obj.toString())) {
                            it3.remove();
                            break;
                        }
                        this.f35228d.add(obj.toString());
                    }
                }
            }
            if (this.f35225a.isEmpty()) {
                h.a(arrayList);
            } else {
                ArrayList arrayList4 = new ArrayList(this.f35225a.keySet());
                arrayList4.addAll(arrayList);
                h.a(arrayList4);
            }
            for (p261q7.a aVar2 : arrayList) {
                this.f35225a.put(aVar2, new n((N7.b) new p183l7.d(1, this, aVar2)));
            }
            arrayList3.addAll(j(arrayList));
            arrayList3.addAll(k());
            i();
        }
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            ((Runnable) it4.next()).run();
        }
        Boolean bool = this.f35230f.get();
        if (bool != null) {
            g(this.f35225a, bool.booleanValue());
        }
    }

    @Deprecated
    public g(Executor executor, Iterable<ComponentRegistrar> iterable, p261q7.a<?>... aVarArr) {
        ArrayList arrayList = new ArrayList();
        Iterator<ComponentRegistrar> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(new f(it.next()));
        }
        this(executor, arrayList, Arrays.asList(aVarArr), e.f35222g3);
    }

    @Override // p261q7.b
    public final synchronized <T> N7.b<T> a(s<T> sVar) {
        r.a(sVar, "Null interface requested.");
        return (N7.b) this.f35226b.get(sVar);
    }

    @Override // p261q7.b
    public final <T> N7.a<T> c(s<T> sVar) {
        N7.b<T> bVarA = a(sVar);
        if (bVarA == null) {
            return q.a();
        }
        return bVarA instanceof q ? (q) bVarA : q.b(bVarA);
    }

    @Override // p261q7.b
    public final synchronized <T> N7.b<Set<T>> d(s<T> sVar) {
        o oVar = (o) this.f35227c.get(sVar);
        if (oVar != null) {
            return oVar;
        }
        return f35224h;
    }

    public final void g(HashMap map, boolean z10) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            p261q7.a aVar = (p261q7.a) entry.getKey();
            N7.b bVar = (N7.b) entry.getValue();
            int i10 = aVar.f35208d;
            if (i10 == 1 || (i10 == 2 && z10)) {
                bVar.get();
            }
        }
        l lVar = this.f35229e;
        synchronized (lVar) {
            arrayDeque = lVar.f35246b;
            if (arrayDeque != null) {
                lVar.f35246b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                lVar.a((K7.a) it.next());
            }
        }
    }

    public final void h(boolean z10) {
        HashMap map;
        AtomicReference<Boolean> atomicReference = this.f35230f;
        Boolean boolValueOf = Boolean.valueOf(z10);
        while (!atomicReference.compareAndSet(null, boolValueOf)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        synchronized (this) {
            map = new HashMap(this.f35225a);
        }
        g(map, z10);
    }

    public final void i() {
        for (p261q7.a aVar : this.f35225a.keySet()) {
            for (i iVar : aVar.f35207c) {
                boolean z10 = iVar.f35242b == 2;
                s<?> sVar = iVar.f35241a;
                if (z10) {
                    HashMap map = this.f35227c;
                    if (!map.containsKey(sVar)) {
                        map.put(sVar, new o(Collections.emptySet()));
                    }
                }
                HashMap map2 = this.f35226b;
                if (map2.containsKey(sVar)) {
                    continue;
                } else {
                    int i10 = iVar.f35242b;
                    if (i10 == 1) {
                        throw new p("Unsatisfied dependency for component " + aVar + ": " + sVar);
                    }
                    if (i10 != 2) {
                        map2.put(sVar, q.a());
                    }
                }
            }
        }
    }

    public final ArrayList j(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p261q7.a aVar = (p261q7.a) it.next();
            if (aVar.f35209e == 0) {
                N7.b bVar = (N7.b) this.f35225a.get(aVar);
                Iterator it2 = aVar.f35206b.iterator();
                while (it2.hasNext()) {
                    s sVar = (s) it2.next();
                    HashMap map = this.f35226b;
                    if (map.containsKey(sVar)) {
                        arrayList2.add(new RunnableC2457z(12, (q) ((N7.b) map.get(sVar)), bVar));
                    } else {
                        map.put(sVar, bVar);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList k() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f35225a.entrySet()) {
            p261q7.a aVar = (p261q7.a) entry.getKey();
            if (aVar.f35209e != 0) {
                N7.b bVar = (N7.b) entry.getValue();
                Iterator it = aVar.f35206b.iterator();
                while (it.hasNext()) {
                    s sVar = (s) it.next();
                    if (!map.containsKey(sVar)) {
                        map.put(sVar, new HashSet());
                    }
                    ((Set) map.get(sVar)).add(bVar);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            Object key = entry2.getKey();
            HashMap map2 = this.f35227c;
            if (map2.containsKey(key)) {
                o oVar = (o) map2.get(entry2.getKey());
                Iterator it2 = ((Set) entry2.getValue()).iterator();
                while (it2.hasNext()) {
                    arrayList.add(new p079f.l(11, oVar, (N7.b) it2.next()));
                }
            } else {
                map2.put((s) entry2.getKey(), new o((Set) ((Collection) entry2.getValue())));
            }
        }
        return arrayList;
    }
}
