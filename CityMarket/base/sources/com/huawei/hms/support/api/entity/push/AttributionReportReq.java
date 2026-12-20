package com.huawei.hms.support.api.entity.push;

import com.huawei.hms.core.aidl.f;
import p373x8.a;

/* JADX INFO: loaded from: classes3.dex */
public class AttributionReportReq implements f {

    @a
    String appVersion;

    @a
    String campaignId;

    @a
    int eventId;

    @a
    String haStorageId;

    @a
    String msgId;

    @a
    String pkgName;

    @a
    String reqPermission;

    @a
    long timeStamp;

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getCampaignId() {
        return this.campaignId;
    }

    public int getEventId() {
        return this.eventId;
    }

    public String getHaStorageId() {
        return this.haStorageId;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public String getPkgName() {
        return this.pkgName;
    }

    public String getReqPermission() {
        return this.reqPermission;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setCampaignId(String str) {
        this.campaignId = str;
    }

    public void setEventId(int i10) {
        this.eventId = i10;
    }

    public void setHaStorageId(String str) {
        this.haStorageId = str;
    }

    public void setMsgId(String str) {
        this.msgId = str;
    }

    public void setPkgName(String str) {
        this.pkgName = str;
    }

    public void setReqPermission(String str) {
        this.reqPermission = str;
    }

    public void setTimeStamp(long j10) {
        this.timeStamp = j10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(" { eventId:");
        sb2.append(this.eventId);
        sb2.append(" pkgName:");
        return p246p8.a.h(this.pkgName, "}", sb2);
    }
}
