package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class RequestAmountRequest extends BaseBean {
    private double amount;
    private String comment;
    private String idCard;

    public Double getAmount() {
        return Double.valueOf(this.amount);
    }

    public String getComment() {
        return this.comment;
    }

    public String getIdCard() {
        return this.idCard;
    }

    public void setAmount(Double d6) {
        this.amount = d6.doubleValue();
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public void setIdCard(String str) {
        this.idCard = str;
    }
}
