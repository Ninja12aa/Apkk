package d4;

import e3.b0;
import e3.t0;
import java.util.Map;

/* loaded from: classes.dex */
class d implements l {

    /* renamed from: a, reason: collision with root package name */
    private final h f26110a;

    /* renamed from: b, reason: collision with root package name */
    private final e f26111b;

    /* renamed from: c, reason: collision with root package name */
    private final String f26112c;

    /* renamed from: d, reason: collision with root package name */
    private final int f26113d;

    /* renamed from: e, reason: collision with root package name */
    private final o f26114e;

    /* renamed from: f, reason: collision with root package name */
    private j f26115f;

    public d(h hVar, e eVar) {
        this(hVar, eVar.a().getName(), eVar, eVar.a().i());
    }

    @Override // d4.l
    public void a() {
        this.f26115f = null;
    }

    @Override // d4.l
    public void b(j jVar) {
        this.f26115f = jVar;
    }

    @Override // d4.l
    public j c() {
        return this.f26115f;
    }

    @Override // d4.k
    public void d() {
    }

    @Override // d4.l
    public void e(n nVar) {
    }

    @Override // d4.k
    public b0 getDefinition() {
        e eVar = this.f26111b;
        if (eVar != null) {
            return eVar.a();
        }
        return null;
    }

    @Override // d4.k
    public int getId() {
        return this.f26113d;
    }

    @Override // d4.k
    public String getName() {
        e eVar = this.f26111b;
        return eVar != null ? eVar.c() : this.f26112c;
    }

    @Override // d4.k
    public m getParent() {
        return this.f26110a;
    }

    @Override // d4.k
    public e l() {
        return this.f26111b;
    }

    @Override // d4.l
    public void onPause() {
    }

    @Override // d4.l
    public void onResume() {
        j jVar = this.f26115f;
        if (jVar == null || !jVar.b()) {
            return;
        }
        this.f26110a.B(this, null, this.f26114e, null);
        this.f26115f.c(this.f26114e);
    }

    public d(h hVar, j jVar) {
        this(hVar, jVar.getDataSourceId(), null, t0.f27211e);
        b(jVar);
    }

    private d(h hVar, String str, e eVar, t0 t0Var) {
        this.f26113d = b.n();
        this.f26112c = str;
        this.f26110a = hVar;
        this.f26111b = eVar;
        r3.b f10 = r3.d.f(t0Var);
        f10.initialize();
        if (eVar != null) {
            for (Map.Entry entry : eVar.e().h().entrySet()) {
                f10.b((String) entry.getKey(), entry.getValue());
            }
        }
        this.f26114e = o.a(f10, 3);
    }
}
