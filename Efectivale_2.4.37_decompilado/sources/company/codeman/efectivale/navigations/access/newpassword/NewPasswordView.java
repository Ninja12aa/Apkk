package company.codeman.efectivale.navigations.access.newpassword;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.ChangePasswordResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginResponse;
import io.appflate.droidmvp.DroidMVPView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface NewPasswordView extends DroidMVPView {
    void hideLoading();

    void onErrorChangePassword(String str);

    void onErrorLogin(String str);

    void onErrorRecoverNip(String str);

    void onSuccessChangePassword(ChangePasswordResponse changePasswordResponse);

    void onSuccessLogin(LoginResponse loginResponse);

    void onSuccessRecoverNip(BaseResponse baseResponse);

    void showLoading();
}
