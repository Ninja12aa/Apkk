package company.codeman.efectivale.navigations.access.register;

import company.codeman.efectivale.connection.interactors.beans.responses.ActivateAccountResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.RegisterUserResponse;
import io.appflate.droidmvp.DroidMVPView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
