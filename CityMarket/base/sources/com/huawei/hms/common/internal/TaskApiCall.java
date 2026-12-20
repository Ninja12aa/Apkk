package com.huawei.hms.common.internal;

import android.os.Parcelable;
import androidx.datastore.preferences.protobuf.C1443e;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.support.log.HMSLog;
import p214n8.a;
import p214n8.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class TaskApiCall<ClientT extends AnyClient, ResultT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Parcelable f22832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f22833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f22834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22835f;

    @Deprecated
    public TaskApiCall(String str, String str2) {
        this.f22835f = 1;
        this.f22830a = str;
        this.f22831b = str2;
        this.f22832c = null;
        this.f22833d = null;
    }

    public TaskApiCall(String str, String str2, String str3) {
        this.f22835f = 1;
        this.f22830a = str;
        this.f22831b = str2;
        this.f22832c = null;
        this.f22833d = str3;
    }

    public TaskApiCall(String str, String str2, String str3, int i10) {
        this.f22830a = str;
        this.f22831b = str2;
        this.f22832c = null;
        this.f22833d = str3;
        this.f22835f = i10;
    }

    public abstract void a(ClientT clientt, ResponseErrorCode responseErrorCode, String str, e<ResultT> eVar);

    public int getApiLevel() {
        return this.f22835f;
    }

    @Deprecated
    public int getMinApkVersion() {
        return 30000000;
    }

    public Parcelable getParcelable() {
        return this.f22832c;
    }

    public String getRequestJson() {
        return this.f22831b;
    }

    public a getToken() {
        return this.f22834e;
    }

    public String getTransactionId() {
        return this.f22833d;
    }

    public String getUri() {
        return this.f22830a;
    }

    public final void onResponse(ClientT clientt, ResponseErrorCode responseErrorCode, String str, e<ResultT> eVar) {
        a aVar = this.f22834e;
        String str2 = this.f22830a;
        if (aVar != null && aVar.a()) {
            StringBuilder sbQ = C1443e.q("This Task has been canceled, uri:", str2, ", transactionId:");
            sbQ.append(this.f22833d);
            HMSLog.i("TaskApiCall", sbQ.toString());
        } else {
            StringBuilder sbQ2 = C1443e.q("doExecute, uri:", str2, ", errorCode:");
            sbQ2.append(responseErrorCode.getErrorCode());
            sbQ2.append(", transactionId:");
            sbQ2.append(this.f22833d);
            HMSLog.i("TaskApiCall", sbQ2.toString());
            a(clientt, responseErrorCode, str, eVar);
        }
    }

    public void setApiLevel(int i10) {
        this.f22835f = i10;
    }

    public void setParcelable(Parcelable parcelable) {
        this.f22832c = parcelable;
    }

    public void setToken(a aVar) {
        this.f22834e = aVar;
    }

    public void setTransactionId(String str) {
        this.f22833d = str;
    }
}
