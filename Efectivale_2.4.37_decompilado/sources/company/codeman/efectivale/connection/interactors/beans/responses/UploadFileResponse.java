package company.codeman.efectivale.connection.interactors.beans.responses;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.base.BaseResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class UploadFileResponse extends BaseResponse {
    private UploadFileRequestBody data;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class UploadFileRequestBody extends BaseBean {
        private int ammount;
        private String description;
        private int idFile;
        private int idReceipt;

        public UploadFileRequestBody() {
        }

        public int getAmmount() {
            return this.ammount;
        }

        public String getDescription() {
            return this.description;
        }

        public int getIdFile() {
            return this.idFile;
        }

        public int getIdReceipt() {
            return this.idReceipt;
        }

        public void setAmmount(int i6) {
            this.ammount = i6;
        }

        public void setDescription(String str) {
            this.description = str;
        }

        public void setIdFile(int i6) {
            this.idFile = i6;
        }

        public void setIdReceipt(int i6) {
            this.idReceipt = i6;
        }
    }

    public UploadFileRequestBody getData() {
        return this.data;
    }

    public void setData(UploadFileRequestBody uploadFileRequestBody) {
        this.data = uploadFileRequestBody;
    }
}
