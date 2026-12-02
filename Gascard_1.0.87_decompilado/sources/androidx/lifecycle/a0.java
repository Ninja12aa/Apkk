package androidx.lifecycle;

import java.io.Closeable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f6037a = new LinkedHashMap();

    public final void a() {
        for (V v6 : this.f6037a.values()) {
            v6.f6031c = true;
            HashMap hashMap = v6.f6029a;
            if (hashMap != null) {
                synchronized (hashMap) {
                    try {
                        Iterator it = v6.f6029a.values().iterator();
                        while (it.hasNext()) {
                            V.a(it.next());
                        }
                    } finally {
                    }
                }
            }
            LinkedHashSet linkedHashSet = v6.f6030b;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    try {
                        Iterator it2 = v6.f6030b.iterator();
                        while (it2.hasNext()) {
                            V.a((Closeable) it2.next());
                        }
                    } finally {
                    }
                }
                v6.f6030b.clear();
            }
            v6.b();
        }
        this.f6037a.clear();
    }
}
