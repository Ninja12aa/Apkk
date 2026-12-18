package t4;

import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleUnknownHttpException;
import company.codeman.efectivale.connection.entities.LocationEntity;
import company.codeman.efectivale.connection.interactors.beans.responses.GetLocationStationsResponse;
import company.codeman.efectivale.connection.interactors.listener.LocationInteractorListener$getLocationStation;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.io.IOException;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class x1 {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f15196a;

    /* renamed from: b, reason: collision with root package name */
    private LocationEntity f15197b;

    /* renamed from: c, reason: collision with root package name */
    private LocationInteractorListener$getLocationStation f15198c;

    public x1(LocationEntity locationEntity) {
        this.f15197b = locationEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(GetLocationStationsResponse getLocationStationsResponse) {
        LocationInteractorListener$getLocationStation locationInteractorListener$getLocationStation = this.f15198c;
        if (locationInteractorListener$getLocationStation != null) {
            locationInteractorListener$getLocationStation.onGetLocationStationSuccess(getLocationStationsResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Throwable th) {
        LocationInteractorListener$getLocationStation locationInteractorListener$getLocationStation = this.f15198c;
        if (locationInteractorListener$getLocationStation != null) {
            if (th instanceof IOException) {
                locationInteractorListener$getLocationStation.onGetLocationStationError(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                locationInteractorListener$getLocationStation.onGetLocationStationError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                locationInteractorListener$getLocationStation.onGetLocationStationError((EfectivaleException) th);
            } else {
                locationInteractorListener$getLocationStation.onGetLocationStationError(new EfectivaleUnknownHttpException("Unknown exception", th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(GetLocationStationsResponse getLocationStationsResponse) {
        LocationInteractorListener$getLocationStation locationInteractorListener$getLocationStation = this.f15198c;
        if (locationInteractorListener$getLocationStation != null) {
            locationInteractorListener$getLocationStation.onGetLocationStationSuccess(getLocationStationsResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(Throwable th) {
        LocationInteractorListener$getLocationStation locationInteractorListener$getLocationStation = this.f15198c;
        if (locationInteractorListener$getLocationStation != null) {
            if (th instanceof IOException) {
                locationInteractorListener$getLocationStation.onGetLocationStationError(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                locationInteractorListener$getLocationStation.onGetLocationStationError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                locationInteractorListener$getLocationStation.onGetLocationStationError((EfectivaleException) th);
            } else {
                locationInteractorListener$getLocationStation.onGetLocationStationError(new EfectivaleUnknownHttpException("Unknown exception", th));
            }
        }
    }

    public void e(String str, String str2) {
        this.f15196a = this.f15197b.getLocationPantryStation(str, str2, "efectivale_android_dev", e5.b.c(EfectivaleApplication.d().c().getIdUser()), e5.b.c(EfectivaleApplication.d().c().getAccessToken())).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.v1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                x1.this.g((GetLocationStationsResponse) obj);
            }
        }, new Consumer() { // from class: t4.w1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                x1.this.h((Throwable) obj);
            }
        });
    }

    public void f(String str, String str2, String str3, int i6) {
        this.f15196a = this.f15197b.getLocationStation(str, str2, str3, i6, "efectivale_android_dev", e5.b.c(EfectivaleApplication.d().c().getIdUser()), e5.b.c(EfectivaleApplication.d().c().getAccessToken())).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.t1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                x1.this.i((GetLocationStationsResponse) obj);
            }
        }, new Consumer() { // from class: t4.u1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                x1.this.j((Throwable) obj);
            }
        });
    }

    public void k(LocationInteractorListener$getLocationStation locationInteractorListener$getLocationStation) {
        this.f15198c = locationInteractorListener$getLocationStation;
    }
}
