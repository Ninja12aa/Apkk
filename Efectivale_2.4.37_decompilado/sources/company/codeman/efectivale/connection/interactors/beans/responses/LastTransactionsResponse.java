package company.codeman.efectivale.connection.interactors.beans.responses;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataTransactionsCard;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class LastTransactionsResponse extends BaseResponse {
    private BodyDataLastTransactions data;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
