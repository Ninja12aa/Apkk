package Z4;

import J5.C0134l;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import w0.AbstractC1404c;
import y5.C1540a;
import z5.C1563d;

/* loaded from: classes.dex */
public final class e implements b {

    /* renamed from: h, reason: collision with root package name */
    public static final C0134l f8136h = new C0134l(1);

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f8137a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f8138b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f8139c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f8140d;

    /* renamed from: e, reason: collision with root package name */
    public final j f8141e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReference f8142f;

    /* renamed from: g, reason: collision with root package name */
    public final C1563d f8143g;

    public e(ArrayList arrayList, ArrayList arrayList2, C1563d c1563d) {
        a5.l lVar = a5.l.f8457a;
        this.f8137a = new HashMap();
        this.f8138b = new HashMap();
        this.f8139c = new HashMap();
        this.f8140d = new HashSet();
        this.f8142f = new AtomicReference();
        j jVar = new j();
        this.f8141e = jVar;
        this.f8143g = c1563d;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(a.c(jVar, j.class, y5.c.class, y5.b.class));
        arrayList3.add(a.c(this, e.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                arrayList3.add(aVar);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((B5.b) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.f8143g.q(componentRegistrar));
                        it3.remove();
                    }
                } catch (k e9) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e9);
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                Object[] array = ((a) it4.next()).f8127b.toArray();
                int length = array.length;
                int i9 = 0;
                while (true) {
                    if (i9 < length) {
                        Object obj = array[i9];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f8140d.contains(obj.toString())) {
                                it4.remove();
                                break;
                            }
                            this.f8140d.add(obj.toString());
                        }
                        i9++;
                    }
                }
            }
            if (this.f8137a.isEmpty()) {
                u2.i.r(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.f8137a.keySet());
                arrayList6.addAll(arrayList3);
                u2.i.r(arrayList6);
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                a aVar2 = (a) it5.next();
                this.f8137a.put(aVar2, new l(new Q4.d(1, this, aVar2)));
            }
            arrayList5.addAll(k(arrayList3));
            arrayList5.addAll(l());
            j();
        }
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            ((Runnable) it6.next()).run();
        }
        Boolean bool = (Boolean) this.f8142f.get();
        if (bool != null) {
            i(this.f8137a, bool.booleanValue());
        }
    }

    @Override // Z4.b
    public final synchronized B5.b b(p pVar) {
        m mVar = (m) this.f8139c.get(pVar);
        if (mVar != null) {
            return mVar;
        }
        return f8136h;
    }

    @Override // Z4.b
    public final synchronized B5.b c(p pVar) {
        AbstractC1404c.b(pVar, "Null interface requested.");
        return (B5.b) this.f8138b.get(pVar);
    }

    @Override // Z4.b
    public final n e(p pVar) {
        B5.b c3 = c(pVar);
        return c3 == null ? new n(n.f8160c, n.f8161d) : c3 instanceof n ? (n) c3 : new n(null, c3);
    }

    public final void i(HashMap hashMap, boolean z8) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            a aVar = (a) entry.getKey();
            B5.b bVar = (B5.b) entry.getValue();
            int i9 = aVar.f8129d;
            if (i9 == 1 || (i9 == 2 && z8)) {
                bVar.get();
            }
        }
        j jVar = this.f8141e;
        synchronized (jVar) {
            arrayDeque = jVar.f8153b;
            if (arrayDeque != null) {
                jVar.f8153b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                jVar.a((C1540a) it.next());
            }
        }
    }

    public final void j() {
        for (a aVar : this.f8137a.keySet()) {
            for (h hVar : aVar.f8128c) {
                boolean z8 = hVar.f8150b == 2;
                p pVar = hVar.f8149a;
                if (z8) {
                    HashMap hashMap = this.f8139c;
                    if (!hashMap.containsKey(pVar)) {
                        Set set = Collections.EMPTY_SET;
                        m mVar = new m();
                        mVar.f8159b = null;
                        mVar.f8158a = Collections.newSetFromMap(new ConcurrentHashMap());
                        mVar.f8158a.addAll(set);
                        hashMap.put(pVar, mVar);
                    }
                }
                HashMap hashMap2 = this.f8138b;
                if (hashMap2.containsKey(pVar)) {
                    continue;
                } else {
                    int i9 = hVar.f8150b;
                    if (i9 == 1) {
                        throw new i("Unsatisfied dependency for component " + aVar + ": " + pVar);
                    }
                    if (i9 != 2) {
                        hashMap2.put(pVar, new n(n.f8160c, n.f8161d));
                    }
                }
            }
        }
    }

    public final ArrayList k(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.f8130e == 0) {
                B5.b bVar = (B5.b) this.f8137a.get(aVar);
                for (p pVar : aVar.f8127b) {
                    HashMap hashMap = this.f8138b;
                    if (hashMap.containsKey(pVar)) {
                        arrayList2.add(new A6.l(29, (n) ((B5.b) hashMap.get(pVar)), bVar));
                    } else {
                        hashMap.put(pVar, bVar);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList l() {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f8137a.entrySet()) {
            a aVar = (a) entry.getKey();
            if (aVar.f8130e != 0) {
                B5.b bVar = (B5.b) entry.getValue();
                for (p pVar : aVar.f8127b) {
                    if (!hashMap.containsKey(pVar)) {
                        hashMap.put(pVar, new HashSet());
                    }
                    ((Set) hashMap.get(pVar)).add(bVar);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            Object key = entry2.getKey();
            HashMap hashMap2 = this.f8139c;
            if (hashMap2.containsKey(key)) {
                m mVar = (m) hashMap2.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new d(0, mVar, (B5.b) it.next()));
                }
            } else {
                p pVar2 = (p) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                m mVar2 = new m();
                mVar2.f8159b = null;
                mVar2.f8158a = Collections.newSetFromMap(new ConcurrentHashMap());
                mVar2.f8158a.addAll(set);
                hashMap2.put(pVar2, mVar2);
            }
        }
        return arrayList;
    }
}
