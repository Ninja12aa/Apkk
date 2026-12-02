package com.huawei.location.lite.common.util.unzip;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.plug.PluginManager;
import com.huawei.location.lite.common.plug.PluginReqMessage;
import com.huawei.location.lite.common.report.ReportBuilder;
import com.huawei.location.lite.common.report.Tracker;
import com.huawei.location.lite.common.util.GsonUtil;
import com.huawei.location.lite.common.util.SDKComponentType;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* loaded from: classes5.dex */
public class AssetUnZipManager {
    private static final int ASSET_FOR_ERROR = 100;
    private static final String TAG = "AssetUnZipManager";
    private static final int UN7Z_ERROR = 101;
    private String assetDirPath;
    private int errorCode;
    private List<String> filterZipDirs;
    private List<String> filterZipFiles;
    private IUnzip iUnzip;
    private final int maxTryTimes;
    private int tryTime;

    public AssetUnZipManager() {
        this(null, new Un7Z());
    }

    public AssetUnZipManager(String str, IUnzip iUnzip) {
        this.maxTryTimes = 3;
        this.tryTime = 0;
        this.errorCode = 101;
        this.assetDirPath = str;
        this.iUnzip = iUnzip;
    }

    public static File createFileFromInputStream(Context context, String str, String str2) {
        File file = new File(context.getCacheDir(), str);
        if (!TextUtils.isEmpty(str2)) {
            str = str2 + File.separator + str;
        }
        try {
            InputStream open = context.getAssets().open(str, 3);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = open.read(bArr);
                        if (read <= 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    }
                    fileOutputStream.close();
                    open.close();
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            LogLocation.e(TAG, "createFileFromInputStream : IOException");
        }
        return file;
    }

    private void reportAssetUnZipResult() {
        ReportBuilder reportBuilder = new ReportBuilder();
        reportBuilder.setApiName(TAG);
        reportBuilder.setErrorCode(String.valueOf(this.errorCode));
        if (SDKComponentType.getComponentType() != 200) {
            Tracker.getInstance().onMaintEvent(reportBuilder);
            Tracker.getInstance().onOperationEvent(reportBuilder);
            return;
        }
        PluginReqMessage pluginReqMessage = new PluginReqMessage();
        pluginReqMessage.setData(GsonUtil.getInstance().toJson(reportBuilder));
        Bundle bundle = new Bundle();
        bundle.putString("report_type", "event_operation");
        pluginReqMessage.setExtraData(bundle);
        PluginManager.getInstance().startFunction(102, "report", pluginReqMessage, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean copyZipFileFromAssets(String str) {
        int i = 0;
        if (this.tryTime >= 3) {
            LogLocation.e(TAG, "maxTryTime failed");
            reportAssetUnZipResult();
            return false;
        }
        try {
            String[] list = ContextUtil.getContext().getAssets().list(this.assetDirPath);
            if (list == null || list.length <= 0) {
                LogLocation.e(TAG, "jnilib  asset file have not content");
                this.errorCode = 100;
            } else {
                boolean z = false;
                while (i < list.length) {
                    try {
                        if (this.iUnzip.isSupportUnZip(list[i])) {
                            File createFileFromInputStream = createFileFromInputStream(ContextUtil.getContext(), list[i], this.assetDirPath);
                            z = this.iUnzip.doUnzip(createFileFromInputStream.getCanonicalPath(), str, this.filterZipDirs, this.filterZipFiles);
                            if (!createFileFromInputStream.delete()) {
                                LogLocation.e(TAG, "delete file exception");
                            }
                        }
                        i++;
                    } catch (IOException unused) {
                        i = z ? 1 : 0;
                        LogLocation.e(TAG, "copyFileFromAssets stream get asset exception");
                        if (i == 0) {
                        }
                    }
                }
                i = z ? 1 : 0;
            }
        } catch (IOException unused2) {
        }
        if (i == 0) {
            return true;
        }
        LogLocation.e(TAG, "doUnzip fail");
        this.tryTime++;
        return copyZipFileFromAssets(str);
    }

    public void setFilterZipDirs(List<String> list) {
        this.filterZipDirs = list;
    }

    public void setFilterZipFiles(List<String> list) {
        this.filterZipFiles = list;
    }
}
