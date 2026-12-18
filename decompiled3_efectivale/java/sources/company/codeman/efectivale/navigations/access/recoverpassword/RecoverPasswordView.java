package company.codeman.efectivale.navigations.access.recoverpassword;

import company.codeman.efectivale.connection.interactors.beans.responses.RecoverPasswordResponse;
import io.appflate.droidmvp.DroidMVPView;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
