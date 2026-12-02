package com.huawei.location.lite.common.util.filedownload;

import android.os.Parcelable;
import com.huawei.location.lite.common.chain.Data;
import com.huawei.location.lite.common.chain.Result;
import com.huawei.location.lite.common.chain.Task;
import com.huawei.location.lite.common.chain.TaskRequest;
import com.huawei.location.lite.common.log.LogLocation;

/* loaded from: classes5.dex */
public class DownloadBaseTask implements Task {
    private static final String TAG = "DownloadBaseTask";
    protected Task.Chain downloadChain;
    protected DownloadFileParam downloadFileParam;
    protected TaskRequest taskRequest;

    @Override // com.huawei.location.lite.common.chain.Task
    public void runTask(Task.Chain chain) {
        this.downloadChain = chain;
        TaskRequest request = chain.getRequest();
        this.taskRequest = request;
        Parcelable parcelable = request.getInputData().getParcelable(DownloadConstants.PARAM_DOWNLOAD_FILE);
        if (parcelable instanceof DownloadFileParam) {
            this.downloadFileParam = (DownloadFileParam) parcelable;
        } else {
            setNextFail(10000, "param error");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setNextFail(int i, String str) {
        LogLocation.e(TAG, "download  failed:" + i + "desc:" + str);
        this.taskRequest.setResult(Result.failure(new Data.Builder().putInt(DownloadConstants.DOWONLOAD_RESULT_CODE_KEY, i).putString(DownloadConstants.DOWONLOAD_RESULT_DESC_KEY, str).build()), this.downloadChain);
    }
}
