package com.dynatrace.android.agent;

import android.app.Activity;
import android.app.Application;
import android.location.Location;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.dynatrace.agent.OneAgentFacade;
import com.dynatrace.agent.OneAgentStartup;
import com.dynatrace.agent.RumEventDispatcher;
import com.dynatrace.agent.communication.api.AgentState;
import com.dynatrace.agent.events.EventThrottler;
import com.dynatrace.agent.metrics.MetricsRepository;
import com.dynatrace.android.agent.GuardedEventDispatcher;
import com.dynatrace.android.agent.communication.CommunicationManagerBridge;
import com.dynatrace.android.agent.conf.AgentMode;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.ConfigurationFactory;
import com.dynatrace.android.agent.conf.ConfigurationPublisher;
import com.dynatrace.android.agent.conf.InitialServerIdProvider;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.cookie.CookieHandler;
import com.dynatrace.android.agent.crash.CrashCatcher;
import com.dynatrace.android.agent.crash.CrashListener;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.data.SessionParameterStore;
import com.dynatrace.android.agent.data.SessionParameterUtil;
import com.dynatrace.android.agent.db.DataAccessObject;
import com.dynatrace.android.agent.db.DatabaseWriteQueue;
import com.dynatrace.android.agent.events.eventsapi.BizEventSegment;
import com.dynatrace.android.agent.events.eventsapi.CopyAttributeFilter;
import com.dynatrace.android.agent.events.eventsapi.EnrichmentAttributesGenerator;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregatorFactory;
import com.dynatrace.android.agent.events.eventsapi.EventPayloadGenerator;
import com.dynatrace.android.agent.events.eventsapi.EventPayloadUtility;
import com.dynatrace.android.agent.events.ragetap.RageTapObserver;
import com.dynatrace.android.agent.lifecycle.OneAgentLifecycleManagerBridge;
import com.dynatrace.android.agent.metrics.AndroidMetrics;
import com.dynatrace.android.agent.mixed.AgentServiceLocator;
import com.dynatrace.android.agent.mixed.SessionInformationGenerator;
import com.dynatrace.android.agent.mixed.TimeProviderFactory;
import com.dynatrace.android.agent.useraction.OneAgentUserInteractionManagerBridge;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.internal.api.SelfMonitoring;
import com.dynatrace.android.lifecycle.ActivityLifecycleMonitor;
import com.dynatrace.android.lifecycle.activitytracking.ActiveActivityMonitor;
import com.dynatrace.android.lifecycle.appstart.ApplicationStartMonitor;
import com.dynatrace.android.lifecycle.appstate.ApplicationStateMonitor;
import com.dynatrace.android.ragetap.detection.RageTapDetector;
import com.dynatrace.android.ragetap.measure.TapMonitorFactory;
import com.dynatrace.android.window.OnKeyEventListener;
import com.dynatrace.android.window.OnTouchEventListener;
import com.dynatrace.android.window.WindowCallbackMonitor;
import com.dynatrace.android.window.WindowListenerFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Core {
    private static CookieHandler cookieHandler;
    public static DataAccessObject dao;
    private static final String TAG = Global.LOG_PREFIX + "Core";
    private static final ActivityLifecycleMonitor ACTIVITY_LIFECYCLE_MONITOR = new ActivityLifecycleMonitor();
    private static final ApplicationStartMonitor APPLICATION_START_MONITOR = new ApplicationStartMonitor();
    private static final ApplicationStateMonitor APPLICATION_STATE_MONITOR = new ApplicationStateMonitor();
    private static final ActiveActivityMonitor ACTIVE_ACTIVITY_MONITOR = new ActiveActivityMonitor();
    private static final WindowCallbackMonitor WINDOW_CALLBACK_MONITOR = new WindowCallbackMonitor();
    public static final GuardedEventDispatcher GUARDED_EVENT_DISPATCHER = new GuardedEventDispatcher();
    private static final ConfigurationPublisher CONFIGURATION_PUBLISHER = new ConfigurationPublisher();
    private static BasicSegment basicSegment = null;
    private static long mSendEventTimeoutTicks = 12;
    private static CalloutTable mCalloutTable = new CalloutTable(12);
    static CommunicationManager communicationManager = new CommunicationManager(mCalloutTable);
    static OneAgentFacade oneAgentFacade = null;
    private static AtomicBoolean isFirstStartup = new AtomicBoolean(true);
    private static AdkSettings adk = AdkSettings.getInstance();
    private static CrashReporter crashReporter = new CrashReporter(communicationManager);
    private static RageTapDetector rageTapDetector = null;
    private static CommunicationManagerBridge communicationManagerBridge = null;
    private static OneAgentLifecycleManagerBridge oneAgentLifecycleManagerBridge = null;
    private static OneAgentUserInteractionManagerBridge oneAgentUserInteractionManagerBridge = null;
    private static OneAgentStartup oneAgentStartup = null;
    private static AgentServiceLocator currentLocator = null;
    private static EventThrottler eventThrottler = null;
    private static SessionParameterStore sessionParameterStore = null;

    public static void startNewSession(boolean z, PrivacyRules privacyRules) {
        startNewSession(z, privacyRules, TimeLineProvider.getSystemTime());
    }

    public static void startNewSession(boolean z, PrivacyRules privacyRules, long j) {
        long generateVisitorId;
        Session startNewSessionIfNeeded;
        boolean z2;
        if (Global.DEBUG) {
            Utility.zlogD(TAG, "new session with " + privacyRules.getPrivacySettings().toString());
        }
        if (privacyRules.keepVisitorId()) {
            int sessionId = sessionParameterStore.getSessionId() + 1;
            generateVisitorId = sessionParameterStore.getVisitorId();
            if (generateVisitorId == 0) {
                generateVisitorId = SessionParameterUtil.generateVisitorId();
                z2 = true;
            } else {
                z2 = false;
            }
            Session currentSession = Session.currentSession();
            r4 = (currentSession == null || currentSession.visitorId == generateVisitorId) ? 0 : 1;
            if (z2 || (z && r4 != 0)) {
                AdkSettings.getInstance().setNewVisitorSent(false);
            }
            sessionParameterStore.update(sessionId, generateVisitorId);
            r4 = sessionId;
        } else {
            generateVisitorId = SessionParameterUtil.generateVisitorId();
            sessionParameterStore.update(0, 0L);
            AdkSettings.getInstance().setNewVisitorSent(true);
            setGpsLocation(null);
        }
        if (z) {
            startNewSessionIfNeeded = Session.startNewSession(privacyRules, j);
        } else {
            startNewSessionIfNeeded = Session.startNewSessionIfNeeded(privacyRules);
        }
        startNewSessionIfNeeded.visitorId = generateVisitorId;
        startNewSessionIfNeeded.sessionId = r4;
        if (!z) {
            startNewSessionIfNeeded.internalSetPrivacyRules(privacyRules);
        }
        startNewSession(startNewSessionIfNeeded, z);
    }

    public static void startNewSession(Session session, boolean z) {
        RageTapDetector rageTapDetector2;
        if (z) {
            resetLifecycleData();
        }
        ServerConfiguration serverConfiguration = AdkSettings.getInstance().getServerConfiguration();
        int serverId = serverConfiguration.getServerId();
        AdkSettings.getInstance().serverId = serverId;
        CommunicationManagerBridge communicationManagerBridge2 = communicationManagerBridge;
        if (communicationManagerBridge2 != null) {
            communicationManagerBridge2.updateServerId(serverId);
        }
        basicSegment.update(true);
        if (AdkSettings.getInstance().hybridApp) {
            if (!z) {
                cookieHandler.onAgentStart();
            }
            cookieHandler.onSessionStart(session, AdkSettings.appIdEncoded);
        }
        if (AdkSettings.getInstance().getConfiguration().isRageTapDetectionEnabled && (rageTapDetector2 = rageTapDetector) != null) {
            rageTapDetector2.onNewSession(session);
        }
        PrivacyRules privacyRules = session.getPrivacyRules();
        EventType eventType = EventType.ACTION_AUTO_LOADING_APP;
        if (privacyRules.shouldCollectEvent(eventType)) {
            DTXAutoAction dTXAutoAction = new DTXAutoAction("Loading " + AdkSettings.applName, session, serverId, true);
            dTXAutoAction.updateEndTime();
            dTXAutoAction.endActionSequenceNum = Utility.getEventSeqNum();
            dTXAutoAction.eventType = eventType;
            saveSegment(dTXAutoAction);
        }
        communicationManager.startNewSession(session);
        flushEvents();
        AgentStateListener agentStateListener = adk.getAgentStateListener();
        if (agentStateListener != null) {
            agentStateListener.onNewSessionStarted(serverConfiguration, session, serverId, new SrBeaconParamListener());
        }
        HashMap hashMap = new HashMap();
        hashMap.put(ConfigurationPublisher.ConfigChange.IS_3RDGEN_ENABLED, Boolean.valueOf(session.isGrailEventsShouldBeCaptured()));
        CONFIGURATION_PUBLISHER.notify(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ConfigurationPublisher getConfigurationPublisher() {
        return CONFIGURATION_PUBLISHER;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void flushEvents() {
        if (dao == null) {
            return;
        }
        DatabaseWriteQueue.getInstance().flushQueue();
        mCalloutTable.purge();
        communicationManager.flushEvents();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void applyServerConfiguration(ServerConfiguration serverConfiguration) {
        adk.switchServerConfiguration(serverConfiguration);
        long sendIntervalSec = (serverConfiguration.getSendIntervalSec() + 9) / 10;
        mSendEventTimeoutTicks = sendIntervalSec;
        mCalloutTable.changeSendEventTimeout(sendIntervalSec);
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("Send event timeout set to: %s ticks", Long.valueOf(sendIntervalSec)));
        }
        if (serverConfiguration.isSwitchServer()) {
            int serverId = serverConfiguration.getServerId();
            AdkSettings.getInstance().serverId = serverId;
            CommunicationManagerBridge communicationManagerBridge2 = communicationManagerBridge;
            if (communicationManagerBridge2 != null) {
                communicationManagerBridge2.updateServerId(serverId);
            }
        }
    }

    public static void applyConfigurationFromOneAgent(ServerConfiguration serverConfiguration) {
        communicationManager.handleConfigReceivedFromOneAgent(serverConfiguration);
    }

    public static void applyAgentStateFromOneAgent(AgentState agentState) {
        communicationManager.handleAgentStateReceivedFromOneAgent(agentState);
    }

    static void persistEventCmn(CustomSegment customSegment) {
        if (customSegment.session.getPrivacyRules().shouldCollectEvent(customSegment.getEventType())) {
            EventThrottler eventThrottler2 = eventThrottler;
            if (eventThrottler2 == null || !eventThrottler2.acceptEvent(customSegment.eventType.getProtocolId())) {
                if (Global.DEBUG) {
                    Utility.zlogD(TAG, "Dropped event due to throttling");
                }
            } else {
                String sb = customSegment.createEventData().toString();
                basicSegment.update(false);
                String ocvbString = getOcvbString(customSegment.session);
                if (Global.DEBUG) {
                    Utility.zlogD(TAG, String.format("Store %dbytes", Integer.valueOf(ocvbString.length() + sb.length())));
                }
                DatabaseWriteQueue.getInstance().accept(new DatabaseWriteQueue.DatabaseRecord(ocvbString, sb, customSegment.session, customSegment.getEventType().getProtocolId(), customSegment.getStartTime(), customSegment.getServerId(), AdkSettings.appIdEncoded));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getOcvbString(Session session) {
        return basicSegment.createEventData(session).toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static CustomSegment addEvent(String str, int i, long j, DTXActionImpl dTXActionImpl, Session session, int i2, String... strArr) {
        CustomSegment customSegment = dTXActionImpl;
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("Handle event name=%s type=%s", str, Integer.valueOf(i)));
        }
        long j2 = j < 0 ? 0L : j;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 20) {
                        if (i == 21) {
                            if (str == null || str.isEmpty()) {
                                return null;
                            }
                            customSegment = new CrashSegment(str, strArr[0], strArr[1], session, i2, strArr[2], true);
                            mCalloutTable.addOtherEvent();
                            CrashCatcher.notifyListeners(strArr[2], str, strArr[0], strArr[1]);
                        } else {
                            switch (i) {
                                case 6:
                                    if (str != null && !str.isEmpty()) {
                                        customSegment = new CustomSegment(str, 6, EventType.VALUE_INT64, j2, session, i2, true);
                                        customSegment.mValue = Utility.truncateString(strArr[0], ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
                                        mCalloutTable.addOtherEvent();
                                        break;
                                    } else {
                                        return null;
                                    }
                                    break;
                                case 7:
                                    if (str != null && !str.isEmpty()) {
                                        customSegment = new CustomSegment(str, 6, EventType.VALUE_DOUBLE, j2, session, i2, true);
                                        customSegment.mValue = Utility.truncateString(strArr[0], ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
                                        mCalloutTable.addOtherEvent();
                                        break;
                                    } else {
                                        return null;
                                    }
                                case 8:
                                    if (str != null && !str.isEmpty()) {
                                        customSegment = new CustomSegment(str, 6, EventType.VALUE_STRING, j2, session, i2, true);
                                        customSegment.mValue = Utility.truncateString(strArr[0], ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
                                        mCalloutTable.addOtherEvent();
                                        break;
                                    } else {
                                        return null;
                                    }
                                    break;
                                case 9:
                                    if (str != null && !str.isEmpty()) {
                                        customSegment = new CustomSegment(str, 6, EventType.ERROR_INT, j2, session, i2, true ^ session.isGrailEventsShouldBeCaptured());
                                        customSegment.mValue = Utility.truncateString(strArr[0], ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
                                        mCalloutTable.addOtherEvent();
                                        break;
                                    } else {
                                        return null;
                                    }
                                case 10:
                                    if (str != null && !str.isEmpty()) {
                                        customSegment = new ErrorSegment(str, strArr[0], strArr[1], strArr[2], j2, session, i2, strArr[3], !session.isGrailEventsShouldBeCaptured());
                                        mCalloutTable.addOtherEvent();
                                        break;
                                    } else {
                                        return null;
                                    }
                                case 11:
                                    if (str != null && !str.isEmpty()) {
                                        customSegment = new CrashSegment(str, strArr[0], strArr[1], session, i2, strArr[2], !session.isGrailEventsShouldBeCaptured());
                                        mCalloutTable.addOtherEvent();
                                        CrashCatcher.notifyListeners(strArr[2], str, strArr[0], strArr[1]);
                                        break;
                                    } else {
                                        return null;
                                    }
                                case 12:
                                    customSegment = new CustomSegment(str, 12, EventType.IDENTIFY_USER, j2, session, i2, true ^ session.isGrailEventsShouldBeCaptured());
                                    mCalloutTable.addOtherEvent();
                                    break;
                                default:
                                    if (Global.DEBUG) {
                                        Utility.zlogD(TAG, String.format("addEvent invalid type: %d", Integer.valueOf(i)));
                                    }
                                    customSegment = null;
                                    break;
                            }
                        }
                    } else {
                        if (str == null || str.isEmpty()) {
                            return null;
                        }
                        customSegment = new ErrorSegment(str, strArr[0], strArr[1], strArr[2], j2, session, i2, strArr[3], true);
                        mCalloutTable.addOtherEvent();
                    }
                } else {
                    if (str == null || str.isEmpty()) {
                        return null;
                    }
                    customSegment = new CustomSegment(str, 4, EventType.NAMED_EVENT, j2, session, i2, true);
                    mCalloutTable.addOtherEvent();
                }
            } else if (customSegment != null) {
                customSegment.updateEndTime();
            }
        } else if (customSegment != null) {
            mCalloutTable.addActionEvent(customSegment);
        }
        saveSegment(customSegment, i);
        return customSegment;
    }

    public static void reportUserTag(final Session session) {
        Utility.devLog("dtxEventGeneration", "reportUserTag, session: " + session.getUserTag());
        addEvent(session.getUserTag(), 12, 0L, null, session, AdkSettings.getInstance().serverId, new String[0]);
        GUARDED_EVENT_DISPATCHER.executeWithVerification(session, new GuardedEventDispatcher.GuardedOperation() { // from class: com.dynatrace.android.agent.Core$$ExternalSyntheticLambda0
            @Override // com.dynatrace.android.agent.GuardedEventDispatcher.GuardedOperation
            public final void execute(RumEventDispatcher rumEventDispatcher) {
                Core.m183$r8$lambda$lrH_ymwMSL5A8EcS6lUORhSYsI(Session.this, rumEventDispatcher);
            }
        });
    }

    /* renamed from: $r8$lambda$lrH_ymwMSL5A-8EcS6lUORhSYsI, reason: not valid java name */
    public static /* synthetic */ void m183$r8$lambda$lrH_ymwMSL5A8EcS6lUORhSYsI(Session session, RumEventDispatcher rumEventDispatcher) {
        JSONObject createIdentifyUserEvent = createIdentifyUserEvent(session.getUserTag());
        if (createIdentifyUserEvent != null) {
            rumEventDispatcher.dispatchEvent(createIdentifyUserEvent, TimeLineProvider.getSystemTime(), 0L, SessionInformationGenerator.generate(session), true);
        }
    }

    private static JSONObject createIdentifyUserEvent(String str) {
        if (str != null && !str.isEmpty()) {
            if (str.length() > 250) {
                str = str.substring(0, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("user.identifier", str);
                jSONObject.put("dt.support.is_legacy_api_reported", true);
                Utility.devLog("dtxEventGeneration", "identifyUser event was generated: " + jSONObject);
                return jSONObject;
            } catch (JSONException unused) {
                Utility.devLog("dtxEventGeneration", "identifyUser event can't be generated");
            }
        }
        return null;
    }

    public static void saveSegment(CustomSegment customSegment) {
        saveSegment(customSegment, customSegment.getType());
    }

    private static void saveSegment(CustomSegment customSegment, int i) {
        if (customSegment != null && customSegment.isFinalized() && customSegment.isEnabled()) {
            if (basicSegment != null) {
                persistEventCmn(customSegment);
                if (CustomSegment.firstSendOccurred.get() == 0) {
                    CustomSegment.firstSendOccurred.set(1);
                }
            } else if (Global.DEBUG) {
                Utility.zlogD(TAG, "discarded");
            }
            if (i == 2) {
                mCalloutTable.removeActionSendEvent(customSegment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void startup(Application application, Activity activity, Configuration configuration, AgentServiceLocator agentServiceLocator) {
        PrivacyRules privacyRules;
        AgentStateListener agentStateListener;
        OneAgentLifecycleManagerBridge oneAgentLifecycleManagerBridge2;
        currentLocator = agentServiceLocator;
        if (configuration.debugLogLevel) {
            Global.DEBUG = true;
        }
        if (Global.DEBUG) {
            String str = TAG;
            Utility.zlogD(str, "startup configuration: " + configuration);
            Utility.zlogI(str, String.format("%s %s Target API %d Android API %d", AdkSettings.getADKName(), Version.getFullVersion(), Integer.valueOf(Utility.getAppTargetSdk(application)), Integer.valueOf(Build.VERSION.SDK_INT)));
            if (activity != null) {
                Utility.zlogD(str, "agent started within activity '" + activity.getClass().getName() + "'");
            }
        }
        SessionParameterStore sessionParameterStore2 = new SessionParameterStore(application);
        sessionParameterStore = sessionParameterStore2;
        sessionParameterStore2.preload();
        DTXAutoAction.setAutoInstrProperties(configuration);
        adk.setup(configuration, application);
        ServerConfiguration serverConfiguration = adk.preferencesManager.getServerConfiguration(new InitialServerIdProvider().getDefaultServerId(configuration), configuration.startupWithGrailEnabled);
        if (serverConfiguration.isGen3Enabled()) {
            currentLocator.init(CONFIGURATION_PUBLISHER);
            GUARDED_EVENT_DISPATCHER.initEventDispatcher(agentServiceLocator.provideRumEventDispatcher());
            oneAgentStartup = agentServiceLocator.provideOneAgentStartup();
            communicationManagerBridge = agentServiceLocator.provideCommunicationManagerBridge();
            oneAgentLifecycleManagerBridge = agentServiceLocator.provideOneAgentLifecycleManagerBridge();
            if (ConfigurationFactory.isUserInteractionEnabled()) {
                oneAgentUserInteractionManagerBridge = agentServiceLocator.provideOneAgentUserInteractionManagerBridge();
            }
            oneAgentFacade = agentServiceLocator.provideOneAgentFacade();
        } else {
            Utility.devLog("dtxStartStop", "RUM powered by Grail deactivated");
        }
        eventThrottler = new EventThrottler(new TimeProviderFactory().createTimelineProvider(), configuration.eventThrottlingLimit, new EventThrottler.SummaryReceiver() { // from class: com.dynatrace.android.agent.Core.1
            @Override // com.dynatrace.agent.events.EventThrottler.SummaryReceiver
            public void onDroppedEventSummary(String str2) {
                SelfMonitoring.reportLogEvent("EventThrottling", str2);
            }

            @Override // com.dynatrace.agent.events.EventThrottler.SummaryReceiver
            public void onInvalidEventSummary(String str2) {
                SelfMonitoring.reportLogEvent("EventThrottlingInvalidEventType", str2);
            }
        });
        applyServerConfiguration(serverConfiguration);
        if (configuration.userOptIn) {
            privacyRules = new PrivacyRules(adk.preferencesManager.readPrivacySettings());
        } else {
            adk.preferencesManager.removePrivacySettings();
            privacyRules = PrivacyRules.PRIVACY_MODE_DEACTIVATED;
        }
        AdkSettings.appIdEncoded = configuration.appIdEncoded;
        AndroidMetrics.getInstance();
        if (isFirstStartup.get()) {
            Session.startNewSessionIfNeeded(privacyRules, serverConfiguration.isGen3Enabled());
        } else {
            Utility.resetEventSeqNum();
            Session.startNewSession(privacyRules, serverConfiguration.isGen3Enabled());
        }
        HashMap hashMap = new HashMap();
        hashMap.put(ConfigurationPublisher.ConfigChange.IS_3RDGEN_ENABLED, Boolean.valueOf(serverConfiguration.isGen3Enabled()));
        CONFIGURATION_PUBLISHER.notify(hashMap);
        DataAccessObject dataAccessObject = new DataAccessObject(application);
        dao = dataAccessObject;
        dataAccessObject.deleteEventsWithMismatchAppId(configuration.appIdEncoded);
        SessionReplayComponentProvider sessionReplayComponentProvider = configuration.sessionReplayComponentProvider;
        boolean z = sessionReplayComponentProvider != null;
        if (z) {
            agentStateListener = sessionReplayComponentProvider.generateAgentStateListener();
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "set new agent state listener: " + agentStateListener);
            }
            adk.setAgentStateListener(agentStateListener);
        } else {
            agentStateListener = null;
        }
        basicSegment = new BasicSegment(configuration.instrumentationFlavor);
        DatabaseWriteQueue.getInstance().start();
        mCalloutTable.changeSendEventTimeout(mSendEventTimeoutTicks);
        communicationManager.startup(dao, configuration, agentStateListener, communicationManagerBridge);
        if (configuration.crashReporting) {
            CrashCatcher.installUncaughtExceptionHandler();
            CrashCatcher.registerUncaughtExceptionListener(getCrashListener());
        }
        if (agentStateListener != null) {
            agentStateListener.onAgentStarted(application, configuration, adk.getServerConfiguration(), privacyRules);
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(configuration.sessionReplayComponentProvider.generateWindowListenerFactory());
        }
        if (serverConfiguration.isGen3Enabled() && oneAgentUserInteractionManagerBridge != null) {
            arrayList.add(new AnonymousClass2());
        }
        if (configuration.isRageTapDetectionEnabled) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new RageTapObserver());
            if (z) {
                arrayList2.add(configuration.sessionReplayComponentProvider.generateRageTapListener());
            }
            ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1);
            TimeLineProvider timeLineProvider = TimeLineProvider.GLOBAL_TIME_LINE_PROVIDER;
            rageTapDetector = new RageTapDetector(arrayList2, newScheduledThreadPool, timeLineProvider);
            arrayList.add(new TapMonitorFactory(rageTapDetector, timeLineProvider));
        }
        WINDOW_CALLBACK_MONITOR.startMonitoring(application, activity, arrayList);
        if (configuration.hybridApp) {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            String[] strArr = configuration.monitoredDomains;
            if (strArr != null) {
                Collections.addAll(hashSet, strArr);
            }
            String[] strArr2 = configuration.monitoredHttpsDomains;
            if (strArr2 != null) {
                Collections.addAll(hashSet2, strArr2);
            }
            if (configuration.mode == AgentMode.APP_MON) {
                if (configuration.getServerUrl().startsWith("https://")) {
                    hashSet2.add(configuration.getServerUrl());
                } else {
                    hashSet.add(configuration.getServerUrl());
                }
            }
            if (configuration.fileDomainCookies) {
                hashSet.add("file://");
            }
            cookieHandler = new CookieHandler(hashSet, hashSet2, configuration.fileDomainCookies, configuration.mode);
        }
        startNewSession(false, privacyRules);
        if (configuration.activityMonitoring) {
            ACTIVITY_LIFECYCLE_MONITOR.startMonitoring(application, TimeLineProvider.GLOBAL_TIME_LINE_PROVIDER);
        }
        ACTIVE_ACTIVITY_MONITOR.startMonitoring(application);
        if (configuration.applicationMonitoring) {
            APPLICATION_START_MONITOR.onAgentStart(application, TimeLineProvider.GLOBAL_TIME_LINE_PROVIDER);
        }
        APPLICATION_STATE_MONITOR.startMonitoring(application);
        if (serverConfiguration.isGen3Enabled() && (oneAgentLifecycleManagerBridge2 = oneAgentLifecycleManagerBridge) != null) {
            oneAgentLifecycleManagerBridge2.onAppStart();
        }
        OneAgentStartup oneAgentStartup2 = oneAgentStartup;
        if (oneAgentStartup2 != null) {
            oneAgentStartup2.start(serverConfiguration);
        }
        communicationManager.startTimerLoop(true);
        Global.isAlive.set(true);
        isFirstStartup.set(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.dynatrace.android.agent.Core$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements WindowListenerFactory {
        @Override // com.dynatrace.android.window.WindowListenerFactory
        public OnKeyEventListener generateOnKeyEventListener() {
            return null;
        }

        AnonymousClass2() {
        }

        @Override // com.dynatrace.android.window.WindowListenerFactory
        public OnTouchEventListener generateOnTouchEventListener(Window window) {
            final View rootView = window.getDecorView().getRootView();
            return new OnTouchEventListener() { // from class: com.dynatrace.android.agent.Core$2$$ExternalSyntheticLambda0
                @Override // com.dynatrace.android.window.OnTouchEventListener
                public final void onTouchEvent(MotionEvent motionEvent) {
                    Core.oneAgentUserInteractionManagerBridge.onMotionEvent(rootView, motionEvent);
                }
            };
        }
    }

    public static synchronized void resetLifecycleData() {
        synchronized (Core.class) {
            forceCloseActiveActions("resetLifecycle");
            Utility.resetEventSeqNum();
        }
    }

    public static void forceCloseActiveActions(String str) {
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("%s ... force closed actions due to %s", Thread.currentThread().getName(), str));
        }
        ActionThreadLocal.closeAll();
        DTXAutoAction.closeAll();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void shutdown(long j) {
        synchronized (Core.class) {
            try {
                Global.isAlive.set(false);
                SessionParameterStore sessionParameterStore2 = sessionParameterStore;
                if (sessionParameterStore2 != null) {
                    sessionParameterStore2.flush();
                }
                Application application = (Application) AdkSettings.getInstance().getContext();
                APPLICATION_STATE_MONITOR.stopMonitoring(application);
                APPLICATION_START_MONITOR.onAgentShutdown(application);
                OneAgentLifecycleManagerBridge oneAgentLifecycleManagerBridge2 = oneAgentLifecycleManagerBridge;
                if (oneAgentLifecycleManagerBridge2 != null) {
                    oneAgentLifecycleManagerBridge2.onAgentShutdown();
                }
                AgentServiceLocator agentServiceLocator = currentLocator;
                if (agentServiceLocator != null) {
                    agentServiceLocator.shutdown();
                }
                ACTIVITY_LIFECYCLE_MONITOR.stopMonitoring(application);
                ACTIVE_ACTIVITY_MONITOR.stopMonitoring(application);
                WINDOW_CALLBACK_MONITOR.stopMonitoring(application);
                rageTapDetector = null;
                DatabaseWriteQueue.getInstance().stopThread();
                communicationManager.shutdown(j);
                currentLocator = null;
                GUARDED_EVENT_DISPATCHER.resetEventDispatcher();
                oneAgentStartup = null;
                communicationManagerBridge = null;
                oneAgentLifecycleManagerBridge = null;
                oneAgentFacade = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean getCaptureState() {
        return communicationManager.isUemActive();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setGpsLocation(Location location) {
        MetricsRepository provideMetricsRepository;
        if (Global.DEBUG && location != null) {
            Utility.zlogD(TAG, String.format("SetGpsCoord Lat:%s Lon:%s", Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude())));
        }
        AndroidMetrics.getInstance().setGpsLocation(location);
        AgentServiceLocator agentServiceLocator = currentLocator;
        if (agentServiceLocator == null || (provideMetricsRepository = agentServiceLocator.provideMetricsRepository()) == null) {
            return;
        }
        provideMetricsRepository.updateLocationMetrics(location);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static WebReqTag getRequestTag() {
        Session session;
        WebReqTag webReqTag;
        int i;
        long j;
        long j2;
        if (!communicationManager.isUemActive()) {
            return null;
        }
        DTXActionImpl currentAction = ActionThreadLocal.getCurrentAction();
        if (currentAction == null) {
            currentAction = DTXAutoAction.getAutoAction();
        }
        if (currentAction != null) {
            j = currentAction.getTagId();
            session = currentAction.session;
            i = currentAction.serverId;
            webReqTag = currentAction.getInternalRequestTag();
        } else {
            session = null;
            webReqTag = null;
            i = 0;
            j = 0;
        }
        if (webReqTag == null) {
            session = Session.determineActiveSession(false);
            i = AdkSettings.getInstance().serverId;
            webReqTag = new WebReqTag(0L, i, session);
            j2 = 0;
        } else {
            j2 = j;
        }
        Session session2 = session;
        int i2 = i;
        if (!session2.getPrivacyRules().shouldCollectEvent(EventType.WEB_REQUEST)) {
            return null;
        }
        CustomSegment customSegment = new CustomSegment(webReqTag.toString(), 100, EventType.PLACEHOLDER, j2, session2, i2, true);
        if (j2 == 0) {
            DTXActionImpl.addOrphanEvent(customSegment);
        } else {
            currentAction.addChildEvent(customSegment);
        }
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("Added an event %s id=%d pid=%d", customSegment.getName(), Long.valueOf(customSegment.getTagId()), Long.valueOf(customSegment.getParentTagId())));
        }
        return webReqTag;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static CrashListener getCrashListener() {
        return crashReporter;
    }

    public static void removeFromCalloutTable(CustomSegment customSegment) {
        mCalloutTable.removeActionSendEvent(customSegment);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void endVisit() {
        Session determineActiveSession = Session.determineActiveSession(true);
        int i = AdkSettings.getInstance().serverId;
        if (Global.DEBUG) {
            Utility.zlogD(TAG, "Ending current visit of session " + determineActiveSession.sessionId);
        }
        saveSegment(VisitSegment.createVisitSegment(determineActiveSession, i, true));
        startNewSession(true, determineActiveSession.getPrivacyRules());
    }

    public static void modifyUserAction(UserActionModifier userActionModifier) {
        DTXAutoAction autoAction = DTXAutoAction.getAutoAction();
        if (autoAction == null) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Cannot modify UserAction since there is none pending");
                return;
            }
            return;
        }
        userActionModifier.modify(new ExposedUserAction(autoAction));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void restoreCookies() {
        if (AdkSettings.getInstance().hybridApp) {
            cookieHandler.restoreCookies();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void handleTrafficLimitationForCookies(Session session) {
        if (AdkSettings.getInstance().hybridApp) {
            cookieHandler.onTrafficControlUpdate(session);
        }
    }

    public static CalloutTable getCalloutTable() {
        return mCalloutTable;
    }

    public static ApplicationStartMonitor getApplicationStartMonitor() {
        return APPLICATION_START_MONITOR;
    }

    public static OneAgentLifecycleManagerBridge getOneAgentLifecycleManagerBridge() {
        return oneAgentLifecycleManagerBridge;
    }

    public static OneAgentUserInteractionManagerBridge getOneAgentUserInteractionManagerBridge() {
        return oneAgentUserInteractionManagerBridge;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void sendBizEvent(String str, JSONObject jSONObject) {
        long systemTimeNanos = TimeLineProvider.getSystemTimeNanos();
        if (jSONObject == null) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Cannot send biz event whose attributes are 'null'");
            }
        } else if (str == null || str.isEmpty()) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Cannot send biz event whose type is 'null' or empty");
            }
        } else {
            Session determineActiveSessionForInternalEvent = Session.determineActiveSessionForInternalEvent();
            storeBizEvent(str, determineActiveSessionForInternalEvent, new EventPayloadGenerator(new CopyAttributeFilter()).generatePayload(new EnrichmentAttributesGenerator().withTimeStamp(systemTimeNanos).withEventMetrics(EventMetricsAggregatorFactory.createEventMetricsAggregator().aggregateEventMetrics(determineActiveSessionForInternalEvent, AdkSettings.getInstance().getConfiguration(), AndroidMetrics.getInstance())).generateBizEventAttributes(str, jSONObject), jSONObject, false));
        }
    }

    static void storeBizEvent(String str, Session session, String str2) {
        if (str2 == null) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Event \"" + str + "\" has been discarded");
                return;
            }
            return;
        }
        BizEventSegment build = new BizEventSegment.Builder().withSession(session).withServerId(adk.serverId).withEventName(str).withUrlEncodedJsonPayload(EventPayloadUtility.replacePlaceholderWithMacro(Utility.urlEncode(str2))).withForwardToGrail(true).build();
        getCalloutTable().addOtherEvent();
        saveSegment(build);
    }
}
