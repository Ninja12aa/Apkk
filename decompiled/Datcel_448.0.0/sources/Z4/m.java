package Z4;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class m implements B5.b {

    /* renamed from: a, reason: collision with root package name */
    public volatile Set f8158a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Set f8159b;

    /* JADX WARN: Code restructure failed: missing block: B:25:0x003a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003f, code lost:
    
        throw r0;
     */
    @Override // B5.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get() {
        if (this.f8159b == null) {
            synchronized (this) {
                try {
                    if (this.f8159b == null) {
                        this.f8159b = Collections.newSetFromMap(new ConcurrentHashMap());
                        synchronized (this) {
                            Iterator it = this.f8158a.iterator();
                            while (it.hasNext()) {
                                this.f8159b.add(((B5.b) it.next()).get());
                            }
                            this.f8158a = null;
                        }
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.f8159b);
    }
}
