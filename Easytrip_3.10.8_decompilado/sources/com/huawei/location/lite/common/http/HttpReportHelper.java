package com.huawei.location.lite.common.http;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.facebook.appevents.AppEventsConstants;
import com.huawei.location.lite.common.http.request.BaseRequest;
import com.huawei.location.lite.common.http.request.HeadBuilder;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.plug.PluginManager;
import com.huawei.location.lite.common.plug.PluginReqMessage;
import com.huawei.location.lite.common.report.ReportBuilder;
import com.huawei.location.lite.common.report.Tracker;
import com.huawei.location.lite.common.util.GsonUtil;
import com.huawei.location.lite.common.util.SDKComponentType;
import com.huawei.location.lite.common.util.StringUtil;
import com.huawei.location.lite.common.util.country.CountryConfig;

/* loaded from: classes5.dex */
public class HttpReportHelper {
    public static final String HTTP_NEED_REPORT = "NeedReport";
    private static final String HTTP_SDK_COST_TIME = "httpSdkCostTime";
    private static final String LOCATION_SERVER_API = "Location_serverApi";
    private static final int MAX_PATH_LENGTH = 60;
    public static final String ONLINE_LOCATION_URL = "/networklocation/v1/onlineLocation";
    private static final String TAG = "HttpReportHelper";
    private ReportBuilder reportBuilder;

    public HttpReportHelper(ReportBuilder reportBuilder) {
        this.reportBuilder = reportBuilder;
        initReport();
    }

    private void addExt(BaseRequest baseRequest, String str) {
        if (!TextUtils.equals(baseRequest.getPath(), ONLINE_LOCATION_URL) || TextUtils.equals(str, String.valueOf(200))) {
            return;
        }
        String str2 = baseRequest.getHeads().get(HeadBuilder.CLIENT_CP_NAME);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.reportBuilder.setExtParam(HeadBuilder.CLIENT_CP_NAME, str2);
    }

    private void initReport() {
        if (this.reportBuilder == null) {
            this.reportBuilder = new ReportBuilder();
        }
        this.reportBuilder.setCallTime();
    }

    private String url2Dr(String str) {
        if (TextUtils.isEmpty(str)) {
            return "UNKNOWN";
        }
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("-drcn", CountryConfig.DR1_NAME);
        arrayMap.put("locationtest.", CountryConfig.DR1_NAME);
        arrayMap.put("-dra", CountryConfig.DR2_NAME);
        arrayMap.put("locationtestSingapore.", CountryConfig.DR2_NAME);
        arrayMap.put("-dre", "DR3");
        arrayMap.put("locationtestEurope.", "DR3");
        arrayMap.put("-drru", CountryConfig.DR4_NAME);
        arrayMap.put("locationtestRussia.", CountryConfig.DR4_NAME);
        for (String str2 : arrayMap.keySet()) {
            if (str.contains(str2)) {
                return (String) arrayMap.get(str2);
            }
        }
        return "UNKNOWN";
    }

    public void reportHttpResult(BaseRequest baseRequest, String str, String str2) {
        ReportBuilder reportBuilder;
        if (baseRequest == null) {
            LogLocation.e(TAG, "request param exception");
            return;
        }
        if (TextUtils.equals(AppEventsConstants.EVENT_PARAM_VALUE_NO, baseRequest.getHeads().get(HTTP_NEED_REPORT))) {
            LogLocation.w(TAG, "this request not need report");
            return;
        }
        if (this.reportBuilder == null) {
            this.reportBuilder = new ReportBuilder();
        }
        this.reportBuilder.setApiName(LOCATION_SERVER_API);
        this.reportBuilder.setTransactionID(baseRequest.getHeads().get("X-Request-ID"));
        String path = baseRequest.getPath();
        if (path.length() > 60) {
            reportBuilder = this.reportBuilder;
            path = path.substring(0, 60);
        } else {
            reportBuilder = this.reportBuilder;
        }
        reportBuilder.setRequestUrl(path);
        if (!StringUtil.isEmpty(str)) {
            this.reportBuilder.setErrorCode(str);
        }
        if (!StringUtil.isEmpty(str2)) {
            this.reportBuilder.setErrorMessage(str2);
        }
        if (!TextUtils.equals(str, String.valueOf(200)) && TextUtils.isEmpty(this.reportBuilder.getMcc())) {
            this.reportBuilder.setMCC(url2Dr(baseRequest.getBaseUrl()));
        }
        addExt(baseRequest, str);
        this.reportBuilder.setCostTime();
        try {
            if (SDKComponentType.getComponentType() == 100) {
                Tracker.getInstance().onMaintEvent(this.reportBuilder);
                Tracker.getInstance().onOperationEvent(this.reportBuilder);
            } else {
                PluginReqMessage pluginReqMessage = new PluginReqMessage();
                pluginReqMessage.setData(GsonUtil.getInstance().toJson(this.reportBuilder));
                Bundle bundle = new Bundle();
                bundle.putString("report_type", "server_report");
                pluginReqMessage.setExtraData(bundle);
                PluginManager.getInstance().startFunction(102, "report", pluginReqMessage, null);
            }
        } catch (Exception unused) {
            LogLocation.e(TAG, "reportHttpResult exception");
        }
    }

    public void setHttpSDKCostTime(long j) {
        this.reportBuilder.setExtParam(HTTP_SDK_COST_TIME, j + "");
    }
}
