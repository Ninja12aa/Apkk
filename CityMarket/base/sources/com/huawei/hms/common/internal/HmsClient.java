package com.huawei.hms.common.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.adapter.BaseAdapter;
import com.huawei.hms.core.aidl.f;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.log.HMSLog;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class HmsClient extends BaseHmsClient implements AnyClient {

    public static class a implements BaseAdapter.BaseCallBack {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AnyClient.CallBack f22791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WeakReference<HmsClient> f22792b;

        public a(HmsClient hmsClient, AnyClient.CallBack callBack) {
            this.f22791a = callBack;
            this.f22792b = new WeakReference<>(hmsClient);
        }

        @Override // com.huawei.hms.adapter.BaseAdapter.BaseCallBack
        public void onComplete(String str, String str2, Parcelable parcelable) {
            WeakReference<HmsClient> weakReference = this.f22792b;
            AnyClient.CallBack callBack = this.f22791a;
            if (parcelable == null) {
                if (callBack == null) {
                    return;
                }
                ResponseHeader responseHeader = new ResponseHeader();
                if (!responseHeader.fromJson(str)) {
                    callBack.onCallback(new ResponseHeader(1, CommonCode.ErrorCode.ARGUMENTS_INVALID, "response header json error"), new JSONObject().toString());
                    return;
                }
                HMSLog.i("HmsClient", "receive msg " + responseHeader);
                String sessionId = responseHeader.getSessionId();
                HmsClient hmsClient = weakReference.get();
                if (hmsClient != null) {
                    hmsClient.updateSessionId(sessionId);
                }
                callBack.onCallback(responseHeader, str2);
                return;
            }
            if (callBack == null) {
                return;
            }
            ResponseHeader responseHeader2 = new ResponseHeader();
            if (!responseHeader2.fromJson(str)) {
                callBack.onCallback(new ResponseHeader(1, CommonCode.ErrorCode.ARGUMENTS_INVALID, "response header json error"), new JSONObject().toString());
                return;
            }
            responseHeader2.setParcelable(parcelable);
            HMSLog.i("HmsClient", "receive msg " + responseHeader2);
            String sessionId2 = responseHeader2.getSessionId();
            HmsClient hmsClient2 = weakReference.get();
            if (hmsClient2 != null) {
                hmsClient2.updateSessionId(sessionId2);
            }
            callBack.onCallback(responseHeader2, str2);
        }

        @Override // com.huawei.hms.adapter.BaseAdapter.BaseCallBack
        public void onError(String str) {
            AnyClient.CallBack callBack = this.f22791a;
            if (callBack == null) {
                return;
            }
            ResponseWrap responseWrap = new ResponseWrap(new ResponseHeader());
            if (!responseWrap.fromJson(str)) {
                callBack.onCallback(new ResponseHeader(1, CommonCode.ErrorCode.ARGUMENTS_INVALID, "response header json error"), new JSONObject().toString());
                return;
            }
            HMSLog.i("HmsClient", "receive msg " + responseWrap);
            ResponseHeader responseHeader = responseWrap.getResponseHeader();
            String sessionId = responseHeader.getSessionId();
            HmsClient hmsClient = this.f22792b.get();
            if (hmsClient != null) {
                hmsClient.updateSessionId(sessionId);
            }
            callBack.onCallback(responseHeader, responseWrap.getBody());
        }
    }

    public HmsClient(Context context, ClientSettings clientSettings, BaseHmsClient.OnConnectionFailedListener onConnectionFailedListener, BaseHmsClient.ConnectionCallbacks connectionCallbacks) {
        super(context, clientSettings, onConnectionFailedListener, connectionCallbacks);
    }

    @Override // com.huawei.hms.common.internal.AnyClient
    public void post(f fVar, String str, AnyClient.CallBack callBack) {
        if (callBack == null) {
            HMSLog.e("HmsClient", "callback is invalid, discard.");
            return;
        }
        if (!(fVar instanceof RequestHeader) || str == null) {
            HMSLog.e("HmsClient", "arguments is invalid.");
            callBack.onCallback(new ResponseHeader(1, CommonCode.ErrorCode.ARGUMENTS_INVALID, "Args is invalid"), new JSONObject().toString());
            return;
        }
        if (!isConnected()) {
            HMSLog.i("HmsClient", "No connection now, the connection status:" + getConnectionStatus());
            if (getConnectionStatus() != 6) {
                HMSLog.e("HmsClient", "post failed for not connected.");
                callBack.onCallback(new ResponseHeader(1, CommonCode.ErrorCode.INTERNAL_ERROR, "Not Connected"), new JSONObject().toString());
                return;
            } else {
                HMSLog.i("HmsClient", "in timeout-disconnect status, need to bind again.");
                a();
            }
        }
        RequestHeader requestHeader = (RequestHeader) fVar;
        HMSLog.i("HmsClient", "post msg " + requestHeader);
        ClientSettings clientSettings = this.f22762c;
        Activity cpActivity = clientSettings.getCpActivity();
        boolean z10 = cpActivity == null;
        if (z10) {
            HMSLog.i("HmsClient", "Activity is null for " + clientSettings.getAppID());
        }
        (z10 ? new BaseAdapter(this) : new BaseAdapter(this, cpActivity)).baseRequest(requestHeader.toJson(), str, requestHeader.getParcelable(), new a(this, callBack));
    }

    public void updateSessionId(String str) {
        if (TextUtils.isEmpty(this.f22764e)) {
            this.f22764e = str;
        }
    }
}
