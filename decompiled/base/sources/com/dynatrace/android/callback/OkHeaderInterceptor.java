package com.dynatrace.android.callback;

import com.dynatrace.android.agent.util.Utility;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes.dex */
public class OkHeaderInterceptor implements Interceptor {
    static final OkHeaderInterceptor theInterceptor = new OkHeaderInterceptor();
    public Map responseHeaders = null;
    public Map requestHeaders = null;

    private OkHeaderInterceptor() {
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        this.requestHeaders = request.headers().toMultimap();
        Response proceed = chain.proceed(request);
        this.responseHeaders = proceed.headers().toMultimap();
        Utility.devLog("dtxEventGeneration", "okhttp headers tracked");
        return proceed;
    }
}
