package company.codeman.efectivale.connection.entities.net;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.entities.ExpensesEntity;
import company.codeman.efectivale.connection.entities.net.NetExpensesEntity;
import company.codeman.efectivale.connection.interactors.beans.requests.AssignReceiptRequest;
import company.codeman.efectivale.connection.services.ExpensesService;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import retrofit2.Response;
import u4.c;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class NetExpensesEntity implements ExpensesEntity {
    private ExpensesService expensesService;

    public NetExpensesEntity(ExpensesService expensesService) {
        this.expensesService = expensesService;
    }

    public static /* synthetic */ ObservableSource a(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((BaseResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    @Override // company.codeman.efectivale.connection.entities.ExpensesEntity
    public Observable<BaseResponse> assignReceipt(String str, String str2, String str3, AssignReceiptRequest assignReceiptRequest) {
        return this.expensesService.assignReceipt(str, str2, str3, assignReceiptRequest).flatMap(new Function() { // from class: s4.t
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetExpensesEntity.a((Response) obj);
            }
        });
    }
}
