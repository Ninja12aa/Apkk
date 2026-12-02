package company.codeman.efectivale.connection.interactors.beans.responses;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class VerCvvApiResponse extends BaseResponse {
    private String timestamp;
    private String status = "";
    private String data = "";
    private String llaveSesion = "";

    public String getData() {
        return this.data;
    }

    public String getLlaveSesion() {
        return this.llaveSesion;
    }

    public String getStatus() {
        return this.status;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setLlaveSesion(String str) {
        this.llaveSesion = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setTimestamp(String str) {
        this.timestamp = str;
    }

    @Override // company.codeman.efectivale.base.BaseBean
    public String toString() {
        return "VerCvvApiResponse{status='" + this.status + "', codeResponse=" + getCodeResponse() + ", message='" + getMessage() + "', data='" + this.data + "'}";
    }
}
