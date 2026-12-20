package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.o5;
import com.medallia.digital.mobilesdk.p6;
import java.util.ArrayList;
import java.util.Observer;

/* loaded from: classes3.dex */
interface p0 {
    void addObserverToCollector(Observer observer, n0 n0Var);

    void addObserverToCollectors(Observer observer);

    String getAppId();

    String getAppName();

    Long getAppRatingLastAcceptedTimestamp();

    Long getAppRatingLastDeclineTimestamp();

    Long getAppRatingLastTriggerTimestamp();

    String getAppVersion();

    Integer getBatteryPercentage();

    Integer getCSAT();

    ArrayList<CustomParameter> getCustomParameters();

    String getDeviceFreeMemory();

    String getDeviceId();

    String getDeviceModel();

    String getDeviceResolution();

    Long getDeviceUsedMemory();

    String getDeviceVendor();

    String getIp();

    String getLanguage();

    Long getLastDeclineTimestamp();

    Long getLastSubmitTimestamp();

    Integer getNPS();

    String getNetworkCarrier();

    String getNetworkProvider();

    Double getNetworkSpeed();

    String getOSName();

    String getOSVersion();

    o5.b getOrientation();

    String getPowerType();

    Long getPropertyId();

    p6.a getSDKAnalyticsVersion();

    MDSdkFrameworkType getSDKFramework();

    String getSDKVersion();

    Object getSessionCalculatedPercentage();

    String getSessionId();

    Integer getSessionNumber();

    Integer getSessionPercentageSampledEvents();

    Long getTimeInBackground();

    Long getTimeInCurrentForeground();

    Long getTimeInForeground();

    String getTimezone();

    String getUserEmail();

    String getUserID();

    String getUserName();

    String isInvitationDisplayed();

    String isOCQRulesValid();

    String isOCQUserSet();

    String isPromptDisplayed();

    String isSessionSampledEventsCollector();

    void pollAll();

    void register();

    void setIsSessionSampledEventsCollector(boolean z10);

    void setPropertyId(Long l10);

    void setSDKAnalyticsVersion(p6.a aVar);

    void setSDKFramework(MDSdkFrameworkType mDSdkFrameworkType);

    void setSessionId(String str);

    void setSessionNumber(Integer num);

    void setSessionPercentageSampledEventsCollector(int i10);

    void setUserEmail(String str);

    void setUserID(String str);

    void setUserName(String str);

    void stopCollectors();

    void unregister();

    void updateConfiguration(CollectorsConfigurationContract collectorsConfigurationContract, boolean z10);
}
