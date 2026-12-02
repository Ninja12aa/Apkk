package com.huawei.location.lite.common.config;

import android.text.TextUtils;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.huawei.location.lite.common.http.HttpClientEx;
import com.huawei.location.lite.common.http.exception.OnErrorException;
import com.huawei.location.lite.common.http.exception.OnFailureException;
import com.huawei.location.lite.common.http.request.BaseRequest;
import com.huawei.location.lite.common.http.request.HeadBuilder;
import com.huawei.location.lite.common.http.request.RequestJsonBody;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import com.huawei.location.lite.common.security.LocationSecurityManager;
import com.huawei.location.lite.common.util.ExecutorUtil;
import com.huawei.location.lite.common.util.GsonUtil;
import com.huawei.location.lite.common.util.PreferencesHelper;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ConfigManager {
    private static final String CONFIG_URL = "/networklocation/v1/configurations";
    public static final long EXPIRED_TIME = 86400000;
    private static final String GROUP_NAME = "groupName";
    private static final String GROUP_NAME_LITE_SDK = "liteSDK";
    private static final String KEY_CACHE_TIME = "KEY_CACHE_TIME";
    private static final String KEY_CONFIG_DATA = "KEY_CONFIG_DATA";
    public static final int MAX_REQUEST_COUNT = 3;
    public static final long MAX_REQUEST_FAILED_INTERVAL = 3600000;
    private static final String SECURITY_PARAMS = "LOCATION_LITE_SDK";
    private static final String SP_NAME = "com.huawei.hms.location.config";
    private static final String TAG = "ConfigManager";
    private HashMap<String, String> configCache;
    private long firstRequestFailedTime;
    private AtomicInteger requestFailedCount;

    /* loaded from: classes5.dex */
    private static class Vw {
        private static final ConfigManager yn = new ConfigManager(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class yn extends TypeToken<HashMap<String, String>> {
        yn(ConfigManager configManager) {
        }
    }

    private ConfigManager() {
        this.requestFailedCount = new AtomicInteger(0);
    }

    /* synthetic */ ConfigManager(yn ynVar) {
        this();
    }

    private boolean checkCacheExpired(PreferencesHelper preferencesHelper) {
        long j = preferencesHelper.getLong(KEY_CACHE_TIME);
        return j == -1 || System.currentTimeMillis() > j + EXPIRED_TIME;
    }

    private void checkConfigData() {
        PreferencesHelper preferencesHelper = new PreferencesHelper(SP_NAME);
        if (checkCacheExpired(preferencesHelper)) {
            this.configCache = null;
        } else {
            loadConfigCache(preferencesHelper);
            if (this.configCache != null) {
                return;
            } else {
                LogLocation.e(TAG, "load cache config fail ,reload config from network");
            }
        }
        requestConfigSync();
    }

    public static ConfigManager getInstance() {
        return Vw.yn;
    }

    private void jsonArray2Map(String str) throws JSONException {
        JSONArray jSONArray = new JSONArray(str);
        this.configCache = new HashMap<>();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                ConfigResponseItem configResponseItem = (ConfigResponseItem) GsonUtil.getInstance().fromJson(jSONArray.getString(i), ConfigResponseItem.class);
                this.configCache.put(configResponseItem.getItemName(), configResponseItem.getItemValue());
            } catch (JsonSyntaxException unused) {
                LogLocation.e(TAG, "jsonArray2Map failed");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ String lambda$requestConfig$0() throws Exception {
        StringBuilder sb;
        String str;
        try {
            RequestJsonBody.Builder add = new RequestJsonBody.Builder().add(GROUP_NAME, GROUP_NAME_LITE_SDK);
            return GsonUtil.getInstance().toJson(((ConfigResponseData) new HttpClientEx().newSubmit(new BaseRequest.Builder(CONFIG_URL).setHeads(new HeadBuilder(String.valueOf(UUID.randomUUID()))).setBody(add.build()).build()).execute(ConfigResponseData.class)).getData());
        } catch (OnErrorException e) {
            sb = new StringBuilder("OnErrorException:code:");
            sb.append(e.getErrorCode().code);
            sb.append(",apiCode:");
            sb.append(e.getApiCode());
            sb.append(",apiMsg:");
            str = e.getApiMsg();
            sb.append(str);
            LogLocation.e(TAG, sb.toString());
            return null;
        } catch (OnFailureException e2) {
            sb = new StringBuilder("OnFailureException:");
            sb.append(e2.getErrorCode().code);
            sb.append(LogWriteConstants.SPLIT);
            str = e2.getErrorCode().msg;
            sb.append(str);
            LogLocation.e(TAG, sb.toString());
            return null;
        }
    }

    private void loadConfigCache(PreferencesHelper preferencesHelper) {
        String str;
        if (this.configCache != null) {
            return;
        }
        String string = preferencesHelper.getString(KEY_CONFIG_DATA);
        if (TextUtils.isEmpty(string)) {
            str = "load cache config empty";
        } else {
            String decrypt = new LocationSecurityManager(3).decrypt(string, SECURITY_PARAMS);
            if (!TextUtils.isEmpty(decrypt)) {
                try {
                    this.configCache = (HashMap) GsonUtil.getInstance().fromJson(decrypt, new yn(this).getType());
                    return;
                } catch (JsonSyntaxException unused) {
                    LogLocation.e(TAG, "load config jsonSyntax failed");
                    return;
                }
            }
            str = "load config decrypt failed";
        }
        LogLocation.e(TAG, str);
    }

    private String requestConfig() {
        String str;
        FutureTask futureTask = new FutureTask(new Callable() { // from class: com.huawei.location.lite.common.config.ConfigManager$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ConfigManager.lambda$requestConfig$0();
            }
        });
        ExecutorUtil.getInstance().execute(futureTask);
        try {
            return (String) futureTask.get(10L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            str = "task get response failed by interrupt";
            LogLocation.e(TAG, str);
            return null;
        } catch (ExecutionException unused2) {
            str = "task get response failed by execution";
            LogLocation.e(TAG, str);
            return null;
        } catch (TimeoutException unused3) {
            futureTask.cancel(true);
            str = "task get response failed by timeOut";
            LogLocation.e(TAG, str);
            return null;
        }
    }

    private void save2Storage(String str) {
        String encrypt = new LocationSecurityManager(3).encrypt(str, SECURITY_PARAMS);
        if (TextUtils.isEmpty(encrypt)) {
            LogLocation.e(TAG, "save config to storage fail");
            return;
        }
        PreferencesHelper preferencesHelper = new PreferencesHelper(SP_NAME);
        preferencesHelper.saveString(KEY_CONFIG_DATA, encrypt);
        preferencesHelper.saveLong(KEY_CACHE_TIME, System.currentTimeMillis());
        LogLocation.i(TAG, "save config to storage end");
    }

    public synchronized <T extends ConfigBaseResponse> T getConfig(String str, Class<T> cls) {
        LogLocation.i(TAG, Thread.currentThread().getName() + ",request itemName:" + str);
        checkConfigData();
        HashMap<String, String> hashMap = this.configCache;
        if (hashMap == null) {
            return null;
        }
        String str2 = hashMap.get(str);
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            return (T) GsonUtil.getInstance().fromJson(str2, (Class) cls);
        } catch (JsonSyntaxException unused) {
            LogLocation.e(TAG, "getConfig failed");
            return null;
        }
    }

    public synchronized String getConfig(String str) {
        LogLocation.i(TAG, Thread.currentThread().getName() + ",request itemName:" + str);
        checkConfigData();
        HashMap<String, String> hashMap = this.configCache;
        if (hashMap == null) {
            return null;
        }
        return hashMap.get(str);
    }

    public synchronized String getConfig(String str, String str2) {
        checkConfigData();
        HashMap<String, String> hashMap = this.configCache;
        String str3 = null;
        if (hashMap == null) {
            return null;
        }
        String str4 = hashMap.get(str);
        if (TextUtils.isEmpty(str4)) {
            return null;
        }
        try {
            str3 = String.valueOf(new JSONObject(str4).get(str2));
        } catch (JSONException unused) {
            LogLocation.e(TAG, "json parse failed");
        }
        LogLocation.d(TAG, "key=" + str2 + ",value=" + str3);
        return str3;
    }

    public synchronized void requestConfigSync() {
        LogLocation.d(TAG, "requestConfigSync start");
        if (System.currentTimeMillis() - this.firstRequestFailedTime < 3600000 && this.requestFailedCount.get() >= 3) {
            LogLocation.d(TAG, "requestConfigSync failed max count");
            return;
        }
        if (this.requestFailedCount.get() == 3) {
            this.requestFailedCount.set(0);
        }
        if (this.configCache != null) {
            LogLocation.e(TAG, "configCache is init");
            return;
        }
        try {
            String requestConfig = requestConfig();
            if (!TextUtils.isEmpty(requestConfig)) {
                jsonArray2Map(requestConfig);
                save2Storage(GsonUtil.getInstance().toJson(this.configCache));
                this.requestFailedCount.set(0);
                this.firstRequestFailedTime = 0L;
            } else if (this.requestFailedCount.incrementAndGet() == 1) {
                this.firstRequestFailedTime = System.currentTimeMillis();
            }
        } catch (JSONException unused) {
            LogLocation.e(TAG, "JSONException");
            this.requestFailedCount.incrementAndGet();
            if (this.firstRequestFailedTime == 0) {
                this.firstRequestFailedTime = System.currentTimeMillis();
            }
        }
    }

    public synchronized <T extends ConfigBaseResponse> T updateAndGetConfig(String str, Class<T> cls) {
        this.configCache = null;
        requestConfigSync();
        return (T) getConfig(str, cls);
    }

    public synchronized String updateAndGetConfig(String str) {
        this.configCache = null;
        requestConfigSync();
        return getConfig(str);
    }
}
