package com.google.firebase.components;

import android.util.Log;
import com.google.firebase.components.k;
import com.google.firebase.dynamicloading.ComponentLoader;
import com.google.firebase.events.Publisher;
import com.google.firebase.events.Subscriber;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class k extends com.google.firebase.components.a implements ComponentLoader {

    /* renamed from: h, reason: collision with root package name */
    private static final Provider f10326h = new Provider() { // from class: com.google.firebase.components.g
        @Override // com.google.firebase.inject.Provider
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final Map f10327a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f10328b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f10329c;

    /* renamed from: d, reason: collision with root package name */
    private final List f10330d;

    /* renamed from: e, reason: collision with root package name */
    private final r f10331e;

    /* renamed from: f, reason: collision with root package name */
    private final AtomicReference f10332f;

    /* renamed from: g, reason: collision with root package name */
    private final ComponentRegistrarProcessor f10333g;

    public static /* synthetic */ Object f(k kVar, d dVar) {
        kVar.getClass();
        return dVar.f().a(new b0(dVar, kVar));
    }

    public static b i(Executor executor) {
        return new b(executor);
    }

    private void j(List list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.f10330d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((Provider) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f10333g.a(componentRegistrar));
                        it.remove();
                    }
                } catch (s e6) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e6);
                }
            }
            if (this.f10327a.isEmpty()) {
                m.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f10327a.keySet());
                arrayList2.addAll(list);
                m.a(arrayList2);
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                final d dVar = (d) it2.next();
                this.f10327a.put(dVar, new t(new Provider() { // from class: com.google.firebase.components.h
                    @Override // com.google.firebase.inject.Provider
                    public final Object get() {
                        return k.f(k.this, dVar);
                    }
                }));
            }
            arrayList.addAll(p(list));
            arrayList.addAll(q());
            o();
        }
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((Runnable) obj).run();
        }
        n();
    }

    private void k(Map map, boolean z6) {
        for (Map.Entry entry : map.entrySet()) {
            d dVar = (d) entry.getKey();
            Provider provider = (Provider) entry.getValue();
            if (dVar.l() || (dVar.m() && z6)) {
                provider.get();
            }
        }
        this.f10331e.d();
    }

    private static List m(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    private void n() {
        Boolean bool = (Boolean) this.f10332f.get();
        if (bool != null) {
            k(this.f10327a, bool.booleanValue());
        }
    }

    private void o() {
        for (d dVar : this.f10327a.keySet()) {
            for (n nVar : dVar.e()) {
                if (nVar.g() && !this.f10329c.containsKey(nVar.c())) {
                    this.f10329c.put(nVar.c(), u.b(Collections.EMPTY_SET));
                } else if (this.f10328b.containsKey(nVar.c())) {
                    continue;
                } else if (!nVar.f()) {
                    if (!nVar.g()) {
                        this.f10328b.put(nVar.c(), z.e());
                    }
                } else {
                    throw new v(String.format("Unsatisfied dependency for component %s: %s", dVar, nVar.c()));
                }
            }
        }
    }

    private List p(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar.n()) {
                final Provider provider = (Provider) this.f10327a.get(dVar);
                for (Class cls : dVar.h()) {
                    if (!this.f10328b.containsKey(cls)) {
                        this.f10328b.put(cls, provider);
                    } else {
                        final z zVar = (z) ((Provider) this.f10328b.get(cls));
                        arrayList.add(new Runnable() { // from class: com.google.firebase.components.i
                            @Override // java.lang.Runnable
                            public final void run() {
                                z.this.g(provider);
                            }
                        });
                    }
                }
            }
        }
        return arrayList;
    }

    private List q() {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f10327a.entrySet()) {
            d dVar = (d) entry.getKey();
            if (!dVar.n()) {
                Provider provider = (Provider) entry.getValue();
                for (Class cls : dVar.h()) {
                    if (!hashMap.containsKey(cls)) {
                        hashMap.put(cls, new HashSet());
                    }
                    ((Set) hashMap.get(cls)).add(provider);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!this.f10329c.containsKey(entry2.getKey())) {
                this.f10329c.put((Class) entry2.getKey(), u.b((Collection) entry2.getValue()));
            } else {
                final u uVar = (u) this.f10329c.get(entry2.getKey());
                for (final Provider provider2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: com.google.firebase.components.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            u.this.a(provider2);
                        }
                    });
                }
            }
        }
        return arrayList;
    }

    @Override // com.google.firebase.components.a, com.google.firebase.components.ComponentContainer
    public /* bridge */ /* synthetic */ Object a(Class cls) {
        return super.a(cls);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public synchronized Provider b(Class cls) {
        a0.c(cls, "Null interface requested.");
        return (Provider) this.f10328b.get(cls);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public synchronized Provider c(Class cls) {
        u uVar = (u) this.f10329c.get(cls);
        if (uVar != null) {
            return uVar;
        }
        return f10326h;
    }

    @Override // com.google.firebase.components.a, com.google.firebase.components.ComponentContainer
    public /* bridge */ /* synthetic */ Set d(Class cls) {
        return super.d(cls);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public Deferred e(Class cls) {
        Provider b7 = b(cls);
        if (b7 == null) {
            return z.e();
        }
        if (b7 instanceof z) {
            return (z) b7;
        }
        return z.f(b7);
    }

    public void l(boolean z6) {
        HashMap hashMap;
        if (!r1.u.a(this.f10332f, null, Boolean.valueOf(z6))) {
            return;
        }
        synchronized (this) {
            hashMap = new HashMap(this.f10327a);
        }
        k(hashMap, z6);
    }

    private k(Executor executor, Iterable iterable, Collection collection, ComponentRegistrarProcessor componentRegistrarProcessor) {
        this.f10327a = new HashMap();
        this.f10328b = new HashMap();
        this.f10329c = new HashMap();
        this.f10332f = new AtomicReference();
        r rVar = new r(executor);
        this.f10331e = rVar;
        this.f10333g = componentRegistrarProcessor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(d.o(rVar, r.class, Subscriber.class, Publisher.class));
        arrayList.add(d.o(this, ComponentLoader.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar != null) {
                arrayList.add(dVar);
            }
        }
        this.f10330d = m(iterable);
        j(arrayList);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final Executor f10334a;

        /* renamed from: b, reason: collision with root package name */
        private final List f10335b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private final List f10336c = new ArrayList();

        /* renamed from: d, reason: collision with root package name */
        private ComponentRegistrarProcessor f10337d = ComponentRegistrarProcessor.f10293a;

        b(Executor executor) {
            this.f10334a = executor;
        }

        public b b(d dVar) {
            this.f10336c.add(dVar);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.f10335b.add(new Provider() { // from class: com.google.firebase.components.l
                @Override // com.google.firebase.inject.Provider
                public final Object get() {
                    return k.b.a(ComponentRegistrar.this);
                }
            });
            return this;
        }

        public b d(Collection collection) {
            this.f10335b.addAll(collection);
            return this;
        }

        public k e() {
            return new k(this.f10334a, this.f10335b, this.f10336c, this.f10337d);
        }

        public b f(ComponentRegistrarProcessor componentRegistrarProcessor) {
            this.f10337d = componentRegistrarProcessor;
            return this;
        }

        public static /* synthetic */ ComponentRegistrar a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
