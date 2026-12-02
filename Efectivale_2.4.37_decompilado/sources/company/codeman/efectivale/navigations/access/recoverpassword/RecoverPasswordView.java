package company.codeman.efectivale.navigations.access.recoverpassword;

import company.codeman.efectivale.connection.interactors.beans.responses.RecoverPasswordResponse;
import io.appflate.droidmvp.DroidMVPView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface RecoverPasswordView extends DroidMVPView {
    void hideLoading();

    void onRecoverPasswordError(String str);

    void onRecoverPasswordSuccess(RecoverPasswordResponse recoverPasswordResponse);

    void onRestorePasswordError(String str);

    void onRestorePasswordSuccess(RecoverPasswordResponse recoverPasswordResponse);

    void onValidateReccoveryCodeError(String str);

    void onValidateReccoveryCodeSuccess(RecoverPasswordResponse recoverPasswordResponse);

    void showLoading();
}
