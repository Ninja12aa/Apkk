package company.codeman.efectivale.connection.entities.net;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.entities.CardManagementEntity;
import company.codeman.efectivale.connection.entities.net.NetCardManagementEntity;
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
import company.codeman.efectivale.connection.services.CardManagementService;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import retrofit2.Response;
import u4.c;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class NetCardManagementEntity implements CardManagementEntity {
    private CardManagementService cardManagementService;

    public NetCardManagementEntity(CardManagementService cardManagementService) {
        this.cardManagementService = cardManagementService;
    }

    public static /* synthetic */ ObservableSource a(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((AddCardResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource b(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((BaseResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource c(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((BaseResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource d(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((BlockCardResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource e(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((BaseResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource f(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((BaseResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource g(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((BaseResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource h(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((VerCvvApiResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource i(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((BaseResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource j(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((VerCvvResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    @Override // company.codeman.efectivale.connection.entities.CardManagementEntity
    public Observable<AddCardResponse> addCard(String str, String str2, String str3, AddCardRequest addCardRequest) {
        return this.cardManagementService.addCard(str, str2, str3, addCardRequest).flatMap(new Function() { // from class: s4.j
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetCardManagementEntity.a((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.CardManagementEntity
    public Observable<BlockCardResponse> blockCard(String str, String str2, String str3, BlockCardRequest blockCardRequest) {
        return this.cardManagementService.blockCard(str, str2, str3, blockCardRequest).flatMap(new Function() { // from class: s4.l
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetCardManagementEntity.d((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.CardManagementEntity
    public Observable<BaseResponse> changeNip(String str, String str2, String str3, ChangeNipRequest changeNipRequest) {
        return this.cardManagementService.changeNip(str, str2, str3, changeNipRequest).flatMap(new Function() { // from class: s4.s
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetCardManagementEntity.b((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.CardManagementEntity
    public Observable<BaseResponse> recoverNip(String str, String str2, String str3, RecoverNipRequest recoverNipRequest) {
        return this.cardManagementService.recoverNip(str, str2, str3, recoverNipRequest).flatMap(new Function() { // from class: s4.n
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetCardManagementEntity.g((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.CardManagementEntity
    public Observable<BaseResponse> requestAmount(String str, String str2, String str3, RequestAmountRequest requestAmountRequest) {
        return this.cardManagementService.requestAmount(str, str2, str3, requestAmountRequest).flatMap(new Function() { // from class: s4.k
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetCardManagementEntity.i((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.CardManagementEntity
    public Observable<BaseResponse> requestCancellation(String str, String str2, String str3, RequestCancellationRequest requestCancellationRequest) {
        return this.cardManagementService.requestCancellation(str, str2, str3, requestCancellationRequest).flatMap(new Function() { // from class: s4.m
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetCardManagementEntity.c((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.CardManagementEntity
    public Observable<BaseResponse> setNip(String str, String str2, String str3, SetNipRequest setNipRequest) {
        return this.cardManagementService.setNIP(str, str2, str3, setNipRequest).flatMap(new Function() { // from class: s4.r
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetCardManagementEntity.e((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.CardManagementEntity
    public Observable<BaseResponse> unasignCard(String str, String str2, String str3, UnasignCardRequest unasignCardRequest) {
        return this.cardManagementService.unasignCard(str, str2, str3, unasignCardRequest).flatMap(new Function() { // from class: s4.o
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetCardManagementEntity.f((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.CardManagementEntity
    public Observable<VerCvvApiResponse> verCvv(String str, String str2, String str3, VerCvvRequest verCvvRequest) {
        return this.cardManagementService.VerCvv(str, str2, str3, verCvvRequest).flatMap(new Function() { // from class: s4.q
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetCardManagementEntity.h((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.CardManagementEntity
    public Observable<VerCvvResponse> verifyCod(String str, String str2, String str3, VerCvvRequest verCvvRequest) {
        return this.cardManagementService.VerifyCod(str, str2, str3, verCvvRequest).flatMap(new Function() { // from class: s4.p
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetCardManagementEntity.j((Response) obj);
            }
        });
    }
}
