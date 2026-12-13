package J1;

import a1.E;
import a1.n;
import a1.q;
import a1.r;
import a1.s;
import a1.u;
import y0.C1521p;

/* loaded from: classes.dex */
public final class a implements q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3466a;

    /* renamed from: b, reason: collision with root package name */
    public final C1521p f3467b;

    /* renamed from: c, reason: collision with root package name */
    public final E f3468c;

    public a(int i9) {
        this.f3466a = i9;
        switch (i9) {
            case 1:
                this.f3467b = new C1521p(4);
                this.f3468c = new E(-1, -1, "image/avif");
                break;
            case 2:
                this.f3467b = new C1521p(4);
                this.f3468c = new E(-1, -1, "image/heif");
                break;
            default:
                this.f3467b = new C1521p(4);
                this.f3468c = new E(-1, -1, "image/webp");
                break;
        }
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        switch (this.f3466a) {
            case 0:
                this.f3468c.a(j9, j10);
                break;
            case 1:
                this.f3468c.a(j9, j10);
                break;
            default:
                this.f3468c.a(j9, j10);
                break;
        }
    }

    @Override // a1.q
    public final int d(r rVar, u uVar) {
        switch (this.f3466a) {
        }
        return this.f3468c.d(rVar, uVar);
    }

    @Override // a1.q
    public final boolean i(r rVar) {
        switch (this.f3466a) {
            case 0:
                C1521p c1521p = this.f3467b;
                c1521p.G(4);
                n nVar = (n) rVar;
                nVar.t(c1521p.f17717a, 0, 4, false);
                if (c1521p.z() == 1380533830) {
                    nVar.b(4, false);
                    c1521p.G(4);
                    nVar.t(c1521p.f17717a, 0, 4, false);
                    if (c1521p.z() == 1464156752) {
                    }
                }
                break;
            case 1:
                n nVar2 = (n) rVar;
                nVar2.b(4, false);
                C1521p c1521p2 = this.f3467b;
                c1521p2.G(4);
                nVar2.t(c1521p2.f17717a, 0, 4, false);
                if (c1521p2.z() == 1718909296) {
                    c1521p2.G(4);
                    nVar2.t(c1521p2.f17717a, 0, 4, false);
                    if (c1521p2.z() == 1635150182) {
                    }
                }
                break;
            default:
                n nVar3 = (n) rVar;
                nVar3.b(4, false);
                C1521p c1521p3 = this.f3467b;
                c1521p3.G(4);
                nVar3.t(c1521p3.f17717a, 0, 4, false);
                if (c1521p3.z() == 1718909296) {
                    c1521p3.G(4);
                    nVar3.t(c1521p3.f17717a, 0, 4, false);
                    if (c1521p3.z() == 1751476579) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // a1.q
    public final void l(s sVar) {
        switch (this.f3466a) {
            case 0:
                this.f3468c.l(sVar);
                break;
            case 1:
                this.f3468c.l(sVar);
                break;
            default:
                this.f3468c.l(sVar);
                break;
        }
    }

    @Override // a1.q
    public final void release() {
        int i9 = this.f3466a;
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void f() {
    }
}
