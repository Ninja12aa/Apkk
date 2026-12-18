package com.dynatrace.android.callback;

import com.dynatrace.agent.events.enrichment.WebContext;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.WebRequestUtils;
import com.dynatrace.android.agent.util.Utility;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ConnStateParms extends WebReqStateParms {
    private static final Map additionalHeader;
    private static final Map additionalOneAgentHeaders;
    HttpURLConnection conn;
    private final boolean useRequestHeaders;
    private final boolean useResponseHeaders;
    private static final String LOGTAG = Global.LOG_PREFIX + "ConnStateParms";
    private static final int BYTES_CONTENT_TYPE_HEADER = 49;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public WebContext getWebContext() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public boolean isSupportedByGrail() {
        return true;
    }

    static {
        HashMap hashMap = new HashMap();
        additionalHeader = hashMap;
        hashMap.put("User-Agent", Integer.valueOf(12 + CallbackCore.defaultUserAgent().length()));
        hashMap.put("Connection", 22);
        hashMap.put("Accept-Encoding", 21);
        HashMap hashMap2 = new HashMap();
        additionalOneAgentHeaders = hashMap2;
        hashMap2.put("User-Agent", Collections.singletonList(CallbackCore.defaultUserAgent()));
        hashMap2.put("Connection", Collections.singletonList("keep-alive"));
        hashMap2.put("Accept-Encoding", Collections.singletonList("gzip"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConnStateParms(HttpURLConnection httpURLConnection, CbConstants$WrMethod cbConstants$WrMethod, CbConstants$WrStates cbConstants$WrStates, int i, boolean z, boolean z2) {
        super(cbConstants$WrMethod, cbConstants$WrStates, i);
        this.conn = httpURLConnection;
        this.useResponseHeaders = z;
        this.useRequestHeaders = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public String getRequestDesc() {
        String str = this.desc;
        if (str != null) {
            return str;
        }
        this.desc = "NA";
        HttpURLConnection httpURLConnection = this.conn;
        if (httpURLConnection != null) {
            this.desc = Utility.truncateWebRequest(WebRequestUtils.removeUrlCredentials(httpURLConnection.getURL().toString()).legacyAgentUrl);
        }
        return this.desc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public String getRequestHost() {
        HttpURLConnection httpURLConnection = this.conn;
        if (httpURLConnection != null) {
            return httpURLConnection.getURL().getHost();
        }
        return "NA";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public String getRequestMethod() {
        HttpURLConnection httpURLConnection = this.conn;
        if (httpURLConnection != null) {
            return httpURLConnection.getRequestMethod();
        }
        return "NA";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public URL getUrl() {
        HttpURLConnection httpURLConnection = this.conn;
        if (httpURLConnection != null) {
            return httpURLConnection.getURL();
        }
        return null;
    }

    @Override // com.dynatrace.android.callback.WebReqStateParms
    protected String getRequestClassName() {
        return getRequestClassName(this.conn);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void calcRequestBytes(boolean z) {
        if (this.requestLength >= 0) {
            return;
        }
        try {
            this.requestLength = calcRequestFirstLineLength(this.conn.getRequestMethod(), this.conn.getURL().getFile());
            Map<String, List<String>> requestProperties = this.conn.getRequestProperties();
            this.requestLength += calcHeader(requestProperties) + 2;
            Iterator it = additionalHeader.entrySet().iterator();
            while (it.hasNext()) {
                if (!requestProperties.containsKey(((Map.Entry) it.next()).getKey())) {
                    this.requestLength += ((Integer) r2.getValue()).intValue() + 2;
                }
            }
            if (!requestProperties.containsKey("Host")) {
                this.requestLength += this.conn.getURL().toURI().getAuthority().length() + 8;
            }
            if (!z || requestProperties.containsKey("Content-Type")) {
                return;
            }
            this.requestLength += BYTES_CONTENT_TYPE_HEADER;
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "can't calculate request size", e);
            }
            this.requestLength = -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void calcResponseBytes() {
        if (this.responseLength >= 0) {
            return;
        }
        try {
            this.responseLength = calcHeader(this.conn.getHeaderFields()) + 2;
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "can't calculate request size", e);
            }
            this.responseLength = -1L;
        }
    }

    public void parseRequestHeaders(boolean z) {
        try {
            if (this.useRequestHeaders) {
                this.requestHeaders = new HashMap(this.conn.getRequestProperties());
                for (Map.Entry entry : additionalOneAgentHeaders.entrySet()) {
                    if (!this.requestHeaders.containsKey(entry.getKey())) {
                        this.requestHeaders.put((String) entry.getKey(), (List) entry.getValue());
                    }
                }
                if (!this.requestHeaders.containsKey("Host")) {
                    this.requestHeaders.put("Host", Collections.singletonList(this.conn.getURL().toURI().getAuthority()));
                }
                if (z && !this.requestHeaders.containsKey("Content-Type")) {
                    this.requestHeaders.put("Content-Type", Collections.singletonList("application/x-www-form-urlencoded"));
                }
                Utility.devLog("dtxEventGeneration", "request headers tracked");
            }
        } catch (Exception e) {
            Utility.devLog("dtxEventGeneration", "not possible to parse headers as connection is already established", e);
        }
    }

    public void parseResponseHeaders() {
        try {
            if (this.useResponseHeaders) {
                HashMap hashMap = new HashMap(this.conn.getHeaderFields());
                this.responseHeaders = hashMap;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (str != null && str.contains("X-Android")) {
                        it.remove();
                    }
                }
                Utility.devLog("dtxEventGeneration", "response headers tracked");
            }
        } catch (Exception e) {
            Utility.devLog("dtxEventGeneration", "response headers can not be received", e);
        }
    }

    private int calcRequestFirstLineLength(String str, String str2) {
        int length = str.length();
        return (str2 == null || str2.length() < 1) ? length + 13 : length + 12 + str2.length();
    }

    private long calcHeader(Map map) {
        long length;
        long j = 0;
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() == null) {
                if (((List) entry.getValue()).size() > 0) {
                    length = ((String) ((List) entry.getValue()).get(0)).length() + 2;
                }
            } else if (!((String) entry.getKey()).startsWith("X-Android")) {
                long length2 = ((String) entry.getKey()).length() + 4;
                while (((List) entry.getValue()).iterator().hasNext()) {
                    j += ((String) r2.next()).length() + length2;
                }
                if ("Content-Length".equalsIgnoreCase((String) entry.getKey()) && ((List) entry.getValue()).size() > 0) {
                    try {
                        length = Long.parseLong((String) ((List) entry.getValue()).get(0));
                    } catch (NumberFormatException e) {
                        if (Global.DEBUG) {
                            Utility.zlogD(LOGTAG, "invalid content length", e);
                        }
                    }
                }
            }
            j += length;
        }
        return j;
    }

    public void evaluateServerTiming() {
        evaluateServerTiming(this.conn.getHeaderFields().get("Server-Timing"));
    }
}
