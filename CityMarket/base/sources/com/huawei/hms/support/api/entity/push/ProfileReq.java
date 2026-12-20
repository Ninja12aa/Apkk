package com.huawei.hms.support.api.entity.push;

import com.huawei.hms.core.aidl.f;
import p183l7.h;
import p373x8.a;

/* JADX INFO: loaded from: classes3.dex */
public class ProfileReq implements f {

    @a
    private int operation;

    @a
    private String pkgName;

    @a
    private String profileId;

    @a
    private String subjectId;

    @a
    private int type;

    public int getOperation() {
        return this.operation;
    }

    public String getPkgName() {
        return this.pkgName;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public String getSubjectId() {
        return this.subjectId;
    }

    public int getType() {
        return this.type;
    }

    public void setOperation(int i10) {
        this.operation = i10;
    }

    public void setPkgName(String str) {
        this.pkgName = str;
    }

    public void setProfileId(String str) {
        this.profileId = str;
    }

    public void setSubjectId(String str) {
        this.subjectId = str;
    }

    public void setType(int i10) {
        this.type = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getName());
        sb2.append("{ pkgName: ");
        sb2.append(this.pkgName);
        sb2.append(",subjectId: ");
        sb2.append(this.subjectId);
        sb2.append(",operation: ");
        sb2.append(this.operation);
        sb2.append(" type: ");
        return h.g(sb2, this.type, "}");
    }
}
