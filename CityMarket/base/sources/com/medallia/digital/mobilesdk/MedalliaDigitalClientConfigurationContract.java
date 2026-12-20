package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MedalliaDigitalClientConfigurationContract extends D {
    private long accessTokenValidationBufferTime;
    private Boolean blockNetworkInForm;
    private C2615v0 digitalAnalyticsConfigurationContract;
    private String getConfigEndPoint;
    private Integer httpRequestTimeout;
    private C2607t2 mediaCaptureConfiguration;
    private String ocqCUuidUrlPrefix;
    private String quarantineValidationEndpoint;
    private C2579o2 serverHttpRequestsConfiguration;
    private String submitUrlPrefix;
    private String submitUrlSuffix;

    public MedalliaDigitalClientConfigurationContract(JSONObject jSONObject) {
        try {
            if (jSONObject.has("serverHttpRequestsConfiguration") && !jSONObject.isNull("serverHttpRequestsConfiguration")) {
                this.serverHttpRequestsConfiguration = new C2579o2(jSONObject.getJSONObject("serverHttpRequestsConfiguration"));
            }
            if (jSONObject.has("httpRequestTimeout") && !jSONObject.isNull("httpRequestTimeout")) {
                this.httpRequestTimeout = Integer.valueOf(jSONObject.getInt("httpRequestTimeout"));
            }
            if (jSONObject.has("getConfigEndPoint") && !jSONObject.isNull("getConfigEndPoint")) {
                this.getConfigEndPoint = jSONObject.getString("getConfigEndPoint");
            }
            if (jSONObject.has("submitUrlPrefix") && !jSONObject.isNull("submitUrlPrefix")) {
                this.submitUrlPrefix = jSONObject.getString("submitUrlPrefix");
            }
            if (jSONObject.has("submitUrlSuffix") && !jSONObject.isNull("submitUrlSuffix")) {
                this.submitUrlSuffix = jSONObject.getString("submitUrlSuffix");
            }
            if (jSONObject.has("blockNetworkInForm") && !jSONObject.isNull("blockNetworkInForm")) {
                this.blockNetworkInForm = Boolean.valueOf(jSONObject.getBoolean("blockNetworkInForm"));
            }
            if (jSONObject.has("accessTokenValidationBufferTime") && !jSONObject.isNull("accessTokenValidationBufferTime")) {
                this.accessTokenValidationBufferTime = jSONObject.getLong("accessTokenValidationBufferTime");
            }
            if (jSONObject.has("digitalAnalyticsConfigurationContract") && !jSONObject.isNull("digitalAnalyticsConfigurationContract")) {
                this.digitalAnalyticsConfigurationContract = new C2615v0(jSONObject.getJSONObject("digitalAnalyticsConfigurationContract"));
            }
            if (jSONObject.has("mediaCaptureConfiguration") && !jSONObject.isNull("mediaCaptureConfiguration")) {
                this.mediaCaptureConfiguration = new C2607t2(jSONObject.getJSONObject("mediaCaptureConfiguration"));
            }
            if (jSONObject.has("quarantineValidationEndpoint") && !jSONObject.isNull("quarantineValidationEndpoint")) {
                this.quarantineValidationEndpoint = jSONObject.getString("quarantineValidationEndpoint");
            }
            if (!jSONObject.has("ocqCuuidUrlPrefix") || jSONObject.isNull("ocqCuuidUrlPrefix")) {
                return;
            }
            this.ocqCUuidUrlPrefix = jSONObject.getString("ocqCuuidUrlPrefix");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public long getAccessTokenValidationBufferTime() {
        return this.accessTokenValidationBufferTime;
    }

    public Boolean getBlockNetworkInForm() {
        return this.blockNetworkInForm;
    }

    public C2615v0 getDigitalAnalyticsConfigurationContract() {
        return this.digitalAnalyticsConfigurationContract;
    }

    public String getGetConfigEndPoint() {
        return this.getConfigEndPoint;
    }

    public Integer getHttpRequestTimeout() {
        return this.httpRequestTimeout;
    }

    public C2607t2 getMediaCaptureConfiguration() {
        return this.mediaCaptureConfiguration;
    }

    public String getOcqCUuidUrlPrefix() {
        return this.ocqCUuidUrlPrefix;
    }

    public String getQuarantineValidationEndpoint() {
        return this.quarantineValidationEndpoint;
    }

    public C2579o2 getServerHttpRequestsConfiguration() {
        return this.serverHttpRequestsConfiguration;
    }

    public String getSubmitUrlPrefix() {
        return this.submitUrlPrefix;
    }

    public String getSubmitUrlSuffix() {
        return this.submitUrlSuffix;
    }

    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder("{\"serverHttpRequestsConfiguration\":");
            C2579o2 c2579o2 = this.serverHttpRequestsConfiguration;
            String strI = "null";
            sb2.append(c2579o2 == null ? "null" : c2579o2.i());
            sb2.append(",\"httpRequestTimeout\":");
            sb2.append(this.httpRequestTimeout);
            sb2.append(",\"getConfigEndPoint\":");
            sb2.append(C2606t1.c(this.getConfigEndPoint));
            sb2.append(",\"submitUrlPrefix\":");
            sb2.append(C2606t1.c(this.submitUrlPrefix));
            sb2.append(",\"submitUrlSuffix\":");
            sb2.append(C2606t1.c(this.submitUrlSuffix));
            sb2.append(",\"blockNetworkInForm\":");
            sb2.append(this.blockNetworkInForm);
            sb2.append(",\"accessTokenValidationBufferTime\":");
            sb2.append(this.accessTokenValidationBufferTime);
            sb2.append(",\"digitalAnalyticsConfigurationContract\":");
            C2615v0 c2615v0 = this.digitalAnalyticsConfigurationContract;
            sb2.append(c2615v0 == null ? "null" : c2615v0.e());
            sb2.append(",\"mediaCaptureConfiguration\":");
            C2607t2 c2607t2 = this.mediaCaptureConfiguration;
            if (c2607t2 != null) {
                strI = c2607t2.i();
            }
            sb2.append(strI);
            sb2.append(",\"quarantineValidationEndpoint\":");
            sb2.append(C2606t1.c(this.quarantineValidationEndpoint));
            sb2.append(",\"ocqCuuidUrlPrefix\":");
            sb2.append(C2606t1.c(this.ocqCUuidUrlPrefix));
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
