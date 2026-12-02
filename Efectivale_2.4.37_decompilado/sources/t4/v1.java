package t4;

import android.util.Log;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.entities.ExpensesEntity;
import company.codeman.efectivale.connection.interactors.beans.requests.AssignReceiptRequest;
import company.codeman.efectivale.connection.interactors.listener.ExpensesInteractorListener$assignReceipt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.io.IOException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class v1 {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f15202a;

    /* renamed from: b, reason: collision with root package name */
    private ExpensesEntity f15203b;

    /* renamed from: c, reason: collision with root package name */
    private ExpensesInteractorListener$assignReceipt f15204c;

    public v1(ExpensesEntity expensesEntity) {
        this.f15203b = expensesEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(BaseResponse baseResponse) {
        Log.e("PRUEBAS", "assignReceipt Response " + baseResponse);
        ExpensesInteractorListener$assignReceipt expensesInteractorListener$assignReceipt = this.f15204c;
        if (expensesInteractorListener$assignReceipt != null) {
            expensesInteractorListener$assignReceipt.onAssignReceiptSuccess(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Throwable th) {
        Log.e("PRUEBAS", "assignReceipt Error " + th);
        ExpensesInteractorListener$assignReceipt expensesInteractorListener$assignReceipt = this.f15204c;
        if (expensesInteractorListener$assignReceipt != null) {
            if (th instanceof IOException) {
                expensesInteractorListener$assignReceipt.onAssignReceiptError(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                expensesInteractorListener$assignReceipt.onAssignReceiptError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                expensesInteractorListener$assignReceipt.onAssignReceiptError((EfectivaleException) th);
            } else {
                expensesInteractorListener$assignReceipt.onAssignReceiptError((EfectivaleException) th);
            }
        }
    }

    public void c(AssignReceiptRequest assignReceiptRequest) {
        Log.e("PRUEBAS", "assignReceipt Request " + assignReceiptRequest);
        this.f15202a = this.f15203b.assignReceipt("efectivale_android_dev", EfectivaleApplication.d().c().getIdUser(), EfectivaleApplication.d().c().getAccessToken(), assignReceiptRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.t1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                v1.this.d((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.u1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                v1.this.e((Throwable) obj);
            }
        });
    }

    public void f(ExpensesInteractorListener$assignReceipt expensesInteractorListener$assignReceipt) {
        this.f15204c = expensesInteractorListener$assignReceipt;
    }
}
