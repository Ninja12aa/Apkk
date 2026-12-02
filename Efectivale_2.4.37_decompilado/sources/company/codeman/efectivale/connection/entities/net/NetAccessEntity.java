package company.codeman.efectivale.connection.entities.net;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.entities.AccessEntity;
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
import company.codeman.efectivale.connection.services.AccessService;
import io.reactivex.Observable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class NetAccessEntity implements AccessEntity {
    private AccessService accessService;

    public NetAccessEntity(AccessService accessService) {
        this.accessService = accessService;
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<CheckCredentialsResponse> acceptTerminos(String str, LoginRequest loginRequest) {
        return this.accessService.acceptTerminos(str, loginRequest);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<ActivateAccountResponse> activateAccount(String str, ActivateAccountRequest activateAccountRequest) {
        return this.accessService.activateAccount(str, activateAccountRequest);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<ChangePasswordResponse> changePasswordUser(String str, String str2, String str3, ChangePasswordRequest changePasswordRequest) {
        return this.accessService.changePasswordUser(str, str2, str3, changePasswordRequest);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<CheckCredentialsResponse> checkCredentials(String str, LoginRequest loginRequest) {
        return this.accessService.checkCredentials(str, loginRequest);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<BaseResponse> getVersion(String str, String str2) {
        return this.accessService.getVersion(str, str2);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<LoginAdminResponse> loginAdmin(String str, String str2, LoginAdminRequest loginAdminRequest) {
        return this.accessService.loginAdmin(str, loginAdminRequest);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<LoginResponse> loginUser(String str, String str2, LoginRequest loginRequest) {
        return this.accessService.loginUser(str, str2, loginRequest);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<RecoverPasswordResponse> recoverPassword(String str, RecoverPasswordRequest recoverPasswordRequest) {
        return this.accessService.recoverPassword(str, recoverPasswordRequest);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<RegisterUserResponse> registerUser(String str, RegisterUserRequest registerUserRequest) {
        return this.accessService.registerUser(str, registerUserRequest);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<RegisterUserResponse> registerUserPassword(String str, RegisterUserRequest registerUserRequest) {
        return this.accessService.registerUserPassword(str, registerUserRequest);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<RegisterUserResponse> registerUserReeSendMail(String str, RegisterUserRequest registerUserRequest) {
        return this.accessService.registerUserReeSendMail(str, registerUserRequest);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<RecoverPasswordResponse> restorePassword(String str, RecoverPasswordRequest recoverPasswordRequest) {
        return this.accessService.restorePassword(str, recoverPasswordRequest);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<BaseResponse> setNewPasswordAdmin(String str, String str2, String str3, SetNewPasswordRequest setNewPasswordRequest) {
        return this.accessService.setNewPasswordAdmin(str, str2, str3, setNewPasswordRequest);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<BaseResponse> setNewPasswordUser(String str, String str2, String str3, SetNewPasswordRequest setNewPasswordRequest) {
        return this.accessService.setNewPasswordUser(str, str2, str3, setNewPasswordRequest);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<BaseResponse> signout(String str, String str2, String str3) {
        return this.accessService.singout(str, str2, str3);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<RecoverPasswordResponse> validateRecoveryCode(String str, RecoverPasswordRequest recoverPasswordRequest) {
        return this.accessService.validateRecoveryCode(str, recoverPasswordRequest);
    }

    @Override // company.codeman.efectivale.connection.entities.AccessEntity
    public Observable<RegisterUserResponse> validateRegisterCode(String str, RegisterUserRequest registerUserRequest) {
        return this.accessService.validateRegisterUser(str, registerUserRequest);
    }
}
