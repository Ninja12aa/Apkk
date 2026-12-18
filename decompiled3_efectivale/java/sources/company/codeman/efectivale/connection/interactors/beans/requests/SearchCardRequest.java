package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class SearchCardRequest extends BaseBean {
    private String cardNumber;
    private int cardType;

    public String getCardNumber() {
        return this.cardNumber;
    }

    public int getCardType() {
        return this.cardType;
    }

    public void setCardNumber(String str) {
        this.cardNumber = str;
    }

    public void setCardType(int i6) {
        this.cardType = i6;
    }
}
