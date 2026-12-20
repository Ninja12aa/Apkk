package g3;

import g3.q;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class a0 implements q {

    /* renamed from: b, reason: collision with root package name */
    public static final a f28021b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f28022a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public a0(t3.b bVar) {
        aa.k.f(bVar, "node");
        this.f28022a = bVar.l("@exprValue");
    }

    @Override // g3.q
    public void C(HashMap hashMap) {
        aa.k.f(hashMap, "nameTypes");
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        short b10 = f3.e.b(this.f28022a);
        if (b10 == 8 || b10 == 7) {
            return new q.b(q.a.OBJECT_LINK, this.f28022a);
        }
        throw new IllegalArgumentException("Unsupported type for link '" + this.f28022a + '\'');
    }

    @Override // g3.q
    public boolean U0() {
        return false;
    }
}
