package com.appsflyer.internal;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1sSDK extends AFe1sSDK<AFf1mSDK> {
    private final AFc1fSDK AFInAppEventParameterName;
    public AFi1ySDK areAllFieldsValid;
    public AFf1mSDK component1;
    private final AFc1pSDK component2;
    private final AFf1oSDK component3;
    public final AFf1tSDK component4;
    private final String copy;
    private final AFf1qSDK copydefault;
    private final AFf1jSDK equals;
    private final AFd1kSDK hashCode;
    private final AFf1nSDK toString;

    public AFf1sSDK(@NonNull AFf1oSDK aFf1oSDK, @NonNull AFc1pSDK aFc1pSDK, @NonNull AFf1jSDK aFf1jSDK, @NonNull AFf1qSDK aFf1qSDK, @NonNull AFd1kSDK aFd1kSDK, @NonNull AFf1nSDK aFf1nSDK, @NonNull String str, AFf1tSDK aFf1tSDK, AFc1fSDK aFc1fSDK) {
        super(AFe1nSDK.RC_CDN, new AFe1nSDK[0], "UpdateRemoteConfiguration");
        this.component1 = null;
        this.component3 = aFf1oSDK;
        this.component2 = aFc1pSDK;
        this.equals = aFf1jSDK;
        this.copydefault = aFf1qSDK;
        this.hashCode = aFd1kSDK;
        this.toString = aFf1nSDK;
        this.copy = str;
        this.component4 = aFf1tSDK;
        this.AFInAppEventParameterName = aFc1fSDK;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:17:0x0067 A[Catch: all -> 0x00aa, IOException -> 0x00af, TryCatch #3 {IOException -> 0x00af, all -> 0x00aa, blocks: (B:15:0x005f, B:17:0x0067, B:19:0x008e, B:21:0x0092, B:23:0x009a, B:25:0x00a0, B:30:0x00b4, B:32:0x00ce, B:35:0x00dc, B:37:0x00e8), top: B:70:0x005f }] */
    /* JADX WARN: Code duplicated, block: B:19:0x008e A[Catch: all -> 0x00aa, IOException -> 0x00af, TryCatch #3 {IOException -> 0x00af, all -> 0x00aa, blocks: (B:15:0x005f, B:17:0x0067, B:19:0x008e, B:21:0x0092, B:23:0x009a, B:25:0x00a0, B:30:0x00b4, B:32:0x00ce, B:35:0x00dc, B:37:0x00e8), top: B:70:0x005f }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0180 A[Catch: all -> 0x015d, IOException -> 0x015f, TryCatch #4 {IOException -> 0x015f, all -> 0x015d, blocks: (B:39:0x0104, B:45:0x0162, B:47:0x017a, B:49:0x0180, B:51:0x01a8), top: B:69:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01a8 A[Catch: all -> 0x015d, IOException -> 0x015f, TRY_LEAVE, TryCatch #4 {IOException -> 0x015f, all -> 0x015d, blocks: (B:39:0x0104, B:45:0x0162, B:47:0x017a, B:49:0x0180, B:51:0x01a8), top: B:69:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private AFf1mSDK component3() throws InterruptedException, InterruptedIOException {
        String revenue;
        String str;
        String str2;
        AFLogger aFLogger;
        AFg1cSDK aFg1cSDK;
        AFe1wSDK<AFi1zSDK> mediationNetwork;
        String revenue2;
        String monetizationNetwork;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str3 = this.copy;
        String revenue3 = this.equals.getRevenue();
        if (revenue3 == null || revenue3.trim().length() == 0) {
            AFLogger.INSTANCE.w(AFg1cSDK.REMOTE_CONTROL, "Dev key is not set, SDK is not started.");
        } else {
            if (str3 == null) {
                AFLogger.INSTANCE.w(AFg1cSDK.REMOTE_CONTROL, "Can't create CDN token, domain or version is not provided.");
            } else {
                revenue = AFj1dSDK.getRevenue(TextUtils.join("\u2063", new String[]{"appsflyersdk.com", str3, this.component2.getCurrencyIso4217Code.getRevenue.getPackageName()}), revenue3);
            }
            if (revenue == null) {
                AFLogger.INSTANCE.v(AFg1cSDK.REMOTE_CONTROL, "can't create CDN token, skipping fetch config");
                return AFf1mSDK.FAILURE;
            }
            try {
                try {
                    if (this.toString.getRevenue()) {
                        AFLogger.INSTANCE.d(AFg1cSDK.REMOTE_CONTROL, "active config is valid, skipping fetch");
                        return AFf1mSDK.USE_CACHED;
                    }
                    aFLogger = AFLogger.INSTANCE;
                    aFg1cSDK = AFg1cSDK.REMOTE_CONTROL;
                    aFLogger.i(aFg1cSDK, "Cached config is expired or net token is null, updating...");
                    mediationNetwork = this.hashCode.getCurrencyIso4217Code(this.toString.getMediationNetwork(), this.toString.getCurrencyIso4217Code(), revenue, 1500).getMediationNetwork();
                    if (mediationNetwork.isSuccessful()) {
                        getCurrencyIso4217Code(revenue, jCurrentTimeMillis, null, null, mediationNetwork);
                        StringBuilder sb2 = new StringBuilder("failed to fetch remote config from CDN with status code: ");
                        sb2.append(mediationNetwork.getStatusCode());
                        aFLogger.w(aFg1cSDK, sb2.toString());
                        return AFf1mSDK.FAILURE;
                    }
                    if (this.AFInAppEventParameterName != null && (monetizationNetwork = mediationNetwork.getMonetizationNetwork("af-net-tkn")) != null && !monetizationNetwork.isEmpty()) {
                        this.AFInAppEventParameterName.copy = monetizationNetwork;
                        aFLogger.d(aFg1cSDK, "Network token saved");
                    }
                    AFi1zSDK body = mediationNetwork.getBody();
                    String monetizationNetwork2 = mediationNetwork.getMonetizationNetwork("x-amz-meta-af-auth-v1");
                    String monetizationNetwork3 = mediationNetwork.getMonetizationNetwork("CF-Cache-Status");
                    revenue2 = this.equals.getRevenue();
                    if (revenue2 != null || revenue2.trim().length() == 0) {
                        aFLogger.w(aFg1cSDK, "Dev key is not set, SDK is not started.");
                        return AFf1mSDK.FAILURE;
                    }
                    AFi1xSDK currencyIso4217Code = this.component3.getCurrencyIso4217Code(body, monetizationNetwork2, revenue, revenue2);
                    if (!currencyIso4217Code.getCurrencyIso4217Code()) {
                        getCurrencyIso4217Code(revenue, jCurrentTimeMillis, currencyIso4217Code.getMonetizationNetwork, monetizationNetwork3, mediationNetwork);
                        aFLogger.w(aFg1cSDK, "fetched config is not valid (MITM?) refuse to use it.");
                        return AFf1mSDK.FAILURE;
                    }
                    long jAFAdRevenueData = this.toString.AFAdRevenueData();
                    StringBuilder sb3 = new StringBuilder("using max-age fallback: ");
                    sb3.append(jAFAdRevenueData);
                    sb3.append(" seconds");
                    aFLogger.v(aFg1cSDK, sb3.toString());
                    String str4 = revenue;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    AFf1qSDK aFf1qSDK = this.copydefault;
                    aFf1qSDK.getRevenue.getMonetizationNetwork("af_remote_config", Base64.encodeToString(body.getRevenue.getBytes(Charset.defaultCharset()), 2));
                    aFf1qSDK.AFAdRevenueData = aFf1qSDK.getMonetizationNetwork;
                    aFf1qSDK.getRevenue.getMonetizationNetwork("af_rc_timestamp", jCurrentTimeMillis2);
                    aFf1qSDK.getRevenue.getMonetizationNetwork("af_rc_max_age", jAFAdRevenueData);
                    aFf1qSDK.getMonetizationNetwork = body;
                    aFf1qSDK.getCurrencyIso4217Code = jCurrentTimeMillis2;
                    aFf1qSDK.getMediationNetwork = jAFAdRevenueData;
                    StringBuilder sb4 = new StringBuilder("Config successfully updated, timeToLive: ");
                    sb4.append(jAFAdRevenueData);
                    sb4.append(" seconds");
                    aFLogger.d(aFg1cSDK, sb4.toString());
                    getCurrencyIso4217Code(str4, jCurrentTimeMillis, currencyIso4217Code.getMonetizationNetwork, monetizationNetwork3, mediationNetwork);
                    return AFf1mSDK.SUCCESS;
                } catch (IOException e10) {
                    e = e10;
                } catch (Throwable th) {
                    th = th;
                    AFLogger aFLogger2 = AFLogger.INSTANCE;
                    AFg1cSDK aFg1cSDK2 = AFg1cSDK.REMOTE_CONTROL;
                    StringBuilder sb5 = new StringBuilder("failed to update remote config: ");
                    sb5.append(th.getMessage());
                    aFLogger2.e(aFg1cSDK2, sb5.toString(), th, true, false, false);
                    getMediationNetwork(str, jCurrentTimeMillis, null, null, null, null, th);
                    if (th.getCause() instanceof InterruptedException) {
                        throw ((InterruptedException) th.getCause());
                    }
                    return AFf1mSDK.FAILURE;
                }
            } catch (IOException e11) {
                e = e11;
                str2 = revenue;
            } catch (Throwable th2) {
                th = th2;
                str = revenue;
            }
        }
        revenue = null;
        if (revenue == null) {
            AFLogger.INSTANCE.v(AFg1cSDK.REMOTE_CONTROL, "can't create CDN token, skipping fetch config");
            return AFf1mSDK.FAILURE;
        }
        if (this.toString.getRevenue()) {
            AFLogger.INSTANCE.d(AFg1cSDK.REMOTE_CONTROL, "active config is valid, skipping fetch");
            return AFf1mSDK.USE_CACHED;
        }
        aFLogger = AFLogger.INSTANCE;
        aFg1cSDK = AFg1cSDK.REMOTE_CONTROL;
        aFLogger.i(aFg1cSDK, "Cached config is expired or net token is null, updating...");
        mediationNetwork = this.hashCode.getCurrencyIso4217Code(this.toString.getMediationNetwork(), this.toString.getCurrencyIso4217Code(), revenue, 1500).getMediationNetwork();
        if (mediationNetwork.isSuccessful()) {
            getCurrencyIso4217Code(revenue, jCurrentTimeMillis, null, null, mediationNetwork);
            StringBuilder sb6 = new StringBuilder("failed to fetch remote config from CDN with status code: ");
            sb6.append(mediationNetwork.getStatusCode());
            aFLogger.w(aFg1cSDK, sb6.toString());
            return AFf1mSDK.FAILURE;
        }
        if (this.AFInAppEventParameterName != null) {
            this.AFInAppEventParameterName.copy = monetizationNetwork;
            aFLogger.d(aFg1cSDK, "Network token saved");
        }
        AFi1zSDK body2 = mediationNetwork.getBody();
        String monetizationNetwork4 = mediationNetwork.getMonetizationNetwork("x-amz-meta-af-auth-v1");
        String monetizationNetwork5 = mediationNetwork.getMonetizationNetwork("CF-Cache-Status");
        revenue2 = this.equals.getRevenue();
        if (revenue2 != null) {
        }
        aFLogger.w(aFg1cSDK, "Dev key is not set, SDK is not started.");
        return AFf1mSDK.FAILURE;
        AFLogger aFLogger3 = AFLogger.INSTANCE;
        AFg1cSDK aFg1cSDK3 = AFg1cSDK.REMOTE_CONTROL;
        StringBuilder sb7 = new StringBuilder("failed to fetch remote config: ");
        sb7.append(e.getMessage());
        aFLogger3.e(aFg1cSDK3, sb7.toString(), e, true, false, false);
        getMediationNetwork(str2, jCurrentTimeMillis, e instanceof ParsingException ? ((ParsingException) e).getRawResponse() : null, null, null, null, e);
        if (e.getCause() instanceof InterruptedIOException) {
            throw ((InterruptedIOException) e.getCause());
        }
        return AFf1mSDK.FAILURE;
    }

    private void getCurrencyIso4217Code(String str, long j10, AFi1uSDK aFi1uSDK, String str2, AFe1wSDK<AFi1zSDK> aFe1wSDK) {
        getMediationNetwork(str, j10, aFe1wSDK, aFe1wSDK != null ? aFe1wSDK.getBody() : null, aFi1uSDK, str2 != null ? str2 : null, null);
    }

    private void getMediationNetwork(String str, long j10, AFe1wSDK<?> aFe1wSDK, AFi1zSDK aFi1zSDK, AFi1uSDK aFi1uSDK, String str2, Throwable th) {
        long j11;
        int statusCode;
        Throwable cause;
        long j12;
        if (aFe1wSDK != null) {
            j11 = aFe1wSDK.getRevenue.getCurrencyIso4217Code;
            statusCode = aFe1wSDK.getStatusCode();
        } else {
            j11 = 0;
            statusCode = 0;
        }
        int i10 = statusCode;
        if (th instanceof HttpException) {
            cause = th.getCause();
            j12 = ((HttpException) th).getMetrics().getCurrencyIso4217Code;
        } else {
            cause = th;
            j12 = j11;
        }
        this.areAllFieldsValid = new AFi1ySDK(aFi1zSDK != null ? aFi1zSDK.getCurrencyIso4217Code : null, str, j12, System.currentTimeMillis() - j10, i10, aFi1uSDK, str2, cause);
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final boolean AFAdRevenueData() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    @NonNull
    public final AFe1qSDK getCurrencyIso4217Code() {
        try {
            AFf1mSDK aFf1mSDKComponent3 = component3();
            this.component1 = aFf1mSDKComponent3;
            return aFf1mSDKComponent3 == AFf1mSDK.FAILURE ? AFe1qSDK.FAILURE : AFe1qSDK.SUCCESS;
        } catch (InterruptedIOException e10) {
            e = e10;
            AFLogger.INSTANCE.e(AFg1cSDK.REMOTE_CONTROL, "RC update config failed", e, false, false, false);
            this.component1 = AFf1mSDK.FAILURE;
            return AFe1qSDK.TIMEOUT;
        } catch (InterruptedException e11) {
            e = e11;
            AFLogger.INSTANCE.e(AFg1cSDK.REMOTE_CONTROL, "RC update config failed", e, false, false, false);
            this.component1 = AFf1mSDK.FAILURE;
            return AFe1qSDK.TIMEOUT;
        } catch (SocketTimeoutException unused) {
            this.component1 = AFf1mSDK.FAILURE;
            return AFe1qSDK.TIMEOUT;
        }
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final long getRevenue() {
        return 1500L;
    }
}
