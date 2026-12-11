package u;

import X2.K3;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class S implements androidx.concurrent.futures.l, H.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11909S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ T f11910T;

    public /* synthetic */ S(T t3, int i5) {
        this.f11909S = i5;
        this.f11910T = t3;
    }

    @Override // H.a, t2.InterfaceC1746f
    public ListenableFuture apply(Object obj) {
        switch (this.f11909S) {
            case 1:
                T t3 = this.f11910T;
                if (!t3.f11918f) {
                    return H.n.f1756U;
                }
                l0 l0Var = t3.f11913a.f12008h;
                l0Var.getClass();
                return K3.a(new k2.b(12, l0Var));
            default:
                com.google.firebase.c cVar = new com.google.firebase.c(18);
                T t6 = this.f11910T;
                G.e eVar = t6.f11917e;
                long millis = TimeUnit.NANOSECONDS.toMillis(T.f11911g);
                O o6 = new O(cVar);
                C1772l c1772l = t6.f11913a;
                c1772l.p(o6);
                e.c cVar2 = new e.c(19, c1772l, o6);
                G.k kVar = c1772l.f12003c;
                androidx.concurrent.futures.n nVar = o6.f11898b;
                nVar.addListener(cVar2, kVar);
                return K3.a(new H.e(nVar, eVar, millis, 1));
        }
    }

    @Override // androidx.concurrent.futures.l
    public Object s(androidx.concurrent.futures.k kVar) {
        this.f11910T.f11913a.j.a(kVar, true);
        return "TorchOn";
    }
}
