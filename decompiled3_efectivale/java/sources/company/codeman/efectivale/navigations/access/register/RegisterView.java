package company.codeman.efectivale.navigations.access.register;

import company.codeman.efectivale.connection.interactors.beans.responses.ActivateAccountResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.RegisterUserResponse;
import io.appflate.droidmvp.DroidMVPView;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface RegisterView extends DroidMVPView {
    void hideLoading();

    void onErrorActivateAccount(String str);

    void onErrorRegisterPasswordUser(String str);

    void onErrorRegisterUser(String str);

    void onErrorRegisterUserResendMail(String str);

    void onErrorRegisterValidateCode(String str);

    void onSuccessActivateAccount(ActivateAccountResponse activateAccountResponse);

    void onSuccessRegisterPasswordUser(RegisterUserResponse registerUserResponse);

    void onSuccessRegisterUser(RegisterUserResponse registerUserResponse);

    void onSuccessRegisterUserResendMail(RegisterUserResponse registerUserResponse);

    void onSuccessRegisterValidateCode(RegisterUserResponse registerUserResponse);

    void showLoading();
}
