package com.huawei.location.activity;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.location.activity.util.JniUtils;
import com.huawei.location.base.activity.constant.ActivityErrorCode;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.exception.LocationServiceException;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.LoadSoUtil;
import com.huawei.location.lite.common.util.LocationUtil;
import com.huawei.location.lite.common.util.PreferencesHelper;
import com.huawei.location.lite.common.util.filedownload.DownLoadFileManager;
import com.huawei.location.lite.common.util.filedownload.DownloadFileParam;
import com.huawei.location.lite.common.util.filedownload.IDownloadResult;
import com.huawei.location.lite.common.util.filedownload.IDownloadSupport;
import com.huawei.location.lite.common.util.unzip.Un7Z;
import com.huawei.secure.android.common.encrypt.hash.FileSHA256;
import java.io.File;

/* loaded from: classes5.dex */
public class yn {
    private static boolean yn = false;
    private PreferencesHelper FB;
    private com.huawei.location.activity.callback.yn LW;
    private int Vw = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class Vw implements IDownloadResult {
        final /* synthetic */ String Vw;
        final /* synthetic */ String yn;

        Vw(String str, String str2) {
            this.yn = str;
            this.Vw = str2;
        }

        @Override // com.huawei.location.lite.common.util.filedownload.IDownloadResult
        public void onFail(int i, String str) {
            LogLocation.e("ModelFileManager", "download error errorCode:" + i + " errorDesc:" + str);
            if (i == 10005) {
                LogLocation.i("ModelFileManager", "download fail update the request time");
                yn.this.FB.saveLong(this.Vw, System.currentTimeMillis());
            }
            yn.yn(yn.this, this.yn);
        }

        @Override // com.huawei.location.lite.common.util.filedownload.IDownloadResult
        public void onSuccess(com.huawei.location.lite.common.util.filedownload.DownLoadFileBean downLoadFileBean, File file) {
            LogLocation.i("ModelFileManager", "download success:");
            if (downLoadFileBean == null || file == null) {
                LogLocation.e("ModelFileManager", "file or downLoadFileBean is null");
                yn.yn(yn.this, this.yn);
            } else {
                LogLocation.i("ModelFileManager", "file and downLoadFileBean is not null begin downLoadSuccessDeal");
                yn.yn(yn.this, this.yn, file, downLoadFileBean.getFileAccessInfo().getFileSha256(), downLoadFileBean.getFileAccessInfo().getVersion());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huawei.location.activity.yn$yn, reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class C0104yn implements IDownloadSupport {
        final /* synthetic */ String Vw;
        final /* synthetic */ String yn;

        C0104yn(String str, String str2) {
            this.yn = str;
            this.Vw = str2;
        }

        @Override // com.huawei.location.lite.common.util.filedownload.IDownloadSupport
        public boolean isSupportDownloadFile(com.huawei.location.lite.common.util.filedownload.DownLoadFileBean downLoadFileBean) {
            LogLocation.i("ModelFileManager", "is Support DownloadFile");
            return !yn.this.yn(ContextUtil.getContext(), this.Vw) || yn.yn(yn.this, downLoadFileBean.getFileAccessInfo().getVersion(), yn.this.FB.getString(this.yn));
        }
    }

    private void FB() {
        throw new LocationServiceException(10301, ActivityErrorCode.getErrorCodeMessage(10301) + ":end request.");
    }

    private void Vw() {
        if (this.Vw >= 3) {
            LogLocation.e("ModelFileManager", "maxTryTime failed, LoadSo is false");
            FB();
            throw null;
        }
        if (!yn) {
            yn = LoadSoUtil.loadSo("libml.so", com.huawei.location.activity.Vw.Vw);
            LogLocation.i("ModelFileManager", "loadLocalSo result:" + yn);
        }
        if (yn) {
            LogLocation.i("ModelFileManager", "hasLoadSo is true prepareLoadModelFile:");
            PreferencesHelper preferencesHelper = new PreferencesHelper("spModelFileName");
            this.FB = preferencesHelper;
            long j = preferencesHelper.getLong("spModelLastTime");
            LogLocation.i("ModelFileManager", "sp--lastTimeMillis:" + j);
            if (System.currentTimeMillis() - j >= 604800000 || !yn(ContextUtil.getContext(), "Ml_Location.net")) {
                LogLocation.i("ModelFileManager", "model file is not exists or determine whether the model file needs to be updated ");
                yn("Ml_Location.net", "activitityRecognition", HiAnalyticsConstant.KeyAndValue.NUMBER_01, "spModelVersionNum", "spModelLastTime");
                return;
            } else {
                LogLocation.i("ModelFileManager", "model file is exists and is not need update");
                yn();
                return;
            }
        }
        LogLocation.e("ModelFileManager", "hasLoadSo is false");
        this.Vw++;
        Vw();
    }

    private void yn() {
        int loadModelByAssets = JniUtils.loadModelByAssets(ContextUtil.getContext().getAssets(), com.huawei.location.activity.Vw.yn + "Ml_Location.net");
        if (loadModelByAssets != 0) {
            LogLocation.i("ModelFileManager", "Load ModelFile fail resultCode:" + loadModelByAssets);
            this.FB.saveString("spModelVersionNum", "-1");
            this.FB.saveLong("spModelLastTime", System.currentTimeMillis() - 604800000);
            FB();
            throw null;
        }
        LogLocation.i("ModelFileManager", "Load ModelFile success resultCode:" + loadModelByAssets);
        com.huawei.location.activity.callback.yn ynVar = this.LW;
        if (ynVar != null) {
            ynVar.modelFileLoadSuccess();
        }
    }

    private void yn(String str, String str2, String str3, String str4, String str5) {
        DownloadFileParam downloadFileParam = new DownloadFileParam();
        downloadFileParam.setFileName(str);
        downloadFileParam.setSaveFilePath(com.huawei.location.activity.Vw.yn);
        downloadFileParam.setServiceType(str2);
        downloadFileParam.setSubType(str3);
        new DownLoadFileManager(downloadFileParam, new C0104yn(str4, str)).startDownloadTask(new Vw(str, str5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean yn(Context context, String str) {
        File file;
        if (TextUtils.isEmpty(str)) {
            LogLocation.e("ModelFileManager", "file is empty");
            return false;
        }
        LogLocation.d("ModelFileManager", "judgement the file exists");
        if (str.equals("activity.7z")) {
            file = new File(com.huawei.location.activity.Vw.Vw + File.separator + "libml.so");
        } else {
            file = new File(LocationUtil.getFilePath(context) + File.separator + str);
        }
        LogLocation.i("ModelFileManager", "file is not empty");
        return file.exists();
    }

    static boolean yn(yn ynVar, String str, String str2) {
        ynVar.getClass();
        LogLocation.i("ModelFileManager", "versionNumFromServer is: " + str + ", versionNumSp is: " + str2);
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.compareTo(str2) <= 0) ? false : true;
    }

    private boolean yn(String str) {
        return new File(str).delete();
    }

    static void yn(yn ynVar, String str) {
        ynVar.getClass();
        if (str.equals("activity.7z") && ynVar.yn(ContextUtil.getContext(), str)) {
            LogLocation.i("ModelFileManager", "so file is exists");
            ynVar.Vw();
        } else if (str.equals("Ml_Location.net") && ynVar.yn(ContextUtil.getContext(), "Ml_Location.net")) {
            LogLocation.i("ModelFileManager", "model file is exists");
            ynVar.yn();
        } else {
            LogLocation.e("ModelFileManager", "model or so file is not exists");
            ynVar.FB();
            throw null;
        }
    }

    static void yn(yn ynVar, String str, File file, String str2, String str3) {
        ynVar.getClass();
        boolean validateFileSHA256 = FileSHA256.validateFileSHA256(file, str2);
        StringBuilder sb = new StringBuilder();
        String str4 = com.huawei.location.activity.Vw.yn;
        sb.append(str4);
        sb.append(str);
        String sb2 = sb.toString();
        if (!str.equals("activity.7z")) {
            if (!validateFileSHA256) {
                LogLocation.e("ModelFileManager", "model file is not integrity");
                ynVar.FB.saveString("spModelVersionNum", "-1");
                ynVar.FB.saveLong("spModelLastTime", System.currentTimeMillis() - 604800000);
                ynVar.FB();
                throw null;
            }
            LogLocation.i("ModelFileManager", "file is integrity");
            LogLocation.i("ModelFileManager", "save file success");
            ynVar.FB.saveString("spModelVersionNum", str3);
            ynVar.FB.saveLong("spModelLastTime", System.currentTimeMillis());
            ynVar.yn();
            return;
        }
        if (!validateFileSHA256) {
            LogLocation.e("ModelFileManager", "so file is not integrity");
            ynVar.FB.saveString("spSoVersionNum", "-1");
            ynVar.FB.saveLong("spSoLastTime", System.currentTimeMillis() - 604800000);
            ynVar.FB();
            throw null;
        }
        if (!new Un7Z().doUnzip(sb2, str4)) {
            LogLocation.i("ModelFileManager", "unzip file fail!");
            ynVar.FB();
            throw null;
        }
        ynVar.FB.saveString("spSoVersionNum", str3);
        ynVar.FB.saveLong("spSoLastTime", System.currentTimeMillis());
        LogLocation.i("ModelFileManager", "unzip file success!");
        ynVar.yn(sb2);
        ynVar.Vw();
    }

    public void yn(com.huawei.location.activity.callback.yn ynVar) {
        this.LW = ynVar;
        PreferencesHelper preferencesHelper = new PreferencesHelper("spSoFileName");
        this.FB = preferencesHelper;
        long j = preferencesHelper.getLong("spSoLastTime");
        LogLocation.i("ModelFileManager", "sp--lastTimeMillis:" + j);
        if (System.currentTimeMillis() - j >= 604800000 || !yn(ContextUtil.getContext(), "activity.7z")) {
            LogLocation.i("ModelFileManager", "so file is not exists or determine whether the model file needs to be updated ");
            yn("activity.7z", "activityRecognitionSo", "mlso", "spSoVersionNum", "spSoLastTime");
        } else {
            LogLocation.i("ModelFileManager", "so file is exists and is not need update");
            Vw();
        }
    }
}
