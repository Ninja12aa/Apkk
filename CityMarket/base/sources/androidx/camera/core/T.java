package androidx.camera.core;

import androidx.camera.core.impl.SessionConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements SessionConfig.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UseCase f13545b;

    public /* synthetic */ T(UseCase useCase, int i10) {
        this.f13544a = i10;
        this.f13545b = useCase;
    }

    @Override // androidx.camera.core.impl.SessionConfig.d
    public final void a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        UseCase useCase = this.f13545b;
        switch (this.f13544a) {
            case 0:
                U.c cVar = U.f13546C;
                U u10 = (U) useCase;
                if (u10.d() != null) {
                    N.Q q10 = (N.Q) u10.f13557z;
                    q10.getClass();
                    Q.q.a();
                    q10.f4771f = true;
                    N.J j10 = q10.f4769d;
                    if (j10 != null) {
                        Q.q.a();
                        if (!j10.f4748d.f28629b.isDone()) {
                            V v10 = new V(3, "The request is aborted silently and retried.", null);
                            Q.q.a();
                            j10.f4751g = true;
                            R.b bVar = j10.f4753i;
                            Objects.requireNonNull(bVar);
                            bVar.cancel(true);
                            j10.f4749e.c(v10);
                            j10.f4750f.a(null);
                            N.Q q11 = (N.Q) j10.f4746b;
                            q11.getClass();
                            Q.q.a();
                            h0.a("TakePictureManagerImpl", "Add a new request for retrying.");
                            q11.f4766a.addFirst(j10.f4745a);
                            q11.c();
                        }
                    }
                    u10.K(true);
                    String strF = u10.f();
                    androidx.camera.core.impl.m mVar = (androidx.camera.core.impl.m) u10.f13575h;
                    androidx.camera.core.impl.u uVar = u10.f13576i;
                    uVar.getClass();
                    SessionConfig.b bVarL = u10.L(strF, mVar, uVar);
                    u10.f13555x = bVarL;
                    Object[] objArr = {bVarL.c()};
                    ArrayList arrayList = new ArrayList(1);
                    Object obj = objArr[0];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                    u10.I(Collections.unmodifiableList(arrayList));
                    u10.t();
                    N.Q q12 = (N.Q) u10.f13557z;
                    q12.getClass();
                    Q.q.a();
                    q12.f4771f = false;
                    q12.c();
                    break;
                }
                break;
            default:
                l0.b bVar2 = l0.f13879z;
                l0 l0Var = (l0) useCase;
                if (l0Var.d() != null) {
                    l0Var.M((androidx.camera.core.impl.s) l0Var.f13575h, l0Var.f13576i);
                    l0Var.t();
                    break;
                }
                break;
        }
    }
}
