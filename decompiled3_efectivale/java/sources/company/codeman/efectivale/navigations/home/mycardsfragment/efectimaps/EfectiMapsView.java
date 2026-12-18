package company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps;

import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.GetLocationStationsResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface EfectiMapsView extends BaseViewMVP {
    void onGetLocationStationError(String str);

    void onGetLocationStationSuccess(GetLocationStationsResponse getLocationStationsResponse);
}
