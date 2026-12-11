package u;

import X2.K3;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class P implements androidx.concurrent.futures.l, H.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11900S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Q f11901T;

    public /* synthetic */ P(Q q2, int i5) {
        this.f11900S = i5;
        this.f11901T = q2;
    }

    @Override // H.a, t2.InterfaceC1746f
    public ListenableFuture apply(Object obj) {
        switch (this.f11900S) {
            case 1:
                return this.f11901T.f11904a.f12008h.c(true);
            case 2:
                Q q2 = this.f11901T;
                q2.getClass();
                return K3.a(new P(q2, 0));
            case 3:
                l0 l0Var = this.f11901T.f11904a.f12008h;
                l0Var.getClass();
                return K3.a(new k2.b(12, l0Var));
            default:
                com.google.firebase.c cVar = new com.google.firebase.c(17);
                Q q6 = this.f11901T;
                G.e eVar = q6.f11906c;
                long millis = TimeUnit.NANOSECONDS.toMillis(Q.f11902f);
                O o6 = new O(cVar);
                C1772l c1772l = q6.f11904a;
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
        Q q2 = this.f11901T;
        if (!q2.f11908e.m()) {
            kVar.b(null);
            return "EnableTorchInternal";
        }
        B5.a.b("Camera2CapturePipeline", "ScreenFlashTask#preCapture: enable torch");
        q2.f11904a.r(true);
        kVar.b(null);
        return "EnableTorchInternal";
    }
}
