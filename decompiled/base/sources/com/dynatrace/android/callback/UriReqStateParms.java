package com.dynatrace.android.callback;

import com.dynatrace.agent.events.enrichment.WebContext;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import org.apache.http.Header;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.RequestLine;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.RequestWrapper;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes.dex */
class UriReqStateParms extends WebReqStateParms {
    private static final String LOGTAG = Global.LOG_PREFIX + "UriReqStateParms";
    private HttpHost host;
    private HttpContext httpContext;
    private HttpRequest request;
    private CbURIDesc uriDesc;
    private HttpUriRequest uriRequest;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public WebContext getWebContext() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public boolean isSupportedByGrail() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UriReqStateParms(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) {
        super(CbConstants$WrMethod.execute, CbConstants$WrStates.PRE_EXEC, 0);
        this.host = httpHost;
        this.request = httpRequest;
        this.httpContext = httpContext;
        this.uriDesc = CbURIDesc.createURIDesc(httpRequest, httpHost);
        if (httpRequest == null || !(httpRequest instanceof HttpUriRequest)) {
            return;
        }
        this.uriRequest = (HttpUriRequest) httpRequest;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HttpRequest getRequest() {
        return this.request;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HttpHost getExecHost() {
        return this.host;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public URL getUrl() {
        URI uri = this.uriDesc.uri;
        if (uri != null) {
            try {
                return uri.toURL();
            } catch (MalformedURLException e) {
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, e.toString(), e);
                }
            } catch (Exception e2) {
                if (Global.DEBUG) {
                    Utility.zlogW(LOGTAG, e2.toString());
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public String getRequestDesc() {
        String str = this.desc;
        if (str != null) {
            return str;
        }
        String str2 = this.uriDesc.desc;
        this.desc = str2;
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public String getRequestHost() {
        return this.uriDesc.host;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.dynatrace.android.callback.WebReqStateParms
    public String getRequestMethod() {
        RequestLine requestLine;
        HttpUriRequest httpUriRequest = this.uriRequest;
        if (httpUriRequest != null) {
            return httpUriRequest.getMethod();
        }
        HttpRequest httpRequest = this.request;
        if ((httpRequest instanceof HttpEntityEnclosingRequest) && (requestLine = httpRequest.getRequestLine()) != null) {
            return requestLine.getMethod();
        }
        return "NA";
    }

    @Override // com.dynatrace.android.callback.WebReqStateParms
    protected String getRequestClassName() {
        return getRequestClassName(this.request);
    }

    private static long calcHttpResponseLength(HttpResponse httpResponse) {
        int length = httpResponse.getStatusLine().toString().length() + 2;
        long j = 0;
        boolean z = true;
        int i = 2;
        for (Header header : httpResponse.getAllHeaders()) {
            i += header.toString().length() + 2;
            if (z && "Content-Length".equals(header.getName())) {
                try {
                    j = Long.parseLong(header.getValue());
                } catch (NumberFormatException e) {
                    if (Global.DEBUG) {
                        Utility.zlogD(LOGTAG, e.getMessage());
                    }
                }
                z = false;
            }
        }
        return length + i + j;
    }

    private static long calcHttpRequestLength(HttpContext httpContext) {
        long j = 0;
        int i = 2;
        for (Header header : ((RequestWrapper) httpContext.getAttribute("http.request")).getAllHeaders()) {
            i += header.toString().length() + 2;
            if ("Content-Length".equalsIgnoreCase(header.getName())) {
                j = Long.parseLong(header.getValue());
            }
        }
        return r10.getRequestLine().toString().length() + 2 + i + j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void calcHttpMessageBytes(HttpResponse httpResponse) {
        try {
            this.requestLength = calcHttpRequestLength(this.httpContext);
            this.responseLength = calcHttpResponseLength(httpResponse);
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, e.getMessage(), e);
            }
            this.requestLength = -1L;
            this.responseLength = -1L;
        }
    }
}
