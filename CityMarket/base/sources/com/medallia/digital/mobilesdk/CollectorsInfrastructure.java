package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Observer;

/* JADX INFO: loaded from: classes3.dex */
final class CollectorsInfrastructure implements O, InterfaceC2533g4, A1.h {
    private static CollectorsInfrastructure instance;
    protected C2504c accountIdCollector;
    protected C2576o appIdCollector;
    protected C2582p appNameCollector;
    protected C2594r appRatingLastAcceptedTimestampCollector;
    protected C2599s appRatingLastDeclineTimestampCollector;
    protected C2604t appRatingLastTriggerTimestampCollector;
    protected C2609u appVersionCollector;
    protected C2505c0 csatCollector;
    protected C2529g0 customParametersCollector;
    protected C2610u0 deviceVendorCollector;
    private boolean initialized;
    protected C2524f1 interceptDisabledCollector;
    protected C2530g1 interceptEnabledCollector;
    protected C2548j1 invitationDisplayedCollector;
    protected C2578o1 isOCQRulesValidCollector;
    protected C2584p1 isOCQUserSetCollector;
    protected C2590q1 isSessionSampledEventsCollector;
    protected C2631y1 lastDeclineTimestampCollector;
    protected C2636z1 lastSubmitTimestampCollector;
    protected F1 localNotificationsEnabledCollector;
    protected G2 npsCollector;
    protected U2 promptDisplayedCollector;
    protected V2 propertyIdCollector;
    protected C2574n3 sdkFrameworkCollector;
    protected C2598r3 sdkVersionCollector;
    protected C2613u3 sessionCalculatedPercentageCollector;
    protected C2618v3 sessionIdCollector;
    protected C2623w3 sessionNumberCollector;
    protected C2628x3 sessionPercentageSampledEventsCollector;
    protected U3 timeInBackgroundCollector;
    protected V3 timeInCurrentForegroundCollector;
    protected W3 timeInForegroundCollector;
    private final ArrayList<D0> feedCollectors = new ArrayList<>();
    private final ArrayList<R2> pollingCollectors = new ArrayList<>();
    private final ArrayList<A0> eventCollectors = new ArrayList<>();
    protected C2595r0 deviceModelCollector = new C2595r0(getPollType(U.a.f24355b.getFrequency()), M.DeviceModel);
    protected C2600s0 deviceResolutionCollector = new C2600s0(getPollType(U.a.f24356c.getFrequency()), M.DeviceResolution);
    protected C2605t0 deviceUsedMemoryCollector = new C2605t0(getPollType(U.a.f24357d.getFrequency()), M.DeviceUsedMemory);
    protected C2577o0 deviceFreeMemoryCollector = new C2577o0(getPollType(U.a.f24354a.getFrequency()), M.DeviceFreeMemoryCollector);
    protected K2 osNameCollector = new K2(getPollType(U.a.f24359f.getFrequency()), M.OsName);
    protected L2 osVersionCollector = new L2(getPollType(U.a.f24360g.getFrequency()), M.OsVersion);
    protected E2 networkProviderCollector = new E2(getPollType(U.a.f24361h.getFrequency()), M.NetworkProvider);
    protected C2 networkCarrierCollector = new C2(getPollType(U.a.f24362i.getFrequency()), M.NetworkCarrier);
    protected C2626x1 languageCollector = new C2626x1(getPollType(U.a.f24363j.getFrequency()), M.Language);
    protected X3 timezoneCollector = new X3(getPollType(U.a.f24364k.getFrequency()), M.Timezone);
    protected C2512d1 ipCollector = new C2512d1(getPollType(U.a.f24365l.getFrequency()), M.IP);
    protected J2 orientationCollector = new J2(M.Orientation);
    protected C2583p0 deviceIdCollector = new C2583p0(getPollType(U.a.f24367n.getFrequency()), M.DeviceId);
    protected C2563l4 userIdCollector = new C2563l4(M.UserId);
    protected C2593q4 userNameCollector = new C2593q4(M.UserName);
    protected C2557k4 userEmailCollector = new C2557k4(M.UserEmail);

    private CollectorsInfrastructure() {
        C2529g0 c2529g0 = new C2529g0(M.CustomParameters);
        this.customParametersCollector = c2529g0;
        c2529g0.a(true);
        this.appNameCollector = new C2582p(getPollType(U.a.f24368o.getFrequency()), M.AppName);
        this.appIdCollector = new C2576o(getPollType(U.a.f24369p.getFrequency()), M.AppId);
        this.appVersionCollector = new C2609u(getPollType(U.a.f24370q.getFrequency()), M.AppVersion);
        this.sdkVersionCollector = new C2598r3(getPollType(U.a.f24371r.getFrequency()), M.SdkVersion);
        this.sessionCalculatedPercentageCollector = new C2613u3(getPollType(U.a.f24372s.getFrequency()), M.SessionCalculatedPercentage);
        this.sessionNumberCollector = new C2623w3(M.SessionNumber);
        this.sessionIdCollector = new C2618v3(M.SessionId);
        this.lastDeclineTimestampCollector = new C2631y1(M.LastDeclineTimestamp);
        this.lastSubmitTimestampCollector = new C2636z1(M.LastSubmitTimestamp);
        this.deviceVendorCollector = new C2610u0(getPollType(U.a.f24358e.getFrequency()), M.DeviceVendor);
        this.invitationDisplayedCollector = new C2548j1(M.InvitationDisplayed);
        C2530g1 c2530g1 = new C2530g1(M.InterceptEnabled);
        this.interceptEnabledCollector = c2530g1;
        c2530g1.a(true);
        C2524f1 c2524f1 = new C2524f1(M.InterceptDisabled);
        this.interceptDisabledCollector = c2524f1;
        c2524f1.a(true);
        this.propertyIdCollector = new V2(M.PropertyId);
        this.accountIdCollector = new C2504c(M.AccountId);
        this.timeInBackgroundCollector = new U3(M.TimeInBackground);
        this.timeInForegroundCollector = new W3(M.TimeInForeground);
        this.timeInCurrentForegroundCollector = new V3(M.TimeInCurrentForeground);
        this.npsCollector = new G2(M.NPS);
        this.csatCollector = new C2505c0(M.CSAT);
        this.appRatingLastDeclineTimestampCollector = new C2599s(M.AppRatingLastDeclineTimestamp);
        this.promptDisplayedCollector = new U2(M.PromptDisplayed);
        this.appRatingLastAcceptedTimestampCollector = new C2594r(M.AppRatingLastAcceptedTimestamp);
        C2574n3 c2574n3 = new C2574n3(M.SDKFramework);
        this.sdkFrameworkCollector = c2574n3;
        c2574n3.a(true);
        this.appRatingLastTriggerTimestampCollector = new C2604t(M.AppRatingLastTriggerTimestamp);
        this.localNotificationsEnabledCollector = new F1(getPollType(U.a.f24348R.getFrequency()), M.LocalNotificationsEnabled);
        C2584p1 c2584p1 = new C2584p1(M.IsOCQUserSet);
        this.isOCQUserSetCollector = c2584p1;
        c2584p1.a(true);
        this.isOCQRulesValidCollector = new C2578o1(M.IsOCQRulesValid);
        C2628x3 c2628x3 = new C2628x3(M.SessionPercentageSampledEvents);
        this.sessionPercentageSampledEventsCollector = c2628x3;
        c2628x3.a(true);
        C2590q1 c2590q1 = new C2590q1(M.IsSessionSampledEvents);
        this.isSessionSampledEventsCollector = c2590q1;
        c2590q1.a(true);
        initCollectorsCollections();
        A1.b().a(this);
    }

    private boolean addObserver(L l9, Observer observer, M m10) {
        if (l9.a() != m10) {
            return false;
        }
        l9.addObserver(observer);
        return true;
    }

    public static CollectorsInfrastructure getInstance() {
        if (instance == null && S1.c().a() != null) {
            instance = new CollectorsInfrastructure();
        }
        return instance;
    }

    private Q2 getPollType(Integer num) {
        return new Q2(num.intValue());
    }

    private void initCollectorsCollections() {
        this.feedCollectors.add(this.userIdCollector);
        this.feedCollectors.add(this.userEmailCollector);
        this.feedCollectors.add(this.userNameCollector);
        this.feedCollectors.add(this.customParametersCollector);
        this.feedCollectors.add(this.interceptEnabledCollector);
        this.feedCollectors.add(this.interceptDisabledCollector);
        this.feedCollectors.add(this.sessionPercentageSampledEventsCollector);
        this.feedCollectors.add(this.isSessionSampledEventsCollector);
        this.feedCollectors.add(this.sdkFrameworkCollector);
        this.eventCollectors.add(this.orientationCollector);
        this.eventCollectors.add(this.lastDeclineTimestampCollector);
        this.eventCollectors.add(this.lastSubmitTimestampCollector);
        this.eventCollectors.add(this.sessionNumberCollector);
        this.eventCollectors.add(this.sessionIdCollector);
        this.eventCollectors.add(this.invitationDisplayedCollector);
        this.eventCollectors.add(this.propertyIdCollector);
        this.eventCollectors.add(this.accountIdCollector);
        this.eventCollectors.add(this.npsCollector);
        this.eventCollectors.add(this.csatCollector);
        this.eventCollectors.add(this.appRatingLastDeclineTimestampCollector);
        this.eventCollectors.add(this.promptDisplayedCollector);
        this.eventCollectors.add(this.appRatingLastAcceptedTimestampCollector);
        this.eventCollectors.add(this.appRatingLastTriggerTimestampCollector);
        this.eventCollectors.add(this.isOCQUserSetCollector);
        this.eventCollectors.add(this.isOCQRulesValidCollector);
        this.pollingCollectors.add(this.deviceModelCollector);
        this.pollingCollectors.add(this.deviceResolutionCollector);
        this.pollingCollectors.add(this.deviceUsedMemoryCollector);
        this.pollingCollectors.add(this.deviceFreeMemoryCollector);
        this.pollingCollectors.add(this.osNameCollector);
        this.pollingCollectors.add(this.osVersionCollector);
        this.pollingCollectors.add(this.networkProviderCollector);
        this.pollingCollectors.add(this.networkCarrierCollector);
        this.pollingCollectors.add(this.languageCollector);
        this.pollingCollectors.add(this.timezoneCollector);
        this.pollingCollectors.add(this.ipCollector);
        this.pollingCollectors.add(this.deviceIdCollector);
        this.pollingCollectors.add(this.appNameCollector);
        this.pollingCollectors.add(this.appIdCollector);
        this.pollingCollectors.add(this.appVersionCollector);
        this.pollingCollectors.add(this.sdkVersionCollector);
        this.pollingCollectors.add(this.sessionCalculatedPercentageCollector);
        this.pollingCollectors.add(this.deviceVendorCollector);
        this.pollingCollectors.add(this.localNotificationsEnabledCollector);
    }

    private void removeAllObservers() {
        ArrayList<D0> arrayList = this.feedCollectors;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            D0 d10 = arrayList.get(i11);
            i11++;
            d10.deleteObservers();
        }
        ArrayList<R2> arrayList2 = this.pollingCollectors;
        int size2 = arrayList2.size();
        int i12 = 0;
        while (i12 < size2) {
            R2 r10 = arrayList2.get(i12);
            i12++;
            r10.deleteObservers();
        }
        ArrayList<A0> arrayList3 = this.eventCollectors;
        int size3 = arrayList3.size();
        while (i10 < size3) {
            A0 a10 = arrayList3.get(i10);
            i10++;
            a10.deleteObservers();
        }
        this.timeInBackgroundCollector.deleteObservers();
        this.timeInForegroundCollector.deleteObservers();
        this.timeInCurrentForegroundCollector.deleteObservers();
    }

    private void setEventOrFeedCollectorConfiguration(CollectorContract collectorContract, L l9) {
        if (collectorContract == null) {
            collectorContract = l9.c();
        }
        if (collectorContract.getLifetime() != null) {
            l9.a(collectorContract.getLifetime());
        }
        if (collectorContract.isEnabled() != null) {
            l9.a(collectorContract.isEnabled().booleanValue());
        }
    }

    private void setPollingCollectorConfiguration(CollectorContract collectorContract, R2 r10) {
        if (collectorContract == null) {
            collectorContract = r10.c();
        }
        if (collectorContract.getFrequency() != null) {
            r10.a(getPollType(collectorContract.getFrequency()));
        }
        if (collectorContract.getLifetime() != null) {
            r10.a(collectorContract.getLifetime());
        }
        if (collectorContract.isEnabled() != null) {
            r10.a(collectorContract.isEnabled().booleanValue());
        }
    }

    private void updateEventCollectors(CollectorsConfigurationContract collectorsConfigurationContract) {
        if (collectorsConfigurationContract != null) {
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getOrientationCollector(), this.orientationCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getLastDeclineTimestampCollector(), this.lastDeclineTimestampCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getLastSubmitTimestampCollector(), this.lastSubmitTimestampCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getInvitationDisplayedCollector(), this.invitationDisplayedCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getSessionNumberCollector(), this.sessionNumberCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getSessionIdCollector(), this.sessionIdCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getPropertyIdCollector(), this.propertyIdCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getAccountIdCollector(), this.accountIdCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getNpsCollector(), this.npsCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getCsatCollector(), this.csatCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getAppRatingLastDeclineTimestampCollector(), this.appRatingLastDeclineTimestampCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getPromptDisplayedCollector(), this.promptDisplayedCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getAppRatingLastAcceptedTimestampCollector(), this.appRatingLastAcceptedTimestampCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getAppRatingLastTriggerTimestampCollector(), this.appRatingLastTriggerTimestampCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getIsOCQUserSetCollector(), this.isOCQUserSetCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getIsOCQRulesValidCollector(), this.isOCQRulesValidCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getTimeInBackgroundCollector(), this.timeInBackgroundCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getTimeInForegroundCollector(), this.timeInForegroundCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getTimeInCurrentForegroundCollector(), this.timeInCurrentForegroundCollector);
        }
    }

    private void updatedFeedCollectors(CollectorsConfigurationContract collectorsConfigurationContract) {
        if (collectorsConfigurationContract != null) {
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getUserIdCollector(), this.userIdCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getUserEmailCollector(), this.userEmailCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getUserNameCollector(), this.userNameCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getCustomParametersCollector(), this.customParametersCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getInterceptEnabledCollector(), this.interceptEnabledCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getInterceptDisabledCollector(), this.interceptDisabledCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getSessionPercentageSampledEventsCollector(), this.sessionPercentageSampledEventsCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getIsSessionSampledEventsCollector(), this.isSessionSampledEventsCollector);
            setEventOrFeedCollectorConfiguration(collectorsConfigurationContract.getSdkFrameworkCollector(), this.sdkFrameworkCollector);
        }
    }

    private void updatedPollingCollectors(CollectorsConfigurationContract collectorsConfigurationContract) {
        if (collectorsConfigurationContract != null) {
            setPollingCollectorConfiguration(collectorsConfigurationContract.getDeviceModelCollector(), this.deviceModelCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getDeviceResolutionCollector(), this.deviceResolutionCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getDeviceUsedMemoryCollector(), this.deviceUsedMemoryCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getDeviceFreeMemoryCollector(), this.deviceFreeMemoryCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getOsNameCollector(), this.osNameCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getOsVersionCollector(), this.osVersionCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getNetworkProviderCollector(), this.networkProviderCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getNetworkCarrierCollector(), this.networkCarrierCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getLanguageCollector(), this.languageCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getTimezoneCollector(), this.timezoneCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getIpCollector().setEnabled(false), this.ipCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getDeviceIdCollector(), this.deviceIdCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getAppNameCollector(), this.appNameCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getAppIdCollector(), this.appIdCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getAppVersionCollector(), this.appVersionCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getSdkVersionCollector(), this.sdkVersionCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getSessionCalculatedPercentageCollector(), this.sessionCalculatedPercentageCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getDeviceVendorCollector(), this.deviceVendorCollector);
            setPollingCollectorConfiguration(collectorsConfigurationContract.getLocalNotificationsEnabledCollector(), this.localNotificationsEnabledCollector);
        }
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void addObserverToCollector(Observer observer, M m10) {
        ArrayList<D0> arrayList = this.feedCollectors;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            D0 d10 = arrayList.get(i11);
            i11++;
            if (addObserver(d10, observer, m10)) {
                return;
            }
        }
        ArrayList<R2> arrayList2 = this.pollingCollectors;
        int size2 = arrayList2.size();
        int i12 = 0;
        while (i12 < size2) {
            R2 r10 = arrayList2.get(i12);
            i12++;
            if (addObserver(r10, observer, m10)) {
                return;
            }
        }
        ArrayList<A0> arrayList3 = this.eventCollectors;
        int size3 = arrayList3.size();
        while (i10 < size3) {
            A0 a10 = arrayList3.get(i10);
            i10++;
            if (addObserver(a10, observer, m10)) {
                return;
            }
        }
        if (addObserver(this.timeInBackgroundCollector, observer, m10) || addObserver(this.timeInForegroundCollector, observer, m10)) {
            return;
        }
        addObserver(this.timeInCurrentForegroundCollector, observer, m10);
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void addObserverToCollectors(Observer observer) {
        ArrayList<D0> arrayList = this.feedCollectors;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            D0 d10 = arrayList.get(i11);
            i11++;
            d10.addObserver(observer);
        }
        ArrayList<R2> arrayList2 = this.pollingCollectors;
        int size2 = arrayList2.size();
        int i12 = 0;
        while (i12 < size2) {
            R2 r10 = arrayList2.get(i12);
            i12++;
            r10.addObserver(observer);
        }
        ArrayList<A0> arrayList3 = this.eventCollectors;
        int size3 = arrayList3.size();
        while (i10 < size3) {
            A0 a10 = arrayList3.get(i10);
            i10++;
            a10.addObserver(observer);
        }
        this.timeInBackgroundCollector.addObserver(observer);
        this.timeInForegroundCollector.addObserver(observer);
        this.timeInCurrentForegroundCollector.addObserver(observer);
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        J1.a("Collectors");
        removeAllObservers();
        unregister();
        instance = null;
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Integer getAccountId() {
        return this.accountIdCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getAppId() {
        return this.appIdCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getAppName() {
        return this.appNameCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Long getAppRatingLastAcceptedTimestamp() {
        return this.appRatingLastAcceptedTimestampCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Long getAppRatingLastDeclineTimestamp() {
        return this.appRatingLastDeclineTimestampCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Long getAppRatingLastTriggerTimestamp() {
        return this.appRatingLastTriggerTimestampCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getAppVersion() {
        return this.appVersionCollector.f();
    }

    public Object getByName(String str) {
        try {
            L l9 = (L) CollectorsInfrastructure.class.getDeclaredField(str.replaceFirst(String.valueOf(str.charAt(0)), String.valueOf(str.toLowerCase().charAt(0))) + "Collector").get(this);
            if (l9 == null) {
                return null;
            }
            return l9.f();
        } catch (Exception e10) {
            J1.f(e10.getMessage());
            return null;
        }
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Integer getCSAT() {
        return this.csatCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public ArrayList<CustomParameter> getCustomParameters() {
        return new ArrayList<>(this.customParametersCollector.k().values());
    }

    @Override // com.medallia.digital.mobilesdk.O
    public HashMap<String, CustomParameter> getCustomParametersMap() {
        return this.customParametersCollector.k();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getDeviceFreeMemory() {
        return this.deviceFreeMemoryCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getDeviceId() {
        return this.deviceIdCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getDeviceModel() {
        return this.deviceModelCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getDeviceResolution() {
        return this.deviceResolutionCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Long getDeviceUsedMemory() {
        return this.deviceUsedMemoryCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getDeviceVendor() {
        return this.deviceVendorCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getIp() {
        return this.ipCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getLanguage() {
        return this.languageCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Long getLastDeclineTimestamp() {
        return this.lastDeclineTimestampCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Long getLastSubmitTimestamp() {
        return this.lastSubmitTimestampCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Integer getNPS() {
        return this.npsCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getNetworkCarrier() {
        return this.networkCarrierCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getNetworkProvider() {
        return this.networkProviderCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Double getNetworkSpeed() {
        return Double.valueOf(0.0d);
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getOSName() {
        return this.osNameCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getOSVersion() {
        return this.osVersionCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public J2.b getOrientation() {
        return this.orientationCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Long getPropertyId() {
        return this.propertyIdCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public MDSdkFrameworkType getSDKFramework() {
        return this.sdkFrameworkCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getSDKVersion() {
        return this.sdkVersionCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Object getSessionCalculatedPercentage() {
        return this.sessionCalculatedPercentageCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getSessionId() {
        return this.sessionIdCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Integer getSessionNumber() {
        return this.sessionNumberCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Integer getSessionPercentageSampledEvents() {
        return this.sessionPercentageSampledEventsCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Long getTimeInBackground() {
        return this.timeInBackgroundCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Long getTimeInCurrentForeground() {
        return this.timeInForegroundCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public Long getTimeInForeground() {
        return this.timeInForegroundCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getTimezone() {
        return this.timezoneCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getUserEmail() {
        return this.userEmailCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getUserID() {
        return this.userIdCollector.f();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String getUserName() {
        return this.userNameCollector.f();
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String isInvitationDisplayed() {
        return String.valueOf(this.invitationDisplayedCollector.f());
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String isOCQRulesValid() {
        return String.valueOf(this.isOCQRulesValidCollector.f());
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String isOCQUserSet() {
        return String.valueOf(this.isOCQUserSetCollector.f());
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String isPromptDisplayed() {
        return String.valueOf(this.promptDisplayedCollector.f());
    }

    @Override // com.medallia.digital.mobilesdk.O
    public String isSessionSampledEventsCollector() {
        return String.valueOf(this.isSessionSampledEventsCollector.f());
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onBackground() {
        unregister();
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onForeground() {
        register();
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void pollAll() {
        ArrayList<R2> arrayList = this.pollingCollectors;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            R2 r10 = arrayList.get(i11);
            i11++;
            r10.m();
        }
        ArrayList<A0> arrayList2 = this.eventCollectors;
        int size2 = arrayList2.size();
        while (i10 < size2) {
            A0 a10 = arrayList2.get(i10);
            i10++;
            a10.k();
        }
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void register() {
        ArrayList<A0> arrayList = this.eventCollectors;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            A0 a10 = arrayList.get(i11);
            i11++;
            a10.l();
        }
        ArrayList<R2> arrayList2 = this.pollingCollectors;
        int size2 = arrayList2.size();
        while (i10 < size2) {
            R2 r10 = arrayList2.get(i10);
            i10++;
            r10.n();
        }
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void setAccountId(Integer num) {
        this.accountIdCollector.a(num);
    }

    public void setInitialized(boolean z10) {
        this.initialized = z10;
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void setIsSessionSampledEventsCollector(boolean z10) {
        this.isSessionSampledEventsCollector.a(Boolean.valueOf(z10));
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void setPropertyId(Long l9) {
        this.propertyIdCollector.a(l9);
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void setSDKFramework(MDSdkFrameworkType mDSdkFrameworkType) {
        this.sdkFrameworkCollector.a(mDSdkFrameworkType);
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void setSessionId(String str) {
        this.sessionIdCollector.a(str);
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void setSessionNumber(Integer num) {
        this.sessionNumberCollector.a(num);
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void setSessionPercentageSampledEventsCollector(int i10) {
        this.sessionPercentageSampledEventsCollector.a(Integer.valueOf(i10));
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void setUserEmail(String str) {
        this.userEmailCollector.a(str);
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void setUserID(String str) {
        this.userIdCollector.a(str);
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void setUserName(String str) {
        this.userNameCollector.a(str);
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void stopCollectors() {
        ArrayList<A0> arrayList = this.eventCollectors;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            A0 a10 = arrayList.get(i10);
            i10++;
            a10.a(false);
        }
        ArrayList<R2> arrayList2 = this.pollingCollectors;
        int size2 = arrayList2.size();
        int i11 = 0;
        while (i11 < size2) {
            R2 r10 = arrayList2.get(i11);
            i11++;
            r10.a(false);
        }
        ArrayList<D0> arrayList3 = this.feedCollectors;
        int size3 = arrayList3.size();
        int i12 = 0;
        while (i12 < size3) {
            D0 d10 = arrayList3.get(i12);
            i12++;
            d10.a(false);
        }
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void unregister() {
        ArrayList<A0> arrayList = this.eventCollectors;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            A0 a10 = arrayList.get(i11);
            i11++;
            a10.m();
        }
        ArrayList<R2> arrayList2 = this.pollingCollectors;
        int size2 = arrayList2.size();
        while (i10 < size2) {
            R2 r10 = arrayList2.get(i10);
            i10++;
            r10.q();
        }
    }

    @Override // com.medallia.digital.mobilesdk.O
    public void updateConfiguration(CollectorsConfigurationContract collectorsConfigurationContract, boolean z10) {
        if (collectorsConfigurationContract == null) {
            collectorsConfigurationContract = new CollectorsConfigurationContract();
        }
        W3 w10 = this.timeInForegroundCollector;
        if (w10 != null) {
            w10.r();
        }
        U3 u10 = this.timeInBackgroundCollector;
        if (u10 != null) {
            u10.p();
        }
        updateEventCollectors(collectorsConfigurationContract);
        updatedPollingCollectors(collectorsConfigurationContract);
        updatedFeedCollectors(collectorsConfigurationContract);
        this.sessionCalculatedPercentageCollector.a(z10 ? C2613u3.a.DOUBLE : C2613u3.a.INTEGER);
    }
}
