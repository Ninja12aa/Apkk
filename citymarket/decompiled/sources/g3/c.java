package g3;

import java.util.HashMap;

/* loaded from: classes.dex */
abstract class c implements q {

    /* renamed from: a, reason: collision with root package name */
    private final String f28023a;

    /* renamed from: b, reason: collision with root package name */
    private final q f28024b;

    /* renamed from: c, reason: collision with root package name */
    private final q f28025c;

    public c(t3.b bVar) {
        this.f28023a = bVar.getString("@operator");
        t3.b c10 = bVar.c("left");
        this.f28024b = c10 != null ? s.b(c10) : null;
        t3.b c11 = bVar.c("right");
        this.f28025c = c11 != null ? s.b(c11) : null;
    }

    @Override // g3.q
    public void C(HashMap hashMap) {
        q qVar = this.f28024b;
        if (qVar != null) {
            qVar.C(hashMap);
        }
        this.f28025c.C(hashMap);
    }

    @Override // g3.q
    public boolean U0() {
        q qVar = this.f28024b;
        return (qVar != null && qVar.U0()) || this.f28025c.U0();
    }

    protected q a() {
        return this.f28024b;
    }

    protected String b() {
        return this.f28023a;
    }

    protected q c() {
        return this.f28025c;
    }

    public String toString() {
        q qVar = this.f28024b;
        return qVar != null ? String.format("(%s) %s (%s)", qVar, this.f28023a, this.f28025c) : String.format("%s(%s)", this.f28023a, this.f28025c);
    }
}
