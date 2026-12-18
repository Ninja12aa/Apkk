package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class RefundAmountRequest extends BaseBean {
    private double amount;
    private int cardType;
    private String idCard;

    public double getAmount() {
        return this.amount;
    }

    public String getIdCard() {
        return this.idCard;
    }

    public int getTypeCard() {
        return this.cardType;
    }

    public void setAmount(double d6) {
        this.amount = d6;
    }

    public void setIdCard(String str) {
        this.idCard = str;
    }

    public void setTypeCard(int i6) {
        this.cardType = i6;
    }
}
