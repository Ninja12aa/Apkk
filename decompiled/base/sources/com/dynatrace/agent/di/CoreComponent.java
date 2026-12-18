package com.dynatrace.agent.di;

import android.app.Application;
import com.dynatrace.agent.OneAgentConfiguration;
import com.dynatrace.agent.OneAgentEventDispatcher;
import com.dynatrace.agent.OneAgentFacade;
import com.dynatrace.agent.OneAgentStartup;
import com.dynatrace.agent.OneAgentStartupEventDispatcher;
import com.dynatrace.agent.OneAgentStartupImpl;
import com.dynatrace.agent.common.connectivity.NetworkConnectivityChecker;
import com.dynatrace.agent.common.connectivity.NetworkConnectivityCheckerImpl;
import com.dynatrace.agent.common.time.TimeProvider;
import com.dynatrace.agent.communication.CommunicationManager;
import com.dynatrace.agent.communication.CommunicationManagerBridgeImpl;
import com.dynatrace.agent.communication.ServerDataListenerImpl;
import com.dynatrace.agent.communication.di.CommunicationModule;
import com.dynatrace.agent.events.EventFlowGovernor;
import com.dynatrace.agent.events.EventThrottler;
import com.dynatrace.agent.exitreason.ExitReasonProcessor;
import com.dynatrace.agent.exitreason.di.ExitReasonModule;
import com.dynatrace.agent.lifecycle.OneAgentLifecycleManager;
import com.dynatrace.agent.lifecycle.OneAgentLifecycleManagerBridgeImpl;
import com.dynatrace.agent.lifecycle.VisibilityManagerImpl;
import com.dynatrace.agent.lifecycle.callback.CurrentViewTracker;
import com.dynatrace.agent.metrics.MetricsRepository;
import com.dynatrace.agent.metrics.di.MetricsModule;
import com.dynatrace.agent.storage.db.EndPointInfo;
import com.dynatrace.agent.storage.db.EventDatabaseDataSource;
import com.dynatrace.agent.storage.di.StorageModule;
import com.dynatrace.agent.storage.memory.DynamicConfigDataSource;
import com.dynatrace.agent.storage.preference.EndPointInfoDataSource;
import com.dynatrace.agent.storage.preference.ServerConfigurationDataSource;
import com.dynatrace.agent.userinteraction.OneAgentUserInteractionManager;
import com.dynatrace.agent.userinteraction.OneAgentUserInteractionManagerBridgeImpl;
import com.dynatrace.agent.view.NavigationTracker;
import com.dynatrace.agent.view.ViewContextManager;
import com.dynatrace.agent.view.ViewSummarizer;
import com.dynatrace.android.agent.communication.CommunicationManagerBridge;
import com.dynatrace.android.agent.communication.ServerConfigurationListener;
import com.dynatrace.android.agent.conf.ConfigurationPublisher;
import com.dynatrace.android.agent.lifecycle.OneAgentLifecycleManagerBridge;
import com.dynatrace.android.agent.useraction.OneAgentUserInteractionManagerBridge;
import com.dynatrace.android.agent.util.Utility;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Call;

/* compiled from: CoreComponent.kt */
/* loaded from: classes.dex */
public final class CoreComponent {
    public static final Holder Holder = new Holder(null);
    private static CoreComponent instance;
    private final EndPointInfo activeEndPointInfo;
    private final CommunicationManager communicationManager;
    private final CommunicationManagerBridge communicationManagerBridge;
    private final NetworkConnectivityChecker connectivityChecker;
    private final CoroutineScope coreCoroutineScope;
    private final EventDatabaseDataSource databaseDataSource;
    private final DynamicConfigDataSource dynamicConfigDataSource;
    private final EndPointInfoDataSource endPointInfoDataSource;
    private final EventFlowGovernor eventFlowGovernor;
    private final EventThrottler eventThrottler;
    private final ExitReasonModule exitReasonModule;
    private final ExitReasonProcessor exitReasonProcessor;
    private final OneAgentLifecycleManager lifecycleManager;
    private final MetricsModule metricsModule;
    private final MetricsRepository metricsRepository;
    private final NavigationTracker navigationTracker;
    private final OneAgentFacade oneAgentFacade;
    private final OneAgentLifecycleManagerBridge oneAgentLifecycleManagerBridge;
    private final OneAgentStartup oneAgentStartup;
    private final OneAgentStartupEventDispatcher oneAgentStartupEventDispatcher;
    private final OneAgentUserInteractionManagerBridge oneAgentUserInteractionManagerBridge;
    private final OneAgentEventDispatcher rumEventDispatcher;
    private final ServerConfigurationDataSource serverConfigurationDataSource;
    private final SessionInformationProvider sessionInformationProvider;
    private final StorageModule storageModule;
    private final OneAgentUserInteractionManager userInteractionManager;
    private final ViewContextManager viewContextManager;
    private final ViewSummarizer viewSummarizer;
    private final CurrentViewTracker viewTracker;
    private final VisibilityManagerImpl visibilityManager;

    public /* synthetic */ CoreComponent(OneAgentConfiguration oneAgentConfiguration, TimeProvider timeProvider, ServerConfigurationListener serverConfigurationListener, Call.Factory factory, Application application, SecondGenServiceLocator secondGenServiceLocator, ConfigurationPublisher configurationPublisher, DefaultConstructorMarker defaultConstructorMarker) {
        this(oneAgentConfiguration, timeProvider, serverConfigurationListener, factory, application, secondGenServiceLocator, configurationPublisher);
    }

    private CoreComponent(OneAgentConfiguration oneAgentConfiguration, TimeProvider timeProvider, ServerConfigurationListener serverConfigurationListener, Call.Factory factory, Application application, final SecondGenServiceLocator secondGenServiceLocator, ConfigurationPublisher configurationPublisher) {
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        this.coreCoroutineScope = CoroutineScope;
        StorageModule storageModule = new StorageModule(application, CoroutineScope);
        this.storageModule = storageModule;
        NetworkConnectivityCheckerImpl networkConnectivityCheckerImpl = new NetworkConnectivityCheckerImpl(application, CoroutineScope);
        this.connectivityChecker = networkConnectivityCheckerImpl;
        EventDatabaseDataSource provideEventDatabaseDataSource$com_dynatrace_agent_release = storageModule.provideEventDatabaseDataSource$com_dynatrace_agent_release();
        this.databaseDataSource = provideEventDatabaseDataSource$com_dynatrace_agent_release;
        ServerConfigurationDataSource provideServerConfigurationDataSource$com_dynatrace_agent_release = storageModule.provideServerConfigurationDataSource$com_dynatrace_agent_release();
        this.serverConfigurationDataSource = provideServerConfigurationDataSource$com_dynatrace_agent_release;
        EndPointInfoDataSource provideStartupConfigurationDataSource$com_dynatrace_agent_release = storageModule.provideStartupConfigurationDataSource$com_dynatrace_agent_release();
        this.endPointInfoDataSource = provideStartupConfigurationDataSource$com_dynatrace_agent_release;
        EndPointInfo endPointInfo = new EndPointInfo(oneAgentConfiguration.getApplicationId(), oneAgentConfiguration.getBeaconUrl());
        this.activeEndPointInfo = endPointInfo;
        DynamicConfigDataSource provideDynamicConfigurationDataSource$com_dynatrace_agent_release = storageModule.provideDynamicConfigurationDataSource$com_dynatrace_agent_release();
        this.dynamicConfigDataSource = provideDynamicConfigurationDataSource$com_dynatrace_agent_release;
        SessionInformationProvider locateSessionInformationProvider = secondGenServiceLocator.locateSessionInformationProvider();
        this.sessionInformationProvider = locateSessionInformationProvider;
        CommunicationManager provideCommunicationManager = new CommunicationModule(factory, timeProvider, oneAgentConfiguration.getVersion(), provideEventDatabaseDataSource$com_dynatrace_agent_release, endPointInfo, new ServerDataListenerImpl(serverConfigurationListener, provideServerConfigurationDataSource$com_dynatrace_agent_release, provideDynamicConfigurationDataSource$com_dynatrace_agent_release, configurationPublisher, locateSessionInformationProvider, oneAgentConfiguration), CoroutineScope, networkConnectivityCheckerImpl).provideCommunicationManager();
        this.communicationManager = provideCommunicationManager;
        EventFlowGovernor eventFlowGovernor = new EventFlowGovernor(null, CoroutineScope, 1, null);
        this.eventFlowGovernor = eventFlowGovernor;
        EventThrottler eventThrottler = new EventThrottler(timeProvider, oneAgentConfiguration.getEventThrottlingLimit(), 60, 60, CoroutineScope, new EventThrottler.SummaryReceiver() { // from class: com.dynatrace.agent.di.CoreComponent$eventThrottler$1
            @Override // com.dynatrace.agent.events.EventThrottler.SummaryReceiver
            public void onInvalidEventSummary(String str) {
                EventThrottler.SummaryReceiver.DefaultImpls.onInvalidEventSummary(this, str);
            }

            @Override // com.dynatrace.agent.events.EventThrottler.SummaryReceiver
            public void onDroppedEventSummary(String summary) {
                Intrinsics.checkNotNullParameter(summary, "summary");
                SecondGenServiceLocator.this.locateSelfMonitoring().reportLogEvent("EventThrottlingGrail", summary);
            }
        });
        this.eventThrottler = eventThrottler;
        MetricsModule metricsModule = new MetricsModule(application, secondGenServiceLocator, storageModule.provideMetricsDataSource$com_dynatrace_agent_release(), CoroutineScope);
        this.metricsModule = metricsModule;
        MetricsRepository provideMetricsRepository$com_dynatrace_agent_release = metricsModule.provideMetricsRepository$com_dynatrace_agent_release();
        this.metricsRepository = provideMetricsRepository$com_dynatrace_agent_release;
        ViewSummarizer viewSummarizer = new ViewSummarizer();
        this.viewSummarizer = viewSummarizer;
        OneAgentEventDispatcher oneAgentEventDispatcher = new OneAgentEventDispatcher(oneAgentConfiguration, timeProvider, provideEventDatabaseDataSource$com_dynatrace_agent_release, provideMetricsRepository$com_dynatrace_agent_release, CoroutineScope, viewSummarizer, provideServerConfigurationDataSource$com_dynatrace_agent_release, provideDynamicConfigurationDataSource$com_dynatrace_agent_release, eventThrottler, eventFlowGovernor, locateSessionInformationProvider);
        this.rumEventDispatcher = oneAgentEventDispatcher;
        NavigationTracker navigationTracker = new NavigationTracker(timeProvider);
        this.navigationTracker = navigationTracker;
        ViewContextManager viewContextManager = new ViewContextManager(eventFlowGovernor, timeProvider, viewSummarizer, oneAgentEventDispatcher, navigationTracker);
        this.viewContextManager = viewContextManager;
        VisibilityManagerImpl visibilityManagerImpl = new VisibilityManagerImpl(timeProvider, oneAgentEventDispatcher, locateSessionInformationProvider, eventFlowGovernor, navigationTracker, viewContextManager);
        this.visibilityManager = visibilityManagerImpl;
        this.oneAgentFacade = new OneAgentFacade(locateSessionInformationProvider, viewContextManager, oneAgentEventDispatcher);
        CurrentViewTracker currentViewTracker = new CurrentViewTracker(locateSessionInformationProvider, viewContextManager, oneAgentConfiguration);
        this.viewTracker = currentViewTracker;
        OneAgentStartupEventDispatcher oneAgentStartupEventDispatcher = new OneAgentStartupEventDispatcher(10000L, oneAgentConfiguration, CoroutineScope, oneAgentEventDispatcher, secondGenServiceLocator.locateSelfMonitoring());
        this.oneAgentStartupEventDispatcher = oneAgentStartupEventDispatcher;
        ExitReasonModule exitReasonModule = new ExitReasonModule(application, timeProvider, 0L, oneAgentEventDispatcher, locateSessionInformationProvider, provideMetricsRepository$com_dynatrace_agent_release, storageModule.provideExitReasonDataSource$com_dynatrace_agent_release(), oneAgentConfiguration.getNativeCrashReporting(), oneAgentConfiguration.getAnrReporting(), 4, null);
        this.exitReasonModule = exitReasonModule;
        ExitReasonProcessor provideExitReasonProcessor$com_dynatrace_agent_release = exitReasonModule.provideExitReasonProcessor$com_dynatrace_agent_release();
        this.exitReasonProcessor = provideExitReasonProcessor$com_dynatrace_agent_release;
        this.oneAgentStartup = new OneAgentStartupImpl(provideCommunicationManager, provideExitReasonProcessor$com_dynatrace_agent_release, provideEventDatabaseDataSource$com_dynatrace_agent_release, provideServerConfigurationDataSource$com_dynatrace_agent_release, provideStartupConfigurationDataSource$com_dynatrace_agent_release, endPointInfo, CoroutineScope, configurationPublisher, provideMetricsRepository$com_dynatrace_agent_release, locateSessionInformationProvider, oneAgentConfiguration);
        this.communicationManagerBridge = new CommunicationManagerBridgeImpl(provideCommunicationManager);
        OneAgentLifecycleManager provideLifecycleManager = new LifecycleModule(timeProvider, application, oneAgentStartupEventDispatcher, locateSessionInformationProvider, navigationTracker, currentViewTracker, visibilityManagerImpl).provideLifecycleManager();
        this.lifecycleManager = provideLifecycleManager;
        this.oneAgentLifecycleManagerBridge = new OneAgentLifecycleManagerBridgeImpl(provideLifecycleManager);
        OneAgentUserInteractionManager provideUserInteractionManager = new UserInteractionModule(CoroutineScope, timeProvider, oneAgentEventDispatcher, locateSessionInformationProvider, provideServerConfigurationDataSource$com_dynatrace_agent_release).provideUserInteractionManager();
        this.userInteractionManager = provideUserInteractionManager;
        this.oneAgentUserInteractionManagerBridge = new OneAgentUserInteractionManagerBridgeImpl(provideUserInteractionManager);
    }

    public final MetricsRepository getMetricsRepository() {
        return this.metricsRepository;
    }

    public final OneAgentEventDispatcher getRumEventDispatcher() {
        return this.rumEventDispatcher;
    }

    public final OneAgentFacade getOneAgentFacade() {
        return this.oneAgentFacade;
    }

    public final OneAgentStartup getOneAgentStartup() {
        return this.oneAgentStartup;
    }

    public final CommunicationManagerBridge getCommunicationManagerBridge() {
        return this.communicationManagerBridge;
    }

    public final OneAgentLifecycleManagerBridge getOneAgentLifecycleManagerBridge() {
        return this.oneAgentLifecycleManagerBridge;
    }

    public final OneAgentUserInteractionManagerBridge getOneAgentUserInteractionManagerBridge() {
        return this.oneAgentUserInteractionManagerBridge;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tearDown() {
        this.communicationManager.stopCommunication();
        this.storageModule.tearDown();
        CoroutineScopeKt.cancel$default(this.coreCoroutineScope, null, 1, null);
    }

    /* compiled from: CoreComponent.kt */
    /* loaded from: classes.dex */
    public static final class Holder {
        public /* synthetic */ Holder(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Holder() {
        }

        public final void initComponent(OneAgentConfiguration oneAgentConfiguration, TimeProvider timeProvider, ServerConfigurationListener legacyServerConfigurationListener, Call.Factory factory, Application applicationContext, SecondGenServiceLocator secondGenServiceLocator, ConfigurationPublisher configurationPublisher) {
            Intrinsics.checkNotNullParameter(oneAgentConfiguration, "oneAgentConfiguration");
            Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
            Intrinsics.checkNotNullParameter(legacyServerConfigurationListener, "legacyServerConfigurationListener");
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            Intrinsics.checkNotNullParameter(secondGenServiceLocator, "secondGenServiceLocator");
            Intrinsics.checkNotNullParameter(configurationPublisher, "configurationPublisher");
            if (CoreComponent.instance == null) {
                CoreComponent.instance = new CoreComponent(oneAgentConfiguration, timeProvider, legacyServerConfigurationListener, factory, applicationContext, secondGenServiceLocator, configurationPublisher, null);
            }
        }

        public final CoreComponent getInstance() {
            return CoreComponent.instance;
        }

        public final void tearDown() {
            Utility.devLog("dtxStartStop", "tearDown OneAgent");
            try {
                CoreComponent coreComponent = CoreComponent.instance;
                if (coreComponent != null) {
                    coreComponent.tearDown();
                }
                CoreComponent.instance = null;
            } catch (Exception e) {
                CoreComponent.instance = null;
                Utility.devLog("dtxStartStop", "tearDown OneAgent with exception", e);
            }
        }
    }
}
