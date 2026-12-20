package i3;

import aa.k;
import ha.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p3.l;
import u3.g0;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final List f29213a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private String f29214b;

    private final b b() {
        return f(g0.f34475t.c());
    }

    private final b c() {
        Object obj;
        Iterator it = this.f29213a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((b) obj).f()) {
                break;
            }
        }
        return (b) obj;
    }

    private final b e() {
        b b10 = b();
        return b10 == null ? c() : b10;
    }

    private final b f(String str) {
        String str2;
        j3.a e10 = g0.f34463h.e();
        if (e10 == null || (str2 = e10.getName()) == null) {
            str2 = this.f29214b;
        }
        Object obj = null;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return null;
        }
        Iterator it = this.f29213a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            b bVar = (b) next;
            if (q.n(str2, bVar.d(), true) && q.n(str, bVar.e(), true)) {
                obj = next;
                break;
            }
        }
        return (b) obj;
    }

    public final void a(b bVar) {
        k.f(bVar, "collection");
        this.f29213a.add(bVar);
    }

    public final c d(String str, float f10) {
        k.f(str, "imageName");
        b e10 = e();
        c b10 = e10 != null ? e10.b(str, f10) : null;
        return b10 != null ? b10 : g(g0.f34475t.e(), str, f10);
    }

    public final c g(l lVar, String str, float f10) {
        k.f(str, "imageName");
        if (lVar != null) {
            for (l lVar2 : lVar.h()) {
                b f11 = f(lVar2.j());
                c b10 = f11 != null ? f11.b(str, f10) : null;
                if (b10 != null) {
                    return b10;
                }
                c g10 = g(lVar2, str, f10);
                if (g10 != null) {
                    return g10;
                }
            }
        }
        return null;
    }

    public final void h(String str) {
        this.f29214b = str;
    }
}
