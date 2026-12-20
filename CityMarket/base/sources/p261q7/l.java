package p261q7;

import K7.a;
import K7.b;
import K7.c;
import K7.d;
import com.google.firebase.crashlytics.internal.common.A;
import com.google.firebase.messaging.C2474m;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: EventBus.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f35245a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayDeque f35246b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f35247c;

    public l(Executor executor) {
        this.f35247c = executor;
    }

    @Override // K7.c
    public final void a(a<?> aVar) {
        Set<Map.Entry> setEmptySet;
        aVar.getClass();
        synchronized (this) {
            try {
                ArrayDeque arrayDeque = this.f35246b;
                if (arrayDeque != null) {
                    arrayDeque.add(aVar);
                    return;
                }
                synchronized (this) {
                    try {
                        Map map = (Map) this.f35245a.get(aVar.f4227a);
                        setEmptySet = map == null ? Collections.emptySet() : map.entrySet();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                for (Map.Entry entry : setEmptySet) {
                    ((Executor) entry.getValue()).execute(new A(13, entry, aVar));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // K7.d
    public final void b(C2474m c2474m) {
        c(this.f35247c, c2474m);
    }

    @Override // K7.d
    public final synchronized void c(Executor executor, b bVar) {
        try {
            bVar.getClass();
            executor.getClass();
            if (!this.f35245a.containsKey(p183l7.b.class)) {
                this.f35245a.put(p183l7.b.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f35245a.get(p183l7.b.class)).put(bVar, executor);
        } catch (Throwable th) {
            throw th;
        }
    }
}
