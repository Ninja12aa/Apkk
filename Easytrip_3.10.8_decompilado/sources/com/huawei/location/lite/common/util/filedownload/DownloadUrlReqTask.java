package com.huawei.location.lite.common.util.filedownload;

import android.text.TextUtils;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.chain.Data;
import com.huawei.location.lite.common.chain.Result;
import com.huawei.location.lite.common.chain.Task;
import com.huawei.location.lite.common.grs.LocationNlpGrsHelper;
import com.huawei.location.lite.common.http.HttpClientEx;
import com.huawei.location.lite.common.http.exception.OnErrorException;
import com.huawei.location.lite.common.http.exception.OnFailureException;
import com.huawei.location.lite.common.http.request.BaseRequest;
import com.huawei.location.lite.common.http.request.HeadBuilder;
import com.huawei.location.lite.common.http.request.RequestJsonBody;
import com.huawei.location.lite.common.log.LogLocation;
import java.util.UUID;

/* loaded from: classes5.dex */
public class DownloadUrlReqTask extends DownloadBaseTask {
    private static final String TAG = "ReqDownloadUrlTask";

    /* JADX WARN: Multi-variable type inference failed */
    private void requestDownloadUrl(String str, String str2) {
        StringBuilder sb;
        String str3;
        OnFailureException onFailureException;
        try {
            DownLoadFileBean downLoadFileBean = (DownLoadFileBean) new HttpClientEx(ContextUtil.getHMSContext()).newSubmit(new BaseRequest.Builder(DownloadConstants.REQUEST_DOWNLOAD_FILE).setHeads(new HeadBuilder(UUID.randomUUID().toString())).setBody(new RequestJsonBody.Builder().add(DownloadConstants.PARAM_SERVICE_TYPE, str).add(DownloadConstants.PARAM_SUB_TYPE, str2).build()).setBaseUrl(LocationNlpGrsHelper.getGrsHostAddress("com.huawei.hms.location")).setMethod("POST").build()).execute(DownLoadFileBean.class);
            LogLocation.i(TAG, "url request success url and fileVersion:" + downLoadFileBean.getFileAccessInfo().getVersion());
            setNextSuccess(downLoadFileBean);
        } catch (OnErrorException e) {
            sb = new StringBuilder("apiErrorCode====");
            sb.append(e.getApiCode());
            sb.append("apiErrorMsg=====");
            str3 = e.getApiMsg();
            onFailureException = e;
            sb.append(str3);
            LogLocation.e(TAG, sb.toString());
            setNextFail(onFailureException.getErrorCode().code, onFailureException.getErrorCode().msg);
        } catch (OnFailureException e2) {
            sb = new StringBuilder("errorCode====");
            sb.append(e2.getErrorCode().code);
            sb.append("errorMsg=====");
            str3 = e2.getErrorCode().msg;
            onFailureException = e2;
            sb.append(str3);
            LogLocation.e(TAG, sb.toString());
            setNextFail(onFailureException.getErrorCode().code, onFailureException.getErrorCode().msg);
        }
    }

    private void setNextSuccess(DownLoadFileBean downLoadFileBean) {
        this.taskRequest.setResult(Result.success(new Data.Builder().putAll(this.taskRequest.getOutputData()).putParcelable(DownloadConstants.REQUEST_DOWNLOAD_FILE_BEAN, downLoadFileBean).build()), this.downloadChain);
    }

    @Override // com.huawei.location.lite.common.util.filedownload.DownloadBaseTask, com.huawei.location.lite.common.chain.Task
    public void runTask(Task.Chain chain) {
        super.runTask(chain);
        DownloadFileParam downloadFileParam = this.downloadFileParam;
        if (downloadFileParam == null) {
            setNextFail(10000, "param error");
            return;
        }
        String serviceType = downloadFileParam.getServiceType();
        String subType = this.downloadFileParam.getSubType();
        if (TextUtils.isEmpty(serviceType) || TextUtils.isEmpty(subType)) {
            setNextFail(10000, "param error");
        } else {
            requestDownloadUrl(serviceType, subType);
        }
    }
}
