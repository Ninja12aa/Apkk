package company.codeman.efectivale.connection.entities;

import company.codeman.efectivale.connection.interactors.beans.responses.GetLocationStationsResponse;
import io.reactivex.Observable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface LocationEntity {
    Observable<GetLocationStationsResponse> getLocationPantryStation(String str, String str2, String str3, String str4, String str5);

    Observable<GetLocationStationsResponse> getLocationStation(String str, String str2, String str3, int i6, String str4, String str5, String str6);
}
