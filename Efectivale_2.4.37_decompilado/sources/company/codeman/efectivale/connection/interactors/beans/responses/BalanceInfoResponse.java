package company.codeman.efectivale.connection.interactors.beans.responses;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class BalanceInfoResponse extends BaseResponse {
    private BodyDataCards data;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
