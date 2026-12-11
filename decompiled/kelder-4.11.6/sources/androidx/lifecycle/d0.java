package androidx.lifecycle;

import java.io.Closeable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f6176a = new LinkedHashMap();

    public final void a() {
        for (Y y6 : this.f6176a.values()) {
            y6.f6163c = true;
            HashMap hashMap = y6.f6161a;
            if (hashMap != null) {
                synchronized (hashMap) {
                    try {
                        Iterator it = y6.f6161a.values().iterator();
                        while (it.hasNext()) {
                            Y.a(it.next());
                        }
                    } finally {
                    }
                }
            }
            LinkedHashSet linkedHashSet = y6.f6162b;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    try {
                        Iterator it2 = y6.f6162b.iterator();
                        while (it2.hasNext()) {
                            Y.a((Closeable) it2.next());
                        }
                    } finally {
                    }
                }
                y6.f6162b.clear();
            }
            y6.b();
        }
        this.f6176a.clear();
    }
}
