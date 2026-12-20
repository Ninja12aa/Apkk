package x2;

import android.content.Intent;
import g3.q;
import java.util.Iterator;
import x2.f0;

/* loaded from: classes.dex */
class s0 extends l {

    /* renamed from: i, reason: collision with root package name */
    private final String f36010i;

    /* renamed from: j, reason: collision with root package name */
    private final e3.b f36011j;

    /* renamed from: k, reason: collision with root package name */
    private final f0 f36012k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f36013l;

    /* renamed from: m, reason: collision with root package name */
    private Iterator f36014m;

    protected s0(h1 h1Var, e3.a aVar, g gVar, boolean z10) {
        super(h1Var, aVar, gVar);
        this.f36010i = aVar.k("@ForInVariable");
        this.f36011j = f.c("ForInCollectionExpression", aVar);
        this.f36012k = e.c(h1Var, aVar, gVar, z10);
    }

    private i N() {
        q.b u10 = u(this.f36011j);
        if (u10.o() == q.a.WAIT) {
            this.f36013l = true;
            return i.SUCCESS_WAIT;
        }
        if (u10.o() == q.a.FAIL) {
            L(u10.k());
            return i.FAILURE;
        }
        if (u10.o() == q.a.COLLECTION) {
            this.f36014m = u10.c().iterator();
            return P();
        }
        if (u10.o() != q.a.EXTERNAL_OBJECT) {
            return i.SUCCESS_CONTINUE;
        }
        this.f36014m = u10.a().iterator();
        return P();
    }

    public static boolean O(e3.a aVar) {
        return "forin".equals(aVar.k("@statementName"));
    }

    private i P() {
        if (this.f36014m != null) {
            f0.b bVar = new f0.b() { // from class: x2.r0
                @Override // x2.f0.b
                public final boolean a() {
                    boolean Q;
                    Q = s0.this.Q();
                    return Q;
                }
            };
            if (bVar.a()) {
                this.f36012k.h0(bVar);
                new d(this.f36012k).C();
                this.f36013l = true;
                return i.SUCCESS_WAIT;
            }
        }
        return i.SUCCESS_CONTINUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Q() {
        if (!this.f36014m.hasNext()) {
            return false;
        }
        F(this.f36010i, q.b.H(this.f36014m.next()));
        return true;
    }

    @Override // x2.b
    public boolean d() {
        return N().b();
    }

    @Override // x2.b
    public i f(int i10, int i11, Intent intent) {
        D(i10, i11, intent);
        return N();
    }

    @Override // x2.b
    public i g(int i10, String[] strArr, int[] iArr) {
        H(i10, strArr, iArr);
        return N();
    }

    @Override // x2.b
    public boolean h() {
        return this.f36013l;
    }
}
