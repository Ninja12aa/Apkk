package r3;

import aa.x;
import android.util.Pair;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import e3.j0;
import e3.t0;
import g3.q;
import ha.q;
import ha.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o9.o;
import o9.w;
import r3.b;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    private final i f33381a;

    /* renamed from: b, reason: collision with root package name */
    private final h f33382b;

    /* renamed from: c, reason: collision with root package name */
    private final List f33383c;

    public c(i iVar, g gVar) {
        List l10;
        aa.k.f(iVar, "entityValues");
        aa.k.f(gVar, "initialParentInfo");
        this.f33381a = iVar;
        this.f33382b = new h(this);
        l10 = o.l(gVar);
        this.f33383c = l10;
    }

    private final boolean d(String str) {
        return str != null && (q.n(str, "gx_md5_hash", true) || q.n(str, "gxdynprop", true) || q.n(str, "gxdyncall", true) || v.h(str, "Gxprops_"));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Pair f(String str, boolean z10) {
        boolean G;
        String x10;
        String x11;
        String x12;
        Object obj;
        String c10 = e3.i.c(str);
        String[] c11 = g0.f34473r.c(c10, '.');
        String str2 = c11[0];
        aa.k.e(str2, "rootProperty");
        e3.h N = N(str2);
        j0 p12 = this.f33381a.getLevel().p1(str2);
        if (N == null && p12 == null) {
            if (z10) {
                Iterator it = this.f33383c.iterator();
                while (it.hasNext()) {
                    b c12 = ((g) it.next()).c();
                    if (c12 instanceof c) {
                        aa.k.e(c10, "propertyName");
                        Pair f10 = ((c) c12).f(c10, true);
                        if (f10 != null) {
                            return f10;
                        }
                    }
                }
            }
            return null;
        }
        if (c11.length == 1) {
            return new Pair(this, c10);
        }
        Object O0 = this.f33381a.O0(c11[0]);
        if (O0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(Arrays.copyOf(c11, c11.length)).subList(1, c11.length));
        if (!(O0 instanceof c)) {
            if (!(O0 instanceof f)) {
                return null;
            }
            Object obj2 = arrayList.get(0);
            aa.k.e(obj2, "rest[0]");
            String str3 = (String) obj2;
            arrayList.remove(0);
            if (q.n(str3, "CurrentItem", true)) {
                obj = ((f) O0).q();
            } else {
                String i10 = v.i(str3);
                aa.k.e(i10, "toLowerCase(itemSelector)");
                String i11 = v.i("Item");
                aa.k.e(i11, "toLowerCase(BaseCollection.METHOD_GET_ITEM)");
                G = r.G(i10, i11, false, 2, null);
                if (G) {
                    String i12 = v.i(str3);
                    aa.k.e(i12, "toLowerCase(itemSelector)");
                    String i13 = v.i("Item");
                    aa.k.e(i13, "toLowerCase(BaseCollection.METHOD_GET_ITEM)");
                    x10 = q.x(i12, i13, "", false, 4, null);
                    x11 = q.x(x10, "(", "", false, 4, null);
                    x12 = q.x(x11, ")", "", false, 4, null);
                    int t10 = g0.f34473r.t(x12, 0) - 1;
                    if (t10 >= 0) {
                        f fVar = (f) O0;
                        if (t10 < fVar.size()) {
                            obj = fVar.get(t10);
                        }
                    }
                }
                O0 = null;
                if (!(O0 instanceof c)) {
                    g0.f34465j.d("Could not get collection item with selector '" + str3 + "'.");
                    return null;
                }
            }
            O0 = (b) obj;
            if (!(O0 instanceof c)) {
            }
        }
        String B = g0.f34473r.B(arrayList, ".");
        aa.k.e(B, "Strings.join(rest, Strings.DOT)");
        return ((c) O0).f(B, false);
    }

    private final boolean h(String str, Object obj, e3.h hVar) {
        return (hVar.d() && (obj instanceof a)) ? ((a) obj).isEmpty() : obj instanceof f ? ((f) obj).isEmpty() : obj instanceof c ? ((c) obj).isEmpty() : !c(str);
    }

    @Override // r3.b
    public boolean B(String str) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        Boolean F0 = this.f33381a.F0(str);
        aa.k.e(F0, "entityValues.isDirtyByChange(name)");
        return F0.booleanValue();
    }

    @Override // r3.b
    public g D() {
        return (g) w.C(this.f33383c);
    }

    @Override // r3.b
    public void F(g gVar) {
        aa.k.f(gVar, "parentInfo");
        this.f33383c.remove(gVar);
        this.f33383c.add(0, gVar);
    }

    @Override // r3.b
    public void K(String str, f fVar) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        aa.k.f(fVar, FirebaseAnalytics.Param.LEVEL);
        this.f33381a.K(str, fVar);
    }

    @Override // r3.b
    public e3.h N(String str) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return this.f33381a.N(str);
    }

    @Override // r3.b
    public void O(boolean z10) {
        this.f33381a.O(z10);
    }

    @Override // r3.b
    public Iterable P() {
        Iterable P = this.f33381a.P();
        aa.k.e(P, "entityValues.propertyNames");
        return P;
    }

    @Override // r3.b
    public boolean Q(String str, Object obj) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        aa.k.f(obj, "value");
        Object e10 = this.f33382b.e(str, obj);
        if (e10 == null) {
            return false;
        }
        Object N0 = this.f33381a.N0(str);
        if (this.f33381a.P0(str, e10)) {
            if (N0 == null || !aa.k.a(N0, e10)) {
                this.f33381a.K0(str);
            }
            this.f33381a.L0(str);
        }
        return true;
    }

    @Override // r3.b
    public boolean R(String str) {
        return e0(str, false);
    }

    @Override // r3.b
    public boolean S() {
        return this.f33381a.S();
    }

    @Override // r3.b
    public Object T(String str) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return this.f33381a.T(str);
    }

    @Override // r3.b
    public void X() {
        this.f33381a.X();
    }

    @Override // r3.b
    public void Z(List list) {
        aa.k.f(list, "value");
        this.f33381a.Z(list);
    }

    @Override // b2.h
    public Object a(String str) {
        Object O0;
        if (str == null) {
            return null;
        }
        if (d(str)) {
            return this.f33381a.N0(str);
        }
        Pair f10 = f(str, true);
        if (f10 != null && (O0 = ((c) f10.first).f33381a.O0((String) f10.second)) != null) {
            return O0;
        }
        Object N0 = this.f33381a.N0(str);
        if (N0 != null) {
            return N0;
        }
        for (j0 j0Var : this.f33381a.getLevel().f27143t) {
            if (q.n(j0Var.getName(), str, true) && !j0Var.d()) {
                b h10 = d.h(this.f33381a.getDefinition(), j0Var, g.f(this, j0Var.getName()));
                aa.k.e(h10, "newEntity(entityValues.d…mberOf(this, level.name))");
                String name = j0Var.getName();
                aa.k.e(name, "level.name");
                b(name, h10);
                return h10;
            }
        }
        u3.q qVar = g0.f34465j;
        x xVar = x.f550a;
        String format = String.format("Entity.getProperty(%s) failed.", Arrays.copyOf(new Object[]{str}, 1));
        aa.k.e(format, "format(format, *args)");
        qVar.d(format);
        return null;
    }

    @Override // b2.h
    public boolean b(String str, Object obj) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        if (d(str)) {
            return this.f33381a.P0(str, obj);
        }
        Pair f10 = f(str, true);
        if (f10 == null) {
            this.f33381a.P0(str, obj);
            if (!x2.b.B(str)) {
                u3.q qVar = g0.f34465j;
                x xVar = x.f550a;
                String format = String.format("Entity.setProperty(%s, %s) failed.", Arrays.copyOf(new Object[]{str, obj}, 2));
                aa.k.e(format, "format(format, *args)");
                qVar.d(format);
            }
            return false;
        }
        c cVar = (c) f10.first;
        String str2 = (String) f10.second;
        if ((obj instanceof Iterable) && this.f33381a.getLevel().p1(str2) != null) {
            f fVar = new f((Iterable) obj, (t0) null);
            fVar.H(q.a.SDT);
            aa.k.e(str2, "innerName");
            K(str2, fVar);
            return true;
        }
        Object e10 = cVar.f33382b.e(str2, obj);
        if (e10 != null) {
            obj = e10;
        }
        Object N0 = cVar.f33381a.N0(str2);
        boolean P0 = cVar.f33381a.P0(str2, obj);
        if (P0) {
            if (N0 == null || !aa.k.a(N0, obj)) {
                this.f33381a.V0(str, N0, obj);
                cVar.f33381a.K0(str2);
            }
            cVar.f33381a.L0(str2);
        }
        return P0;
    }

    @Override // r3.b
    public Iterable b0() {
        Iterable b02 = this.f33381a.b0();
        aa.k.e(b02, "entityValues.propertyValues");
        return b02;
    }

    public boolean c(String str) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        Boolean G0 = this.f33381a.G0(str);
        aa.k.e(G0, "entityValues.isDirtyBySet(name)");
        return G0.booleanValue();
    }

    public int e(String str, int i10) {
        String str2 = (String) a(str);
        if (str2 == null) {
            return i10;
        }
        try {
            return Integer.parseInt(str2);
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    @Override // r3.b
    public boolean e0(String str, boolean z10) {
        Object a10 = a(str);
        if (a10 instanceof Boolean) {
            return ((Boolean) a10).booleanValue();
        }
        if (a10 instanceof String) {
            return g0.f34473r.y((String) a10, false);
        }
        return false;
    }

    public t3.b g(short s10, boolean z10) {
        Object u02;
        t3.b a10 = g0.f34472q.a();
        for (String str : this.f33381a.P()) {
            e3.h k12 = this.f33381a.getLevel().k1(str);
            j0 p12 = this.f33381a.getLevel().p1(str);
            if (!ha.q.n(str, "gx_md5_hash", true) && k12 == null && ((p12 == null || p12.d()) && z10)) {
                aa.k.e(str, "key");
                if (N(str) == null && !this.f33381a.R0(str)) {
                    g0.f34465j.t("entitySerialize", str + " is not present in the structure");
                }
            } else if (!this.f33381a.R0(str)) {
                String S0 = (s10 != 3 || k12 == null) ? str : k12.S0();
                Object a11 = a(str);
                if (s10 == 3 && k12 != null) {
                    if (k12.V0() == null ? k12.d() : ha.q.n(k12.V0(), "idJsonNoProperty", true)) {
                        aa.k.e(str, "key");
                        if (h(str, a11, k12)) {
                        }
                    }
                }
                if (s10 == 4) {
                    aa.k.e(str, "key");
                    if (!c(str)) {
                    }
                }
                if (a11 instanceof b) {
                    u02 = ((b) a11).u0(s10);
                } else if (a11 instanceof a) {
                    u02 = ((a) a11).t(s10);
                    aa.k.e(u02, "value.serialize(jsonFormat)");
                } else {
                    aa.k.e(S0, "serializedKey");
                    a10.b(S0, a11);
                }
                aa.k.e(S0, "serializedKey");
                a10.b(S0, u02);
            }
        }
        for (Map.Entry entry : this.f33381a.Q0()) {
            aa.k.e(entry, "entityValues.levelsEntries");
            String str2 = (String) entry.getKey();
            f fVar = (f) entry.getValue();
            if (fVar.size() > 0) {
                t3.a b10 = g0.f34472q.b();
                Iterator<E> it = fVar.iterator();
                while (it.hasNext()) {
                    b10.b0(((b) it.next()).u0(s10));
                }
                aa.k.e(str2, "key1");
                a10.b(str2, b10);
            }
        }
        if (s10 == 3) {
            for (j0 j0Var : this.f33381a.getLevel().f27143t) {
                f t02 = this.f33381a.t0(j0Var.getName());
                if (ha.q.n(j0Var.V0(), "idJsonEmpty", true) && (t02 == null || t02.size() == 0)) {
                    t3.a b11 = g0.f34472q.b();
                    String name = j0Var.getName();
                    aa.k.e(name, "levelDefinition.name");
                    a10.b(name, b11);
                }
            }
        }
        aa.k.e(a10, "obj");
        return a10;
    }

    @Override // r3.b
    public void g0(t3.b bVar) {
        aa.k.f(bVar, "node");
        q(bVar, (short) 1);
    }

    @Override // r3.b
    public t0 getDefinition() {
        t0 definition = this.f33381a.getDefinition();
        aa.k.e(definition, "entityValues.definition");
        return definition;
    }

    @Override // r3.b
    public List getKey() {
        List key = this.f33381a.getKey();
        aa.k.e(key, "entityValues.key");
        return key;
    }

    @Override // r3.b
    public j0 getLevel() {
        j0 level = this.f33381a.getLevel();
        aa.k.e(level, "entityValues.level");
        return level;
    }

    @Override // r3.b
    public Object i0(String str) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return this.f33381a.i0(str);
    }

    @Override // r3.b
    public void initialize() {
        this.f33381a.initialize();
    }

    @Override // r3.b
    public boolean isEmpty() {
        return this.f33381a.isEmpty();
    }

    @Override // r3.b
    public void j0(String str, Object obj) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        aa.k.f(obj, "value");
        this.f33381a.j0(str, obj);
    }

    @Override // b2.h
    public String k(String str) {
        String obj;
        Object a10 = a(str);
        return (a10 == null || (obj = a10.toString()) == null) ? "" : obj;
    }

    @Override // r3.b
    public void m(List list) {
        aa.k.f(list, "members");
        this.f33381a.m(list);
    }

    @Override // r3.b
    public Iterable n0() {
        return this.f33383c;
    }

    @Override // r3.b
    public String o() {
        return "[Id=" + System.identityHashCode(this) + ", Data=" + this + ']';
    }

    @Override // r3.b
    public Object o0(Class cls, String str) {
        aa.k.f(cls, "type");
        return n5.d.a(cls, a(str));
    }

    @Override // r3.b
    public void p(String str, Object obj) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        aa.k.f(obj, "value");
        this.f33381a.p(str, obj);
    }

    @Override // r3.b
    public void p0(b bVar, Iterable iterable) {
        Object obj;
        aa.k.f(bVar, "other");
        aa.k.f(iterable, "itemsToCopy");
        if (!(bVar instanceof c)) {
            throw new IllegalArgumentException("Expected EntityBase");
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            e3.h hVar = (e3.h) it.next();
            Object N0 = ((c) bVar).f33381a.N0(hVar.getName());
            if (N0 != null) {
                if (N0 instanceof f) {
                    f fVar = (f) N0;
                    if (fVar.size() > 0) {
                        Iterator it2 = ((b) fVar.get(0)).n0().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj = null;
                                break;
                            } else {
                                obj = it2.next();
                                if (aa.k.a(((g) obj).c(), bVar)) {
                                    break;
                                }
                            }
                        }
                        g gVar = (g) obj;
                        String b10 = gVar != null ? gVar.b() : null;
                        if (b10 == null) {
                            b10 = "";
                        }
                        N0 = new f(this, b10, fVar);
                    }
                }
                this.f33381a.P0(hVar.getName(), N0);
            }
        }
    }

    @Override // r3.b
    public void q(t3.b bVar, short s10) {
        boolean z10;
        g a10;
        aa.k.f(bVar, "node");
        for (String str : bVar.m()) {
            if (!this.f33381a.S0(str)) {
                t0 definition = this.f33381a.getDefinition();
                e3.h hVar = null;
                if (definition != null) {
                    if (s10 == 1) {
                        e3.h a11 = definition.a(str);
                        if (a11 == null) {
                            a11 = definition.b(str);
                        }
                        hVar = a11;
                    } else if (s10 == 2) {
                        hVar = definition.a(str);
                    } else if (s10 == 3) {
                        hVar = definition.b(str);
                    }
                }
                if (hVar != null) {
                    String name = hVar.getName();
                    aa.k.e(name, "diX.name");
                    Q(name, bVar.get(str));
                } else {
                    b(str, bVar.getString(str));
                }
            }
        }
        int size = this.f33381a.getLevel().f27143t.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = this.f33381a.getLevel().f27143t.get(i10);
            aa.k.e(obj, "entityValues.level.Levels.get(j)");
            j0 j0Var = (j0) obj;
            if (j0Var.d()) {
                String name2 = j0Var.getName();
                aa.k.e(name2, "level.name");
                t3.a<t3.b> e10 = bVar.e(name2);
                f fVar = new f();
                fVar.H(q.a.SDT);
                for (t3.b bVar2 : e10) {
                    if (j0Var.q1()) {
                        a10 = g.f33389d;
                        z10 = true;
                    } else {
                        z10 = z11;
                        a10 = g.a(this, j0Var.getName(), fVar);
                    }
                    b h10 = d.h(this.f33381a.getDefinition(), j0Var, a10);
                    aa.k.e(h10, "newEntity(entityValues.d…ition, level, parentInfo)");
                    h10.q(bVar2, s10);
                    fVar.z(h10);
                    z11 = z10;
                }
                String name3 = j0Var.getName();
                aa.k.e(name3, "level.name");
                K(name3, fVar);
            } else {
                String name4 = j0Var.getName();
                aa.k.e(name4, "level.name");
                t3.b c10 = bVar.c(name4);
                if (c10 != null) {
                    b h11 = d.h(this.f33381a.getDefinition(), j0Var, g.f(this, j0Var.getName()));
                    aa.k.e(h11, "newEntity(entityValues.d…mberOf(this, level.name))");
                    h11.q(c10, s10);
                    String name5 = j0Var.getName();
                    aa.k.e(name5, "level.name");
                    b(name5, h11);
                }
            }
        }
        if (z11 || this.f33381a.getLevel().f27143t.size() <= 0) {
            return;
        }
        g0.f34465j.i("EntityDeserialize", "Found level in only header case");
    }

    @Override // r3.b
    public String q0() {
        String q02 = this.f33381a.q0();
        aa.k.e(q02, "entityValues.keyString");
        return q02;
    }

    @Override // r3.b
    public void r0(b.a aVar) {
        this.f33381a.r0(aVar);
    }

    @Override // r3.b
    public void s0() {
        this.f33381a.s0();
    }

    @Override // r3.b
    public f t0(String str) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return this.f33381a.t0(str);
    }

    public String toString() {
        return u0((short) 2).toString();
    }

    @Override // r3.b
    public t3.b u0(short s10) {
        return g(s10, true);
    }

    @Override // r3.b
    public void x(String str) {
        aa.k.f(str, "value");
        this.f33381a.x(str);
    }

    @Override // r3.b
    public int y(String str) {
        return e(str, 0);
    }
}
