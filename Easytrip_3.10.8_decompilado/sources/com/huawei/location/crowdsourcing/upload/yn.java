package com.huawei.location.crowdsourcing.upload;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.gson.annotations.SerializedName;
import com.huawei.location.lite.common.log.LogLocation;
import java.util.Map;

/* loaded from: classes5.dex */
public class yn {

    /* renamed from: com.huawei.location.crowdsourcing.upload.yn$yn, reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private static class C0109yn extends com.huawei.location.crowdsourcing.upload.http.yn {

        @SerializedName("serverDomain")
        private String FB;

        @SerializedName(SDKConstants.PARAM_ACCESS_TOKEN)
        private String LW;

        @SerializedName("resCode")
        private int Vw = -1;

        @SerializedName("reason")
        private String yn;

        private C0109yn() {
        }

        public String FB() {
            String str = this.LW;
            return str == null ? "" : str;
        }

        public String LW() {
            String str = this.FB;
            return str == null ? "" : str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.huawei.location.crowdsourcing.upload.http.yn
        public boolean Vw() {
            return com.huawei.location.activity.model.Vw.Vw(this.Vw);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.huawei.location.crowdsourcing.upload.http.yn
        public String yn() {
            return com.huawei.location.activity.model.Vw.yn(this.Vw);
        }
    }

    public com.huawei.location.crowdsourcing.upload.entity.Vw yn(com.huawei.location.crowdsourcing.upload.entity.Vw vw, Map<String, String> map, String str) {
        LogLocation.i("GetServerDomain", "getDomainFromCloud start");
        com.huawei.location.crowdsourcing.upload.http.FB fb = new com.huawei.location.crowdsourcing.upload.http.FB(vw.yn, "/v2/getServerDomain");
        fb.yn(map).dC(vw.Vw, str).Vw(SDKConstants.PARAM_APP_ID, str);
        C0109yn c0109yn = (C0109yn) fb.yn(C0109yn.class);
        if (c0109yn != null) {
            return new com.huawei.location.crowdsourcing.upload.entity.Vw(c0109yn.LW(), c0109yn.FB());
        }
        LogLocation.i("GetServerDomain", "resp is null:");
        return null;
    }
}
