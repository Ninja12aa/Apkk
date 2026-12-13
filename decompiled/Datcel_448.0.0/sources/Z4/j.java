package Z4;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import y5.C1540a;

/* loaded from: classes.dex */
public final class j implements y5.c, y5.b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f8152a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayDeque f8153b;

    /* renamed from: c, reason: collision with root package name */
    public final a5.l f8154c;

    public j() {
        a5.l lVar = a5.l.f8457a;
        this.f8152a = new HashMap();
        this.f8153b = new ArrayDeque();
        this.f8154c = lVar;
    }

    @Override // y5.b
    public final void a(C1540a c1540a) {
        Set<Map.Entry> entrySet;
        c1540a.getClass();
        synchronized (this) {
            try {
                ArrayDeque arrayDeque = this.f8153b;
                if (arrayDeque != null) {
                    arrayDeque.add(c1540a);
                    return;
                }
                synchronized (this) {
                    try {
                        Map map = (Map) this.f8152a.get(Q4.b.class);
                        entrySet = map == null ? Collections.EMPTY_SET : map.entrySet();
                    } finally {
                    }
                }
                for (Map.Entry entry : entrySet) {
                    ((Executor) entry.getValue()).execute(new A6.m(entry, c1540a));
                }
            } finally {
            }
        }
    }

    public final void b(J5.r rVar) {
        a5.l lVar = this.f8154c;
        synchronized (this) {
            try {
                lVar.getClass();
                if (!this.f8152a.containsKey(Q4.b.class)) {
                    this.f8152a.put(Q4.b.class, new ConcurrentHashMap());
                }
                ((ConcurrentHashMap) this.f8152a.get(Q4.b.class)).put(rVar, lVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void c(J5.r rVar) {
        rVar.getClass();
        if (this.f8152a.containsKey(Q4.b.class)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f8152a.get(Q4.b.class);
            concurrentHashMap.remove(rVar);
            if (concurrentHashMap.isEmpty()) {
                this.f8152a.remove(Q4.b.class);
            }
        }
    }
}
