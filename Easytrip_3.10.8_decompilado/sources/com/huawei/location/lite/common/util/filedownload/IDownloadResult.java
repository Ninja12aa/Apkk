package com.huawei.location.lite.common.util.filedownload;

import java.io.File;

/* loaded from: classes5.dex */
public interface IDownloadResult {
    void onFail(int i, String str);

    void onSuccess(DownLoadFileBean downLoadFileBean, File file);
}
