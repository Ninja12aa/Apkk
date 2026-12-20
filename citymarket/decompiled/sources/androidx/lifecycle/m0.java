package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class m0 {

    /* renamed from: a, reason: collision with root package name */
    private final Map f3928a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.f3928a.values().iterator();
        while (it.hasNext()) {
            ((i0) it.next()).clear();
        }
        this.f3928a.clear();
    }

    public final i0 b(String str) {
        aa.k.f(str, "key");
        return (i0) this.f3928a.get(str);
    }

    public final Set c() {
        return new HashSet(this.f3928a.keySet());
    }

    public final void d(String str, i0 i0Var) {
        aa.k.f(str, "key");
        aa.k.f(i0Var, "viewModel");
        i0 i0Var2 = (i0) this.f3928a.put(str, i0Var);
        if (i0Var2 != null) {
            i0Var2.onCleared();
        }
    }
}
