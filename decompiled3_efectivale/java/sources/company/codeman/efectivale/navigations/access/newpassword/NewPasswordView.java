package company.codeman.efectivale.navigations.access.newpassword;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.ChangePasswordResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginResponse;
import io.appflate.droidmvp.DroidMVPView;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
