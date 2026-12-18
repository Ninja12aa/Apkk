package company.codeman.efectivale.connection.interactors.beans.responses;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataTransactionsCard;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class LastTransactionsResponse extends BaseResponse {
    private BodyDataLastTransactions data;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class BodyDataLastTransactions extends BaseBean {
        private List<DataTransactionsCard> transactions;

        public BodyDataLastTransactions() {
        }

        public List<DataTransactionsCard> getTransactions() {
            return this.transactions;
        }

        public void setTransactions(List<DataTransactionsCard> list) {
            this.transactions = list;
        }
    }

    public BodyDataLastTransactions getData() {
        return this.data;
    }

    public void setData(BodyDataLastTransactions bodyDataLastTransactions) {
        this.data = bodyDataLastTransactions;
    }
}
