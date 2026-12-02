package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseRequest;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class UploadFileRequest extends BaseRequest {
    private boolean addFile;
    private float amount;
    private String description;
    private boolean generateReceipt;
    private String imgData;

    public float getAmount() {
        return this.amount;
    }

    public String getDescription() {
        return this.description;
    }

    public String getImgData() {
        return this.imgData;
    }

    public boolean isAddFile() {
        return this.addFile;
    }

    public boolean isGenerateReceipt() {
        return this.generateReceipt;
    }

    public void setAddFile(boolean z6) {
        this.addFile = z6;
    }

    public void setAmount(float f6) {
        this.amount = f6;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setGenerateReceipt(boolean z6) {
        this.generateReceipt = z6;
    }

    public void setImgData(String str) {
        this.imgData = str;
    }
}
