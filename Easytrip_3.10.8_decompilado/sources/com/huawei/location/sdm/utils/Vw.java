package com.huawei.location.sdm.utils;

import com.huawei.location.lite.common.util.filedownload.DownLoadFileBean;
import com.huawei.location.lite.common.util.filedownload.IDownloadSupport;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class Vw implements IDownloadSupport {
    final /* synthetic */ yn yn;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Vw(yn ynVar) {
        this.yn = ynVar;
    }

    @Override // com.huawei.location.lite.common.util.filedownload.IDownloadSupport
    public boolean isSupportDownloadFile(DownLoadFileBean downLoadFileBean) {
        String str;
        String version = downLoadFileBean.getFileAccessInfo().getVersion();
        if (this.yn.Vw()) {
            yn ynVar = this.yn;
            str = ynVar.Vw;
            if (!yn.yn(ynVar, version, str)) {
                return false;
            }
        }
        return true;
    }
}
