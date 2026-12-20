package q3;

import aa.g;
import aa.k;
import e3.h;
import e3.j0;
import e3.q;
import e3.t0;
import ha.r;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
public final class b extends q implements c {

    /* renamed from: i, reason: collision with root package name */
    public static final a f32907i = new a(null);

    /* renamed from: h, reason: collision with root package name */
    private final j0 f32908h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        private final String c(String str, int i10) {
            boolean G;
            G = r.G(str, ".", false, 2, null);
            if (!G) {
                return null;
            }
            String[] I = g0.f34473r.I(str, ".");
            if (i10 >= I.length) {
                return null;
            }
            return I[i10];
        }

        public final String a(String str) {
            k.f(str, "type");
            return c(str, 1);
        }

        public final String b(String str) {
            k.f(str, "type");
            return c(str, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(j0 j0Var) {
        super(null);
        k.f(j0Var, "levelDefinition");
        this.f32908h = j0Var;
    }

    @Override // e3.q, e3.g0
    public boolean W() {
        return false;
    }

    public Object clone() {
        return super.clone();
    }

    @Override // q3.c
    public boolean d() {
        return false;
    }

    @Override // q3.c
    public List getItems() {
        t0 i10 = i();
        if (i10 != null) {
            return i10.e();
        }
        return null;
    }

    @Override // e3.q, e3.g0
    public int getLength() {
        return 0;
    }

    @Override // e3.q, e3.g0
    public String getName() {
        String name = this.f32908h.getName();
        k.e(name, "levelDefinition.name");
        return name;
    }

    @Override // e3.q, e3.g0
    public String getType() {
        return "gx_buscomp_level";
    }

    @Override // q3.c
    public h h(String str) {
        t0 i10 = i();
        if (i10 != null) {
            return i10.a(str);
        }
        return null;
    }

    @Override // q3.c
    public t0 i() {
        return this.f32908h.i();
    }

    @Override // e3.q, e3.g0
    public int l() {
        return 0;
    }

    @Override // e3.q, e3.g0
    public Object v0(boolean z10) {
        r3.b d10 = r3.d.d(this.f32908h.r1().getName(), this.f32908h.getName());
        d10.initialize();
        k.e(d10, "newBCLevel(levelDefiniti…   initialize()\n        }");
        return d10;
    }
}
