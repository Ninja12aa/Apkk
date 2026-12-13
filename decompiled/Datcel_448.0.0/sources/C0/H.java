package C0;

import v0.C1371n;
import v0.C1372o;
import v0.InterfaceC1346I;
import y0.InterfaceC1514i;

/* loaded from: classes.dex */
public final /* synthetic */ class H implements InterfaceC1514i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f634a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v0.a0 f635b;

    public /* synthetic */ H(D0.a aVar, v0.a0 a0Var) {
        this.f635b = a0Var;
    }

    @Override // y0.InterfaceC1514i
    public final void invoke(Object obj) {
        switch (this.f634a) {
            case 0:
                ((InterfaceC1346I) obj).a(this.f635b);
                break;
            default:
                D0.l lVar = (D0.l) obj;
                D0.k kVar = lVar.f1302p;
                v0.a0 a0Var = this.f635b;
                if (kVar != null) {
                    C1372o c1372o = (C1372o) kVar.f1285b;
                    if (c1372o.f16978v == -1) {
                        C1371n a2 = c1372o.a();
                        a2.f16937t = a0Var.f16866a;
                        a2.f16938u = a0Var.f16867b;
                        lVar.f1302p = new D0.k(new C1372o(a2), kVar.f1284a, (String) kVar.f1286c);
                    }
                }
                int i9 = a0Var.f16866a;
                break;
        }
    }

    public /* synthetic */ H(v0.a0 a0Var) {
        this.f635b = a0Var;
    }
}
