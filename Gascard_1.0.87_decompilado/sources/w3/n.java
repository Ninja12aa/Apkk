package w3;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n implements H3.a {

    /* renamed from: a, reason: collision with root package name */
    public volatile Set f13974a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Set f13975b;

    /* JADX WARN: Code restructure failed: missing block: B:25:0x003a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003f, code lost:
    
        throw r0;
     */
    @Override // H3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get() {
        if (this.f13975b == null) {
            synchronized (this) {
                try {
                    if (this.f13975b == null) {
                        this.f13975b = Collections.newSetFromMap(new ConcurrentHashMap());
                        synchronized (this) {
                            Iterator it = this.f13974a.iterator();
                            while (it.hasNext()) {
                                this.f13975b.add(((H3.a) it.next()).get());
                            }
                            this.f13974a = null;
                        }
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.f13975b);
    }
}
