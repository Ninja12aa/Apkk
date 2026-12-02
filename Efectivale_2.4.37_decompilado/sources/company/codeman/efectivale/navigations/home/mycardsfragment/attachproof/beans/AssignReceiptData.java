package company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.beans;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class AssignReceiptData extends BaseBean {
    private float amount;
    private String description;
    private int idReceipt;

    public float getAmount() {
        return this.amount;
    }

    public String getDescription() {
        return this.description;
    }

    public int getIdReceipt() {
        return this.idReceipt;
    }

    public void setAmount(float f6) {
        this.amount = f6;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setIdReceipt(int i6) {
        this.idReceipt = i6;
    }
}
