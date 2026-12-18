package company.codeman.efectivale.connection.entities;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.interactors.beans.requests.AddCardRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.BlockCardRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RecoverNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RequestAmountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RequestCancellationRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.SetNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.UnasignCardRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.VerCvvRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.AddCardResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.BlockCardResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvApiResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvResponse;
import io.reactivex.Observable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface CardManagementEntity {
    Observable<AddCardResponse> addCard(String str, String str2, String str3, AddCardRequest addCardRequest);

    Observable<BlockCardResponse> blockCard(String str, String str2, String str3, BlockCardRequest blockCardRequest);

    Observable<BaseResponse> changeNip(String str, String str2, String str3, ChangeNipRequest changeNipRequest);

    Observable<BaseResponse> recoverNip(String str, String str2, String str3, RecoverNipRequest recoverNipRequest);

    Observable<BaseResponse> requestAmount(String str, String str2, String str3, RequestAmountRequest requestAmountRequest);

    Observable<BaseResponse> requestCancellation(String str, String str2, String str3, RequestCancellationRequest requestCancellationRequest);

    Observable<BaseResponse> setNip(String str, String str2, String str3, SetNipRequest setNipRequest);

    Observable<BaseResponse> unasignCard(String str, String str2, String str3, UnasignCardRequest unasignCardRequest);

    Observable<VerCvvApiResponse> verCvv(String str, String str2, String str3, VerCvvRequest verCvvRequest);

    Observable<VerCvvResponse> verifyCod(String str, String str2, String str3, VerCvvRequest verCvvRequest);
}
