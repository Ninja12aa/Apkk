package company.codeman.efectivale.connection.interactors.beans.responses;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class BalanceInfoResponse extends BaseResponse {
    private BodyDataCards data;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class BodyDataCards extends BaseBean {
        private List<DataCards> cards;

        public BodyDataCards() {
        }

        public List<DataCards> getCards() {
            return this.cards;
        }

        public void setCards(List<DataCards> list) {
            this.cards = list;
        }
    }

    public BodyDataCards getData() {
        return this.data;
    }

    public void setData(BodyDataCards bodyDataCards) {
        this.data = bodyDataCards;
    }
}
