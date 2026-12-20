package com.huawei.hms.aaid.entity;

import com.huawei.hms.core.aidl.f;
import p373x8.a;

/* JADX INFO: loaded from: classes.dex */
public class TokenResp implements f {

    @a
    private String belongId;

    @a
    private String subjectId;

    @a
    private String token = "";

    @a
    private int retCode = 0;

    public String getBelongId() {
        return this.belongId;
    }

    public int getRetCode() {
        return this.retCode;
    }

    public String getSubjectId() {
        return this.subjectId;
    }

    public String getToken() {
        return this.token;
    }

    public void setBelongId(String str) {
        this.belongId = str;
    }

    public void setRetCode(int i10) {
        this.retCode = i10;
    }

    public void setSubjectId(String str) {
        this.subjectId = str;
    }

    public void setToken(String str) {
        this.token = str;
    }
}
