package g3;

import g3.q;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class p implements q {

    /* renamed from: b, reason: collision with root package name */
    public static final a f28054b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f28055a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public p(t3.b bVar) {
        aa.k.f(bVar, "node");
        this.f28055a = bVar.getString("@exprValue");
    }

    @Override // g3.q
    public void C(HashMap hashMap) {
        aa.k.f(hashMap, "nameTypes");
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        q.b y10 = q.b.y(this.f28055a);
        aa.k.e(y10, "newDomain(name)");
        return y10;
    }

    @Override // g3.q
    public boolean U0() {
        return false;
    }
}
