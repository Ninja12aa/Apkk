package com.huawei.location.router.dispatch;

import com.huawei.location.lite.common.agc.AGCManager;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.SDKComponentType;
import com.huawei.location.router.BaseRouterTaskCallImpl;
import com.huawei.location.router.entity.RouterRequest;

/* loaded from: classes5.dex */
public abstract class DispatchBaseRunnable implements IDispatchExceptionListener {
    private static final String TAG = "DispatchBaseRunnable";
    protected BaseRouterTaskCallImpl apiRequest;
    protected RouterRequest routerRequest;

    public DispatchBaseRunnable(RouterRequest routerRequest) {
        this.routerRequest = routerRequest;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean agcAuth() {
        if (SDKComponentType.getComponentType() == 100) {
            return AGCManager.getInstance().checkAgc();
        }
        return true;
    }

    public BaseRouterTaskCallImpl getApiRequest() {
        return this.apiRequest;
    }

    public RouterRequest getRouterRequest() {
        return this.routerRequest;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void handlerErrorResult(int i) {
        ErrorTaskCall errorTaskCall = new ErrorTaskCall();
        errorTaskCall.setRouterRequest(this.routerRequest);
        errorTaskCall.onComplete(i);
    }

    @Override // com.huawei.location.router.dispatch.IDispatchExceptionListener
    public void onDispatchError(int i, String str) {
        if (i == 10001) {
            handlerErrorResult(10806);
            return;
        }
        LogLocation.e(TAG, "other error code :" + i + "msg:" + str);
    }

    public void setApiRequest(BaseRouterTaskCallImpl baseRouterTaskCallImpl) {
        this.apiRequest = baseRouterTaskCallImpl;
    }
}
