package company.codeman.efectivale.connection.services;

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
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.PUT;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface AccessService {
    @POST("access/v2/acceptTerminos")
    Observable<CheckCredentialsResponse> acceptTerminos(@Header("api-key") String str, @Body LoginRequest loginRequest);

    @POST("access/activateAccount")
    Observable<ActivateAccountResponse> activateAccount(@Header("api-key") String str, @Body ActivateAccountRequest activateAccountRequest);

    @POST("access/changePassword")
    Observable<ChangePasswordResponse> changePasswordUser(@Header("api-key") String str, @Header("activationToken") String str2, @Header("idUser") String str3, @Body ChangePasswordRequest changePasswordRequest);

    @POST("access/v2/checkCredentials")
    Observable<CheckCredentialsResponse> checkCredentials(@Header("api-key") String str, @Body LoginRequest loginRequest);

    @GET("access/v2/getVersion")
    Observable<BaseResponse> getVersion(@Header("api-key") String str, @Header("version") String str2);

    @POST("access/v2/loginAdmin")
    Observable<LoginAdminResponse> loginAdmin(@Header("api-key") String str, @Body LoginAdminRequest loginAdminRequest);

    @POST("access/login")
    Observable<LoginResponse> loginUser(@Header("api-key") String str, @Header("Integrity-Token") String str2, @Body LoginRequest loginRequest);

    @POST("access/recoverPassword")
    Observable<RecoverPasswordResponse> recoverPassword(@Header("api-key") String str, @Body RecoverPasswordRequest recoverPasswordRequest);

    @POST("access/registerUser")
    Observable<RegisterUserResponse> registerUser(@Header("api-key") String str, @Body RegisterUserRequest registerUserRequest);

    @POST("access/registerUserPassword")
    Observable<RegisterUserResponse> registerUserPassword(@Header("api-key") String str, @Body RegisterUserRequest registerUserRequest);

    @POST("access/registerUserResendMail")
    Observable<RegisterUserResponse> registerUserReeSendMail(@Header("api-key") String str, @Body RegisterUserRequest registerUserRequest);

    @POST("access/restorePassword")
    Observable<RecoverPasswordResponse> restorePassword(@Header("api-key") String str, @Body RecoverPasswordRequest recoverPasswordRequest);

    @PUT("access/changePasswordAdmin")
    Observable<BaseResponse> setNewPasswordAdmin(@Header("api-key") String str, @Header("accessToken") String str2, @Header("idUser") String str3, @Body SetNewPasswordRequest setNewPasswordRequest);

    @PUT("access/changePassword")
    Observable<BaseResponse> setNewPasswordUser(@Header("api-key") String str, @Header("accessToken") String str2, @Header("idUser") String str3, @Body SetNewPasswordRequest setNewPasswordRequest);

    @GET("access/signout")
    Observable<BaseResponse> singout(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3);

    @POST("access/validateRecoveryCode")
    Observable<RecoverPasswordResponse> validateRecoveryCode(@Header("api-key") String str, @Body RecoverPasswordRequest recoverPasswordRequest);

    @POST("access/validateRegisterCode")
    Observable<RegisterUserResponse> validateRegisterUser(@Header("api-key") String str, @Body RegisterUserRequest registerUserRequest);
}
