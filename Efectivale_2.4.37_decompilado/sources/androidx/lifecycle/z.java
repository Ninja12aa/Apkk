package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    private final Map f3850a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.f3850a.values().iterator();
        while (it.hasNext()) {
            ((w) it.next()).clear();
        }
        this.f3850a.clear();
    }

    public final w b(String str) {
        s5.h.f(str, "key");
        return (w) this.f3850a.get(str);
    }

    public final Set c() {
        return new HashSet(this.f3850a.keySet());
    }

    public final void d(String str, w wVar) {
        s5.h.f(str, "key");
        s5.h.f(wVar, "viewModel");
        w wVar2 = (w) this.f3850a.put(str, wVar);
        if (wVar2 != null) {
            wVar2.onCleared();
        }
    }
}
