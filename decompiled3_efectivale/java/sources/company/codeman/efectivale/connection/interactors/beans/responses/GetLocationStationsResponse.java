package company.codeman.efectivale.connection.interactors.beans.responses;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.Station;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class GetLocationStationsResponse extends BaseResponse {
    private GetLocationStationsBody data;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class GetLocationStationsBody extends BaseBean {
        private List<Station> stations;

        public GetLocationStationsBody() {
        }

        public List<Station> getStations() {
            return this.stations;
        }

        public void setStations(List<Station> list) {
            this.stations = list;
        }
    }

    public GetLocationStationsBody getData() {
        return this.data;
    }

    public void setData(GetLocationStationsBody getLocationStationsBody) {
        this.data = getLocationStationsBody;
    }
}
