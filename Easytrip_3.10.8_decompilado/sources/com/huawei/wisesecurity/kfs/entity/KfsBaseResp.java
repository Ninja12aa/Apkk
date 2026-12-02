package com.huawei.wisesecurity.kfs.entity;

/* loaded from: classes5.dex */
public class KfsBaseResp {
    private int errorCode;
    private String errorMessage;

    public KfsBaseResp() {
        this.errorCode = 0;
    }

    public KfsBaseResp(int i, String str) {
        this.errorCode = i;
        this.errorMessage = str;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public int getStatusCode() {
        return this.errorCode == 0 ? 0 : 1;
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }
}
