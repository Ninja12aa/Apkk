package com.dynatrace.android.callback;

import com.dynatrace.agent.events.enrichment.WebContext;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.WebRequestUtils;
import com.dynatrace.android.agent.util.Utility;
import java.net.URL;
import java.util.List;
import java.util.Map;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class OkRequestStateParms extends WebReqStateParms {
    private static final String LOGTAG = Global.LOG_PREFIX + "OkRequestStateParms";
    Request request;
    Response response;
    private final boolean useRequestHeaders;
    private final boolean useResponseHeaders;
    private WebContext webContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public boolean isSupportedByGrail() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OkRequestStateParms(Request request, CbConstants$WrMethod cbConstants$WrMethod, CbConstants$WrStates cbConstants$WrStates, int i, boolean z, boolean z2) {
        super(cbConstants$WrMethod, cbConstants$WrStates, i);
        this.webContext = null;
        this.request = request;
        this.useResponseHeaders = z;
        this.useRequestHeaders = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public String getRequestDesc() {
        return Utility.truncateWebRequest(WebRequestUtils.removeUrlCredentials(this.request.url().toString()).legacyAgentUrl);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public String getRequestHost() {
        return this.request.url().host();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public String getRequestMethod() {
        return this.request.method();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public URL getUrl() {
        return this.request.url().url();
    }

    @Override // com.dynatrace.android.callback.WebReqStateParms
    protected String getRequestClassName() {
        return getRequestClassName(this.request);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setWebContext(WebContext webContext) {
        this.webContext = webContext;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public WebContext getWebContext() {
        return this.webContext;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void calcHttpMessageBytes(Response response) {
        this.response = response;
        Response networkResponse = response.networkResponse();
        if (networkResponse != null) {
            try {
                Request request = networkResponse.request();
                long length = networkResponse.protocol().toString().length();
                this.requestLength = request.method().length() + request.url().url().getFile().length() + length + 4 + calcHeader(request.headers().toMultimap()) + 2;
                this.responseLength = length + String.valueOf(networkResponse.code()).length() + networkResponse.message().length() + 4 + calcHeader(networkResponse.headers().toMultimap()) + 2;
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, e.getMessage(), e);
                }
                this.requestLength = -1L;
                this.responseLength = -1L;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void parseHeaders() {
        if (this.useResponseHeaders) {
            this.responseHeaders = OkHeaderInterceptor.theInterceptor.responseHeaders;
        }
        if (this.useRequestHeaders) {
            this.requestHeaders = OkHeaderInterceptor.theInterceptor.requestHeaders;
        }
    }

    private long calcHeader(Map map) {
        long j = 0;
        for (Map.Entry entry : map.entrySet()) {
            long length = ((String) entry.getKey()).length() + 4;
            while (((List) entry.getValue()).iterator().hasNext()) {
                j += ((String) r4.next()).length() + length;
            }
            if ("Content-Length".equalsIgnoreCase((String) entry.getKey()) && ((List) entry.getValue()).size() > 0) {
                try {
                    j += Long.parseLong((String) ((List) entry.getValue()).get(0));
                } catch (NumberFormatException e) {
                    if (Global.DEBUG) {
                        Utility.zlogD(LOGTAG, "invalid content length", e);
                    }
                }
            }
        }
        return j;
    }
}
