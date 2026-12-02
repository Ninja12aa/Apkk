package company.codeman.efectivale.connection.interactors.listener;

import company.codeman.efectivale.connection.interactors.beans.responses.GetLocationStationsResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface LocationInteractorListener$getLocationStation {
    void onGetLocationStationError(Exception exc);

    void onGetLocationStationSuccess(GetLocationStationsResponse getLocationStationsResponse);
}
