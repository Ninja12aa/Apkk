package com.dynatrace.android.callback;

import android.util.Log;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import java.io.IOException;
import java.lang.reflect.UndeclaredThrowableException;
import java.net.URI;
import java.util.ArrayList;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes.dex */
public final class HttpClientCallback {
    private static final String LOGTAG = Global.LOG_PREFIX + "HttpClientCallback";

    private HttpClientCallback() {
    }

    public static void newInstance(HttpRequestBase httpRequestBase) {
        if (Global.isAlive.get()) {
            HttpClientCallbackCore.addHttpReq(httpRequestBase);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static HttpHost determineTarget(HttpUriRequest httpUriRequest) {
        URI uri;
        if (httpUriRequest == null || (uri = httpUriRequest.getURI()) == null || !uri.isAbsolute()) {
            return null;
        }
        return new HttpHost(uri.getHost(), uri.getPort(), uri.getScheme());
    }

    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest) {
        return execute(httpClient, httpUriRequest, new BasicHttpContext());
    }

    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest) {
        return execute(httpClient, httpHost, httpRequest, new BasicHttpContext());
    }

    public static Object execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<?> responseHandler) {
        return execute(httpClient, httpUriRequest, responseHandler, new BasicHttpContext());
    }

    public static Object execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<?> responseHandler) {
        return execute(httpClient, httpHost, httpRequest, responseHandler, new BasicHttpContext());
    }

    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext) {
        if (!Global.isAlive.get()) {
            return httpClient.execute(httpUriRequest, httpContext);
        }
        if (httpContext == null) {
            httpContext = new BasicHttpContext();
        }
        UriReqStateParms uriReqStateParms = new UriReqStateParms(determineTarget(httpUriRequest), httpUriRequest, httpContext);
        try {
            updateRequest(uriReqStateParms);
            HttpResponse execute = httpClient.execute(httpUriRequest, httpContext);
            getRespCodeFromResp(execute, uriReqStateParms);
            uriReqStateParms.state = CbConstants$WrStates.POST_EXEC_OK;
            updateRequest(uriReqStateParms);
            return execute;
        } catch (Exception e) {
            uriReqStateParms.respCode = 0;
            uriReqStateParms.reason = e.toString();
            uriReqStateParms.state = CbConstants$WrStates.POST_EXEC_ERR;
            updateRequest(uriReqStateParms);
            throw e;
        }
    }

    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) {
        if (!Global.isAlive.get()) {
            return httpClient.execute(httpHost, httpRequest, httpContext);
        }
        if (httpContext == null) {
            httpContext = new BasicHttpContext();
        }
        UriReqStateParms uriReqStateParms = new UriReqStateParms(httpHost, httpRequest, httpContext);
        try {
            updateRequest(uriReqStateParms);
            HttpResponse execute = httpClient.execute(httpHost, httpRequest, httpContext);
            getRespCodeFromResp(execute, uriReqStateParms);
            uriReqStateParms.state = CbConstants$WrStates.POST_EXEC_OK;
            updateRequest(uriReqStateParms);
            return execute;
        } catch (Exception e) {
            uriReqStateParms.respCode = 0;
            uriReqStateParms.reason = e.toString();
            uriReqStateParms.state = CbConstants$WrStates.POST_EXEC_ERR;
            updateRequest(uriReqStateParms);
            throw e;
        }
    }

    public static Object execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<?> responseHandler, HttpContext httpContext) {
        return wrapHandleResponse(responseHandler, execute(httpClient, httpUriRequest, httpContext));
    }

    public static Object execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<?> responseHandler, HttpContext httpContext) {
        return wrapHandleResponse(responseHandler, execute(httpClient, httpHost, httpRequest, httpContext));
    }

    private static Object wrapHandleResponse(ResponseHandler responseHandler, HttpResponse httpResponse) {
        try {
            Object handleResponse = responseHandler.handleResponse(httpResponse);
            HttpEntity entity = httpResponse.getEntity();
            if (entity != null) {
                entity.consumeContent();
            }
            return handleResponse;
        } catch (Throwable th) {
            HttpEntity entity2 = httpResponse.getEntity();
            if (entity2 != null) {
                try {
                    entity2.consumeContent();
                } catch (Throwable th2) {
                    Log.w("HttpClient", "Error consuming content after an exception.", th2);
                }
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            throw new UndeclaredThrowableException(th);
        }
    }

    private static void getRespCodeFromResp(HttpResponse httpResponse, UriReqStateParms uriReqStateParms) {
        int i;
        if (httpResponse == null || uriReqStateParms == null) {
            return;
        }
        int i2 = 0;
        try {
            StatusLine statusLine = httpResponse.getStatusLine();
            if (statusLine != null) {
                i = statusLine.getStatusCode();
                try {
                    uriReqStateParms.reason = statusLine.getReasonPhrase();
                } catch (Exception e) {
                    e = e;
                    i2 = i;
                    if (uriReqStateParms.reason == null) {
                        uriReqStateParms.reason = e.getMessage();
                    }
                    i = i2;
                    uriReqStateParms.respCode = i;
                }
            } else {
                i = 0;
            }
            uriReqStateParms.calcHttpMessageBytes(httpResponse);
            Header[] headers = httpResponse.getHeaders("Server-Timing");
            ArrayList arrayList = new ArrayList();
            int length = headers.length;
            while (i2 < length) {
                arrayList.add(headers[i2].getValue());
                i2++;
            }
            uriReqStateParms.evaluateServerTiming(arrayList);
        } catch (Exception e2) {
            e = e2;
        }
        uriReqStateParms.respCode = i;
    }

    private static void updateRequest(UriReqStateParms uriReqStateParms) {
        try {
            HttpClientCallbackCore.updateRequest(uriReqStateParms);
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, uriReqStateParms.toString(), e);
            }
        }
    }
}
