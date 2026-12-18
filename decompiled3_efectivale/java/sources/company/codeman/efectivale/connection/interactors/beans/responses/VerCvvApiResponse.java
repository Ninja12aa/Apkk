package company.codeman.efectivale.connection.interactors.beans.responses;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
