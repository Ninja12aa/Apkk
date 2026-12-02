package w3;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import t3.C1720b;
import u1.RunnableC1772g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k implements E3.c, E3.b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f13968a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public ArrayDeque f13969b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public final Executor f13970c;

    public k(Executor executor) {
        this.f13970c = executor;
    }

    @Override // E3.b
    public final void a(E3.a aVar) {
        Set<Map.Entry> entrySet;
        aVar.getClass();
        synchronized (this) {
            try {
                ArrayDeque arrayDeque = this.f13969b;
                if (arrayDeque != null) {
                    arrayDeque.add(aVar);
                    return;
                }
                synchronized (this) {
                    try {
                        Map map = (Map) this.f13968a.get(C1720b.class);
                        if (map == null) {
                            entrySet = Collections.EMPTY_SET;
                        } else {
                            entrySet = map.entrySet();
                        }
                    } finally {
                    }
                }
                for (Map.Entry entry : entrySet) {
                    ((Executor) entry.getValue()).execute(new RunnableC1772g(entry, aVar));
                }
            } finally {
            }
        }
    }

    public final void b(O3.p pVar) {
        Executor executor = this.f13970c;
        synchronized (this) {
            try {
                executor.getClass();
                if (!this.f13968a.containsKey(C1720b.class)) {
                    this.f13968a.put(C1720b.class, new ConcurrentHashMap());
                }
                ((ConcurrentHashMap) this.f13968a.get(C1720b.class)).put(pVar, executor);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void c(O3.p pVar) {
        pVar.getClass();
        if (!this.f13968a.containsKey(C1720b.class)) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f13968a.get(C1720b.class);
        concurrentHashMap.remove(pVar);
        if (concurrentHashMap.isEmpty()) {
            this.f13968a.remove(C1720b.class);
        }
    }
}
