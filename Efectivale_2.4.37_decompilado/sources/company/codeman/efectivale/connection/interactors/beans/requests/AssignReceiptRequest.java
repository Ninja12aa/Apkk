package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseRequest;
import company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.beans.AssignReceiptData;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class AssignReceiptRequest extends BaseRequest {
    private int idTransacion;
    private List<AssignReceiptData> receiptToAdd;

    public int getIdTransacion() {
        return this.idTransacion;
    }

    public List<AssignReceiptData> getReceiptToAdd() {
        return this.receiptToAdd;
    }

    public void setIdTransacion(int i6) {
        this.idTransacion = i6;
    }

    public void setReceiptToAdd(List<AssignReceiptData> list) {
        this.receiptToAdd = list;
    }
}
