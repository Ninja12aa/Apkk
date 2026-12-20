package v4;

import e3.k0;
import e3.o0;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u3.f0;
import u3.g0;

/* loaded from: classes.dex */
class p implements c3.c {

    /* renamed from: a, reason: collision with root package name */
    private final String f34637a;

    /* renamed from: b, reason: collision with root package name */
    private final o0 f34638b;

    public p(String str, o0 o0Var) {
        this.f34637a = str;
        this.f34638b = o0Var;
    }

    private JSONArray e(List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r3.k kVar = (r3.k) it.next();
            JSONArray jSONArray2 = new JSONArray();
            for (int i10 = 0; i10 < this.f34638b.c().size(); i10++) {
                k0 b10 = this.f34638b.b(i10);
                if (b10.k1()) {
                    jSONArray2.put(kVar.a(b10.getName()));
                }
            }
            jSONArray.put(jSONArray2);
        }
        return jSONArray;
    }

    private JSONObject f(r3.k kVar) {
        JSONObject jSONObject = new JSONObject();
        Iterator it = kVar.z0().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            try {
                jSONObject.put((String) entry.getKey(), h(entry.getValue()));
            } catch (JSONException e10) {
                g0.f34465j.j("putParameter", "Exception in JSONObject.put()", e10);
            }
        }
        return jSONObject;
    }

    private void g(f0 f0Var, r3.k kVar) {
        if (f0Var.f34452d != null) {
            for (int i10 = 0; i10 < this.f34638b.c().size(); i10++) {
                k0 b10 = this.f34638b.b(i10);
                if (b10.l1()) {
                    String name = b10.getName();
                    kVar.b(name, f0Var.c(name) ? f0Var.a(name) : b10.R0());
                }
            }
        }
    }

    private static Object h(Object obj) {
        return obj == null ? JSONObject.NULL : obj instanceof r3.b ? ((p5.b) ((r3.b) obj).u0((short) 2)).o() : obj instanceof r3.a ? ((p5.a) ((r3.a) obj).t((short) 2)).l() : obj;
    }

    @Override // c3.c
    public boolean a() {
        return this.f34638b != null;
    }

    @Override // c3.b
    public c3.g b(r3.k kVar) {
        if (this.f34638b == null) {
            return r.b(this.f34637a);
        }
        String a10 = g0.f34456a.get().f27247h.a(this.f34638b.getName());
        try {
            f0 s10 = g0.f34461f.s(a10, f(kVar));
            g(s10, kVar);
            return r.c(s10);
        } catch (IOException e10) {
            return c3.g.a(g0.f34461f.j(e10));
        }
    }

    @Override // c3.c
    public c3.g c(List list) {
        if (this.f34638b == null) {
            return r.b(this.f34637a);
        }
        try {
            return r.c(g0.f34461f.o(g0.f34456a.get().f27247h.o(this.f34638b.getName()), e(list)));
        } catch (IOException e10) {
            return c3.g.a(g0.f34461f.j(e10));
        }
    }

    @Override // c3.c
    public c3.g d(r3.k kVar) {
        if (this.f34638b == null) {
            return r.b(this.f34637a);
        }
        String a10 = g0.f34456a.get().f27247h.a(this.f34638b.getName());
        try {
            f0 q10 = g0.f34461f.q(a10, f(kVar));
            g(q10, kVar);
            return r.c(q10);
        } catch (IOException e10) {
            return c3.g.a(g0.f34461f.j(e10));
        }
    }
}
