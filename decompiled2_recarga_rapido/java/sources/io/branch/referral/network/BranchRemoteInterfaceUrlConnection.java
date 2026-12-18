package io.branch.referral.network;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.TrafficStats;
import android.os.Build;
import android.os.NetworkOnMainThreadException;
import android.util.Base64;
import androidx.browser.trusted.sharing.ShareTarget;
import com.google.android.gms.common.util.Strings;
import com.google.common.net.HttpHeaders;
import com.twilio.voice.Constants;
import io.branch.referral.Branch;
import io.branch.referral.BranchError;
import io.branch.referral.BranchLogger;
import io.branch.referral.Defines;
import io.branch.referral.PrefHelper;
import io.branch.referral.network.BranchRemoteInterface;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.io.OutputStreamWriter;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BranchRemoteInterfaceUrlConnection extends BranchRemoteInterface {
    private static final int THREAD_TAG_POST = 102;
    private final Branch branch;
    private PrefHelper prefHelper;
    private int retryLimit;
    private int lastResponseCode = -1;
    private String lastResponseMessage = "";
    private String lastRequestId = "";

    public BranchRemoteInterfaceUrlConnection(Branch branch) {
        this.branch = branch;
        PrefHelper prefHelper = PrefHelper.getInstance(branch.getApplicationContext());
        this.prefHelper = prefHelper;
        this.retryLimit = prefHelper.getRetryCount();
    }

    @Override // io.branch.referral.network.BranchRemoteInterface
    public BranchRemoteInterface.BranchResponse doRestfulGet(String str) throws BranchRemoteInterface.BranchRemoteException {
        return doRestfulGet(str, 0);
    }

    @Override // io.branch.referral.network.BranchRemoteInterface
    public BranchRemoteInterface.BranchResponse doRestfulPost(String str, JSONObject jSONObject) throws BranchRemoteInterface.BranchRemoteException {
        return doRestfulPost(str, jSONObject, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private BranchRemoteInterface.BranchResponse doRestfulGet(String str, int i) throws BranchRemoteInterface.BranchRemoteException {
        int timeout;
        int connectTimeout;
        HttpsURLConnection httpsURLConnection;
        BranchRemoteInterface.BranchResponse branchResponse;
        PrefHelper prefHelper = PrefHelper.getInstance(this.branch.getApplicationContext());
        HttpsURLConnection httpsURLConnection2 = null;
        try {
            try {
                timeout = prefHelper.getTimeout();
                connectTimeout = prefHelper.getConnectTimeout();
                httpsURLConnection = (HttpsURLConnection) new URL(str + (str.contains("?") ? "&" : "?") + "retryNumber=" + i).openConnection();
            } catch (Throwable th) {
                th = th;
            }
        } catch (SocketTimeoutException e) {
            e = e;
        } catch (InterruptedIOException e2) {
            e = e2;
        } catch (SocketException e3) {
            e = e3;
        } catch (IOException e4) {
            e = e4;
        }
        try {
            httpsURLConnection.setConnectTimeout(connectTimeout);
            httpsURLConnection.setReadTimeout(timeout);
            String headerField = httpsURLConnection.getHeaderField(Defines.HeaderKey.RequestId.getKey());
            int responseCode = httpsURLConnection.getResponseCode();
            if (responseCode >= 500 && i < this.retryLimit) {
                try {
                    Thread.sleep(prefHelper.getRetryInterval());
                } catch (InterruptedException e5) {
                    BranchLogger.e(getNetworkErrorMessage(e5, str, i));
                }
                BranchRemoteInterface.BranchResponse doRestfulGet = doRestfulGet(str, i + 1);
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                    resetStats();
                }
                return doRestfulGet;
            }
            if (responseCode != 200) {
                try {
                } catch (FileNotFoundException e6) {
                    BranchLogger.e(getNetworkErrorMessage(e6, str, i));
                    branchResponse = new BranchRemoteInterface.BranchResponse(null, responseCode);
                }
                if (httpsURLConnection.getErrorStream() != null) {
                    branchResponse = new BranchRemoteInterface.BranchResponse(getResponseString(httpsURLConnection.getErrorStream()), responseCode);
                    branchResponse.requestId = Strings.emptyToNull(headerField);
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        resetStats();
                    }
                    return branchResponse;
                }
            }
            branchResponse = new BranchRemoteInterface.BranchResponse(getResponseString(httpsURLConnection.getInputStream()), responseCode);
            branchResponse.requestId = Strings.emptyToNull(headerField);
            if (httpsURLConnection != null) {
            }
            return branchResponse;
        } catch (InterruptedIOException e7) {
            httpsURLConnection2 = httpsURLConnection;
            e = e7;
            BranchLogger.e(getNetworkErrorMessage(e, str, i));
            if (i >= this.retryLimit) {
                throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_BRANCH_TASK_TIMEOUT, e.getMessage());
            }
            try {
                Thread.sleep(prefHelper.getRetryInterval());
            } catch (InterruptedException e8) {
                BranchLogger.e(getNetworkErrorMessage(e8, str, i));
            }
            BranchRemoteInterface.BranchResponse doRestfulGet2 = doRestfulGet(str, i + 1);
            if (httpsURLConnection2 != null) {
                httpsURLConnection2.disconnect();
                resetStats();
            }
            return doRestfulGet2;
        } catch (SocketException e9) {
            e = e9;
            BranchLogger.e(getNetworkErrorMessage(e, str, i));
            throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_BRANCH_NO_CONNECTIVITY, e.getMessage());
        } catch (SocketTimeoutException e10) {
            httpsURLConnection2 = httpsURLConnection;
            e = e10;
            if (i >= this.retryLimit) {
                throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_BRANCH_REQ_TIMED_OUT, e.getMessage());
            }
            try {
                Thread.sleep(prefHelper.getRetryInterval());
            } catch (InterruptedException e11) {
                BranchLogger.e(getNetworkErrorMessage(e11, str, i));
            }
            BranchRemoteInterface.BranchResponse doRestfulGet3 = doRestfulGet(str, i + 1);
            if (httpsURLConnection2 != null) {
                httpsURLConnection2.disconnect();
                resetStats();
            }
            return doRestfulGet3;
        } catch (IOException e12) {
            e = e12;
            BranchLogger.e(getNetworkErrorMessage(e, str, i));
            throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_BRANCH_NO_CONNECTIVITY, e.getMessage());
        } catch (Throwable th2) {
            th = th2;
            httpsURLConnection2 = httpsURLConnection;
            if (httpsURLConnection2 != null) {
                httpsURLConnection2.disconnect();
                resetStats();
            }
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:104|(3:128|129|(5:131|132|115|(1:117)|118))|106|107|108|(3:110|111|112)(1:122)|113|114|115|(0)|118) */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x020e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0213, code lost:
    
        r3 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0210, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0211, code lost:
    
        r16 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x034b A[Catch: all -> 0x0357, TRY_ENTER, TryCatch #30 {all -> 0x0357, blocks: (B:69:0x026e, B:71:0x0279, B:72:0x0289, B:73:0x028a, B:74:0x0295, B:52:0x029c, B:57:0x02a7, B:59:0x02bb, B:54:0x02cb, B:55:0x02d6, B:66:0x02b3, B:35:0x02de, B:40:0x02e9, B:42:0x02fd, B:37:0x030b, B:38:0x0316, B:49:0x02f5, B:16:0x031e, B:22:0x0329, B:24:0x033d, B:18:0x034b, B:19:0x0356, B:31:0x0335), top: B:5:0x0054, inners: #25, #26, #27 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0329 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x030b A[Catch: all -> 0x0357, TRY_ENTER, TryCatch #30 {all -> 0x0357, blocks: (B:69:0x026e, B:71:0x0279, B:72:0x0289, B:73:0x028a, B:74:0x0295, B:52:0x029c, B:57:0x02a7, B:59:0x02bb, B:54:0x02cb, B:55:0x02d6, B:66:0x02b3, B:35:0x02de, B:40:0x02e9, B:42:0x02fd, B:37:0x030b, B:38:0x0316, B:49:0x02f5, B:16:0x031e, B:22:0x0329, B:24:0x033d, B:18:0x034b, B:19:0x0356, B:31:0x0335), top: B:5:0x0054, inners: #25, #26, #27 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02cb A[Catch: all -> 0x0357, TRY_ENTER, TryCatch #30 {all -> 0x0357, blocks: (B:69:0x026e, B:71:0x0279, B:72:0x0289, B:73:0x028a, B:74:0x0295, B:52:0x029c, B:57:0x02a7, B:59:0x02bb, B:54:0x02cb, B:55:0x02d6, B:66:0x02b3, B:35:0x02de, B:40:0x02e9, B:42:0x02fd, B:37:0x030b, B:38:0x0316, B:49:0x02f5, B:16:0x031e, B:22:0x0329, B:24:0x033d, B:18:0x034b, B:19:0x0356, B:31:0x0335), top: B:5:0x0054, inners: #25, #26, #27 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0279 A[Catch: all -> 0x0357, TryCatch #30 {all -> 0x0357, blocks: (B:69:0x026e, B:71:0x0279, B:72:0x0289, B:73:0x028a, B:74:0x0295, B:52:0x029c, B:57:0x02a7, B:59:0x02bb, B:54:0x02cb, B:55:0x02d6, B:66:0x02b3, B:35:0x02de, B:40:0x02e9, B:42:0x02fd, B:37:0x030b, B:38:0x0316, B:49:0x02f5, B:16:0x031e, B:22:0x0329, B:24:0x033d, B:18:0x034b, B:19:0x0356, B:31:0x0335), top: B:5:0x0054, inners: #25, #26, #27 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x028a A[Catch: all -> 0x0357, TryCatch #30 {all -> 0x0357, blocks: (B:69:0x026e, B:71:0x0279, B:72:0x0289, B:73:0x028a, B:74:0x0295, B:52:0x029c, B:57:0x02a7, B:59:0x02bb, B:54:0x02cb, B:55:0x02d6, B:66:0x02b3, B:35:0x02de, B:40:0x02e9, B:42:0x02fd, B:37:0x030b, B:38:0x0316, B:49:0x02f5, B:16:0x031e, B:22:0x0329, B:24:0x033d, B:18:0x034b, B:19:0x0356, B:31:0x0335), top: B:5:0x0054, inners: #25, #26, #27 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v10, types: [javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r13v12, types: [javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v9, types: [javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r17v0, types: [io.branch.referral.network.BranchRemoteInterfaceUrlConnection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private BranchRemoteInterface.BranchResponse doRestfulPost(String str, JSONObject jSONObject, int i) throws BranchRemoteInterface.BranchRemoteException {
        ?? sb;
        Throwable th;
        HttpsURLConnection httpsURLConnection;
        Exception exc;
        PrefHelper prefHelper;
        IOException iOException;
        JSONObject jSONObject2;
        ?? r3;
        JSONObject jSONObject3;
        ?? r32;
        HttpsURLConnection httpsURLConnection2;
        HttpsURLConnection httpsURLConnection3;
        InterruptedIOException interruptedIOException;
        SocketTimeoutException socketTimeoutException;
        BranchRemoteInterface.BranchResponse branchResponse;
        BranchRemoteInterface.BranchResponse branchResponse2;
        PrefHelper prefHelper2 = PrefHelper.getInstance(this.branch.getApplicationContext());
        int timeout = prefHelper2.getTimeout();
        int connectTimeout = prefHelper2.getConnectTimeout();
        try {
            jSONObject.put(BranchRemoteInterface.RETRY_NUMBER, i);
        } catch (JSONException e) {
            sb = new StringBuilder("Caught JSONException, retry number: ");
            sb.append(i);
            sb.append(" ");
            sb.append(e.getMessage());
            sb.append(" stacktrace: ");
            sb.append(BranchLogger.stackTraceToString(e));
            BranchLogger.e(sb.toString());
        }
        try {
            try {
                try {
                    if (Build.VERSION.SDK_INT >= 26) {
                        try {
                            TrafficStats.setThreadStatsTag(102);
                        } catch (SocketTimeoutException e2) {
                            e = e2;
                            jSONObject3 = jSONObject;
                            prefHelper = prefHelper2;
                            httpsURLConnection3 = null;
                            socketTimeoutException = e;
                            sb = httpsURLConnection3;
                            BranchLogger.e(getNetworkErrorMessage(socketTimeoutException, str, i));
                            if (i < this.retryLimit) {
                            }
                        } catch (InterruptedIOException e3) {
                            e = e3;
                            jSONObject2 = jSONObject;
                            prefHelper = prefHelper2;
                            httpsURLConnection2 = null;
                            interruptedIOException = e;
                            sb = httpsURLConnection2;
                            BranchLogger.e(getNetworkErrorMessage(interruptedIOException, str, i));
                            if (i < this.retryLimit) {
                            }
                        } catch (IOException e4) {
                            iOException = e4;
                            prefHelper = prefHelper2;
                            sb = 0;
                            BranchLogger.e(getNetworkErrorMessage(iOException, str, i));
                            if (i >= this.retryLimit) {
                            }
                        } catch (Exception e5) {
                            exc = e5;
                            BranchLogger.e(getNetworkErrorMessage(exc, str, i));
                            if (exc instanceof NetworkOnMainThreadException) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            httpsURLConnection = null;
                            if (httpsURLConnection == null) {
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    httpsURLConnection = sb;
                    if (httpsURLConnection == null) {
                        throw th;
                    }
                    httpsURLConnection.disconnect();
                    resetStats();
                    throw th;
                }
            } catch (SocketTimeoutException e6) {
                e = e6;
                jSONObject3 = jSONObject;
                prefHelper = prefHelper2;
                r32 = null;
            } catch (InterruptedIOException e7) {
                e = e7;
                jSONObject2 = jSONObject;
                prefHelper = prefHelper2;
                r3 = null;
            }
            try {
                HttpsURLConnection httpsURLConnection4 = (HttpsURLConnection) new URL(str).openConnection();
                try {
                    try {
                        httpsURLConnection4.setConnectTimeout(connectTimeout);
                        httpsURLConnection4.setReadTimeout(timeout);
                        httpsURLConnection4.setDoInput(true);
                        httpsURLConnection4.setDoOutput(true);
                        if (str.contains(Defines.Jsonkey.QRCodeTag.getKey())) {
                            try {
                                httpsURLConnection4.setRequestProperty(HttpHeaders.CONTENT_TYPE, ShareTarget.ENCODING_TYPE_URL_ENCODED);
                                httpsURLConnection4.setRequestProperty(HttpHeaders.ACCEPT, "image/*");
                            } catch (SocketTimeoutException e8) {
                                e = e8;
                                jSONObject3 = jSONObject;
                                prefHelper = prefHelper2;
                                httpsURLConnection3 = httpsURLConnection4;
                                socketTimeoutException = e;
                                sb = httpsURLConnection3;
                                BranchLogger.e(getNetworkErrorMessage(socketTimeoutException, str, i));
                                if (i < this.retryLimit) {
                                    throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_BRANCH_REQ_TIMED_OUT, socketTimeoutException.getMessage());
                                }
                                try {
                                    Thread.sleep(prefHelper.getRetryInterval());
                                } catch (InterruptedException e9) {
                                    BranchLogger.e(getNetworkErrorMessage(e9, str, i));
                                }
                                BranchRemoteInterface.BranchResponse doRestfulPost = doRestfulPost(str, jSONObject3, i + 1);
                                if (sb != 0) {
                                    sb.disconnect();
                                    resetStats();
                                }
                                return doRestfulPost;
                            } catch (InterruptedIOException e10) {
                                e = e10;
                                jSONObject2 = jSONObject;
                                prefHelper = prefHelper2;
                                httpsURLConnection2 = httpsURLConnection4;
                                interruptedIOException = e;
                                sb = httpsURLConnection2;
                                BranchLogger.e(getNetworkErrorMessage(interruptedIOException, str, i));
                                if (i < this.retryLimit) {
                                    throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_BRANCH_TASK_TIMEOUT, interruptedIOException.getMessage());
                                }
                                try {
                                    Thread.sleep(prefHelper.getRetryInterval());
                                } catch (InterruptedException e11) {
                                    BranchLogger.e(getNetworkErrorMessage(e11, str, i));
                                }
                                BranchRemoteInterface.BranchResponse doRestfulPost2 = doRestfulPost(str, jSONObject2, i + 1);
                                if (sb != 0) {
                                    sb.disconnect();
                                    resetStats();
                                }
                                return doRestfulPost2;
                            } catch (IOException e12) {
                                iOException = e12;
                                prefHelper = prefHelper2;
                                sb = httpsURLConnection4;
                                BranchLogger.e(getNetworkErrorMessage(iOException, str, i));
                                if (i >= this.retryLimit) {
                                    throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_BRANCH_NO_CONNECTIVITY, iOException.getMessage());
                                }
                                try {
                                    Thread.sleep(prefHelper.getRetryInterval());
                                } catch (InterruptedException e13) {
                                    BranchLogger.e(getNetworkErrorMessage(e13, str, i));
                                }
                                BranchRemoteInterface.BranchResponse doRestfulPost3 = doRestfulPost(str, jSONObject, i + 1);
                                if (sb != 0) {
                                    sb.disconnect();
                                    resetStats();
                                }
                                return doRestfulPost3;
                            }
                        } else {
                            httpsURLConnection4.setRequestProperty(HttpHeaders.CONTENT_TYPE, Constants.APP_JSON_PAYLOAD_TYPE);
                            httpsURLConnection4.setRequestProperty(HttpHeaders.ACCEPT, Constants.APP_JSON_PAYLOAD_TYPE);
                        }
                        httpsURLConnection4.setRequestMethod("POST");
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpsURLConnection4.getOutputStream());
                        outputStreamWriter.write(jSONObject.toString());
                        outputStreamWriter.flush();
                        outputStreamWriter.close();
                        String headerField = httpsURLConnection4.getHeaderField(Defines.HeaderKey.RequestId.getKey());
                        this.lastRequestId = headerField;
                        int responseCode = httpsURLConnection4.getResponseCode();
                        this.lastResponseCode = responseCode;
                        this.lastResponseMessage = httpsURLConnection4.getResponseMessage();
                        BranchLogger.d("lastResponseMessage " + this.lastResponseMessage);
                        if (responseCode >= 500 && i < this.retryLimit) {
                            try {
                                Thread.sleep(prefHelper2.getRetryInterval());
                            } catch (InterruptedException e14) {
                                BranchLogger.e(getNetworkErrorMessage(e14, str, i));
                            }
                            BranchRemoteInterface.BranchResponse doRestfulPost4 = doRestfulPost(str, jSONObject, i + 1);
                            if (httpsURLConnection4 != null) {
                                httpsURLConnection4.disconnect();
                                resetStats();
                            }
                            return doRestfulPost4;
                        }
                        try {
                            if (responseCode != 200) {
                                try {
                                } catch (FileNotFoundException e15) {
                                    FileNotFoundException fileNotFoundException = e15;
                                    prefHelper = prefHelper2;
                                    BranchLogger.e(getNetworkErrorMessage(fileNotFoundException, str, i));
                                    branchResponse = new BranchRemoteInterface.BranchResponse(null, responseCode);
                                    branchResponse.requestId = headerField;
                                    if (httpsURLConnection4 != null) {
                                    }
                                    return branchResponse;
                                }
                                if (httpsURLConnection4.getErrorStream() != null) {
                                    BranchLogger.e("Branch Networking Error: \nURL: " + str + "\nResponse Code: " + this.lastResponseCode + "\nResponse Message: " + this.lastResponseMessage + "\nRetry number: " + i + "\nFinal attempt: true\nrequestId: " + this.lastRequestId + "\nObject: " + ((Object) this));
                                    branchResponse = new BranchRemoteInterface.BranchResponse(getResponseString(httpsURLConnection4.getErrorStream()), responseCode);
                                    prefHelper = prefHelper2;
                                    branchResponse.requestId = headerField;
                                    if (httpsURLConnection4 != null) {
                                        httpsURLConnection4.disconnect();
                                        resetStats();
                                    }
                                    return branchResponse;
                                }
                            }
                            if (str.contains(Defines.Jsonkey.QRCodeTag.getKey())) {
                                Bitmap decodeStream = BitmapFactory.decodeStream(httpsURLConnection4.getInputStream());
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                prefHelper = prefHelper2;
                                decodeStream.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                branchResponse2 = new BranchRemoteInterface.BranchResponse(Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0), responseCode);
                            } else {
                                prefHelper = prefHelper2;
                                branchResponse2 = new BranchRemoteInterface.BranchResponse(getResponseString(httpsURLConnection4.getInputStream()), responseCode);
                            }
                            BranchLogger.v("Branch Networking Success\nURL: " + str + "\nResponse Code: " + this.lastResponseCode + "\nResponse Message: " + this.lastResponseMessage + "\nRetry number: " + i + "\nrequestId: " + this.lastRequestId + "\nObject: " + ((Object) this));
                            branchResponse = branchResponse2;
                            branchResponse.requestId = headerField;
                            if (httpsURLConnection4 != null) {
                            }
                            return branchResponse;
                        } catch (SocketTimeoutException e16) {
                            e = e16;
                            jSONObject3 = jSONObject;
                            socketTimeoutException = e;
                            sb = httpsURLConnection4;
                            BranchLogger.e(getNetworkErrorMessage(socketTimeoutException, str, i));
                            if (i < this.retryLimit) {
                            }
                        } catch (InterruptedIOException e17) {
                            e = e17;
                            jSONObject2 = jSONObject;
                            interruptedIOException = e;
                            sb = httpsURLConnection4;
                            BranchLogger.e(getNetworkErrorMessage(interruptedIOException, str, i));
                            if (i < this.retryLimit) {
                            }
                        } catch (IOException e18) {
                            e = e18;
                            iOException = e;
                            sb = httpsURLConnection4;
                            BranchLogger.e(getNetworkErrorMessage(iOException, str, i));
                            if (i >= this.retryLimit) {
                            }
                        }
                    } catch (Exception e19) {
                        exc = e19;
                        BranchLogger.e(getNetworkErrorMessage(exc, str, i));
                        if (exc instanceof NetworkOnMainThreadException) {
                            throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_OTHER, exc.getMessage());
                        }
                        BranchLogger.e("Cannot make network request on main thread.");
                        throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_NETWORK_ON_MAIN, exc.getMessage());
                    } catch (Throwable th4) {
                        th = th4;
                        httpsURLConnection = httpsURLConnection4;
                        if (httpsURLConnection == null) {
                        }
                    }
                } catch (SocketTimeoutException e20) {
                    e = e20;
                    prefHelper = prefHelper2;
                } catch (InterruptedIOException e21) {
                    e = e21;
                    prefHelper = prefHelper2;
                } catch (IOException e22) {
                    e = e22;
                    prefHelper = prefHelper2;
                }
            } catch (SocketTimeoutException e23) {
                e = e23;
                prefHelper = prefHelper2;
                r32 = null;
                jSONObject3 = jSONObject;
                httpsURLConnection3 = r32;
                socketTimeoutException = e;
                sb = httpsURLConnection3;
                BranchLogger.e(getNetworkErrorMessage(socketTimeoutException, str, i));
                if (i < this.retryLimit) {
                }
            } catch (InterruptedIOException e24) {
                e = e24;
                prefHelper = prefHelper2;
                r3 = null;
                jSONObject2 = jSONObject;
                httpsURLConnection2 = r3;
                interruptedIOException = e;
                sb = httpsURLConnection2;
                BranchLogger.e(getNetworkErrorMessage(interruptedIOException, str, i));
                if (i < this.retryLimit) {
                }
            }
        } catch (IOException e25) {
            prefHelper = prefHelper2;
            sb = 0;
            iOException = e25;
        } catch (Exception e26) {
            exc = e26;
        } catch (Throwable th5) {
            th = th5;
            httpsURLConnection = null;
        }
    }

    private void resetStats() {
        this.lastRequestId = "";
        this.lastResponseCode = -1;
        this.lastResponseMessage = "";
    }

    private String getResponseString(InputStream inputStream) {
        if (inputStream != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        sb.append(readLine);
                    } else {
                        bufferedReader.close();
                        return sb.toString();
                    }
                }
            } catch (IOException e) {
                BranchLogger.d(e.getMessage());
            }
        }
        return null;
    }

    String getNetworkErrorMessage(Exception exc, String str, int i) {
        StringBuilder sb = new StringBuilder("Branch Networking Error: \nURL: ");
        sb.append(str);
        sb.append("\nResponse Code: ");
        sb.append(this.lastResponseCode);
        sb.append("\nResponse Message: ");
        sb.append(this.lastResponseMessage);
        sb.append("\nCaught exception type: ");
        sb.append(exc.getClass().getCanonicalName());
        sb.append("\nRetry number: ");
        sb.append(i);
        sb.append("\nrequestId: ");
        sb.append(this.lastRequestId);
        sb.append("\nFinal attempt: ");
        sb.append(i >= this.retryLimit);
        sb.append("\nObject: ");
        sb.append(this);
        sb.append("\nException Message: ");
        sb.append(exc.getMessage());
        sb.append("\nStacktrace: ");
        sb.append(BranchLogger.stackTraceToString(exc));
        return sb.toString();
    }
}
