package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MedalliaDigitalClientConfigurationContract extends d0 {
    private long accessTokenValidationBufferTime;
    private Boolean analyticsEnabled;
    private String analyticsEndPoint;
    private j analyticsV2ConfigurationContract;
    private Boolean blockNetworkInForm;
    private String getConfigEndPoint;
    private Integer httpRequestTimeout;
    private z4 mediaCaptureConfiguration;
    private String ocqCUuidUrlPrefix;
    private String quarantineValidationEndpoint;
    private u4 serverHttpRequestsConfiguration;
    private String submitUrlPrefix;
    private String submitUrlSuffix;

    MedalliaDigitalClientConfigurationContract(JSONObject jSONObject) {
        try {
            if (jSONObject.has("serverHttpRequestsConfiguration") && !jSONObject.isNull("serverHttpRequestsConfiguration")) {
                this.serverHttpRequestsConfiguration = new u4(jSONObject.getJSONObject("serverHttpRequestsConfiguration"));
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
            if (jSONObject.has("analyticsEndPoint") && !jSONObject.isNull("analyticsEndPoint")) {
                this.analyticsEndPoint = jSONObject.getString("analyticsEndPoint");
            }
            if (jSONObject.has("analyticsEnabled") && !jSONObject.isNull("analyticsEnabled")) {
                this.analyticsEnabled = Boolean.valueOf(jSONObject.getBoolean("analyticsEnabled"));
            }
            if (jSONObject.has("accessTokenValidationBufferTime") && !jSONObject.isNull("accessTokenValidationBufferTime")) {
                this.accessTokenValidationBufferTime = jSONObject.getLong("accessTokenValidationBufferTime");
            }
            if (jSONObject.has("analyticsV2ConfigurationContract") && !jSONObject.isNull("analyticsV2ConfigurationContract")) {
                this.analyticsV2ConfigurationContract = new j(jSONObject.getJSONObject("analyticsV2ConfigurationContract"));
            }
            if (jSONObject.has("mediaCaptureConfiguration") && !jSONObject.isNull("mediaCaptureConfiguration")) {
                this.mediaCaptureConfiguration = new z4(jSONObject.getJSONObject("mediaCaptureConfiguration"));
            }
            if (jSONObject.has("quarantineValidationEndpoint") && !jSONObject.isNull("quarantineValidationEndpoint")) {
                this.quarantineValidationEndpoint = jSONObject.getString("quarantineValidationEndpoint");
            }
            if (!jSONObject.has("ocqCuuidUrlPrefix") || jSONObject.isNull("ocqCuuidUrlPrefix")) {
                return;
            }
            this.ocqCUuidUrlPrefix = jSONObject.getString("ocqCuuidUrlPrefix");
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    protected long getAccessTokenValidationBufferTime() {
        return this.accessTokenValidationBufferTime;
    }

    protected String getAnalyticsEndPoint() {
        return this.analyticsEndPoint;
    }

    j getAnalyticsV2ConfigurationContract() {
        return this.analyticsV2ConfigurationContract;
    }

    public Boolean getBlockNetworkInForm() {
        return this.blockNetworkInForm;
    }

    protected String getGetConfigEndPoint() {
        return this.getConfigEndPoint;
    }

    protected Integer getHttpRequestTimeout() {
        return this.httpRequestTimeout;
    }

    public z4 getMediaCaptureConfiguration() {
        return this.mediaCaptureConfiguration;
    }

    public String getOcqCUuidUrlPrefix() {
        return this.ocqCUuidUrlPrefix;
    }

    public String getQuarantineValidationEndpoint() {
        return this.quarantineValidationEndpoint;
    }

    protected u4 getServerHttpRequestsConfiguration() {
        return this.serverHttpRequestsConfiguration;
    }

    public String getSubmitUrlPrefix() {
        return this.submitUrlPrefix;
    }

    public String getSubmitUrlSuffix() {
        return this.submitUrlSuffix;
    }

    public Boolean isAnalyticsEnabled() {
        return this.analyticsEnabled;
    }

    protected String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"serverHttpRequestsConfiguration\":");
            u4 u4Var = this.serverHttpRequestsConfiguration;
            String str = com.google.maps.android.BuildConfig.TRAVIS;
            sb2.append(u4Var == null ? com.google.maps.android.BuildConfig.TRAVIS : u4Var.h());
            sb2.append(",\"httpRequestTimeout\":");
            sb2.append(this.httpRequestTimeout);
            sb2.append(",\"getConfigEndPoint\":");
            sb2.append(j3.c(this.getConfigEndPoint));
            sb2.append(",\"submitUrlPrefix\":");
            sb2.append(j3.c(this.submitUrlPrefix));
            sb2.append(",\"submitUrlSuffix\":");
            sb2.append(j3.c(this.submitUrlSuffix));
            sb2.append(",\"blockNetworkInForm\":");
            sb2.append(this.blockNetworkInForm);
            sb2.append(",\"analyticsEndPoint\":");
            sb2.append(j3.c(this.analyticsEndPoint));
            sb2.append(",\"analyticsEnabled\":");
            sb2.append(this.analyticsEnabled);
            sb2.append(",\"accessTokenValidationBufferTime\":");
            sb2.append(this.accessTokenValidationBufferTime);
            sb2.append(",\"analyticsV2ConfigurationContract\":");
            j jVar = this.analyticsV2ConfigurationContract;
            sb2.append(jVar == null ? com.google.maps.android.BuildConfig.TRAVIS : jVar.h());
            sb2.append(",\"mediaCaptureConfiguration\":");
            z4 z4Var = this.mediaCaptureConfiguration;
            if (z4Var != null) {
                str = z4Var.i();
            }
            sb2.append(str);
            sb2.append(",\"quarantineValidationEndpoint\":");
            sb2.append(j3.c(this.quarantineValidationEndpoint));
            sb2.append(",\"ocqCuuidUrlPrefix\":");
            sb2.append(j3.c(this.ocqCUuidUrlPrefix));
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }
}
