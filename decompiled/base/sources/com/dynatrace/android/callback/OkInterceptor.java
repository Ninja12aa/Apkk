package com.dynatrace.android.callback;

import com.dynatrace.android.agent.AgentUtil;
import com.dynatrace.android.agent.DTXAutoAction;
import com.dynatrace.android.agent.Dynatrace;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.WebReqTag;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.mixed.WebRequestTraceContext;
import com.dynatrace.android.agent.mixed.WebRequestTraceContextInitializer;
import com.dynatrace.android.agent.util.Utility;
import java.util.WeakHashMap;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class OkInterceptor implements Interceptor {
    static final OkInterceptor theInterceptor = new OkInterceptor();
    private static final String LOGTAG = Global.LOG_PREFIX + "OkInterceptor";
    static WeakHashMap reqTracker = new WeakHashMap();

    private OkInterceptor() {
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        WebReqTag webReqTag;
        if (!Global.isAlive.get()) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        Request fetchOrigReq = fetchOrigReq(request);
        CbWebReqTracker cbWebReqTracker = fetchOrigReq == null ? null : (CbWebReqTracker) reqTracker.get(fetchOrigReq);
        if (cbWebReqTracker == null) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("missed request %s - orig hc=%s, cur hc=%s", request.url().toString(), Integer.valueOf(fetchOrigReq != null ? fetchOrigReq.hashCode() : 0), Integer.valueOf(request.hashCode())));
            }
            return chain.proceed(request);
        }
        String header = request.header(Dynatrace.getRequestTagHeader());
        if (header == null) {
            return chain.proceed(tagRequest(request, cbWebReqTracker));
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("Existing %s - linked to hc=%s", header, Integer.valueOf(fetchOrigReq != null ? fetchOrigReq.hashCode() : 0)));
        }
        synchronized (reqTracker) {
            reqTracker.remove(fetchOrigReq);
        }
        DTXAutoAction dTXAutoAction = cbWebReqTracker.action;
        if (dTXAutoAction != null && (webReqTag = cbWebReqTracker.webReqTag) != null) {
            dTXAutoAction.onWrFinished(webReqTag.getParentTagId());
        }
        cbWebReqTracker.setWebReqTag(null);
        return chain.proceed(request);
    }

    Request fetchOrigReq(Request request) {
        if (request == null) {
            return null;
        }
        if (reqTracker.containsKey(request)) {
            return request;
        }
        Object tag = request.tag();
        while (!request.equals(tag) && (tag instanceof Request)) {
            request = (Request) tag;
            if (reqTracker.containsKey(request)) {
                return request;
            }
            tag = request.tag();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CbWebReqTracker addRequest(Request request, OkRequestStateParms okRequestStateParms) {
        DTXAutoAction autoAction;
        WebReqTag generateWebReqTag;
        if (request == null) {
            return null;
        }
        if (!CallbackCore.isInitialized.get()) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "OneAgent not correctly initialized");
            }
            return null;
        }
        if (!Dynatrace.getCaptureStatus() || !Session.currentSession().getPrivacyRules().shouldCollectEvent(EventType.WEB_REQUEST)) {
            return null;
        }
        if (request.header(Dynatrace.getRequestTagHeader()) != null) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("Ignore WR %s to %s (hc=%d)", Request.class.getName(), okRequestStateParms.getRequestDesc(), Integer.valueOf(okRequestStateParms.request.hashCode())));
            }
            return null;
        }
        String header = request.header("x-dtc");
        if (header != null) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "Ignore WR, request already tagged with x-dtc: " + header);
            }
            return null;
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("Add WR %s to %s (hc=%d)", Request.class.getName(), okRequestStateParms.getRequestDesc(), Integer.valueOf(okRequestStateParms.request.hashCode())));
        }
        if (!CallbackCore.configuration.webRequestTiming || (generateWebReqTag = generateWebReqTag((autoAction = DTXAutoAction.getAutoAction()))) == null) {
            return null;
        }
        CbWebReqTracker cbWebReqTracker = new CbWebReqTracker(autoAction, generateWebReqTag.getSession());
        cbWebReqTracker.stateParm = okRequestStateParms;
        cbWebReqTracker.setWebReqTag(generateWebReqTag);
        synchronized (reqTracker) {
            reqTracker.put(request, cbWebReqTracker);
        }
        return cbWebReqTracker;
    }

    private WebReqTag generateWebReqTag(DTXAutoAction dTXAutoAction) {
        WebReqTag internalTagRequest;
        return (dTXAutoAction == null || (internalTagRequest = AgentUtil.internalTagRequest(dTXAutoAction)) == null) ? AgentUtil.getRequestTag() : internalTagRequest;
    }

    Request tagRequest(Request request, CbWebReqTracker cbWebReqTracker) {
        if (cbWebReqTracker == null) {
            return request;
        }
        Request.Builder newBuilder = request.newBuilder();
        OkRequestStateParms okRequestStateParms = (OkRequestStateParms) cbWebReqTracker.stateParm;
        WebReqTag webReqTag = cbWebReqTracker.webReqTag;
        if (webReqTag != null) {
            if (webReqTag.getSession().isGrailEventsShouldBeCaptured()) {
                WebRequestTraceContextInitializer.TraceInitializationResult initialize = WebRequestTraceContextInitializer.initialize(request.header("traceparent"), request.header("tracestate"));
                String traceparent = initialize.getTraceparent();
                if (traceparent != null) {
                    newBuilder.header("traceparent", traceparent);
                    Utility.devLog("dtxEventGeneration", "Set traceparent: " + traceparent);
                }
                String tracestate = initialize.getTracestate();
                if (tracestate != null) {
                    newBuilder.header("tracestate", tracestate);
                    Utility.devLog("dtxEventGeneration", "Set tracestate: " + tracestate);
                }
                WebRequestTraceContext context = initialize.getContext();
                cbWebReqTracker.setTraceContext(context);
                Utility.devLog("dtxEventGeneration", "traceId: " + context.getTraceId() + " spanId: " + context.getSpanId() + " hint: " + context.getHint());
            }
            Request build = newBuilder.header(Dynatrace.getRequestTagHeader(), webReqTag.toString()).build();
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("Tagged WR %s (hc=%d) with %s", okRequestStateParms.getRequestDesc(), Integer.valueOf(okRequestStateParms.request.hashCode()), webReqTag));
            }
            return build;
        }
        cbWebReqTracker.setWebReqTag(null);
        return newBuilder.build();
    }
}
