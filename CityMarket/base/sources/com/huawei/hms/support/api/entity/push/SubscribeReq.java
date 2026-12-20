package com.huawei.hms.support.api.entity.push;

import android.content.Context;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.config.impl.AGConnectServicesConfigImpl;
import com.huawei.hms.core.aidl.f;
import com.huawei.hms.utils.Util;
import p373x8.a;

/* JADX INFO: loaded from: classes3.dex */
public class SubscribeReq implements f {

    @a
    private String appId;

    @a
    private boolean isFastApp = false;

    @a
    private String operation;

    @a
    private String packageName;

    @a
    private String projectId;

    @a
    private String subjectId;

    @a
    private String token;

    @a
    private String topic;

    public SubscribeReq() {
    }

    public SubscribeReq(Context context, String str, String str2) {
        this.packageName = context.getPackageName();
        this.operation = str;
        this.topic = str2;
        this.appId = Util.getAppId(context);
        this.projectId = ((AGConnectServicesConfigImpl) AGConnectServicesConfig.d(context)).a("client/project_id");
    }

    public String getAppId() {
        return this.appId;
    }

    public String getOperation() {
        return this.operation;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getProjectId() {
        return this.projectId;
    }

    public String getSubjectId() {
        return this.subjectId;
    }

    public String getToken() {
        return this.token;
    }

    public String getTopic() {
        return this.topic;
    }

    public boolean isFastApp() {
        return this.isFastApp;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setFastApp(boolean z10) {
        this.isFastApp = z10;
    }

    public void setOperation(String str) {
        this.operation = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setProjectId(String str) {
        this.projectId = str;
    }

    public void setSubjectId(String str) {
        this.subjectId = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setTopic(String str) {
        this.topic = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SubscribeReq{packageName='");
        sb2.append(this.packageName);
        sb2.append("', operation='");
        return p246p8.a.h(this.operation, "'}", sb2);
    }
}
