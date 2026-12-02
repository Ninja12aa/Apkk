package company.codeman.efectivale.connection.entities.net;

import company.codeman.efectivale.connection.entities.LocationEntity;
import company.codeman.efectivale.connection.entities.net.NetLocationEntity;
import company.codeman.efectivale.connection.interactors.beans.responses.GetLocationStationsResponse;
import company.codeman.efectivale.connection.services.LocationService;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import retrofit2.Response;
import u4.c;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class NetLocationEntity implements LocationEntity {
    private LocationService locationService;

    public NetLocationEntity(LocationService locationService) {
        this.locationService = locationService;
    }

    public static /* synthetic */ ObservableSource a(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((GetLocationStationsResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource b(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((GetLocationStationsResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    @Override // company.codeman.efectivale.connection.entities.LocationEntity
    public Observable<GetLocationStationsResponse> getLocationPantryStation(String str, String str2, String str3, String str4, String str5) {
        return this.locationService.getLocationPantryStations(str, str2, str3, str4, str5).flatMap(new Function() { // from class: s4.v
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetLocationEntity.b((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.LocationEntity
    public Observable<GetLocationStationsResponse> getLocationStation(String str, String str2, String str3, int i6, String str4, String str5, String str6) {
        return this.locationService.getLocationStations(str, str2, str3, i6, str4, str5, str6).flatMap(new Function() { // from class: s4.u
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetLocationEntity.a((Response) obj);
            }
        });
    }
}
