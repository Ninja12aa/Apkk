package com.google.api.client.http;

import c9.a;
import c9.l;
import c9.t;
import com.google.api.client.util.Beta;
import com.google.api.client.util.IOUtils;
import com.google.api.client.util.LoggingStreamingContent;
import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sleeper;
import com.google.api.client.util.StringUtils;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes2.dex */
public final class HttpRequest {
    public static final int DEFAULT_NUMBER_OF_RETRIES = 10;
    public static final String USER_AGENT_SUFFIX = "Google-HTTP-Java-Client/1.28.0 (gzip)";
    public static final String VERSION = "1.28.0";

    @Beta
    @Deprecated
    private BackOffPolicy backOffPolicy;
    private HttpContent content;
    private HttpEncoding encoding;
    private HttpExecuteInterceptor executeInterceptor;

    @Beta
    private HttpIOExceptionHandler ioExceptionHandler;
    private ObjectParser objectParser;
    private String requestMethod;
    private HttpResponseInterceptor responseInterceptor;
    private boolean suppressUserAgentSuffix;
    private final HttpTransport transport;
    private HttpUnsuccessfulResponseHandler unsuccessfulResponseHandler;
    private GenericUrl url;
    private HttpHeaders headers = new HttpHeaders();
    private HttpHeaders responseHeaders = new HttpHeaders();
    private int numRetries = 10;
    private int contentLoggingLimit = 16384;
    private boolean loggingEnabled = true;
    private boolean curlLoggingEnabled = true;
    private int connectTimeout = 20000;
    private int readTimeout = 20000;
    private int writeTimeout = 0;
    private boolean followRedirects = true;
    private boolean throwExceptionOnExecuteError = true;

    @Beta
    @Deprecated
    private boolean retryOnExecuteIOException = false;
    private Sleeper sleeper = Sleeper.DEFAULT;
    private final t tracer = OpenCensusUtils.getTracer();

    HttpRequest(HttpTransport httpTransport, String str) {
        this.transport = httpTransport;
        setRequestMethod(str);
    }

    private static void addSpanAttribute(l lVar, String str, String str2) {
        if (str2 != null) {
            lVar.g(str, a.a(str2));
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:(2:20|(25:22|(1:24)|25|(2:27|(1:29)(1:30))|31|(1:33)|34|(1:179)(1:38)|39|(8:41|(1:43)|44|(1:46)(3:173|(1:175)(1:177)|176)|47|(5:49|(2:51|(1:53))(1:171)|(2:55|(1:57))|58|(1:60))(1:172)|(1:62)|63)(1:178)|(2:65|(3:67|(1:69)|70))|(1:170)(1:73)|74|75|76|77|(1:79)|80|81|82|(3:114|115|(7:117|(1:119)(1:139)|(3:121|(1:(3:129|130|(2:132|133)))|123)|136|(1:138)|87|(4:90|(1:92)(1:112)|93|(4:95|(1:97)|98|(1:110)(3:102|103|104))(1:111))(1:89)))|(1:85)(1:113)|86|87|(0)(0)))(1:181)|76|77|(0)|80|81|82|(0)|(0)(0)|86|87|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0276, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0290, code lost:
    
        if (r1.retryOnExecuteIOException == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02a0, code lost:
    
        r8.log(java.util.logging.Level.WARNING, "exception thrown while executing request", (java.lang.Throwable) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02a7, code lost:
    
        r4.close();
        r4 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x026b A[Catch: all -> 0x0273, IOException -> 0x0276, TRY_LEAVE, TryCatch #3 {IOException -> 0x0276, blocks: (B:77:0x0265, B:79:0x026b, B:147:0x0284, B:149:0x028a, B:150:0x028d), top: B:76:0x0265, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x033e A[LOOP:0: B:8:0x0035->B:89:0x033e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x030a A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.google.api.client.http.HttpEncodingStreamingContent, com.google.api.client.util.StreamingContent] */
    /* JADX WARN: Type inference failed for: r5v28, types: [com.google.api.client.util.LoggingStreamingContent] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HttpResponse execute() {
        StringBuilder sb2;
        StringBuilder sb3;
        HttpContent httpContent;
        l lVar;
        int i10;
        z8.a d10;
        HttpResponse httpResponse;
        boolean z10;
        BackOffPolicy backOffPolicy;
        LowLevelHttpResponse execute;
        String name;
        long computeLength;
        HttpRequest httpRequest = this;
        Preconditions.checkArgument(httpRequest.numRetries >= 0);
        int i11 = httpRequest.numRetries;
        BackOffPolicy backOffPolicy2 = httpRequest.backOffPolicy;
        if (backOffPolicy2 != null) {
            backOffPolicy2.reset();
        }
        Preconditions.checkNotNull(httpRequest.requestMethod);
        Preconditions.checkNotNull(httpRequest.url);
        l b10 = httpRequest.tracer.b(OpenCensusUtils.SPAN_NAME_HTTP_REQUEST_EXECUTE).a(OpenCensusUtils.isRecordEvent()).b();
        int i12 = i11;
        HttpResponse httpResponse2 = null;
        while (true) {
            b10.a("retry #" + (httpRequest.numRetries - i12));
            if (httpResponse2 != null) {
                httpResponse2.ignore();
            }
            HttpExecuteInterceptor httpExecuteInterceptor = httpRequest.executeInterceptor;
            if (httpExecuteInterceptor != null) {
                httpExecuteInterceptor.intercept(httpRequest);
            }
            String build = httpRequest.url.build();
            addSpanAttribute(b10, "http.method", httpRequest.requestMethod);
            addSpanAttribute(b10, "http.host", httpRequest.url.getHost());
            addSpanAttribute(b10, "http.path", httpRequest.url.getRawPath());
            addSpanAttribute(b10, "http.url", build);
            LowLevelHttpRequest buildRequest = httpRequest.transport.buildRequest(httpRequest.requestMethod, build);
            Logger logger = HttpTransport.LOGGER;
            boolean z11 = httpRequest.loggingEnabled && logger.isLoggable(Level.CONFIG);
            try {
                try {
                    if (z11) {
                        sb2 = new StringBuilder();
                        sb2.append("-------------- REQUEST  --------------");
                        String str = StringUtils.LINE_SEPARATOR;
                        sb2.append(str);
                        sb2.append(httpRequest.requestMethod);
                        sb2.append(PolyshapeWriter.KEY_SEPERATOR);
                        sb2.append(build);
                        sb2.append(str);
                        if (httpRequest.curlLoggingEnabled) {
                            sb3 = new StringBuilder("curl -v --compressed");
                            if (!httpRequest.requestMethod.equals(HttpMethods.GET)) {
                                sb3.append(" -X ");
                                sb3.append(httpRequest.requestMethod);
                            }
                            String userAgent = httpRequest.headers.getUserAgent();
                            if (!httpRequest.suppressUserAgentSuffix) {
                                if (userAgent == null) {
                                    httpRequest.headers.setUserAgent(USER_AGENT_SUFFIX);
                                    addSpanAttribute(b10, "http.user_agent", USER_AGENT_SUFFIX);
                                } else {
                                    String str2 = userAgent + " " + USER_AGENT_SUFFIX;
                                    httpRequest.headers.setUserAgent(str2);
                                    addSpanAttribute(b10, "http.user_agent", str2);
                                }
                            }
                            OpenCensusUtils.propagateTracingContext(b10, httpRequest.headers);
                            HttpHeaders.serializeHeaders(httpRequest.headers, sb2, sb3, logger, buildRequest);
                            if (!httpRequest.suppressUserAgentSuffix) {
                                httpRequest.headers.setUserAgent(userAgent);
                            }
                            httpContent = httpRequest.content;
                            boolean z12 = httpContent != null || httpContent.retrySupported();
                            if (httpContent == null) {
                                String type = httpRequest.content.getType();
                                if (z11) {
                                    httpContent = new LoggingStreamingContent(httpContent, logger, Level.CONFIG, httpRequest.contentLoggingLimit);
                                }
                                HttpEncoding httpEncoding = httpRequest.encoding;
                                if (httpEncoding == null) {
                                    computeLength = httpRequest.content.getLength();
                                    name = null;
                                } else {
                                    name = httpEncoding.getName();
                                    ?? httpEncodingStreamingContent = new HttpEncodingStreamingContent(httpContent, httpRequest.encoding);
                                    httpContent = httpEncodingStreamingContent;
                                    computeLength = z12 ? IOUtils.computeLength(httpEncodingStreamingContent) : -1L;
                                }
                                lVar = b10;
                                if (z11) {
                                    if (type != null) {
                                        StringBuilder sb4 = new StringBuilder();
                                        i10 = i12;
                                        sb4.append("Content-Type: ");
                                        sb4.append(type);
                                        String sb5 = sb4.toString();
                                        sb2.append(sb5);
                                        sb2.append(StringUtils.LINE_SEPARATOR);
                                        if (sb3 != null) {
                                            sb3.append(" -H '" + sb5 + "'");
                                        }
                                    } else {
                                        i10 = i12;
                                    }
                                    if (name != null) {
                                        String str3 = "Content-Encoding: " + name;
                                        sb2.append(str3);
                                        sb2.append(StringUtils.LINE_SEPARATOR);
                                        if (sb3 != null) {
                                            sb3.append(" -H '" + str3 + "'");
                                        }
                                    }
                                    if (computeLength >= 0) {
                                        sb2.append("Content-Length: " + computeLength);
                                        sb2.append(StringUtils.LINE_SEPARATOR);
                                    }
                                } else {
                                    i10 = i12;
                                }
                                if (sb3 != null) {
                                    sb3.append(" -d '@-'");
                                }
                                buildRequest.setContentType(type);
                                buildRequest.setContentEncoding(name);
                                buildRequest.setContentLength(computeLength);
                                buildRequest.setStreamingContent(httpContent);
                            } else {
                                lVar = b10;
                                i10 = i12;
                            }
                            if (z11) {
                                logger.config(sb2.toString());
                                if (sb3 != null) {
                                    sb3.append(" -- '");
                                    sb3.append(build.replaceAll("'", "'\"'\"'"));
                                    sb3.append("'");
                                    if (httpContent != null) {
                                        sb3.append(" << $$$");
                                    }
                                    logger.config(sb3.toString());
                                }
                            }
                            boolean z13 = !z12 && i10 > 0;
                            httpRequest = this;
                            buildRequest.setTimeout(httpRequest.connectTimeout, httpRequest.readTimeout);
                            buildRequest.setWriteTimeout(httpRequest.writeTimeout);
                            l lVar2 = lVar;
                            d10 = httpRequest.tracer.d(lVar2);
                            OpenCensusUtils.recordSentMessageEvent(lVar2, buildRequest.getContentLength());
                            execute = buildRequest.execute();
                            if (execute != null) {
                                OpenCensusUtils.recordReceivedMessageEvent(lVar2, execute.getContentLength());
                            }
                            HttpResponse httpResponse3 = new HttpResponse(httpRequest, execute);
                            d10.close();
                            httpResponse = httpResponse3;
                            e = null;
                            if (httpResponse != null) {
                                try {
                                    if (!httpResponse.isSuccessStatusCode()) {
                                        HttpUnsuccessfulResponseHandler httpUnsuccessfulResponseHandler = httpRequest.unsuccessfulResponseHandler;
                                        boolean handleResponse = httpUnsuccessfulResponseHandler != null ? httpUnsuccessfulResponseHandler.handleResponse(httpRequest, httpResponse, z13) : false;
                                        if (!handleResponse) {
                                            if (!httpRequest.handleRedirect(httpResponse.getStatusCode(), httpResponse.getHeaders())) {
                                                if (z13 && (backOffPolicy = httpRequest.backOffPolicy) != null && backOffPolicy.isBackOffRequired(httpResponse.getStatusCode())) {
                                                    long nextBackOffMillis = httpRequest.backOffPolicy.getNextBackOffMillis();
                                                    if (nextBackOffMillis != -1) {
                                                        try {
                                                            httpRequest.sleeper.sleep(nextBackOffMillis);
                                                        } catch (InterruptedException unused) {
                                                        }
                                                    }
                                                }
                                            }
                                            handleResponse = true;
                                        }
                                        z10 = z13 & handleResponse;
                                        if (z10) {
                                            httpResponse.ignore();
                                        }
                                        i12 = i10 - 1;
                                        if (!z10) {
                                            lVar2.e(OpenCensusUtils.getEndSpanOptions(httpResponse == null ? null : Integer.valueOf(httpResponse.getStatusCode())));
                                            if (httpResponse == null) {
                                                throw e;
                                            }
                                            HttpResponseInterceptor httpResponseInterceptor = httpRequest.responseInterceptor;
                                            if (httpResponseInterceptor != null) {
                                                httpResponseInterceptor.interceptResponse(httpResponse);
                                            }
                                            if (!httpRequest.throwExceptionOnExecuteError || httpResponse.isSuccessStatusCode()) {
                                                return httpResponse;
                                            }
                                            try {
                                                throw new HttpResponseException(httpResponse);
                                            } finally {
                                                httpResponse.disconnect();
                                            }
                                        }
                                        httpResponse2 = httpResponse;
                                        b10 = lVar2;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            z10 = z13 & (httpResponse != null);
                            i12 = i10 - 1;
                            if (!z10) {
                            }
                        }
                    } else {
                        sb2 = null;
                    }
                    HttpResponse httpResponse32 = new HttpResponse(httpRequest, execute);
                    d10.close();
                    httpResponse = httpResponse32;
                    e = null;
                    if (httpResponse != null) {
                    }
                    z10 = z13 & (httpResponse != null);
                    i12 = i10 - 1;
                    if (!z10) {
                    }
                } catch (Throwable th2) {
                    InputStream content = execute.getContent();
                    if (content != null) {
                        content.close();
                    }
                    throw th2;
                }
                execute = buildRequest.execute();
                if (execute != null) {
                }
            } catch (Throwable th3) {
                d10.close();
                throw th3;
            }
            sb3 = null;
            String userAgent2 = httpRequest.headers.getUserAgent();
            if (!httpRequest.suppressUserAgentSuffix) {
            }
            OpenCensusUtils.propagateTracingContext(b10, httpRequest.headers);
            HttpHeaders.serializeHeaders(httpRequest.headers, sb2, sb3, logger, buildRequest);
            if (!httpRequest.suppressUserAgentSuffix) {
            }
            httpContent = httpRequest.content;
            if (httpContent != null) {
            }
            if (httpContent == null) {
            }
            if (z11) {
            }
            if (z12) {
            }
            httpRequest = this;
            buildRequest.setTimeout(httpRequest.connectTimeout, httpRequest.readTimeout);
            buildRequest.setWriteTimeout(httpRequest.writeTimeout);
            l lVar22 = lVar;
            d10 = httpRequest.tracer.d(lVar22);
            OpenCensusUtils.recordSentMessageEvent(lVar22, buildRequest.getContentLength());
        }
        throw e;
    }

    @Beta
    public Future<HttpResponse> executeAsync() {
        return executeAsync(Executors.newSingleThreadExecutor());
    }

    @Beta
    @Deprecated
    public BackOffPolicy getBackOffPolicy() {
        return this.backOffPolicy;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public HttpContent getContent() {
        return this.content;
    }

    public int getContentLoggingLimit() {
        return this.contentLoggingLimit;
    }

    public HttpEncoding getEncoding() {
        return this.encoding;
    }

    public boolean getFollowRedirects() {
        return this.followRedirects;
    }

    public HttpHeaders getHeaders() {
        return this.headers;
    }

    @Beta
    public HttpIOExceptionHandler getIOExceptionHandler() {
        return this.ioExceptionHandler;
    }

    public HttpExecuteInterceptor getInterceptor() {
        return this.executeInterceptor;
    }

    public int getNumberOfRetries() {
        return this.numRetries;
    }

    public final ObjectParser getParser() {
        return this.objectParser;
    }

    public int getReadTimeout() {
        return this.readTimeout;
    }

    public String getRequestMethod() {
        return this.requestMethod;
    }

    public HttpHeaders getResponseHeaders() {
        return this.responseHeaders;
    }

    public HttpResponseInterceptor getResponseInterceptor() {
        return this.responseInterceptor;
    }

    @Beta
    @Deprecated
    public boolean getRetryOnExecuteIOException() {
        return this.retryOnExecuteIOException;
    }

    public Sleeper getSleeper() {
        return this.sleeper;
    }

    public boolean getSuppressUserAgentSuffix() {
        return this.suppressUserAgentSuffix;
    }

    public boolean getThrowExceptionOnExecuteError() {
        return this.throwExceptionOnExecuteError;
    }

    public HttpTransport getTransport() {
        return this.transport;
    }

    public HttpUnsuccessfulResponseHandler getUnsuccessfulResponseHandler() {
        return this.unsuccessfulResponseHandler;
    }

    public GenericUrl getUrl() {
        return this.url;
    }

    public int getWriteTimeout() {
        return this.writeTimeout;
    }

    public boolean handleRedirect(int i10, HttpHeaders httpHeaders) {
        String location = httpHeaders.getLocation();
        if (!getFollowRedirects() || !HttpStatusCodes.isRedirect(i10) || location == null) {
            return false;
        }
        setUrl(new GenericUrl(this.url.toURL(location)));
        if (i10 == 303) {
            setRequestMethod(HttpMethods.GET);
            setContent(null);
        }
        this.headers.setAuthorization((String) null);
        this.headers.setIfMatch(null);
        this.headers.setIfNoneMatch(null);
        this.headers.setIfModifiedSince(null);
        this.headers.setIfUnmodifiedSince(null);
        this.headers.setIfRange(null);
        return true;
    }

    public boolean isCurlLoggingEnabled() {
        return this.curlLoggingEnabled;
    }

    public boolean isLoggingEnabled() {
        return this.loggingEnabled;
    }

    @Beta
    @Deprecated
    public HttpRequest setBackOffPolicy(BackOffPolicy backOffPolicy) {
        this.backOffPolicy = backOffPolicy;
        return this;
    }

    public HttpRequest setConnectTimeout(int i10) {
        Preconditions.checkArgument(i10 >= 0);
        this.connectTimeout = i10;
        return this;
    }

    public HttpRequest setContent(HttpContent httpContent) {
        this.content = httpContent;
        return this;
    }

    public HttpRequest setContentLoggingLimit(int i10) {
        Preconditions.checkArgument(i10 >= 0, "The content logging limit must be non-negative.");
        this.contentLoggingLimit = i10;
        return this;
    }

    public HttpRequest setCurlLoggingEnabled(boolean z10) {
        this.curlLoggingEnabled = z10;
        return this;
    }

    public HttpRequest setEncoding(HttpEncoding httpEncoding) {
        this.encoding = httpEncoding;
        return this;
    }

    public HttpRequest setFollowRedirects(boolean z10) {
        this.followRedirects = z10;
        return this;
    }

    public HttpRequest setHeaders(HttpHeaders httpHeaders) {
        this.headers = (HttpHeaders) Preconditions.checkNotNull(httpHeaders);
        return this;
    }

    @Beta
    public HttpRequest setIOExceptionHandler(HttpIOExceptionHandler httpIOExceptionHandler) {
        this.ioExceptionHandler = httpIOExceptionHandler;
        return this;
    }

    public HttpRequest setInterceptor(HttpExecuteInterceptor httpExecuteInterceptor) {
        this.executeInterceptor = httpExecuteInterceptor;
        return this;
    }

    public HttpRequest setLoggingEnabled(boolean z10) {
        this.loggingEnabled = z10;
        return this;
    }

    public HttpRequest setNumberOfRetries(int i10) {
        Preconditions.checkArgument(i10 >= 0);
        this.numRetries = i10;
        return this;
    }

    public HttpRequest setParser(ObjectParser objectParser) {
        this.objectParser = objectParser;
        return this;
    }

    public HttpRequest setReadTimeout(int i10) {
        Preconditions.checkArgument(i10 >= 0);
        this.readTimeout = i10;
        return this;
    }

    public HttpRequest setRequestMethod(String str) {
        Preconditions.checkArgument(str == null || HttpMediaType.matchesToken(str));
        this.requestMethod = str;
        return this;
    }

    public HttpRequest setResponseHeaders(HttpHeaders httpHeaders) {
        this.responseHeaders = (HttpHeaders) Preconditions.checkNotNull(httpHeaders);
        return this;
    }

    public HttpRequest setResponseInterceptor(HttpResponseInterceptor httpResponseInterceptor) {
        this.responseInterceptor = httpResponseInterceptor;
        return this;
    }

    @Beta
    @Deprecated
    public HttpRequest setRetryOnExecuteIOException(boolean z10) {
        this.retryOnExecuteIOException = z10;
        return this;
    }

    public HttpRequest setSleeper(Sleeper sleeper) {
        this.sleeper = (Sleeper) Preconditions.checkNotNull(sleeper);
        return this;
    }

    public HttpRequest setSuppressUserAgentSuffix(boolean z10) {
        this.suppressUserAgentSuffix = z10;
        return this;
    }

    public HttpRequest setThrowExceptionOnExecuteError(boolean z10) {
        this.throwExceptionOnExecuteError = z10;
        return this;
    }

    public HttpRequest setUnsuccessfulResponseHandler(HttpUnsuccessfulResponseHandler httpUnsuccessfulResponseHandler) {
        this.unsuccessfulResponseHandler = httpUnsuccessfulResponseHandler;
        return this;
    }

    public HttpRequest setUrl(GenericUrl genericUrl) {
        this.url = (GenericUrl) Preconditions.checkNotNull(genericUrl);
        return this;
    }

    public HttpRequest setWriteTimeout(int i10) {
        Preconditions.checkArgument(i10 >= 0);
        this.writeTimeout = i10;
        return this;
    }

    @Beta
    public Future<HttpResponse> executeAsync(Executor executor) {
        FutureTask futureTask = new FutureTask(new Callable<HttpResponse>() { // from class: com.google.api.client.http.HttpRequest.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public HttpResponse call() {
                return HttpRequest.this.execute();
            }
        });
        executor.execute(futureTask);
        return futureTask;
    }
}
