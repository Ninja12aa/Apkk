package com.huawei.location.lite.common.plug;

import android.os.Bundle;

/* loaded from: classes5.dex */
public class PluginRespResult {
    private String body;
    private Bundle extraBundle;
    private StatusInfo statusInfo;
    private String transactionId;

    /* loaded from: classes5.dex */
    public static class StatusInfo {
        private final int errorCode;
        private final String errorMessage;
        private final int statusCode;

        public StatusInfo(int i, int i2, String str) {
            this.statusCode = i;
            this.errorCode = i2;
            this.errorMessage = str;
        }

        public int getErrorCode() {
            return this.errorCode;
        }

        public String getErrorMessage() {
            return this.errorMessage;
        }

        public int getStatusCode() {
            return this.statusCode;
        }
    }

    public PluginRespResult() {
    }

    public PluginRespResult(String str, StatusInfo statusInfo) {
        this.body = str;
        this.statusInfo = statusInfo;
    }

    public String getBody() {
        return this.body;
    }

    public Bundle getExtraInfo() {
        return this.extraBundle;
    }

    public StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public String getTransactionId() {
        return this.transactionId;
    }

    public void setBody(String str) {
        this.body = str;
    }

    public void setExtraData(Bundle bundle) {
        this.extraBundle = bundle;
    }

    public void setStatusInfo(StatusInfo statusInfo) {
        this.statusInfo = statusInfo;
    }

    public void setTransactionId(String str) {
        this.transactionId = str;
    }
}
