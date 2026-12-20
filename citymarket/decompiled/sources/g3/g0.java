package g3;

import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.controls.b1;
import com.genexus.android.core.externalobjects.FileBaseAPI;
import com.genexus.android.core.externalobjects.PropertiesTypeAPI;
import com.google.android.gms.actions.SearchIntents;
import com.google.common.net.HttpHeaders;
import e3.x0;
import g3.q;
import java.util.AbstractList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import y3.p0;

/* loaded from: classes.dex */
public class g0 implements q, e0, d0 {

    /* renamed from: a, reason: collision with root package name */
    private final q f28030a;

    /* renamed from: b, reason: collision with root package name */
    private final String f28031b;

    /* renamed from: c, reason: collision with root package name */
    private final List f28032c;

    public g0(q qVar, String str, List list) {
        this.f28030a = qVar;
        this.f28031b = str;
        this.f28032c = list;
    }

    private static q.b a(c0 c0Var, q.b bVar, String str, List list) {
        q.b d10 = d(bVar.f(), q.a.BC, str, list);
        return d10 != null ? d10 : x2.o.a(c0Var.g().c(), bVar, str, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v27, types: [java.lang.String] */
    private static q.b b(c0 c0Var, r3.a aVar, String str, r3.g gVar, List list, String str2) {
        Object obj;
        AbstractList abstractList;
        r3.b bVar;
        q.b bVar2 = q.b.f28082e;
        Object obj2 = null;
        boolean z10 = true;
        if (!"Item".equalsIgnoreCase(str) || list.size() != 1) {
            if ("Add".equalsIgnoreCase(str) && list.size() >= 1) {
                q.b a10 = u.a((q.b) list.get(0), aVar.s());
                if (a10 == null) {
                    throw new IllegalArgumentException(String.format("Type mismatch! Trying to add item of type '%s' to collection of '%s'. Types differ and no implicit conversion is available.", ((q.b) list.get(0)).o(), aVar.s()));
                }
                int h10 = list.size() >= 2 ? ((q.b) list.get(1)).h() : 0;
                if (h10 == 0) {
                    h10 = aVar.size() + 1;
                }
                if (aVar instanceof r3.f) {
                    r3.b f10 = a10.f();
                    abstractList = (r3.f) aVar;
                    bVar = f10;
                    if (gVar != null) {
                        f10.F(gVar);
                        bVar = f10;
                    }
                } else {
                    abstractList = (r3.l) aVar;
                    bVar = v.h(a10, null).toString();
                }
                abstractList.add(h10 - 1, bVar);
            } else if (PropertiesTypeAPI.METHOD_REMOVE.equalsIgnoreCase(str) && list.size() == 1) {
                int h11 = ((q.b) list.get(0)).h() - 1;
                if (aVar.size() >= h11 && h11 >= 0) {
                    aVar.remove(h11);
                } else if (str2 != null) {
                    u3.g0.f34465j.c(String.format("Cannot remove item at index '%d' in '%s'", Integer.valueOf(h11), str2));
                }
            } else if (PropertiesTypeAPI.METHOD_CLEAR.equalsIgnoreCase(str)) {
                aVar.clear();
            } else if (PropertiesTypeAPI.METHOD_TO_JSON.equalsIgnoreCase(str)) {
                bVar2 = q.b.G(aVar.t((short) 3).toString());
            } else if (PropertiesTypeAPI.METHOD_FROM_JSON.equalsIgnoreCase(str) && list.size() >= 1) {
                aVar.m(u3.g0.f34472q.d(((q.b) list.get(0)).l()), (short) 3);
                if ((aVar instanceof r3.f) && gVar != null) {
                    ((r3.f) aVar).I(gVar);
                }
            } else {
                if (!"IndexOf".equalsIgnoreCase(str) || list.size() != 1) {
                    throw new IllegalArgumentException(String.format("Unexpected collection method: '%s'", str));
                }
                q.b a11 = u.a((q.b) list.get(0), aVar.s());
                if (a11 == null) {
                    throw new IllegalArgumentException(String.format("Type mismatch! Trying to get index of item of type '%s' to collection of '%s'. Types differ and no implicit conversion is available.", ((q.b) list.get(0)).o(), aVar.s()));
                }
                if (aVar instanceof r3.f) {
                    obj = a11.f();
                } else {
                    obj = v.h(a11, null).toString();
                    aVar = (r3.l) aVar;
                }
                bVar2 = q.b.E(aVar.indexOf(obj) + 1);
            }
            if (z10 && str2 != null) {
                c0Var.e(str2);
            }
            return bVar2;
        }
        int h12 = ((q.b) list.get(0)).h() - 1;
        if (h12 < 0 || h12 >= aVar.size()) {
            u3.g0.f34465j.c(String.format("Position '%s' is outside collection bounds at '%s', returning empty item", Integer.valueOf(h12), c0Var));
        } else {
            obj2 = aVar.get(h12);
        }
        bVar2 = v.b(aVar, obj2);
        z10 = false;
        if (z10) {
            c0Var.e(str2);
        }
        return bVar2;
    }

    private static q.b c(q.b bVar, String str, List list) {
        if ("Convert".equalsIgnoreCase(str) && list.size() == 1) {
            return (q.b) list.get(0);
        }
        if (!"Elements".equalsIgnoreCase(str) || !list.isEmpty()) {
            return ("EnumerationDescription".equalsIgnoreCase(str) && list.size() == 1) ? q.b.G(u3.g0.f34456a.getDefinition().l(bVar.l()).N0(((q.b) list.get(0)).l()).a()) : q.b.f28082e;
        }
        e3.v l10 = u3.g0.f34456a.getDefinition().l(bVar.l());
        r3.l lVar = new r3.l(l10.e());
        Iterator it = l10.m0().iterator();
        while (it.hasNext()) {
            lVar.add(((e3.x) it.next()).b());
        }
        return q.b.u(lVar);
    }

    private static q.b d(r3.b bVar, q.a aVar, String str, List list) {
        if (PropertiesTypeAPI.METHOD_TO_JSON.equalsIgnoreCase(str)) {
            return q.b.G(bVar.u0((short) 3).toString());
        }
        if (!PropertiesTypeAPI.METHOD_FROM_JSON.equalsIgnoreCase(str) || list.size() < 1) {
            return null;
        }
        r3.b f10 = r3.d.f(bVar.getDefinition());
        f10.initialize();
        t3.b c10 = u3.g0.f34472q.c(((q.b) list.get(0)).l());
        if (c10 != null) {
            f10.q(c10, (short) 3);
        }
        return new q.b(aVar, f10);
    }

    private static q.b e(q.b bVar, String str, List list) {
        return ("EnumerationDescription".equalsIgnoreCase(str) && list.isEmpty()) ? q.b.G(((e3.v) bVar.m().e()).N0(bVar.l()).a()) : q.b.f28082e;
    }

    private static q.b f(String str, String str2, List list) {
        if (!"JsonLink".equalsIgnoreCase(str2)) {
            throw new IllegalArgumentException(String.format("Unexpected method for link: '%s'", str2));
        }
        boolean z10 = f3.e.b(str) == 7;
        boolean z11 = f3.e.b(str) == 8;
        if (!z10 && !z11) {
            throw new IllegalArgumentException("Unexpected type for link");
        }
        String g10 = l3.i.g(str);
        t3.a b10 = u3.g0.f34472q.b();
        b10.F0(z11 ? SearchIntents.EXTRA_QUERY : "dp");
        b10.F0(g10);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b10.F0(v.h((q.b) it.next(), null).toString());
        }
        return q.b.G(b10.toString());
    }

    private static q.b g(q.b bVar, String str, List list) {
        q.b d10 = d(bVar.f(), q.a.SDT, str, list);
        if (d10 != null) {
            return d10;
        }
        throw new IllegalArgumentException(String.format("Unexpected SDT method: '%s'", str));
    }

    private static q.b h(x0 x0Var, String str, List list) {
        int i10 = 0;
        if (!FileBaseAPI.METHOD_CREATE.equalsIgnoreCase(str) && !HttpHeaders.LINK.equalsIgnoreCase(str)) {
            throw new IllegalArgumentException(String.format("Unexpected PANEL method: '%s'", str));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sd:");
        sb2.append(x0Var.getName());
        sb2.append("?");
        int size = list.size();
        while (i10 < size) {
            String g10 = t.g((q.b) list.get(i10));
            if (!HttpHeaders.LINK.equalsIgnoreCase(str)) {
                g10 = u3.g0.f34461f.x(g10);
            }
            sb2.append(g10);
            i10++;
            if (i10 < size) {
                sb2.append(',');
            }
        }
        return q.b.G(sb2.toString());
    }

    private static boolean i(String str) {
        return "EnumerationDescription".equalsIgnoreCase(str);
    }

    @Override // g3.q
    public void C(HashMap hashMap) {
        this.f28030a.C(hashMap);
        Iterator it = this.f28032c.iterator();
        while (it.hasNext()) {
            ((q) it.next()).C(hashMap);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    @Override // g3.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q.b J(c0 c0Var) {
        r3.g gVar;
        q qVar;
        String str;
        String name;
        q.b h10 = c0Var.h(this.f28030a);
        if (h10.q()) {
            return h10;
        }
        List b10 = u.b(this.f28032c, c0Var);
        if (!b10.isEmpty()) {
            q.b bVar = (q.b) b10.get(b10.size() - 1);
            if (bVar.q()) {
                return bVar;
            }
        }
        if (h10.o() == q.a.COLLECTION) {
            r3.a c10 = h10.c();
            if (c10 instanceof r3.f) {
                r3.b b11 = c0Var.g().b();
                m0 m0Var = (m0) n5.d.a(m0.class, this.f28030a);
                if (m0Var != null) {
                    gVar = r3.g.a(b11, m0Var.getName(), (r3.f) c10);
                    qVar = this.f28030a;
                    if (!(qVar instanceof b0)) {
                        name = ((b0) qVar).v();
                    } else {
                        if (!(qVar instanceof l0)) {
                            str = null;
                            return b(c0Var, c10, this.f28031b, gVar, b10, str);
                        }
                        name = ((l0) qVar).getName();
                    }
                    str = name;
                    return b(c0Var, c10, this.f28031b, gVar, b10, str);
                }
            }
            gVar = null;
            qVar = this.f28030a;
            if (!(qVar instanceof b0)) {
            }
            str = name;
            return b(c0Var, c10, this.f28031b, gVar, b10, str);
        }
        if (h10.o() == q.a.SDT) {
            return g(h10, this.f28031b, b10);
        }
        if (h10.o() == q.a.DOMAIN) {
            return c(h10, this.f28031b, b10);
        }
        if (h10.m() != null && h10.m().W() && i(this.f28031b)) {
            return e(h10, this.f28031b, b10);
        }
        if (h10.o() == q.a.BC) {
            return a(c0Var, h10, this.f28031b, b10);
        }
        if (h10.o() == q.a.PANEL) {
            return h((x0) h10.p(), this.f28031b, b10);
        }
        if (h10.o() == q.a.SUPER_APP_API) {
            android.support.v4.media.session.b.a(h10.p());
            throw new IllegalArgumentException(String.format("Super App api method '%s' not found", this.f28031b));
        }
        if (h10.o() != q.a.EXTERNAL_OBJECT) {
            return h10.o() == q.a.OBJECT_LINK ? f(h10.l(), this.f28031b, b10) : h10.o() == q.a.CONTROL ? com.genexus.android.layout.c.d(c0Var.g(), (b1) h10.p(), this.f28031b, b10) : ("ToString".equalsIgnoreCase(this.f28031b) && (h10.o().c() || h10.o().b())) ? q.b.G(t.f(h10)) : ("ToFormattedString".equalsIgnoreCase(this.f28031b) && b10.isEmpty()) ? q.b.G(t.e(h10)) : (h10.m() == null || !f3.c.g(h10.m().Q0().c())) ? h0.a(h10, this.f28031b, b10, this.f28030a instanceof j0) : p0.i(ActivityHelper.j(), h10, this.f28031b, b10);
        }
        com.genexus.android.core.externalapi.h hVar = (com.genexus.android.core.externalapi.h) h10.p();
        if (hVar.getAction() == null) {
            hVar.setAction(c0Var.getAction());
        }
        return hVar.execute(this, c0Var, this.f28031b, v.i(b10));
    }

    @Override // g3.q
    public boolean U0() {
        if (this.f28030a.U0()) {
            return true;
        }
        Iterator it = this.f28032c.iterator();
        while (it.hasNext()) {
            if (((q) it.next()).U0()) {
                return true;
            }
        }
        return false;
    }

    @Override // g3.d0
    public String getMethod() {
        return this.f28031b;
    }

    public String toString() {
        String obj = this.f28032c.toString();
        return String.format("%s.%s(%s)", this.f28030a, this.f28031b, obj.substring(1, obj.length() - 1));
    }

    @Override // g3.e0, g3.d0
    public q u() {
        return this.f28030a;
    }

    public g0(t3.b bVar) {
        this.f28030a = s.b(bVar.c("target"));
        this.f28031b = bVar.getString("@methName");
        this.f28032c = s.d(bVar);
    }
}
