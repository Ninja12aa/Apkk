package com.huawei.wisesecurity.kfs.interceptors;

import android.os.Build;
import com.huawei.hms.framework.network.restclient.hwhttp.Interceptor;
import com.huawei.hms.framework.network.restclient.hwhttp.RealInterceptorChain;
import com.huawei.hms.framework.network.restclient.hwhttp.Request;
import com.huawei.hms.framework.network.restclient.hwhttp.Response;
import com.huawei.wisesecurity.kfs.exception.ParamException;
import com.huawei.wisesecurity.kfs.util.PropertyUtil;
import com.huawei.wisesecurity.ucs_credential.f;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class ReqHeaderInterceptor implements Interceptor {
    private static final String ANDROID_API_LEVEL_TITLE = "X-Android-Api-Level";
    private static final String APP_ID_TITLE = "X-App-ID";
    private static final String APP_PACKAGE_NAME_TITLE = "appPkgName";
    private static final String CALL_TIME_TITLE = "callTime";
    private static final String CLIENT_VERSION_TITLE = "X-Client-Version";
    private static final String EMUI_API_LEVEL_TITLE = "X-Emui-Api-Level";
    private static final String KEYPAIR_SEPARATOR = ",";
    private static final String KEY_VALUE_SEPARATOR = "=";
    private static final String REQUEST_CONTEXT_TITLE = "X-Request-Context";
    private static final String TAG = "ReqHeaderInterceptor";
    private static final String TERMINAL_TITLE = "X-Terminal";
    private static final String TERMINAL_TYPE_TITLE = "terminalType";
    private String appId;
    private final Map<String, String> headers;
    private String packageName;
    private String serviceVersion;
    private TerminalType terminalType;

    public ReqHeaderInterceptor(Map<String, String> map, String str, String str2, String str3, TerminalType terminalType) throws ParamException {
        HashMap hashMap = new HashMap();
        this.headers = hashMap;
        ArgumentChecker.checkNonNull(map);
        ArgumentChecker.checkHeaderValue(map);
        ArgumentChecker.checkHeaderValue(str);
        ArgumentChecker.checkHeaderValue(str2);
        ArgumentChecker.checkHeaderValue(str3);
        ArgumentChecker.checkNonNull(terminalType);
        this.appId = str;
        this.packageName = str2;
        this.serviceVersion = str3;
        this.terminalType = terminalType;
        hashMap.putAll(map);
    }

    private void addAndroidHeader(Request.Builder builder) {
        builder.addHeader(EMUI_API_LEVEL_TITLE, PropertyUtil.getSystemProperties("ro.build.version.emui", ""));
        StringBuilder a = f.a("");
        a.append(Build.VERSION.SDK_INT);
        builder.addHeader(ANDROID_API_LEVEL_TITLE, a.toString());
        builder.addHeader(APP_ID_TITLE, this.appId);
        builder.addHeader(TERMINAL_TYPE_TITLE, Build.MODEL);
        builder.addHeader(APP_PACKAGE_NAME_TITLE, this.packageName);
    }

    private void addCommomHeader(Request.Builder builder) {
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            builder.addHeader(entry.getKey(), entry.getValue());
        }
        builder.addHeader(CLIENT_VERSION_TITLE, this.serviceVersion);
        builder.addHeader(TERMINAL_TITLE, this.terminalType.getValue());
        String valueOf = String.valueOf(System.currentTimeMillis());
        builder.addHeader("callTime", valueOf);
        builder.addHeader(REQUEST_CONTEXT_TITLE, "terminalType=" + Build.MODEL + ",callTime=" + valueOf);
    }

    public Response intercept(Interceptor.Chain chain) throws IOException {
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request.Builder newBuilder = realInterceptorChain.request().newBuilder();
        addCommomHeader(newBuilder);
        if (TerminalType.ANDROID == this.terminalType) {
            addAndroidHeader(newBuilder);
        }
        return realInterceptorChain.proceed(newBuilder.build());
    }
}
