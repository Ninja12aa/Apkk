package x4;

import e3.b0;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.TreeMap;
import u3.g0;

/* loaded from: classes.dex */
public class b implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final String f36084a;

    /* renamed from: c, reason: collision with root package name */
    private int f36086c = 0;

    /* renamed from: b, reason: collision with root package name */
    private final TreeMap f36085b = new TreeMap(String.CASE_INSENSITIVE_ORDER);

    public b(String str) {
        this.f36084a = str;
    }

    private static int d() {
        String d10;
        if (g0.f34456a.get() == null || (d10 = g0.f34456a.get().d()) == null) {
            return 0;
        }
        return (d10 + g0.f34456a.get().e()).hashCode();
    }

    public void a(b0 b0Var) {
        k kVar = new k(b0Var);
        this.f36085b.put(kVar.getName(), kVar);
    }

    public k b(String str) {
        return (k) this.f36085b.get(str);
    }

    public Collection c() {
        return this.f36085b.values();
    }

    int e() {
        if (this.f36086c == 0) {
            int d10 = d() ^ 8;
            Iterator it = c().iterator();
            while (it.hasNext()) {
                d10 ^= ((k) it.next()).h();
            }
            this.f36086c = Math.abs(d10);
        }
        return this.f36086c;
    }

    public String getName() {
        return this.f36084a;
    }
}
