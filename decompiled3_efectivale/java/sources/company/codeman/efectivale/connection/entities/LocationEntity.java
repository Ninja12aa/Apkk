package company.codeman.efectivale.connection.entities;

import company.codeman.efectivale.connection.interactors.beans.responses.GetLocationStationsResponse;
import io.reactivex.Observable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface LocationEntity {
    Observable<GetLocationStationsResponse> getLocationPantryStation(String str, String str2, String str3, String str4, String str5);

    Observable<GetLocationStationsResponse> getLocationStation(String str, String str2, String str3, int i6, String str4, String str5, String str6);
}
