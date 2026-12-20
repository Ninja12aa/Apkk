package p246p8;

import J8.c;
import J8.e;
import J8.f;
import J8.i;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.config.impl.AGConnectServicesConfigImpl;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.entity.TokenResult;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.hianalytics.HiAnalyticsClient;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import okhttp3.internal.http2.Http2;
import p214n8.g;
import p342v8.a;

/* JADX INFO: compiled from: HmsInstanceId.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HuaweiApi<Api.ApiOptions.NoOptions> f34455b;

    private b(Context context) {
        this.f34454a = context.getApplicationContext();
        new a(context, "aaid");
        Api api = new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH);
        if (context instanceof Activity) {
            this.f34455b = new HuaweiApi<>((Activity) context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, (AbstractClientBuilder) new p310t8.b());
        } else {
            this.f34455b = new HuaweiApi<>(context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, new p310t8.b());
        }
        this.f34455b.setKitSdkVersion(61300301);
    }

    public static b a(Context context) {
        Preconditions.checkNotNull(context);
        i.g(context);
        return new b(context);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0281  */
    public final String b(String str) throws ApiException {
        String string;
        SharedPreferences.Editor editorEdit;
        long j10;
        SharedPreferences.Editor editorEdit2;
        String str2;
        String str3;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw ErrorEnum.ERROR_MAIN_THREAD.toApiException();
        }
        Context context = this.f34454a;
        if (f.e(context).a("_proxy_init")) {
            p294s8.a.C0459a.f35832a.getClass();
            if (TextUtils.isEmpty(c.f3833a)) {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                if (activityManager == null) {
                    str2 = "";
                    break;
                }
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
                if (runningAppProcesses == null || runningAppProcesses.size() == 0) {
                    HMSLog.w("CommFun", "get running app processes null!");
                } else {
                    int iMyPid = Process.myPid();
                    Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            ActivityManager.RunningAppProcessInfo next = it.next();
                            if (next.pid == iMyPid && next.processName != null) {
                                HMSLog.i("CommFun", "info.pid -> " + next.pid + ", info.processName -> " + next.processName);
                                str2 = next.processName;
                                break;
                            }
                        }
                    }
                }
                str2 = "";
                break;
                c.f3833a = str2;
                if (TextUtils.isEmpty(str2)) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream("/proc/self/cmdline");
                        try {
                            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
                            try {
                                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line != null) {
                                        String strTrim = line.trim();
                                        bufferedReader.close();
                                        inputStreamReader.close();
                                        fileInputStream.close();
                                        str3 = strTrim;
                                    } else {
                                        bufferedReader.close();
                                        inputStreamReader.close();
                                        fileInputStream.close();
                                        str3 = "";
                                    }
                                } catch (Throwable th) {
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                try {
                                    inputStreamReader.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                                throw th3;
                            }
                        } catch (Throwable th5) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                            }
                            throw th5;
                        }
                    } catch (IOException unused) {
                        HMSLog.e("CommFun", "get current app processes IOException!");
                    } catch (Exception e10) {
                        a.k(e10, new StringBuilder("get current app processes exception!"), "CommFun");
                    }
                    c.f3833a = str3;
                } else {
                    str3 = c.f3833a;
                }
            } else {
                str3 = c.f3833a;
            }
            String str4 = context.getApplicationInfo().processName;
            HMSLog.i("BaseUtils", "main process name: " + str4 + ", current process name: " + str3);
            if (!str4.equals(str3)) {
                HMSLog.e("HmsInstanceId", "Operations in child processes are not supported.");
                throw ErrorEnum.ERROR_OPER_IN_CHILD_PROCESS.toApiException();
            }
        }
        TokenReq tokenReq = new TokenReq();
        tokenReq.setPackageName(context.getPackageName());
        tokenReq.setAppId(null);
        tokenReq.setScope(str);
        tokenReq.setProjectId(null);
        tokenReq.setSubjectId(null);
        tokenReq.setMultiSender(false);
        if (TextUtils.isEmpty(null)) {
            tokenReq.setAppId(Util.getAppId(context));
        }
        if (TextUtils.isEmpty(null)) {
            tokenReq.setProjectId(((AGConnectServicesConfigImpl) AGConnectServicesConfig.d(context)).a("client/project_id"));
        }
        if (TextUtils.isEmpty(str)) {
            tokenReq.setScope("HCM");
        }
        f fVarE = f.e(context);
        if (fVarE.a("hasRequestAgreement")) {
            tokenReq.setFirstTime(false);
        } else {
            tokenReq.setFirstTime(true);
            SharedPreferences sharedPreferences = fVarE.f36693a;
            if (sharedPreferences != null && (editorEdit2 = sharedPreferences.edit()) != null) {
                editorEdit2.putBoolean("hasRequestAgreement", true).commit();
            }
        }
        Context context2 = this.f34454a;
        synchronized (J8.a.class) {
            try {
                a aVar = new a(context2, "aaid");
                SharedPreferences sharedPreferences2 = aVar.f36693a;
                if (sharedPreferences2 == null || !sharedPreferences2.contains("aaid")) {
                    string = UUID.randomUUID().toString();
                    aVar.d("aaid", string);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SharedPreferences sharedPreferences3 = aVar.f36693a;
                    if (sharedPreferences3 != null && (editorEdit = sharedPreferences3.edit()) != null) {
                        editorEdit.putLong("creationTime", jCurrentTimeMillis).commit();
                    }
                } else {
                    string = aVar.b("aaid");
                }
            } catch (Throwable th7) {
                throw th7;
            }
        }
        tokenReq.setAaid(string);
        tokenReq.setMultiSender(false);
        f.e(context).d(context.getPackageName(), "1");
        p294s8.a.C0459a.f35832a.getClass();
        String subjectId = tokenReq.getSubjectId();
        if (!TextUtils.isEmpty(subjectId)) {
            int i10 = HwBuildEx.VERSION.EMUI_SDK_INT;
            HMSLog.d("CommFun", "Emui Api Level:" + i10);
            if (i10 <= 0 || i10 >= 21) {
                f.e(context).c("subjectId");
            } else {
                try {
                    j10 = context.getPackageManager().getPackageInfo("com.huawei.android.pushagent", Http2.INITIAL_MAX_FRAME_SIZE).versionCode;
                } catch (Exception unused2) {
                    HMSLog.e("CommFun", "get nc versionCode error");
                    j10 = -1;
                }
                if (j10 < 110001400) {
                    String strB = f.e(context).b("subjectId");
                    if (TextUtils.isEmpty(strB)) {
                        f.e(context).d("subjectId", subjectId);
                    } else if (!strB.contains(subjectId)) {
                        f.e(context).d("subjectId", strB + "," + subjectId);
                    }
                } else {
                    f.e(context).c("subjectId");
                }
            }
        }
        String strReportEntry = HiAnalyticsClient.reportEntry(context, "push.gettoken", 61300301);
        try {
            HMSLog.d("HmsInstanceId", "getToken req :" + tokenReq.toString());
            e eVar = new e("push.gettoken", tokenReq, context, strReportEntry);
            eVar.setApiLevel(1);
            return ((TokenResult) g.a(this.f34455b.doWrite(eVar))).getToken();
        } catch (Exception e11) {
            if (!(e11.getCause() instanceof ApiException)) {
                ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
                HiAnalyticsClient.reportExit(this.f34454a, "push.gettoken", strReportEntry, Status.SUCCESS.getStatusCode(), errorEnum.getExternalCode(), 61300301);
                throw errorEnum.toApiException();
            }
            ApiException apiException = (ApiException) e11.getCause();
            HiAnalyticsClient.reportExit(this.f34454a, "push.gettoken", strReportEntry, Status.SUCCESS.getStatusCode(), apiException.getStatusCode(), 61300301);
            throw apiException;
        }
    }
}
