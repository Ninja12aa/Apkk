package com.dynatrace.android.agent;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.location.Location;
import android.webkit.WebView;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.dynatrace.agent.OneAgentFacade;
import com.dynatrace.agent.RumEventDispatcher;
import com.dynatrace.agent.api.EventData;
import com.dynatrace.agent.api.EventModifier;
import com.dynatrace.agent.api.ExceptionEventData;
import com.dynatrace.agent.api.HttpRequestEventData;
import com.dynatrace.agent.api.OkHttpEventModifier;
import com.dynatrace.agent.api.SessionPropertyEventData;
import com.dynatrace.agent.events.error.ErrorEvent;
import com.dynatrace.android.agent.GuardedEventDispatcher;
import com.dynatrace.android.agent.conf.AgentMode;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.DataCollectionLevel;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.conf.UserPrivacyOptions;
import com.dynatrace.android.agent.crash.CrashCatcher;
import com.dynatrace.android.agent.crash.JavaStacktraceProcessor;
import com.dynatrace.android.agent.crash.PlatformType;
import com.dynatrace.android.agent.crash.StacktraceData;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.mixed.AgentServiceLocatorImpl;
import com.dynatrace.android.agent.mixed.SecondGenServiceLocatorImpl;
import com.dynatrace.android.agent.mixed.SessionInformationGenerator;
import com.dynatrace.android.agent.mixed.TimeProviderFactory;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.internal.api.ProcessAnalyzer;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class Dynatrace {
    static final String ILLEGAL_STATE_ERROR = AdkSettings.getADKName() + " not running";
    private static final String LOGTAG = Global.LOG_PREFIX + "Dynatrace";
    private static final Object mOperationPending = new Object();
    private static AtomicBoolean isAlreadyStarted = new AtomicBoolean(false);

    public static void startup(Application application, Configuration configuration) {
        startup(application, null, configuration);
    }

    public static void startup(Activity activity, Configuration configuration) {
        startup((Application) activity.getApplicationContext(), activity, configuration);
    }

    @Deprecated
    public static void startup(Context context, Configuration configuration) {
        if (context instanceof Application) {
            startup((Application) context, configuration);
        } else if (context instanceof Activity) {
            startup((Activity) context, configuration);
        } else {
            startup((Application) context.getApplicationContext(), configuration);
        }
    }

    private static void startup(Application application, Activity activity, Configuration configuration) {
        if (application == null || configuration == null) {
            return;
        }
        if (Utility.isIsolatedProcess()) {
            if (configuration.debugLogLevel) {
                Utility.zlogD(LOGTAG, "Isolated service detected. Monitoring deactivated for this process");
            }
        } else {
            if (!ProcessAnalyzer.isMainProcess(application)) {
                if (configuration.debugLogLevel) {
                    Utility.zlogD(LOGTAG, "Secondary process detected. Monitoring deactivated for this process");
                    return;
                }
                return;
            }
            synchronized (mOperationPending) {
                if (isAlreadyStarted.get()) {
                    return;
                }
                try {
                    Core.startup(application, activity, configuration, new AgentServiceLocatorImpl(configuration.toOneAgentConfiguration(), new TimeProviderFactory().createTimelineProvider(), application, configuration.httpFactory, new SecondGenServiceLocatorImpl(application)));
                    isAlreadyStarted.set(true);
                } catch (Exception e) {
                    if (Global.DEBUG) {
                        Utility.zlogD(LOGTAG, "unable to start agent", e);
                    }
                }
            }
        }
    }

    @Deprecated
    public static void shutdown() {
        shutdown(5000L);
    }

    private static void shutdown(final long j) {
        synchronized (mOperationPending) {
            try {
                if (!isAlreadyStarted.compareAndSet(true, false)) {
                    if (Global.DEBUG) {
                        Utility.zlogD(LOGTAG, "Not initialized - skip shutdown");
                    }
                    return;
                }
                Core.forceCloseActiveActions("agent shutdown");
                CrashCatcher.uninstallUncaughtExceptionHandler();
                CrashCatcher.unregisterUncaughtExceptionListener(Core.getCrashListener());
                Core.communicationManager.stopTimerLoop();
                new Thread() { // from class: com.dynatrace.android.agent.Dynatrace.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        synchronized (Dynatrace.mOperationPending) {
                            Core.shutdown(j);
                        }
                    }
                }.start();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void pause() {
        if (Global.isAlive.get()) {
            Core.flushEvents();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void resume() {
        if (Global.isAlive.get()) {
            Core.communicationManager.startTimerLoop(false);
        }
    }

    public static boolean getCaptureStatus() {
        if (Global.isAlive.get()) {
            return Core.getCaptureState();
        }
        return false;
    }

    public static void setGpsLocation(Location location) {
        if (Global.isAlive.get()) {
            Core.setGpsLocation(location);
        }
    }

    public static String getRequestTagHeader() {
        return "x-dynatrace";
    }

    public static String getRequestTag() {
        if (!Global.isAlive.get()) {
            return "";
        }
        return WebReqTag.tagToString(Core.getRequestTag());
    }

    @Deprecated
    public static void tagRequest(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null || !getCaptureStatus()) {
            return;
        }
        try {
            httpURLConnection.setRequestProperty(getRequestTagHeader(), WebReqTag.tagToString(Core.getRequestTag()));
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogE(LOGTAG, e.toString());
            }
        }
    }

    public static DTXAction enterAction(String str) {
        if (!Global.isAlive.get()) {
            return NullAction.INSTANCE;
        }
        return DTXActionImpl.createAction(str, null);
    }

    public static DTXAction enterAction(String str, DTXAction dTXAction) {
        if (!Global.isAlive.get() || (dTXAction instanceof NullAction)) {
            return NullAction.INSTANCE;
        }
        return DTXActionImpl.createAction(str, dTXAction);
    }

    public static void endVisit() {
        if (getCaptureStatus()) {
            Core.endVisit();
        }
    }

    public static void reportError(final String str, final int i) {
        Utility.devLog("dtxEventGeneration", "reportError, errorName: " + str + ", errorCode: " + i);
        if (str != null && getCaptureStatus()) {
            final Session determineActiveSession = Session.determineActiveSession(false);
            Core.GUARDED_EVENT_DISPATCHER.executeWithVerification(determineActiveSession, new GuardedEventDispatcher.GuardedOperation() { // from class: com.dynatrace.android.agent.Dynatrace$$ExternalSyntheticLambda1
                @Override // com.dynatrace.android.agent.GuardedEventDispatcher.GuardedOperation
                public final void execute(RumEventDispatcher rumEventDispatcher) {
                    Dynatrace.$r8$lambda$bwQ1eSrpSw0GbLjY3tGtWzqz9Dc(Session.this, str, i, rumEventDispatcher);
                }
            });
            reportError(str, 9, determineActiveSession, String.valueOf(i));
        }
    }

    public static /* synthetic */ void $r8$lambda$bwQ1eSrpSw0GbLjY3tGtWzqz9Dc(Session session, String str, int i, RumEventDispatcher rumEventDispatcher) {
        PrivacyRules privacyRules = session.getPrivacyRules();
        EventType eventType = EventType.EVENT_API;
        if (privacyRules.shouldCollectEvent(eventType)) {
            JSONObject generateErrorEvent = ErrorEvent.generateErrorEvent(str, i, true);
            if (generateErrorEvent != null) {
                rumEventDispatcher.dispatchEvent(generateErrorEvent, TimeLineProvider.getSystemTime(), 0L, SessionInformationGenerator.generate(session), true);
                return;
            }
            return;
        }
        Utility.devLog("dtxEventGeneration", "reportError eventType shouldn't be collected, because of data collection level: " + eventType);
    }

    public static void reportError(final String str, final Throwable th) {
        StacktraceData process;
        Utility.devLog("dtxEventGeneration", "reportError, errorName: " + str);
        if (str == null) {
            Utility.devLog("dtxEventGeneration", "event is rejected, name can't be null");
            return;
        }
        if (getCaptureStatus()) {
            final Session determineActiveSession = Session.determineActiveSession(false);
            if (th != null) {
                Core.GUARDED_EVENT_DISPATCHER.executeWithVerification(determineActiveSession, new GuardedEventDispatcher.GuardedOperation() { // from class: com.dynatrace.android.agent.Dynatrace$$ExternalSyntheticLambda0
                    @Override // com.dynatrace.android.agent.GuardedEventDispatcher.GuardedOperation
                    public final void execute(RumEventDispatcher rumEventDispatcher) {
                        Dynatrace.m185$r8$lambda$RKHhjFqfGEV0Vhbk4o0puJpYjg(Session.this, th, str, rumEventDispatcher);
                    }
                });
            } else {
                Utility.devLog("dtxEventGeneration", "Grail event is rejected, throwable can't be null");
            }
            int i = AdkSettings.getInstance().getConfiguration().mode == AgentMode.APP_MON ? 10 : Integer.MAX_VALUE;
            if (th == null) {
                process = new StacktraceData(null, null, null, PlatformType.JAVA);
            } else {
                process = new JavaStacktraceProcessor(th, i).process();
            }
            reportError(str, 10, determineActiveSession, process.getName(), process.getReason(), process.getStacktrace(), process.getType().getProtocolValue());
        }
    }

    /* renamed from: $r8$lambda$RKHhjFqfGEV0Vhbk-4o0puJpYjg, reason: not valid java name */
    public static /* synthetic */ void m185$r8$lambda$RKHhjFqfGEV0Vhbk4o0puJpYjg(Session session, Throwable th, String str, RumEventDispatcher rumEventDispatcher) {
        PrivacyRules privacyRules = session.getPrivacyRules();
        EventType eventType = EventType.EVENT_API;
        if (privacyRules.shouldCollectEvent(eventType)) {
            JSONObject errorExceptionEvent = ErrorEvent.errorExceptionEvent(th, str, true);
            if (errorExceptionEvent != null) {
                rumEventDispatcher.dispatchEvent(errorExceptionEvent, TimeLineProvider.getSystemTime(), 0L, SessionInformationGenerator.generate(session), true);
                return;
            }
            return;
        }
        Utility.devLog("dtxEventGeneration", "reportError eventType shouldn't be collected, because of data collection level: " + eventType);
    }

    public static void sendExceptionEvent(ExceptionEventData exceptionEventData) {
        OneAgentFacade oneAgentFacade;
        if (Global.isAlive.get() && (oneAgentFacade = Core.oneAgentFacade) != null) {
            oneAgentFacade.sendExceptionEvent(exceptionEventData);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("sendExceptionEvent can't be executed, isAlive: ");
        sb.append(Global.isAlive.get());
        sb.append(" Grail is enabled: ");
        sb.append(Core.oneAgentFacade != null);
        Utility.devLog("dtxEventGeneration", sb.toString());
    }

    public static void sendHttpRequestEvent(HttpRequestEventData httpRequestEventData) {
        OneAgentFacade oneAgentFacade;
        if (Global.isAlive.get() && (oneAgentFacade = Core.oneAgentFacade) != null) {
            oneAgentFacade.sendHttpRequestEvent(httpRequestEventData);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("sendHttpRequestEvent can't be executed, isAlive: ");
        sb.append(Global.isAlive.get());
        sb.append(" Grail is enabled: ");
        sb.append(Core.oneAgentFacade != null);
        Utility.devLog("dtxEventGeneration", sb.toString());
    }

    public static void startView(String str) {
        OneAgentFacade oneAgentFacade;
        if (Global.isAlive.get() && (oneAgentFacade = Core.oneAgentFacade) != null) {
            oneAgentFacade.startView(str);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("start view can't be executed, isAlive: ");
        sb.append(Global.isAlive.get());
        sb.append(" Grail is enabled: ");
        sb.append(Core.oneAgentFacade != null);
        Utility.devLog("dtxViewContext", sb.toString());
    }

    static void reportError(PlatformType platformType, String str, String str2, String str3, String str4) {
        if (platformType == null || str == null) {
            return;
        }
        reportError(str, 20, Session.determineActiveSession(false), Utility.truncateString(str2, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION), Utility.truncateString(str3, 1000), Utility.truncateString(str4, 128000), platformType.getProtocolValue());
    }

    static void reportCrash(PlatformType platformType, String str, String str2, String str3) {
        if (platformType == null || str == null) {
            return;
        }
        reportCrash(str, 21, Utility.truncateString(str2, 1000), Utility.truncateString(str3, 128000), platformType.getProtocolValue());
    }

    static void createNewSession() {
        if (Global.isAlive.get()) {
            Core.startNewSession(true, Session.currentSession().getPrivacyRules());
        }
    }

    private static void reportCrash(String str, int i, String... strArr) {
        if (getCaptureStatus()) {
            Session determineActiveSession = Session.determineActiveSession(false);
            if (determineActiveSession.getPrivacyRules().shouldCollectEvent(EventType.CRASH)) {
                Core.addEvent(str, i, 0L, null, determineActiveSession, AdkSettings.getInstance().serverId, strArr);
            }
        }
    }

    private static void reportError(String str, int i, Session session, String... strArr) {
        if (getCaptureStatus()) {
            Core.addEvent(str, i, 0L, null, session, AdkSettings.getInstance().serverId, strArr);
        }
    }

    public static void flushEvents() {
        if (Global.isAlive.get()) {
            Core.flushEvents();
        }
    }

    public static void setBeaconHeaders(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            AdkSettings.customBeaconHeaders = null;
            return;
        }
        AdkSettings.customBeaconHeaders = new HashMap(map);
        if (Global.isAlive.get()) {
            Core.communicationManager.scheduleNewBeaconRequest();
        }
    }

    public static WebRequestTiming getWebRequestTiming(String str) {
        return new WebRequestTiming(str);
    }

    public static WebRequestTiming getWebRequestTiming(HttpURLConnection httpURLConnection) {
        return new WebRequestTiming(httpURLConnection);
    }

    public static void identifyUser(String str) {
        if (getCaptureStatus()) {
            Session determineActiveSession = Session.determineActiveSession(false);
            if (determineActiveSession.getPrivacyRules().shouldCollectEvent(EventType.IDENTIFY_USER)) {
                if (str == null || str.isEmpty()) {
                    str = null;
                }
                determineActiveSession.setUserTag(str);
                Core.reportUserTag(determineActiveSession);
            }
        }
    }

    @Deprecated
    public static void identifyUser(String str, DTXAction dTXAction) {
        identifyUser(str);
    }

    public static UserPrivacyOptions getUserPrivacyOptions() {
        if (!Global.isAlive.get()) {
            return PrivacyRules.PRIVACY_MODE_DEACTIVATED.getPrivacySettings();
        }
        return Session.currentSession().getPrivacyRules().getPrivacySettings();
    }

    public static void applyUserPrivacyOptions(UserPrivacyOptions userPrivacyOptions) {
        if (Global.isAlive.get() && AdkSettings.getInstance().getConfiguration().userOptIn) {
            if (!userPrivacyOptions.isCrashReportingOptedIn() && userPrivacyOptions.isCrashReplayOptedIn()) {
                userPrivacyOptions = userPrivacyOptions.newBuilder().withCrashReplayOptedIn(false).build();
                if (Global.DEBUG) {
                    Utility.zlogE(LOGTAG, "CrashReplayOptedIn cannot be true when CrashReportOptIn is false");
                }
            }
            if (userPrivacyOptions.equals(getUserPrivacyOptions())) {
                return;
            }
            AdkSettings.getInstance().preferencesManager.storePrivacySettings(userPrivacyOptions);
            Core.startNewSession(true, new PrivacyRules(userPrivacyOptions));
        }
    }

    @Deprecated
    public static boolean isCrashReportingOptedIn() {
        if (!Global.isAlive.get()) {
            throw new IllegalStateException(ILLEGAL_STATE_ERROR);
        }
        return getUserPrivacyOptions().isCrashReportingOptedIn();
    }

    @Deprecated
    public static void setCrashReportingOptedIn(boolean z) {
        if (!Global.isAlive.get()) {
            throw new IllegalStateException(ILLEGAL_STATE_ERROR);
        }
        applyUserPrivacyOptions(getUserPrivacyOptions().newBuilder().withCrashReportingOptedIn(z).build());
    }

    @Deprecated
    public static DataCollectionLevel getDataCollectionLevel() {
        if (!Global.isAlive.get()) {
            throw new IllegalStateException(ILLEGAL_STATE_ERROR);
        }
        return getUserPrivacyOptions().getDataCollectionLevel();
    }

    @Deprecated
    public static void setDataCollectionLevel(DataCollectionLevel dataCollectionLevel) {
        if (!Global.isAlive.get()) {
            throw new IllegalStateException(ILLEGAL_STATE_ERROR);
        }
        applyUserPrivacyOptions(getUserPrivacyOptions().newBuilder().withDataCollectionLevel(dataCollectionLevel).build());
    }

    public static void modifyUserAction(UserActionModifier userActionModifier) {
        if (Global.isAlive.get()) {
            Core.modifyUserAction(userActionModifier);
        }
    }

    public static boolean addEventModifier(EventModifier eventModifier) {
        if (eventModifier != null) {
            return Core.GUARDED_EVENT_DISPATCHER.addEventModifier(eventModifier);
        }
        Utility.devLog("dtxEventGeneration", "adding a null EventModifier is not allowed");
        return false;
    }

    public static boolean addHttpEventModifier(OkHttpEventModifier okHttpEventModifier) {
        OneAgentFacade oneAgentFacade;
        if (okHttpEventModifier != null && (oneAgentFacade = Core.oneAgentFacade) != null) {
            return oneAgentFacade.addHttpEventModifier(okHttpEventModifier);
        }
        Utility.devLog("dtxEventGeneration", "adding a null OkHttpEventModifier is not allowed");
        return false;
    }

    public static boolean removeHttpEventModifier(OkHttpEventModifier okHttpEventModifier) {
        OneAgentFacade oneAgentFacade = Core.oneAgentFacade;
        if (oneAgentFacade != null) {
            return oneAgentFacade.removeHttpEventModifier(okHttpEventModifier);
        }
        return false;
    }

    public static boolean removeEventModifier(EventModifier eventModifier) {
        return Core.GUARDED_EVENT_DISPATCHER.removeEventModifier(eventModifier);
    }

    public static void instrumentWebView(WebView webView) {
        if (webView == null || !AdkSettings.getInstance().hybridApp) {
            return;
        }
        webView.getSettings().setJavaScriptEnabled(true);
        webView.addJavascriptInterface(new JavascriptAgentInterface(), "MobileAgent");
    }

    public static void restoreCookies() {
        if (Global.isAlive.get()) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "restore cookies");
            }
            Core.restoreCookies();
        }
    }

    public static void sendEvent(EventData eventData) {
        OneAgentFacade oneAgentFacade;
        if (Global.isAlive.get() && (oneAgentFacade = Core.oneAgentFacade) != null) {
            oneAgentFacade.sendEvent(eventData);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("sendEvent can't be executed, isAlive: ");
        sb.append(Global.isAlive.get());
        sb.append(" Grail is enabled: ");
        sb.append(Core.oneAgentFacade != null);
        Utility.devLog("dtxEventGeneration", sb.toString());
    }

    public static void sendBizEvent(String str, JSONObject jSONObject) {
        if (getCaptureStatus()) {
            Core.sendBizEvent(str, jSONObject);
        }
    }

    public static void sendSessionPropertyEvent(SessionPropertyEventData sessionPropertyEventData) {
        OneAgentFacade oneAgentFacade;
        if (Global.isAlive.get() && (oneAgentFacade = Core.oneAgentFacade) != null) {
            oneAgentFacade.sendSessionPropertyEvent(sessionPropertyEventData);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("sendSessionPropertyEvent can't be executed, isAlive: ");
        sb.append(Global.isAlive.get());
        sb.append(" Grail is enabled: ");
        sb.append(Core.oneAgentFacade != null);
        Utility.devLog("dtxEventGeneration", sb.toString());
    }
}
