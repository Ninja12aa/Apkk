package company.codeman.efectivale.connection.entities;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.interactors.beans.requests.ActivateAccountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangePasswordRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.LoginAdminRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.LoginRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RecoverPasswordRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RegisterUserRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.SetNewPasswordRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.ActivateAccountResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.ChangePasswordResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginAdminResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.RecoverPasswordResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.RegisterUserResponse;
import io.reactivex.Observable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface AccessEntity {
    Observable<CheckCredentialsResponse> acceptTerminos(String str, LoginRequest loginRequest);

    Observable<ActivateAccountResponse> activateAccount(String str, ActivateAccountRequest activateAccountRequest);

    Observable<ChangePasswordResponse> changePasswordUser(String str, String str2, String str3, ChangePasswordRequest changePasswordRequest);

    Observable<CheckCredentialsResponse> checkCredentials(String str, LoginRequest loginRequest);

    Observable<? extends BaseResponse> getVersion(String str, String str2);

    Observable<LoginAdminResponse> loginAdmin(String str, String str2, LoginAdminRequest loginAdminRequest);

    Observable<LoginResponse> loginUser(String str, String str2, LoginRequest loginRequest);

    Observable<RecoverPasswordResponse> recoverPassword(String str, RecoverPasswordRequest recoverPasswordRequest);

    Observable<RegisterUserResponse> registerUser(String str, RegisterUserRequest registerUserRequest);

    Observable<RegisterUserResponse> registerUserPassword(String str, RegisterUserRequest registerUserRequest);

    Observable<RegisterUserResponse> registerUserReeSendMail(String str, RegisterUserRequest registerUserRequest);

    Observable<RecoverPasswordResponse> restorePassword(String str, RecoverPasswordRequest recoverPasswordRequest);

    Observable<BaseResponse> setNewPasswordAdmin(String str, String str2, String str3, SetNewPasswordRequest setNewPasswordRequest);

    Observable<BaseResponse> setNewPasswordUser(String str, String str2, String str3, SetNewPasswordRequest setNewPasswordRequest);

    Observable<BaseResponse> signout(String str, String str2, String str3);

    Observable<RecoverPasswordResponse> validateRecoveryCode(String str, RecoverPasswordRequest recoverPasswordRequest);

    Observable<RegisterUserResponse> validateRegisterCode(String str, RegisterUserRequest registerUserRequest);
}
