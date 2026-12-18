package com.dynatrace.android.callback;

import android.app.Application;
import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.AgentUtil;
import com.dynatrace.android.agent.Core;
import com.dynatrace.android.agent.DTXAutoAction;
import com.dynatrace.android.agent.Dynatrace;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.WebReqTag;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.ConfigurationPreset;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.lifecycle.OneAgentLifecycleManagerBridge;
import com.dynatrace.android.agent.mixed.WebRequestTraceContext;
import com.dynatrace.android.agent.mixed.WebRequestTraceContextInitializer;
import com.dynatrace.android.agent.useraction.OneAgentUserInteractionManagerBridge;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.internal.api.ProcessAnalyzer;
import java.net.HttpURLConnection;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class CallbackCore {
    private static final String LOGTAG = Global.LOG_PREFIX + "CallbackCore";
    static AtomicBoolean isInitialized = new AtomicBoolean(false);
    static Configuration configuration = ConfigurationPreset.generateImproperConfiguration();
    static boolean captureTestData = false;
    private static WeakHashMap httpConns = new WeakHashMap();
    private static volatile DTXAutoAction currentAutoAction = null;
    private static volatile ListenerActionType currentActionType = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum ListenerActionType {
        Clicked,
        ItemClicked,
        ItemSelected,
        MenuItemClick,
        OptionsItemSelected,
        PageSelected,
        SwipeToRefresh
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String defaultUserAgent() {
        String property = System.getProperty("http.agent");
        if (property != null) {
            return property;
        }
        return "Java/" + System.getProperty("java.version");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void init(Context context, Configuration configuration2) {
        OneAgentLifecycleManagerBridge oneAgentLifecycleManagerBridge;
        if (context == null) {
            return;
        }
        Application application = (Application) context.getApplicationContext();
        if (isInitialized.getAndSet(true)) {
            return;
        }
        if (AdkSettings.getInstance().getConfiguration() != null) {
            configuration2 = AdkSettings.getInstance().getConfiguration();
        } else if (configuration2 == null) {
            return;
        }
        if (configuration2.debugLogLevel) {
            Global.DEBUG = true;
        }
        configuration = configuration2;
        if (!configuration2.autoStart && Global.DEBUG) {
            Utility.zlogD(LOGTAG, "Runtime properties: " + configuration);
        }
        if (Utility.isIsolatedProcess()) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "Isolated service detected. Monitoring deactivated for this process");
                return;
            }
            return;
        }
        if (!ProcessAnalyzer.isMainProcess(application)) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "Secondary process detected. Monitoring deactivated for this process");
                return;
            }
            return;
        }
        Configuration configuration3 = configuration;
        if (configuration3.autoStart) {
            Dynatrace.startup(application, configuration3);
        }
        if (AdkSettings.getInstance().getContext() == null) {
            try {
                AdkSettings.getInstance().setup(configuration, application);
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, "unable to start agent, problem in settings setup", e);
                    return;
                }
                return;
            }
        }
        if (AdkSettings.getInstance().getServerConfiguration().isGen3Enabled() && (oneAgentLifecycleManagerBridge = Core.getOneAgentLifecycleManagerBridge()) != null) {
            oneAgentLifecycleManagerBridge.onAppStart();
        }
        if (configuration.applicationMonitoring) {
            Core.getApplicationStartMonitor().onApplicationStart(TimeLineProvider.GLOBAL_TIME_LINE_PROVIDER);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static CbWebReqTracker addConnection(HttpURLConnection httpURLConnection, boolean z) {
        if (httpURLConnection != null && Dynatrace.getCaptureStatus() && Session.currentSession().getPrivacyRules().shouldCollectEvent(EventType.WEB_REQUEST)) {
            ConnRegistration connRegistration = new ConnRegistration(httpURLConnection);
            if (!z) {
                try {
                    httpURLConnection.getURL().toString();
                    return connRegistration.register();
                } catch (Exception unused) {
                    connRegistration.start();
                }
            } else {
                return connRegistration.register();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CbWebReqTracker registerConn(HttpURLConnection httpURLConnection) {
        DTXAutoAction autoAction;
        WebReqTag generateWebReqTag;
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("Add WR %s to %s", httpURLConnection.getClass().getSimpleName(), httpURLConnection.getURL().toString()));
        }
        if (!isInitialized.get()) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "OneAgent not correctly initialized");
            }
            return null;
        }
        if (!configuration.webRequestTiming || (generateWebReqTag = generateWebReqTag((autoAction = DTXAutoAction.getAutoAction()), httpURLConnection)) == null) {
            return null;
        }
        CbWebReqTracker cbWebReqTracker = new CbWebReqTracker(autoAction, generateWebReqTag.getSession());
        if (generateWebReqTag.getSession().isGrailEventsShouldBeCaptured()) {
            try {
                WebRequestTraceContextInitializer.TraceInitializationResult initialize = WebRequestTraceContextInitializer.initialize(httpURLConnection.getRequestProperty("traceparent"), httpURLConnection.getRequestProperty("tracestate"));
                String traceparent = initialize.getTraceparent();
                if (traceparent != null) {
                    httpURLConnection.setRequestProperty("traceparent", traceparent);
                    Utility.devLog("dtxEventGeneration", "Set traceparent: " + traceparent);
                }
                String tracestate = initialize.getTracestate();
                if (tracestate != null) {
                    httpURLConnection.setRequestProperty("tracestate", tracestate);
                    Utility.devLog("dtxEventGeneration", "Set tracestate: " + tracestate);
                }
                WebRequestTraceContext context = initialize.getContext();
                cbWebReqTracker.setTraceContext(context);
                Utility.devLog("dtxEventGeneration", "traceId: " + context.getTraceId() + " spanId: " + context.getSpanId() + " hint: " + context.getHint());
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogE(LOGTAG, e.toString());
                }
            }
        }
        synchronized (httpConns) {
            httpConns.put(httpURLConnection, cbWebReqTracker);
        }
        cbWebReqTracker.setWebReqTag(generateWebReqTag);
        return cbWebReqTracker;
    }

    private static WebReqTag generateWebReqTag(DTXAutoAction dTXAutoAction, HttpURLConnection httpURLConnection) {
        WebReqTag internalTagRequest;
        return (dTXAutoAction == null || (internalTagRequest = AgentUtil.internalTagRequest(dTXAutoAction, httpURLConnection)) == null) ? AgentUtil.getRequestTag() : internalTagRequest;
    }

    public static void setWebReqTag(HttpURLConnection httpURLConnection) {
        CbWebReqTracker cbWebReqTracker = (CbWebReqTracker) httpConns.get(httpURLConnection);
        if (cbWebReqTracker != null) {
            httpURLConnection.setRequestProperty(Dynatrace.getRequestTagHeader(), cbWebReqTracker.webReqTag.toString());
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "webReqState is: " + cbWebReqTracker);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void updateConnection(ConnStateParms connStateParms) {
        HttpURLConnection httpURLConnection = connStateParms.conn;
        if (httpURLConnection == null || !configuration.webRequestTiming) {
            return;
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("%s of %s of %s to %s", connStateParms.state, connStateParms.trackingMethod, httpURLConnection.getClass().getSimpleName(), connStateParms.getRequestDesc()));
        }
        CbWebReqTracker cbWebReqTracker = (CbWebReqTracker) httpConns.get(connStateParms.conn);
        if (cbWebReqTracker == null) {
            return;
        }
        if (CbConstants$WrStates.PRE_EXEC == connStateParms.state) {
            cbWebReqTracker.checkForManualTag(WebReqTag.fetchWebReqTag(connStateParms.conn, Dynatrace.getRequestTagHeader()), WebReqTag.fetchWebReqTag(connStateParms.conn, "x-dtc"));
        }
        cbWebReqTracker.procNewState(connStateParms);
        if (cbWebReqTracker.canFinalize) {
            synchronized (httpConns) {
                httpConns.remove(connStateParms.conn);
            }
            cbWebReqTracker.sendEvents(connStateParms);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void onUserActionEnter(ListenerActionType listenerActionType) {
        onUserActionEnter(listenerActionType, "Initiate " + listenerActionType.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void onUserActionEnter(ListenerActionType listenerActionType, View view) {
        if (view == null) {
            onUserActionEnter(listenerActionType);
            return;
        }
        onUserActionEnter(listenerActionType, getViewDesc(view));
        OneAgentUserInteractionManagerBridge oneAgentUserInteractionManagerBridge = Core.getOneAgentUserInteractionManagerBridge();
        if (oneAgentUserInteractionManagerBridge != null) {
            oneAgentUserInteractionManagerBridge.onViewClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void onUserActionEnter(ListenerActionType listenerActionType, MenuItem menuItem) {
        if (menuItem == null) {
            onUserActionEnter(listenerActionType);
        } else {
            onUserActionEnter(listenerActionType, getMenuDesc(menuItem));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void onUserActionEnter(ListenerActionType listenerActionType, String str) {
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: %s entry=true actionName=%s", listenerActionType, str));
        }
        if (currentAutoAction != null && currentActionType != listenerActionType) {
            currentAutoAction.startTimer(0);
            currentAutoAction = null;
            currentActionType = null;
        }
        if (currentAutoAction == null && Global.isAlive.get()) {
            currentAutoAction = DTXAutoAction.createAutoAction(str, Session.determineActiveSession(false), AdkSettings.getInstance().serverId);
            currentActionType = listenerActionType;
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: %s entry=true", listenerActionType));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void onUserActionExit(ListenerActionType listenerActionType) {
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "onUA: " + listenerActionType + " entry=false");
        }
        if (currentAutoAction == null || currentActionType != listenerActionType) {
            return;
        }
        currentAutoAction.startTimer();
        currentAutoAction = null;
        currentActionType = null;
    }

    private static String getViewDesc(View view) {
        if (configuration.namePrivacy) {
            return "Touch on " + view.getClass().getSimpleName();
        }
        CharSequence contentDescription = view.getContentDescription();
        if (contentDescription != null && contentDescription.length() > 0) {
            return "Touch on " + ((Object) contentDescription);
        }
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            int inputType = textView.getInputType();
            if (TextViewHelper.isPasswordInputType(inputType) || TextViewHelper.isVisiblePasswordInputType(inputType)) {
                return "Touch on ****";
            }
            CharSequence text = textView.getText();
            if (text != null && text.length() > 0) {
                return "Touch on " + ((Object) text);
            }
        }
        return "Touch on " + view.getClass().getSimpleName();
    }

    private static String getMenuDesc(MenuItem menuItem) {
        if (configuration.namePrivacy) {
            return "Touch on " + menuItem.getClass().getSimpleName();
        }
        CharSequence title = menuItem.getTitle();
        if (title != null && title.length() > 0) {
            return "Touch on " + ((Object) title);
        }
        return "Touch on " + menuItem.getClass().getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ConnRegistration extends Thread {
        private static HashSet requests = new HashSet();
        private HttpURLConnection conn;

        private ConnRegistration(HttpURLConnection httpURLConnection) {
            this.conn = httpURLConnection;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            register();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public CbWebReqTracker register() {
            CbWebReqTracker cbWebReqTracker;
            WeakHashMap weakHashMap;
            CbWebReqTracker cbWebReqTracker2 = null;
            try {
                cbWebReqTracker = (CbWebReqTracker) CallbackCore.httpConns.get(this.conn);
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogD(CallbackCore.LOGTAG, "can't access tracking state", e);
                }
            }
            if (cbWebReqTracker != null) {
                return cbWebReqTracker;
            }
            String fetchWebReqTag = WebReqTag.fetchWebReqTag(this.conn, Dynatrace.getRequestTagHeader());
            if (fetchWebReqTag != null) {
                synchronized (CallbackCore.httpConns) {
                    weakHashMap = new WeakHashMap(CallbackCore.httpConns);
                }
                for (Map.Entry entry : weakHashMap.entrySet()) {
                    if (((CbWebReqTracker) entry.getValue()).webReqTag.sameAs(fetchWebReqTag)) {
                        if (Global.DEBUG) {
                            Utility.zlogD(CallbackCore.LOGTAG, "replace tracking for tag " + fetchWebReqTag);
                        }
                        CallbackCore.httpConns.remove(entry.getKey());
                        CallbackCore.httpConns.put(this.conn, (CbWebReqTracker) entry.getValue());
                        return (CbWebReqTracker) entry.getValue();
                    }
                }
                return null;
            }
            if (requests.contains(Integer.valueOf(this.conn.hashCode()))) {
                return null;
            }
            requests.add(Integer.valueOf(this.conn.hashCode()));
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i > 3) {
                    break;
                }
                try {
                    cbWebReqTracker2 = CallbackCore.registerConn(this.conn);
                    break;
                } catch (Exception unused) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused2) {
                    }
                    i = i2;
                }
            }
            requests.remove(Integer.valueOf(this.conn.hashCode()));
            return cbWebReqTracker2;
        }
    }
}
