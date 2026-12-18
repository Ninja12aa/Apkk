package com.dynatrace.android.callback;

import com.dynatrace.agent.events.enrichment.OkHttpModifierRegistry;
import com.dynatrace.agent.events.enrichment.WebContext;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import java.io.IOException;
import java.util.List;
import okhttp3.Call;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes.dex */
public class OkCallback {
    private static final String LOGTAG = Global.LOG_PREFIX + "OkCallback";
    public static boolean useRequestHeaders = false;
    public static boolean useResponseHeaders = false;

    public static void onFailure_exit() {
    }

    public static void onResponse_exit() {
    }

    public static void newInstance_start(OkHttpClient.Builder builder) {
        try {
            List<Interceptor> interceptors = builder.interceptors();
            OkInterceptor okInterceptor = OkInterceptor.theInterceptor;
            interceptors.remove(okInterceptor);
            interceptors.add(0, okInterceptor);
            List<Interceptor> networkInterceptors = builder.networkInterceptors();
            OkHeaderInterceptor okHeaderInterceptor = OkHeaderInterceptor.theInterceptor;
            networkInterceptors.remove(okHeaderInterceptor);
            builder.addNetworkInterceptor(okHeaderInterceptor);
        } catch (Exception e) {
            Utility.zlogE(LOGTAG, e.getMessage(), e);
        }
    }

    public static Response execute(Call call) {
        String message;
        if (!Global.isAlive.get()) {
            return call.execute();
        }
        if (call == null) {
            return null;
        }
        OkRequestStateParms okRequestStateParms = new OkRequestStateParms(call.request(), CbConstants$WrMethod.execute, CbConstants$WrStates.PRE_EXEC, 0, useResponseHeaders, useRequestHeaders);
        try {
            updateRequest(okRequestStateParms);
            Response execute = call.execute();
            okRequestStateParms.parseHeaders();
            okRequestStateParms.calcHttpMessageBytes(execute);
            okRequestStateParms.evaluateServerTiming(execute.headers("Server-Timing"));
            if (execute.protocol() != Protocol.HTTP_1_0 && execute.protocol() != Protocol.HTTP_1_1) {
                message = null;
                updateRequest(okRequestStateParms, execute.code(), message, null, CbConstants$WrStates.POST_EXEC_OK);
                return execute;
            }
            message = execute.message();
            updateRequest(okRequestStateParms, execute.code(), message, null, CbConstants$WrStates.POST_EXEC_OK);
            return execute;
        } catch (Exception e) {
            Utility.devLog("dtxEventGeneration", "tracked failed 'execute' method call");
            okRequestStateParms.exception = e;
            updateRequest(okRequestStateParms, 0, null, e.toString(), CbConstants$WrStates.POST_EXEC_ERR);
            throw e;
        }
    }

    public static void enqueue(Call call, okhttp3.Callback callback) {
        if (!Global.isAlive.get()) {
            call.enqueue(callback);
            return;
        }
        if (call == null) {
            return;
        }
        OkRequestStateParms okRequestStateParms = new OkRequestStateParms(call.request(), CbConstants$WrMethod.enqueue, CbConstants$WrStates.PRE_EXEC, 0, useResponseHeaders, useRequestHeaders);
        updateRequest(okRequestStateParms);
        try {
            call.enqueue(callback);
        } catch (RuntimeException e) {
            Utility.devLog("dtxEventGeneration", "tracked failed 'enqueue' method call");
            okRequestStateParms.exception = e;
            updateRequest(okRequestStateParms, 0, null, e.toString(), CbConstants$WrStates.POST_EXEC_ERR);
            throw e;
        }
    }

    public static void onResponse_enter(Call call, Response response) {
        CbWebReqTracker cbWebReqTracker;
        if (!Global.isAlive.get() || call == null || (cbWebReqTracker = (CbWebReqTracker) OkInterceptor.reqTracker.get(call.request())) == null) {
            return;
        }
        ((OkRequestStateParms) cbWebReqTracker.stateParm).calcHttpMessageBytes(response);
        ((OkRequestStateParms) cbWebReqTracker.stateParm).parseHeaders();
        cbWebReqTracker.stateParm.evaluateServerTiming(response.headers("Server-Timing"));
        updateRequest(cbWebReqTracker.stateParm, response.code(), (response.protocol() == Protocol.HTTP_1_0 || response.protocol() == Protocol.HTTP_1_1) ? response.message() : null, null, CbConstants$WrStates.POST_EXEC_OK);
    }

    public static void onFailure_enter(Call call, IOException iOException) {
        CbWebReqTracker cbWebReqTracker;
        if (!Global.isAlive.get() || call == null || (cbWebReqTracker = (CbWebReqTracker) OkInterceptor.reqTracker.get(call.request())) == null) {
            return;
        }
        WebReqStateParms webReqStateParms = cbWebReqTracker.stateParm;
        webReqStateParms.exception = iOException;
        updateRequest(webReqStateParms, 0, null, iOException.toString(), CbConstants$WrStates.POST_EXEC_ERR);
    }

    private static void updateRequest(WebReqStateParms webReqStateParms, int i, String str, String str2, CbConstants$WrStates cbConstants$WrStates) {
        if (webReqStateParms != null) {
            webReqStateParms.respCode = i;
            if (str != null) {
                webReqStateParms.reason = str;
                webReqStateParms.reasonPhrase = str;
            } else {
                webReqStateParms.reason = str2;
            }
            webReqStateParms.state = cbConstants$WrStates;
            updateRequest((OkRequestStateParms) webReqStateParms);
        }
    }

    private static void updateRequest(OkRequestStateParms okRequestStateParms) {
        WebContext webContext;
        Request request = okRequestStateParms.request;
        if (request == null || !CallbackCore.configuration.webRequestTiming) {
            return;
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("%s of %s of %s to %s (%d)", okRequestStateParms.state, okRequestStateParms.trackingMethod, request.getClass().getName(), okRequestStateParms.getRequestDesc(), Integer.valueOf(okRequestStateParms.request.hashCode())));
        }
        CbWebReqTracker cbWebReqTracker = (CbWebReqTracker) OkInterceptor.reqTracker.get(okRequestStateParms.request);
        if (cbWebReqTracker == null && CbConstants$WrStates.PRE_EXEC == okRequestStateParms.state) {
            cbWebReqTracker = OkInterceptor.theInterceptor.addRequest(okRequestStateParms.request, okRequestStateParms);
        }
        if (cbWebReqTracker == null) {
            return;
        }
        cbWebReqTracker.procNewState(okRequestStateParms);
        if (cbWebReqTracker.canFinalize) {
            synchronized (OkInterceptor.reqTracker) {
                OkInterceptor.reqTracker.remove(okRequestStateParms.request);
            }
            Response response = okRequestStateParms.response;
            if (response != null) {
                webContext = OkHttpModifierRegistry.INSTANCE.modifyEvent(okRequestStateParms.request, response);
            } else {
                Throwable th = okRequestStateParms.exception;
                if (th != null) {
                    webContext = OkHttpModifierRegistry.INSTANCE.modifyEvent(okRequestStateParms.request, th);
                } else {
                    if (Global.DEBUG) {
                        Utility.zlogD(LOGTAG, "Both response and exception are null");
                    }
                    webContext = null;
                }
            }
            okRequestStateParms.setWebContext(webContext);
            cbWebReqTracker.sendEvents(okRequestStateParms);
        }
    }
}
