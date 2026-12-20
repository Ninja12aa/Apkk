package v4;

import e3.t0;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import u3.f0;
import u3.g0;
import y3.o0;

/* loaded from: classes.dex */
class m implements c3.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f34627a;

    /* renamed from: b, reason: collision with root package name */
    private final t0 f34628b;

    /* renamed from: c, reason: collision with root package name */
    private r3.b f34629c;

    /* renamed from: d, reason: collision with root package name */
    private int f34630d = 3;

    /* renamed from: e, reason: collision with root package name */
    private boolean f34631e;

    /* renamed from: f, reason: collision with root package name */
    private r3.f f34632f;

    public m(String str, t0 t0Var) {
        this.f34627a = str;
        this.f34628b = t0Var;
        r3.f f10 = k.f(str);
        this.f34632f = f10;
        this.f34631e = f10 != null && f10.size() == 0;
    }

    private f0 h(r3.b bVar, int i10) {
        f0 f10;
        if (bVar == null) {
            throw new IllegalArgumentException("No entity provided.");
        }
        t3.b u02 = bVar.u0((short) 2);
        String name = this.f34628b.getName();
        List key = bVar.getKey();
        if (i10 == 1) {
            f10 = g0.f34461f.f(name, key, u02);
        } else if (i10 == 2) {
            f10 = g0.f34461f.l(name, key, u02);
        } else if (i10 == 3) {
            f10 = g0.f34461f.m(name, key);
        } else {
            if (i10 != 4) {
                throw new IllegalArgumentException(String.format("Unknown operation: %s", Integer.valueOf(i10)));
            }
            f10 = g0.f34461f.n(name, key, u02);
        }
        if (f10 != null && f10.b() && (i10 == 1 || i10 == 4 || i10 == 2)) {
            bVar.g0(f10.f34452d);
        }
        return f10;
    }

    private c3.g i(r3.b bVar, int i10) {
        if (this.f34628b == null) {
            return r.b(this.f34627a);
        }
        this.f34629c = bVar;
        f0 h10 = h(bVar, i10);
        if (h10 != null && h10.b()) {
            bVar.X();
        }
        c3.g l10 = l(h10);
        this.f34631e = l10.f();
        return l10;
    }

    private boolean j(r3.b bVar) {
        JSONObject y10 = g0.f34461f.y(this.f34628b.getName());
        if (y10 == null) {
            return false;
        }
        bVar.g0(new p5.b(y10));
        bVar.b("gx_md5_hash", "");
        return true;
    }

    private c3.g k(r3.b bVar) {
        String message;
        o0 b10 = g0.f34461f.b(this.f34628b.getName(), bVar.getKey());
        if (!b10.c()) {
            return r.d(b10);
        }
        if (b10.getData().length() != 0) {
            try {
                bVar.g0(new p5.b(b10.getData().getJSONObject(0)));
                return c3.g.g();
            } catch (JSONException e10) {
                message = e10.getMessage();
            }
        } else {
            message = "Internal error: loadEntity returned nothing.";
        }
        return c3.g.a(message);
    }

    private c3.g l(f0 f0Var) {
        c3.g c10 = r.c(f0Var);
        k.g(c10.c(), this.f34627a);
        return c10;
    }

    @Override // c3.a
    public boolean a() {
        return this.f34631e;
    }

    @Override // c3.a
    public c3.g b(r3.b bVar, List list) {
        if (this.f34628b == null) {
            return r.b(this.f34627a);
        }
        this.f34629c = bVar;
        this.f34630d = 1;
        bVar.Z(list);
        c3.g k10 = k(this.f34629c);
        this.f34631e = k10.f();
        return k10;
    }

    @Override // c3.a
    public c3.g c(r3.b bVar) {
        return i(bVar, 1);
    }

    @Override // c3.a
    public c3.g d(r3.b bVar) {
        return i(bVar, 4);
    }

    @Override // c3.a
    public c3.g delete() {
        if (this.f34628b == null) {
            return r.b(this.f34627a);
        }
        this.f34630d = 2;
        c3.g l10 = l(h(this.f34629c, 3));
        this.f34631e = l10.f();
        return l10;
    }

    @Override // c3.a
    public c3.g e(r3.b bVar) {
        return i(bVar, 2);
    }

    @Override // c3.a
    public c3.g f(r3.b bVar) {
        f0 h10;
        if (this.f34628b == null) {
            return r.b(this.f34627a);
        }
        this.f34629c = bVar;
        int i10 = this.f34630d;
        if (i10 == 3) {
            h10 = h(bVar, 1);
        } else {
            if (i10 != 1) {
                throw new IllegalArgumentException(String.format("Unknown mode: %s", Integer.valueOf(this.f34630d)));
            }
            h10 = h(bVar, 2);
        }
        if (h10 != null && h10.b()) {
            bVar.X();
        }
        c3.g l10 = l(h10);
        this.f34631e = l10.f();
        return l10;
    }

    @Override // c3.a
    public void g(r3.b bVar) {
        this.f34629c = bVar;
        this.f34630d = 3;
        if (this.f34628b == null || j(bVar)) {
            return;
        }
        this.f34629c.initialize();
    }

    @Override // c3.a
    public r3.f getMessages() {
        r3.f fVar = this.f34632f;
        return fVar == null ? new r3.f() : fVar;
    }

    @Override // c3.a
    public String getName() {
        return this.f34628b.getName();
    }
}
