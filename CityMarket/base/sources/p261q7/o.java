package p261q7;

import N7.b;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: LazySet.java */
/* JADX INFO: loaded from: classes.dex */
public class o<T> implements b<Set<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Set<T> f35252b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Set<b<T>> f35251a = Collections.newSetFromMap(new ConcurrentHashMap());

    public o(Collection<b<T>> collection) {
        this.f35251a.addAll(collection);
    }

    @Override // N7.b
    public final Object get() {
        if (this.f35252b == null) {
            synchronized (this) {
                try {
                    if (this.f35252b == null) {
                        this.f35252b = Collections.newSetFromMap(new ConcurrentHashMap());
                        synchronized (this) {
                            try {
                                Iterator<b<T>> it = this.f35251a.iterator();
                                while (it.hasNext()) {
                                    this.f35252b.add(it.next().get());
                                }
                                this.f35251a = null;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Collections.unmodifiableSet(this.f35252b);
    }
}
