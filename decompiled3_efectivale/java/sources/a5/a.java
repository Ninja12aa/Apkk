package a5;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$GetVersionListener;
import company.codeman.efectivale.navigations.splash.SplashView;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import javax.inject.Inject;
import t4.i0;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a extends SimpleDroidMVPPresenter implements AccessInteractorListener$GetVersionListener {

    /* renamed from: a, reason: collision with root package name */
    private i0 f80a;

    @Inject
    public a(i0 i0Var) {
        this.f80a = i0Var;
        i0Var.E0(this);
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$GetVersionListener
    public void b(BaseResponse baseResponse) {
        if (getMvpView() != null) {
            if (baseResponse.getCodeResponse() == 32) {
                ((SplashView) getMvpView()).onUpdateRequired();
            } else {
                ((SplashView) getMvpView()).startApp();
            }
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$GetVersionListener
    public void o(EfectivaleException efectivaleException) {
        if (getMvpView() != null) {
            ((SplashView) getMvpView()).startApp();
        }
    }

    public void v() {
        this.f80a.L("2.4.38");
    }
}
