package company.codeman.efectivale.connection.services;

import company.codeman.efectivale.connection.interactors.beans.responses.GetLocationStationsResponse;
import io.reactivex.Observable;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface LocationService {
    @GET("location/v2/getLocationStationsDespensa")
    Observable<Response<GetLocationStationsResponse>> getLocationPantryStations(@Query("latitude") String str, @Query("longitude") String str2, @Header("api-key") String str3, @Header("idUser") String str4, @Header("accessToken") String str5);

    @GET("location/v2/getLocationStations")
    Observable<Response<GetLocationStationsResponse>> getLocationStations(@Query("latitude") String str, @Query("longitude") String str2, @Query("idCard") String str3, @Query("tag") int i6, @Header("api-key") String str4, @Header("idUser") String str5, @Header("accessToken") String str6);
}
