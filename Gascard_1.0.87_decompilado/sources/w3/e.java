package w3;

import O2.AbstractC0362u8;
import O2.F8;
import O3.C0423k;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import u.RunnableC1758s;
import u1.C1777l;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements b {

    /* renamed from: a0, reason: collision with root package name */
    public static final C0423k f13952a0 = new C0423k(1);

    /* renamed from: X, reason: collision with root package name */
    public final k f13957X;

    /* renamed from: Z, reason: collision with root package name */
    public final d f13959Z;

    /* renamed from: H, reason: collision with root package name */
    public final HashMap f13953H = new HashMap();

    /* renamed from: L, reason: collision with root package name */
    public final HashMap f13954L = new HashMap();

    /* renamed from: M, reason: collision with root package name */
    public final HashMap f13955M = new HashMap();

    /* renamed from: Q, reason: collision with root package name */
    public final HashSet f13956Q = new HashSet();

    /* renamed from: Y, reason: collision with root package name */
    public final AtomicReference f13958Y = new AtomicReference();

    public e(Executor executor, ArrayList arrayList, ArrayList arrayList2, d dVar) {
        k kVar = new k(executor);
        this.f13957X = kVar;
        this.f13959Z = dVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(C1870a.c(kVar, k.class, E3.c.class, E3.b.class));
        arrayList3.add(C1870a.c(this, e.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C1870a c1870a = (C1870a) it.next();
            if (c1870a != null) {
                arrayList3.add(c1870a);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((H3.a) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.f13959Z.a(componentRegistrar));
                        it3.remove();
                    }
                } catch (l e5) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e5);
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                Object[] array = ((C1870a) it4.next()).f13945b.toArray();
                int length = array.length;
                int i6 = 0;
                while (true) {
                    if (i6 < length) {
                        Object obj = array[i6];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f13956Q.contains(obj.toString())) {
                                it4.remove();
                                break;
                            }
                            this.f13956Q.add(obj.toString());
                        }
                        i6++;
                    }
                }
            }
            if (this.f13953H.isEmpty()) {
                AbstractC0362u8.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.f13953H.keySet());
                arrayList6.addAll(arrayList3);
                AbstractC0362u8.a(arrayList6);
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                C1870a c1870a2 = (C1870a) it5.next();
                this.f13953H.put(c1870a2, new m(new F3.c(this, 2, c1870a2)));
            }
            arrayList5.addAll(j(arrayList3));
            arrayList5.addAll(k());
            i();
        }
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            ((Runnable) it6.next()).run();
        }
        Boolean bool = (Boolean) this.f13958Y.get();
        if (bool != null) {
            b(this.f13953H, bool.booleanValue());
        }
    }

    public final void b(HashMap hashMap, boolean z3) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            C1870a c1870a = (C1870a) entry.getKey();
            H3.a aVar = (H3.a) entry.getValue();
            int i6 = c1870a.f13947d;
            if (i6 == 1 || (i6 == 2 && z3)) {
                aVar.get();
            }
        }
        k kVar = this.f13957X;
        synchronized (kVar) {
            try {
                arrayDeque = kVar.f13969b;
                if (arrayDeque != null) {
                    kVar.f13969b = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                kVar.a((E3.a) it.next());
            }
        }
    }

    @Override // w3.b
    public final synchronized H3.a c(r rVar) {
        n nVar = (n) this.f13955M.get(rVar);
        if (nVar != null) {
            return nVar;
        }
        return f13952a0;
    }

    @Override // w3.b
    public final synchronized H3.a g(r rVar) {
        F8.a("Null interface requested.", rVar);
        return (H3.a) this.f13954L.get(rVar);
    }

    public final void h(boolean z3) {
        HashMap hashMap;
        AtomicReference atomicReference = this.f13958Y;
        Boolean valueOf = Boolean.valueOf(z3);
        while (!atomicReference.compareAndSet(null, valueOf)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        synchronized (this) {
            hashMap = new HashMap(this.f13953H);
        }
        b(hashMap, z3);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [w3.p, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, w3.n] */
    public final void i() {
        for (C1870a c1870a : this.f13953H.keySet()) {
            for (h hVar : c1870a.f13946c) {
                if (hVar.f13966b == 2 && !this.f13955M.containsKey(hVar.f13965a)) {
                    HashMap hashMap = this.f13955M;
                    r rVar = hVar.f13965a;
                    Set set = Collections.EMPTY_SET;
                    ?? obj = new Object();
                    obj.f13975b = null;
                    obj.f13974a = Collections.newSetFromMap(new ConcurrentHashMap());
                    obj.f13974a.addAll(set);
                    hashMap.put(rVar, obj);
                } else if (this.f13954L.containsKey(hVar.f13965a)) {
                    continue;
                } else {
                    int i6 = hVar.f13966b;
                    if (i6 != 1) {
                        if (i6 != 2) {
                            HashMap hashMap2 = this.f13954L;
                            r rVar2 = hVar.f13965a;
                            C1777l c1777l = p.f13976c;
                            C0423k c0423k = p.f13977d;
                            ?? obj2 = new Object();
                            obj2.f13978a = c1777l;
                            obj2.f13979b = c0423k;
                            hashMap2.put(rVar2, obj2);
                        }
                    } else {
                        throw new RuntimeException("Unsatisfied dependency for component " + c1870a + ": " + hVar.f13965a);
                    }
                }
            }
        }
    }

    public final ArrayList j(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1870a c1870a = (C1870a) it.next();
            if (c1870a.f13948e == 0) {
                H3.a aVar = (H3.a) this.f13953H.get(c1870a);
                for (r rVar : c1870a.f13945b) {
                    HashMap hashMap = this.f13954L;
                    if (!hashMap.containsKey(rVar)) {
                        hashMap.put(rVar, aVar);
                    } else {
                        arrayList2.add(new RunnableC1758s((p) ((H3.a) hashMap.get(rVar)), 8, aVar));
                    }
                }
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, w3.n] */
    public final ArrayList k() {
        HashMap hashMap = this.f13955M;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : this.f13953H.entrySet()) {
            C1870a c1870a = (C1870a) entry.getKey();
            if (c1870a.f13948e != 0) {
                H3.a aVar = (H3.a) entry.getValue();
                for (r rVar : c1870a.f13945b) {
                    if (!hashMap2.containsKey(rVar)) {
                        hashMap2.put(rVar, new HashSet());
                    }
                    ((Set) hashMap2.get(rVar)).add(aVar);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (!hashMap.containsKey(entry2.getKey())) {
                r rVar2 = (r) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                ?? obj = new Object();
                obj.f13975b = null;
                obj.f13974a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.f13974a.addAll(set);
                hashMap.put(rVar2, obj);
            } else {
                n nVar = (n) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new RunnableC1758s(nVar, 9, (H3.a) it.next()));
                }
            }
        }
        return arrayList;
    }
}
