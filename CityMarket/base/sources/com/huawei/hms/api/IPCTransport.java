package com.huawei.hms.api;

import android.os.Bundle;
import com.huawei.hms.core.aidl.d;
import com.huawei.hms.core.aidl.f;
import com.huawei.hms.core.aidl.g;
import com.huawei.hms.core.aidl.i;
import com.huawei.hms.support.api.client.AidlApiClient;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.InnerApiClient;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.api.transport.DatagramTransport;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes.dex */
public class IPCTransport implements DatagramTransport {
    private static final String TAG = "IPCTransport";
    private int apiLevel;
    private final f mEntity;
    private final Class<? extends f> mResponseClass;
    private final String mURI;

    public IPCTransport(String str, f fVar, Class<? extends f> cls) {
        this.mURI = str;
        this.mEntity = fVar;
        this.mResponseClass = cls;
    }

    public IPCTransport(String str, f fVar, Class<? extends f> cls, int i10) {
        this.mURI = str;
        this.mEntity = fVar;
        this.mResponseClass = cls;
        this.apiLevel = i10;
    }

    private int syncCall(ApiClient apiClient, d dVar) {
        if (!(apiClient instanceof InnerApiClient)) {
            if (apiClient instanceof AidlApiClient) {
                AidlApiClient aidlApiClient = (AidlApiClient) apiClient;
                com.huawei.hms.core.aidl.c cVar = new com.huawei.hms.core.aidl.c(this.mURI, ProtocolNegotiate.getInstance().getVersion());
                g gVarA = com.huawei.hms.core.aidl.b.a(cVar.f22847c);
                f fVar = this.mEntity;
                Bundle bundle = new Bundle();
                gVarA.c(bundle, fVar);
                cVar.f22848d = bundle;
                try {
                    aidlApiClient.getService().F3(cVar, dVar);
                    return 0;
                } catch (Exception e10) {
                    HMSLog.e(TAG, "sync call ex:" + e10);
                }
            }
            return CommonCode.ErrorCode.INTERNAL_ERROR;
        }
        com.huawei.hms.core.aidl.c cVar2 = new com.huawei.hms.core.aidl.c(this.mURI, ProtocolNegotiate.getInstance().getVersion());
        g gVarA2 = com.huawei.hms.core.aidl.b.a(cVar2.f22847c);
        f fVar2 = this.mEntity;
        Bundle bundle2 = new Bundle();
        gVarA2.c(bundle2, fVar2);
        cVar2.f22848d = bundle2;
        i iVar = new i();
        apiClient.getAppID();
        apiClient.getPackageName();
        iVar.f22851a = ((AidlApiClient) apiClient).getApiNameList();
        apiClient.getSessionId();
        Bundle bundle3 = new Bundle();
        gVarA2.c(bundle3, iVar);
        cVar2.f22846b = bundle3;
        try {
            AidlApiClient aidlApiClient2 = (AidlApiClient) apiClient;
            if (aidlApiClient2.getService() == null) {
                HMSLog.e(TAG, "HuaweiApiClient is not binded to service yet.");
                return CommonCode.ErrorCode.INTERNAL_ERROR;
            }
            aidlApiClient2.getService().F3(cVar2, dVar);
            return 0;
        } catch (Exception e11) {
            HMSLog.e(TAG, "sync call ex:" + e11);
            return CommonCode.ErrorCode.INTERNAL_ERROR;
        }
    }

    @Override // com.huawei.hms.support.api.transport.DatagramTransport
    public final void post(ApiClient apiClient, DatagramTransport.a aVar) {
        send(apiClient, aVar);
    }

    @Override // com.huawei.hms.support.api.transport.DatagramTransport
    public final void send(ApiClient apiClient, DatagramTransport.a aVar) {
        int iSyncCall = syncCall(apiClient, new IPCCallback(this.mResponseClass, aVar));
        if (iSyncCall == 0 || aVar == null) {
            return;
        }
        aVar.a(iSyncCall, null);
    }
}
