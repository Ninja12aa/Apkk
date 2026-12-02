package com.huawei.location.lite.common.agc;

import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.location.lite.common.agc.net.AGCResponse;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.grs.LocationNlpGrsHelper;
import com.huawei.location.lite.common.http.HttpClientEx;
import com.huawei.location.lite.common.http.adapter.HttpClientBuilder;
import com.huawei.location.lite.common.http.exception.OnErrorException;
import com.huawei.location.lite.common.http.exception.OnFailureException;
import com.huawei.location.lite.common.http.request.BaseRequest;
import com.huawei.location.lite.common.http.request.HeadBuilder;
import com.huawei.location.lite.common.http.request.RequestJsonBody;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.security.LocationSecurityManager;
import com.huawei.location.lite.common.util.APKUtil;
import com.huawei.location.lite.common.util.PreferencesHelper;
import java.util.UUID;

/* loaded from: classes5.dex */
public class AGCManager {
    private static final String EXPIRE_TIME_KEY = "ExpireTime";
    private static final String SECURITY_AGC = "AGC_INFO";
    private static final byte[] SYNC_LOCK = new byte[0];
    private static final String TAG = "AGCManager";
    private static final String TOKEN_KEY = "Token";
    private static volatile AGCManager instance;
    private volatile yn mAgcInfo;
    private com.huawei.location.lite.common.agc.net.yn mOnlineAgcService;
    private final PreferencesHelper preferencesHelper = new PreferencesHelper("AGCInfo");

    private AGCManager() {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x011a A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private yn asyncGetAgcInfo() {
        String str;
        StringBuilder sb;
        String message;
        if (this.mOnlineAgcService == null) {
            this.mOnlineAgcService = new com.huawei.location.lite.common.agc.net.yn();
        }
        this.mOnlineAgcService.getClass();
        LogLocation.i("OnlineAgcService", "getOnlineAgcInfo");
        AGCResponse aGCResponse = new AGCResponse();
        try {
            RequestJsonBody build = new RequestJsonBody.Builder().add(HiAnalyticsConstant.HaKey.BI_KEY_FINGERPRINT, APKUtil.getSignatureForPkgName(ContextUtil.getContext().getPackageName())).build();
            String uuid = UUID.randomUUID().toString();
            String grsHostAddress = LocationNlpGrsHelper.getGrsHostAddress("com.huawei.hms.location");
            if (TextUtils.isEmpty(grsHostAddress)) {
                LogLocation.e("OnlineAgcService", "grsHostAddress is null");
            } else {
                AGCResponse aGCResponse2 = (AGCResponse) new HttpClientEx(ContextUtil.getContext(), new HttpClientBuilder().setNeedCheckAGC(false)).newSubmit(new BaseRequest.Builder("/location/v1/getToken").setBaseUrl(grsHostAddress).setHeads(new HeadBuilder(uuid).setPackageName(ContextUtil.getContext().getPackageName())).setBody(build).build()).execute(AGCResponse.class);
                try {
                    LogLocation.i("OnlineAgcService", "doHttp, response code is " + aGCResponse2.getApiCode());
                    aGCResponse = aGCResponse2;
                } catch (OnErrorException e) {
                    e = e;
                    aGCResponse = aGCResponse2;
                    sb = new StringBuilder("doHttp, OnErrorException: code is ");
                    sb.append(e.getApiCode());
                    sb.append(", msg is ");
                    message = e.getApiMsg();
                    sb.append(message);
                    str = sb.toString();
                    LogLocation.e("OnlineAgcService", str);
                    if (aGCResponse.isSuccess()) {
                    }
                } catch (OnFailureException e2) {
                    e = e2;
                    aGCResponse = aGCResponse2;
                    sb = new StringBuilder("doHttp, OnFailureException: code is ");
                    sb.append(e.getErrorCode());
                    sb.append(", msg is ");
                    message = e.getMessage();
                    sb.append(message);
                    str = sb.toString();
                    LogLocation.e("OnlineAgcService", str);
                    if (aGCResponse.isSuccess()) {
                    }
                } catch (Exception unused) {
                    aGCResponse = aGCResponse2;
                    str = "unknown exception";
                    LogLocation.e("OnlineAgcService", str);
                    if (aGCResponse.isSuccess()) {
                    }
                }
            }
        } catch (OnErrorException e3) {
            e = e3;
        } catch (OnFailureException e4) {
            e = e4;
        } catch (Exception unused2) {
        }
        if (aGCResponse.isSuccess()) {
            return null;
        }
        LogLocation.i("OnlineAgcService", "getOnlineAgcInfo success,save to cache");
        yn ynVar = new yn();
        ynVar.yn(aGCResponse.getExpireTime());
        ynVar.yn(aGCResponse.getToken());
        getInstance().setAgcCache(ynVar);
        return ynVar;
    }

    public static AGCManager getInstance() {
        if (instance == null) {
            synchronized (SYNC_LOCK) {
                if (instance == null) {
                    instance = new AGCManager();
                }
            }
        }
        return instance;
    }

    public synchronized boolean checkAgc() {
        return getInstance().getAgcInfo() != null;
    }

    public synchronized yn getAgcInfo() {
        if (this.mAgcInfo != null && System.currentTimeMillis() <= this.mAgcInfo.yn()) {
            LogLocation.i(TAG, "use cache agcInfo");
            return this.mAgcInfo;
        }
        this.mAgcInfo = asyncGetAgcInfo();
        if (this.mAgcInfo != null) {
            LogLocation.i(TAG, "use agcInfo from online");
            return this.mAgcInfo;
        }
        long j = this.preferencesHelper.getLong(EXPIRE_TIME_KEY);
        String string = this.preferencesHelper.getString(TOKEN_KEY);
        if (System.currentTimeMillis() > j || TextUtils.isEmpty(string)) {
            return null;
        }
        LogLocation.i(TAG, "use agcInfo from sp");
        LocationSecurityManager locationSecurityManager = new LocationSecurityManager(3);
        this.mAgcInfo = new yn();
        this.mAgcInfo.yn(locationSecurityManager.decrypt(string, SECURITY_AGC));
        this.mAgcInfo.yn(j);
        return this.mAgcInfo;
    }

    public String getAppId() {
        try {
            AGConnectServicesConfig fromContext = AGConnectServicesConfig.fromContext(ContextUtil.getContext());
            return TextUtils.isEmpty(fromContext.getString(AgConnectInfo.AgConnectKey.APPLICATION_ID)) ? "" : fromContext.getString(AgConnectInfo.AgConnectKey.APPLICATION_ID);
        } catch (Exception unused) {
            LogLocation.e(TAG, "get agc appId by exception");
            return "";
        }
    }

    public synchronized void notifyAkChange() {
        this.mAgcInfo = null;
    }

    public synchronized void setAgcCache(yn ynVar) {
        this.mAgcInfo = ynVar;
        this.preferencesHelper.saveString(TOKEN_KEY, new LocationSecurityManager(3).encrypt(ynVar.Vw(), SECURITY_AGC));
        this.preferencesHelper.saveLong(EXPIRE_TIME_KEY, ynVar.yn());
    }
}
